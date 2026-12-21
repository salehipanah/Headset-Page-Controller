package ir.assistant.fidiboremote;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;

public class HeadsetAccessibilityService extends AccessibilityService {
    private static final String PREFS = "headset_remote";
    private static final String KEY_LAST_EVENT = "last_event";
    private static final String KEY_LAST_ACTION = "last_action";
    private static final String KEY_MODE = "mode";
    private static final long DOUBLE_TAP_MS = 400;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private int pendingTaps = 0;
    private long lastUp = 0;

    @Override public void onAccessibilityEvent(AccessibilityEvent event) { }
    @Override public void onInterrupt() { }

    @Override protected boolean onKeyEvent(KeyEvent event) {
        int code = event.getKeyCode();
        if (code != KeyEvent.KEYCODE_HEADSETHOOK && code != KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE) {
            return super.onKeyEvent(event);
        }

        if (event.getAction() == KeyEvent.ACTION_DOWN) {
            save(KEY_LAST_EVENT, "دکمه دریافت شد: " + keyName(code) + " (فشار)");
            return true;
        }

        if (event.getAction() == KeyEvent.ACTION_UP && !event.isCanceled()) {
            save(KEY_LAST_EVENT, "دکمه دریافت شد: " + keyName(code));
            long now = System.currentTimeMillis();
            if (lastUp != 0 && now - lastUp <= DOUBLE_TAP_MS) {
                pendingTaps = 0;
                handler.removeCallbacks(singleTap);
                lastUp = 0;
                performMove(true);
            } else {
                pendingTaps = 1;
                handler.removeCallbacks(singleTap);
                handler.postDelayed(singleTap, DOUBLE_TAP_MS);
                lastUp = now;
            }
            return true;
        }
        return true;
    }

    private final Runnable singleTap = () -> {
        if (pendingTaps == 1) performMove(false);
        pendingTaps = 0;
        lastUp = 0;
    };

    private void performMove(boolean previous) {
        String mode = getSharedPreferences(PREFS, MODE_PRIVATE).getString(KEY_MODE, "horizontal");
        int w = getResources().getDisplayMetrics().widthPixels;
        int h = getResources().getDisplayMetrics().heightPixels;
        Path path = new Path();
        if ("vertical".equals(mode)) {
            float x = w * 0.5f;
            float startY = previous ? h * 0.32f : h * 0.76f;
            float endY = previous ? h * 0.76f : h * 0.32f;
            path.moveTo(x, startY);
            path.lineTo(x, endY);
        } else {
            float y = h * 0.52f;
            float startX = previous ? w * 0.25f : w * 0.78f;
            float endX = previous ? w * 0.78f : w * 0.25f;
            path.moveTo(startX, y);
            path.lineTo(endX, y);
        }

        String action = previous ? "حرکت به عقب" : "حرکت به جلو";
        dispatchGesture(new GestureDescription.Builder()
                .addStroke(new GestureDescription.StrokeDescription(path, 0, 250))
                .build(), new GestureResultCallback() {
            @Override public void onCompleted(GestureDescription gesture) {
                save(KEY_LAST_ACTION, "فرمان اجرا شد: " + action + ("vertical".equals(mode) ? " (اسکرول عمودی)" : " (ورق‌زدن افقی)"));
            }
            @Override public void onCancelled(GestureDescription gesture) {
                save(KEY_LAST_ACTION, "اجرای حرکت لغو شد؛ برنامه مقصد ممکن است حرکت را نپذیرد.");
            }
        }, null);
    }

    private String keyName(int code) {
        return code == KeyEvent.KEYCODE_HEADSETHOOK ? "HEADSETHOOK" : "MEDIA_PLAY_PAUSE";
    }

    private void save(String key, String value) {
        getSharedPreferences(PREFS, MODE_PRIVATE).edit().putString(key, value).putLong("updated", System.currentTimeMillis()).apply();
    }
}
