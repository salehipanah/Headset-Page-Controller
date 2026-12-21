# Headset Page Controller

**کنترل صفحه با دکمه هدفون**

Headset Page Controller یک برنامه اندرویدی برای کنترل پیمایش صفحه با استفاده از دکمه تک‌دکمه‌ای هدفون است. این برنامه برای کتاب‌خوان‌ها، نمایشگرهای PDF و سایر برنامه‌هایی که امکان پیمایش صفحه دارند طراحی شده است.

## امکانات

- **یک فشار دکمه هدفون:** حرکت به صفحه بعد یا اسکرول به پایین.
- **دو فشار سریع:** حرکت به صفحه قبل یا اسکرول به بالا.
- **حالت ورق‌زدن افقی:** شبیه‌سازی حرکت افقی برای جابه‌جایی بین صفحات.
- **حالت اسکرول عمودی:** پیمایش عمودی صفحه.
- نمایش وضعیت دریافت دکمه هدفون و اجرای فرمان در برنامه.

## تصویر برنامه

![تصویر محیط برنامه Headset Page Controller](docs/app-screenshot.webp)

## نصب و راه‌اندازی

1. از بخش **Actions** مخزن، آخرین اجرای موفق گردش‌کار **Build Android APK** را باز کنید.
2. در بخش **Artifacts**، فایل `Headset-Page-Controller-apk` را دانلود کنید.
3. فایل ZIP دانلودشده را استخراج کنید و فایل APK را روی گوشی نصب کنید.
4. برنامه را باز کنید.
5. دسترسی سرویس برنامه را از تنظیمات **Accessibility (دسترس‌پذیری)** اندروید فعال کنید.
6. یکی از حالت‌های ورق‌زدن افقی یا اسکرول عمودی را انتخاب کنید.
7. دکمه هدفون را یک بار یا دو بار سریع فشار دهید.

> برای فعال‌سازی سرویس دسترس‌پذیری، فقط در صورتی اجازه دسترسی بدهید که به برنامه و کد آن اعتماد دارید. این دسترسی می‌تواند امکان مشاهده و تعامل با محتوای صفحه را فراهم کند.

## ساخت APK

برای ساخت برنامه نیازی به نصب Android Studio روی رایانه نیست. مخزن از **GitHub Actions** برای ساخت APK استفاده می‌کند.

- با Push کردن تغییرات به شاخه `main`، گردش‌کار ساخت اجرا می‌شود.
- همچنین می‌توان گردش‌کار **Build Android APK** را از تب **Actions** به‌صورت دستی اجرا کرد.
- پس از پایان موفق ساخت، APK در بخش **Artifacts** در دسترس خواهد بود.

## نکته‌ها

- عملکرد برنامه به سازگاری گوشی، هدفون و برنامه مقصد با رویدادهای دکمه هدفون و سرویس دسترس‌پذیری اندروید بستگی دارد.
- رفتار ورق‌زدن یا اسکرول ممکن است در برنامه‌های مختلف یکسان نباشد.
- این پروژه با هدف کنترل عمومی پیمایش صفحه ساخته شده و محدود به فیدیبو نیست.

---

# Headset Page Controller

Headset Page Controller is an Android app that lets you control page navigation using a single-button headset. It is designed for e-book readers, PDF viewers, and other apps that support page navigation or scrolling.

## Features

- **Single headset-button press:** Move to the next page or scroll down.
- **Quick double press:** Move to the previous page or scroll up.
- **Horizontal page-turning mode:** Simulates a horizontal swipe to move between pages.
- **Vertical scrolling mode:** Scrolls the screen vertically.
- Displays the headset-button event and command execution status in the app.

## App screenshot

![Headset Page Controller app screenshot](docs/app-screenshot.webp)

## Installation and setup

1. Open the latest successful **Build Android APK** workflow run in the repository's **Actions** tab.
2. Download `Headset-Page-Controller-apk` from the **Artifacts** section.
3. Extract the downloaded ZIP file and install the APK on your Android device.
4. Open the app.
5. Enable the app's service in Android **Accessibility** settings.
6. Select either horizontal page-turning mode or vertical scrolling mode.
7. Press the headset button once or twice quickly.

> Only enable the Accessibility service if you trust the app and its source code. This permission can allow an app to observe and interact with on-screen content.

## Build APK

You do not need to install Android Studio on your computer to build the APK. This repository uses **GitHub Actions**.

- Pushing changes to the `main` branch triggers the build workflow.
- You can also run **Build Android APK** manually from the **Actions** tab.
- After a successful build, the APK is available in the **Artifacts** section.

## Notes

- App behavior depends on compatibility between the Android device, headset, target app, headset-button events, and the Android Accessibility service.
- Page-turning and scrolling behavior may vary between apps.
- The project is intended for general page navigation and is not limited to Fidibo.
