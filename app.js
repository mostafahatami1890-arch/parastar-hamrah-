const pages = {
 firstaid: ["کمک‌های اولیه", "در شرایط اضطراری ابتدا ایمنی محیط را بررسی کنید و با اورژانس محل زندگی تماس بگیرید. این بخش جایگزین آموزش عملی و کمک تخصصی نیست."],
 elder: ["مراقبت از سالمند", "به حریم شخصی، استقلال و ترجیحات سالمند احترام بگذارید. محیط را روشن و مسیر رفت‌وآمد را خلوت نگه دارید."],
 meds: ["آگاهی دارویی", "دارو را فقط طبق دستور پزشک یا داروساز مصرف کنید. نام، مقدار و زمان مصرف را بررسی کنید و داروی دیگران را استفاده نکنید."],
 vitals: ["علائم حیاتی", "اندازه‌گیری و تفسیر علائم حیاتی نیازمند آموزش و توجه به شرایط فرد است. در صورت نگرانی با متخصص سلامت مشورت کنید."],
 home: ["مراقبت در منزل", "محیط را تمیز، روشن و ایمن نگه دارید. وسایل ضروری را در دسترس قرار دهید و مراقبت‌های درمانی را به افراد واجد صلاحیت بسپارید."],
 about: ["درباره برنامه", "پرستار همراه یک نسخه آزمایشی آموزشی برای ارائه اطلاعات عمومی درباره مراقبت ایمن است. این برنامه خدمات اورژانسی، تشخیص یا درمان ارائه نمی‌کند."]
};
const panel = document.getElementById("contentPanel");
const title = document.getElementById("pageTitle");
const body = document.getElementById("pageBody");
document.querySelectorAll("[data-page]").forEach(button => {
 button.addEventListener("click", () => {
  const page = pages[button.dataset.page];
  if (!page) return;
  title.textContent = page[0];
  body.textContent = page[1];
  panel.hidden = false;
  panel.scrollIntoView({behavior:"smooth"});
 });
});
document.getElementById("backBtn").addEventListener("click", () => {
 panel.hidden = true;
 document.getElementById("services").scrollIntoView({behavior:"smooth"});
});
