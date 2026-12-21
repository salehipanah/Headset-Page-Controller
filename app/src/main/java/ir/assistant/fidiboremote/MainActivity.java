package ir.assistant.fidiboremote;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(32, 48, 32, 32);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        TextView title = new TextView(this);
        title.setText("کنترل فیدیبو با دکمه هدفون");
        title.setTextSize(23);
        title.setGravity(Gravity.CENTER);
        root.addView(title);
        TextView info = new TextView(this);
        info.setText("\n۱) دکمه زیر را بزنید و سرویس «کنترل دکمه هدفون» را فعال کنید.\n\n۲) فیدیبو را باز کنید.\n\n۳) یک‌بار فشار: صفحه بعد\nدوبار فشار سریع: صفحه قبل\n\nبرای کارکرد برنامه، دسترسی ویژه دسترس‌پذیری لازم است.");
        info.setTextSize(17);
        root.addView(info);
        Button button = new Button(this);
        button.setText("باز کردن تنظیمات دسترس‌پذیری");
        button.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        root.addView(button);
        setContentView(root);
    }
}
