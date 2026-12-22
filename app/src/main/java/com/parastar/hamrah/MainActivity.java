package com.parastar.hamrah;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private LinearLayout root;
    private final int navy = Color.rgb(20, 65, 92);
    private final int teal = Color.rgb(0, 137, 123);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    private TextView label(String text, int size, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(text);
        v.setTextSize(size);
        v.setTextColor(color);
        v.setGravity(Gravity.RIGHT);
        v.setTextDirection(View.TEXT_DIRECTION_RTL);
        v.setPadding(8, 8, 8, 8);
        if (bold) v.setTypeface(null, Typeface.BOLD);
        return v;
    }

    private void base(String title) {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(18, 18, 18, 24);
        root.setBackgroundColor(Color.rgb(246, 250, 251));
        scroll.addView(root);
        setContentView(scroll);
        root.addView(label("پرستار همراه", 27, navy, true));
        root.addView(label(title, 19, teal, true));
    }

    private void showHome() {
        base("همراه آموزشی و راهنمای خدمات پرستاری");
        ImageView nursePhoto = new ImageView(this);
        nursePhoto.setAdjustViewBounds(true);
        nursePhoto.setScaleType(ImageView.ScaleType.FIT_CENTER);
        LinearLayout.LayoutParams photoParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        photoParams.setMargins(0, 10, 0, 14);
        try (InputStream input = getAssets().open("nurse-home-care.jpg.b64");
             ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int count;
            while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
            byte[] imageBytes = android.util.Base64.decode(output.toByteArray(), android.util.Base64.DEFAULT);
            Bitmap photo = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            if (photo != null) {
                nursePhoto.setImageBitmap(photo);
                root.addView(nursePhoto, photoParams);
            } else {
                root.addView(label("تصویر صفحه اصلی قابل بارگذاری نیست.", 14, Color.RED, true));
                android.util.Log.e("ParastarHamrah", "BitmapFactory returned null for bundled home photo");
            }
        } catch (Exception error) {
            root.addView(label("خطا در نمایش تصویر صفحه اصلی.", 14, Color.RED, true));
            android.util.Log.e("ParastarHamrah", "Unable to load bundled home photo", error);
        }
        root.addView(label("به برنامه پرستار همراه خوش آمدید. از بخش‌های زیر انتخاب کنید:", 16, Color.DKGRAY, false));
        addCard("💊  آشنایی با گروه‌های دارویی", "داروها");
        addCard("🩹  آشنایی با انواع پانسمان", "پانسمان‌ها");
        addCard("🔗  آشنایی با اتصالات پزشکی", "اتصالات");
        addCard("🩺  اطلاعات اقدامات پرستاری", "اقدامات پرستاری");
        addCard("🧮  مبانی محاسبات دارویی", "محاسبات دارویی");
        addCard("💧  مبانی محاسبات سرم", "محاسبات سرم");
        addCard("🛍️  فروشگاه و تجهیزات", "فروشگاه");
        root.addView(label("توجه: این برنامه آموزشی است و جایگزین پزشک، داروساز یا آموزش عملیِ تحت نظارت نیست. دوز دارو و تنظیم درمان باید توسط متخصص واجد صلاحیت تعیین شود.", 13, Color.rgb(150, 70, 30), false));
    }

    private void addCard(String title, final String section) {
        Button b = new Button(this);
        b.setText(title);
        b.setTextSize(16);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(teal));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        p.setMargins(0, 10, 0, 4);
        root.addView(b, p);
        b.setOnClickListener(v -> showSection(section));
    }

    private void showSection(String section) {
        base(section);
        String info;
        if (section.equals("داروها")) {
            info = "این بخش برای آشنایی کلی با گروه‌های دارویی، شکل‌های دارویی و اصول ایمنی طراحی شده است. انتخاب دارو، مقدار مصرف و زمان‌بندی فقط باید بر اساس دستور پزشک و بررسی داروساز باشد.";
        } else if (section.equals("پانسمان‌ها")) {
            info = "در این بخش می‌توان انواع کلی پانسمان و کاربردهای عمومی آن‌ها را شناخت. انتخاب نوع پانسمان به وضعیت زخم و ارزیابی متخصص بستگی دارد؛ انجام کار عملی نیازمند آموزش و نظارت حرفه‌ای است.";
        } else if (section.equals("اتصالات")) {
            info = "معرفی آموزشی انواع اتصالات و تجهیزات رایج پزشکی. اتصال، جداسازی یا دستکاری وسایل درمانی باید فقط توسط فرد آموزش‌دیده و طبق دستورالعمل مرکز درمانی انجام شود.";
        } else if (section.equals("اقدامات پرستاری")) {
            info = "مروری بر نقش پرستار در ارزیابی، ثبت مراقبت، کنترل عفونت، ارتباط با بیمار و گزارش تغییرات وضعیت. اقدامات بالینی نیازمند صلاحیت حرفه‌ای و نظارت مناسب هستند.";
        } else if (section.equals("محاسبات دارویی")) {
            info = "این بخش در نسخه‌های بعدی برای آموزش مفاهیم ریاضی و بررسی واحدها تکمیل می‌شود. این برنامه فعلاً دوز یا دستور مصرف دارو محاسبه نمی‌کند؛ هر محاسبه بالینی باید مستقل و توسط متخصص تأیید شود.";
        } else if (section.equals("محاسبات سرم")) {
            info = "این بخش برای آموزش مفاهیم پایه اندازه‌گیری و واحدها در نظر گرفته شده است. تنظیم سرعت یا مقدار مایع‌درمانی تصمیم بالینی است و نباید بر اساس محاسبه این برنامه انجام شود.";
        } else {
            info = "بخش فروشگاه در حال آماده‌سازی است. اطلاعات کالاها و امکان خرید پس از بررسی و تکمیل نمایش داده خواهد شد.";
        }
        root.addView(label(info, 16, Color.DKGRAY, false));
        Button back = new Button(this);
        back.setText("بازگشت به صفحه اصلی");
        back.setAllCaps(false);
        back.setOnClickListener(v -> showHome());
        root.addView(back);
    }

    @Override
    public void onBackPressed() {
        showHome();
    }
}