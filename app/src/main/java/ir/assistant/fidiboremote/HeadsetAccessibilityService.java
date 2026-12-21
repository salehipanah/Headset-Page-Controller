package ir.assistant.fidiboremote;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;

public class HeadsetAccessibilityService extends AccessibilityService {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private int taps = 0;
    private long lastUp = 0;
    private static final long DOUBLE_TAP_MS = 380;

    @Override public void onAccessibilityEvent(AccessibilityEvent event) { }
    @Override public void onInterrupt() { }

    @Override protected boolean onKeyEvent(KeyEvent event) {
        int code = event.getKeyCode();
        if (code != KeyEvent.KEYCODE_HEADSETHOOK && code != KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE) return super.onKeyEvent(event);
        if (event.getAction() == KeyEvent.ACTION_UP && !event.isCanceled()) {
            long now = System.currentTimeMillis();
            if (now - lastUp <= DOUBLE_TAP_MS) {
                taps = 0;
                handler.removeCallbacks(singleTap);
                swipe(true); // previous page
            } else {
                taps = 1;
                handler.removeCallbacks(singleTap);
                handler.postDelayed(singleTap, DOUBLE_TAP_MS);
            }
            lastUp = now;
        }
        return true;
    }

    private final Runnable singleTap = () -> {
        if (taps == 1) swipe(false); // next page
        taps = 0;
    };

    private void swipe(boolean previous) {
        int w = getResources().getDisplayMetrics().widthPixels;
        int h = getResources().getDisplayMetrics().heightPixels;
        float y = h * 0.52f;
        float start = previous ? w * 0.25f : w * 0.78f;
        float end = previous ? w * 0.78f : w * 0.25f;
        Path path = new Path();
        path.moveTo(start, y);
        path.lineTo(end, y);
        GestureDescription.StrokeDescription stroke = new GestureDescription.StrokeDescription(path, 0, 220);
        dispatchGesture(new GestureDescription.Builder().addStroke(stroke).build(), null, null);
    }
}
