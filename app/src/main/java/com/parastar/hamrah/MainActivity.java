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
    private final int ink = Color.rgb(45, 55, 60);

    private static class Topic {
        String title, body;
        Topic(String t, String b) { title=t; body=b; }
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        showHome();
    }

    private TextView label(String text, int size, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(text); v.setTextSize(size); v.setTextColor(color);
        v.setGravity(Gravity.RIGHT); v.setTextDirection(View.TEXT_DIRECTION_RTL);
        v.setPadding(10, 9, 10, 9);
        if (bold) v.setTypeface(null, Typeface.BOLD);
        return v;
    }

    private void base(String title) {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(16, 16, 16, 24); root.setBackgroundColor(Color.rgb(246,250,251));
        scroll.addView(root); setContentView(scroll);
        root.addView(label("پرستار همراه", 27, navy, true));
        root.addView(label(title, 20, teal, true));
    }

    private void showHome() {
        base("همراه آموزشی و راهنمای خدمات پرستاری");
        try (InputStream input=getAssets().open("nurse-home-care.jpg.b64");
             ByteArrayOutputStream output=new ByteArrayOutputStream()) {
            byte[] buf=new byte[8192]; int n;
            while((n=input.read(buf))!=-1) output.write(buf,0,n);
            byte[] bytes=android.util.Base64.decode(output.toByteArray(),android.util.Base64.DEFAULT);
            Bitmap bmp=BitmapFactory.decodeByteArray(bytes,0,bytes.length);
            if(bmp!=null) {
                ImageView img=new ImageView(this); img.setImageBitmap(bmp);
                img.setAdjustViewBounds(true); img.setScaleType(ImageView.ScaleType.FIT_CENTER);
                root.addView(img,new LinearLayout.LayoutParams(-1,-2));
            }
        } catch(Exception e) { android.util.Log.e("ParastarHamrah","Home image error",e); }
        root.addView(label("برای مطالعه، یکی از بخش‌های زیر را انتخاب کنید:",16,ink,false));
        addCard("💊 داروها و گروه‌های دارویی","داروها");
        addCard("🩹 انواع پانسمان و مراقبت زخم","پانسمان‌ها");
        addCard("🔗 اتصالات و تجهیزات پزشکی","اتصالات");
        addCard("🩺 اقدامات و اصول پرستاری","اقدامات پرستاری");
        addCard("🧮 مبانی محاسبات دارویی","محاسبات دارویی");
        addCard("💧 مبانی محاسبات سرم","محاسبات سرم");
        addCard("🛍️ فروشگاه و تجهیزات","فروشگاه");
        root.addView(label("مطالب این برنامه آموزشی و عمومی‌اند؛ برای تشخیص، انتخاب دارو، دوز، درمان یا انجام کار بالینی به پزشک/داروساز و آموزش حرفه‌ای مراجعه کنید.",13,Color.rgb(150,70,30),false));
    }

    private void addCard(String title, final String section) {
        Button b=new Button(this); b.setText(title); b.setTextSize(16); b.setTextColor(Color.WHITE);
        b.setAllCaps(false); b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(teal));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.setMargins(0,8,0,4);
        root.addView(b,p); b.setOnClickListener(v->showSection(section));
    }

    private Topic[] topics(String section) {
        if(section.equals("داروها")) return new Topic[]{
            new Topic("گروه‌های دارویی","داروها بر اساس اثر و کاربرد به گروه‌هایی مانند مسکن‌ها، آنتی‌بیوتیک‌ها، داروهای قلبی‌عروقی، گوارشی، تنفسی و ضدحساسیت تقسیم می‌شوند. نام گروه به‌تنهایی برای انتخاب دارو کافی نیست."),
            new Topic("شکل‌های دارویی","قرص، کپسول، شربت، قطره، پماد، کرم، اسپری و فرآورده‌های تزریقی شکل‌های متفاوت دارویی‌اند. هر شکل روش مصرف و محدودیت‌های مخصوص خود را دارد."),
            new Topic("برچسب و نگهداری","نام دارو، ماده مؤثره، تاریخ انقضا، شرایط نگهداری و هشدارهای روی بسته را بررسی کنید. داروها را در بسته اصلی و دور از دسترس کودکان نگه دارید."),
            new Topic("ایمنی دارویی","داروی تجویزشده را با داروی فرد دیگر جایگزین نکنید و مقدار یا زمان مصرف را خودسرانه تغییر ندهید. حساسیت‌ها و داروهای هم‌زمان را به پزشک یا داروساز اطلاع دهید."),
            new Topic("عوارض و تداخل‌ها","هر دارو ممکن است عارضه یا تداخل داشته باشد. در صورت بروز نشانه نگران‌کننده، مصرف بعدی را خودسرانه تغییر ندهید و فوراً از متخصص راهنمایی بگیرید؛ وضعیت اورژانسی نیازمند تماس با اورژانس است.")
        };
        if(section.equals("پانسمان‌ها")) return new Topic[]{
            new Topic("پانسمان ساده","برای پوشاندن و محافظت از ناحیه آسیب‌دیده به‌کار می‌رود. انتخاب و تعویض آن باید بر اساس نوع زخم و دستورالعمل مراقبتی باشد."),
            new Topic("پانسمان جاذب","برای مدیریت ترشحات زخم طراحی شده است. میزان ترشح، وضعیت پوست اطراف و ارزیابی بالینی در انتخاب آن اهمیت دارد."),
            new Topic("پانسمان غیرچسبنده","برای کاهش چسبیدن لایه پانسمان به سطح زخم استفاده می‌شود. نوع مناسب باید با توجه به وضعیت بافت انتخاب شود."),
            new Topic("پانسمان‌های پیشرفته","گروه‌هایی مانند فوم، هیدروژل، هیدروکلوئید و آلژینات وجود دارند. این محصولات کاربردهای متفاوت دارند و جایگزین یکدیگر نیستند."),
            new Topic("علائم هشدار زخم","افزایش قرمزی یا تورم، درد رو به افزایش، ترشح غیرعادی، بوی نامطبوع یا تب نیازمند ارزیابی متخصص سلامت است.")
        };
        if(section.equals("اتصالات")) return new Topic[]{
            new Topic("سرم و ست تزریق","این تجهیزات برای انتقال کنترل‌شده مایعات در محیط درمانی به‌کار می‌روند. نصب، تنظیم و دستکاری آن‌ها فقط باید توسط فرد آموزش‌دیده انجام شود."),
            new Topic("سوندها","سوندها انواع و کاربردهای متفاوت دارند و استفاده از آن‌ها نیازمند ارزیابی، رعایت اصول کنترل عفونت و صلاحیت حرفه‌ای است."),
            new Topic("لوله اکسیژن","وسایل اکسیژن‌رسانی با توجه به نیاز بیمار و دستور درمان انتخاب می‌شوند. تغییر جریان یا قطع و وصل درمان بدون دستور متخصص ایمن نیست."),
            new Topic("درن و لوله تخلیه","برای خروج مایعات یا ترشحات در شرایط مشخص پزشکی استفاده می‌شوند. کشیدن، بستن یا جابه‌جایی آن‌ها باید به تیم درمان سپرده شود."),
            new Topic("مراقبت ایمن از اتصالات","از کشیده‌شدن یا تاخوردن ناخواسته لوله‌ها جلوگیری و هرگونه جداشدگی، نشتی، درد یا تغییر وضعیت را به کادر درمان گزارش کنید.")
        };
        if(section.equals("اقدامات پرستاری")) return new Topic[]{
            new Topic("ارزیابی و مشاهده","گفت‌وگو با بیمار، توجه به شکایت‌ها و مشاهده تغییرات وضعیت، پایه برنامه‌ریزی مراقبت است. یافته‌ها باید دقیق و بدون قضاوت ثبت شوند."),
            new Topic("علائم حیاتی","دما، نبض، تنفس، فشارخون و در صورت نیاز اکسیژن خون از شاخص‌های مهم‌اند. تفسیر آن‌ها به سن، شرایط فرد و روند تغییرات وابسته است."),
            new Topic("کنترل عفونت","بهداشت دست، رعایت احتیاطات استاندارد، استفاده درست از وسایل حفاظت فردی و پاکیزگی محیط به کاهش انتقال عفونت کمک می‌کند."),
            new Topic("ارتباط با بیمار","معرفی خود، توضیح روشن مراقبت، حفظ حریم خصوصی، احترام به انتخاب‌ها و شنیدن نگرانی‌های بیمار از اصول مراقبت محترمانه است."),
            new Topic("ثبت و گزارش","زمان، مشاهدات، اقدامات مجاز و پاسخ بیمار باید روشن و به‌موقع ثبت شوند. تغییر ناگهانی وضعیت باید سریع به مسئول درمان گزارش شود.")
        };
        if(section.equals("محاسبات دارویی")) return new Topic[]{
            new Topic("واحدهای اندازه‌گیری","واحدهای رایج شامل گرم، میلی‌گرم، میکروگرم، لیتر و میلی‌لیتر هستند. پیش از هر محاسبه آموزشی، یکسان‌بودن واحدها اهمیت دارد."),
            new Topic("تبدیل واحدها","در ریاضی، هر تبدیل باید با رابطه استاندارد و کنترل دوباره نتیجه انجام شود. اشتباه در واحدها می‌تواند در محیط بالینی خطرناک باشد."),
            new Topic("خواندن برچسب دارو","قدرت دارو و مقدار ماده مؤثره روی بسته درج می‌شود؛ این اطلاعات به‌تنهایی مجوز تعیین مقدار مصرف نیست."),
            new Topic("کنترل خطا","هر محاسبه بالینی باید با منبع معتبر، دستور رسمی و بررسی مستقل متخصص واجد صلاحیت تطبیق داده شود. این برنامه دوز مصرفی پیشنهاد نمی‌دهد.")
        };
        if(section.equals("محاسبات سرم")) return new Topic[]{
            new Topic("واحد حجم","میلی‌لیتر و لیتر واحدهای متداول بیان حجم مایعات‌اند. تبدیل واحد را پیش از هر محاسبه آموزشی با دقت بررسی کنید."),
            new Topic("زمان و سرعت","سرعت مایع‌درمانی بر اساس وضعیت بیمار و دستور درمان تعیین می‌شود و به نوع وسیله و شرایط بالینی وابسته است."),
            new Topic("ضریب قطره","ضریب قطره به مشخصات ست تزریق وابسته است و نباید برای همه ست‌ها یکسان فرض شود."),
            new Topic("ایمنی مایع‌درمانی","انتخاب مایع، حجم و سرعت تزریق تصمیم درمانی است. برای تنظیم پمپ یا ست، فقط از دستور معتبر و نظارت فرد صلاحیت‌دار پیروی کنید.")
        };
        return new Topic[]{
            new Topic("تجهیزات مراقبت در منزل","وسایل کمک‌مراقبتی باید متناسب با نیاز فرد، کیفیت ساخت و راهنمای سازنده انتخاب شوند."),
            new Topic("وسایل حفاظت فردی","دستکش و سایر وسایل حفاظت فردی باید متناسب با نوع تماس و دستورالعمل بهداشتی استفاده شوند."),
            new Topic("راهنمای خرید","پیش از خرید، اصالت کالا، تاریخ مصرف، مجوزهای لازم، شرایط نگهداری و خدمات پس از فروش را بررسی کنید."),
            new Topic("وضعیت فروشگاه","فروش آنلاین و پرداخت درون‌برنامه‌ای هنوز فعال نیست؛ این بخش فعلاً فقط اطلاعات آموزشی ارائه می‌کند.")
        };
    }

    private void showSection(String section) {
        base(section);
        root.addView(label("برای دیدن توضیحات، هر عنوان را باز کنید.",15,ink,false));
        for(Topic t:topics(section)) {
            Button b=new Button(this); b.setText("＋  "+t.title); b.setTextSize(15); b.setAllCaps(false);
            b.setTextColor(navy); b.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
            b.setOnClickListener(v->showTopic(section,t));
            LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.setMargins(0,5,0,5);
            root.addView(b,p);
        }
        addBack();
    }

    private void showTopic(String section, Topic topic) {
        base(topic.title);
        root.addView(label(topic.body,16,ink,false));
        root.addView(label("یادآوری ایمنی: این مطلب برای آشنایی عمومی است و جایگزین دستورالعمل مرکز درمانی، نظر پزشک یا داروساز و آموزش عملی تحت نظارت نیست.",13,Color.rgb(150,70,30),false));
        Button back=new Button(this); back.setText("بازگشت به "+section); back.setAllCaps(false);
        back.setOnClickListener(v->showSection(section)); root.addView(back);
        addBack();
    }

    private void addBack() {
        Button back=new Button(this); back.setText("بازگشت به صفحه اصلی"); back.setAllCaps(false);
        back.setOnClickListener(v->showHome()); root.addView(back);
    }

    @Override public void onBackPressed() { showHome(); }
}
