package ir.assistant.fidiboremote;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.content.Intent;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final String PREFS = "headset_remote";
    private static final String KEY_MODE = "mode";
    private TextView status;
    private TextView modeInfo;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable refresh = new Runnable() {
        @Override public void run() {
            updateStatus();
            handler.postDelayed(this, 1000);
        }
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(32, 36, 32, 32);
        root.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView title = new TextView(this);
        title.setText("کنترل صفحه با دکمه هدفون");
        title.setTextSize(24);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView info = new TextView(this);
        info.setText("\nاین برنامه برای کتاب‌خوان‌ها، PDF و برنامه‌های نمایش متن طراحی شده است.\n\nیک فشار: حرکت به جلو\nدو فشار سریع: حرکت به عقب\n\nابتدا یکی از حالت‌های حرکت را انتخاب کن:");
        info.setTextSize(17);
        root.addView(info);

        Button horizontal = new Button(this);
        horizontal.setText("حالت ورق‌زدن افقی");
        horizontal.setOnClickListener(v -> setMode("horizontal"));
        root.addView(horizontal);

        Button vertical = new Button(this);
        vertical.setText("حالت اسکرول عمودی");
        vertical.setOnClickListener(v -> setMode("vertical"));
        root.addView(vertical);

        modeInfo = new TextView(this);
        modeInfo.setTextSize(16);
        modeInfo.setGravity(Gravity.CENTER);
        root.addView(modeInfo);

        Button settings = new Button(this);
        settings.setText("فعال‌سازی سرویس دسترس‌پذیری");
        settings.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        root.addView(settings);

        TextView heading = new TextView(this);
        heading.setText("\nوضعیت آزمایش دکمه هدفون");
        heading.setTextSize(19);
        root.addView(heading);

        status = new TextView(this);
        status.setTextSize(16);
        root.addView(status);

        Button clear = new Button(this);
        clear.setText("پاک کردن گزارش آزمایش");
        clear.setOnClickListener(v -> {
            getSharedPreferences(PREFS, MODE_PRIVATE).edit().remove("last_event").remove("last_action").apply();
            updateStatus();
        });
        root.addView(clear);

        setContentView(root);
        updateStatus();
    }

    @Override protected void onResume() {
        super.onResume();
        handler.removeCallbacks(refresh);
        handler.post(refresh);
    }

    @Override protected void onPause() {
        handler.removeCallbacks(refresh);
        super.onPause();
    }

    private void setMode(String mode) {
        getSharedPreferences(PREFS, MODE_PRIVATE).edit().putString(KEY_MODE, mode).apply();
        updateStatus();
    }

    private void updateStatus() {
        if (status == null) return;
        String mode = getSharedPreferences(PREFS, MODE_PRIVATE).getString(KEY_MODE, "horizontal");
        modeInfo.setText("حالت فعلی: " + ("vertical".equals(mode) ? "اسکرول عمودی" : "ورق‌زدن افقی"));
        android.content.SharedPreferences p = getSharedPreferences(PREFS, MODE_PRIVATE);
        String event = p.getString("last_event", "هنوز هیچ فشردن دکمه‌ای توسط سرویس ثبت نشده است.");
        String action = p.getString("last_action", "هنوز فرمان حرکتی اجرا نشده است.");
        status.setText("\n" + event + "\n\n" + action + "\n\nبرای آزمایش، این برنامه را باز نگه دار و دکمه هدفون را فشار بده.");
    }
}
