# CalendarFragment

## 1. معلومات عامة
* **اسم الفئة:** CalendarFragment
* **النوع:** Fragment (جزء)
* **الغرض:** يعرض تقويمًا شهريًا يظهر طور القمر لكل يوم. يسمح للمستخدمين بتصفح أشهر مختلفة.
* **التفاعلات:** `MoonViewModel` و `CalendarAdapter` و `RecyclerView`.

## 2. المتغيرات
| الاسم | النوع | الغرض | مكان الاستخدام |
|---|---|---|---|
| viewModel | MoonViewModel | الوصول إلى بيانات القمر | onViewCreated، updateCalendar |
| tvMonthYear | TextView | رأس يظهر الشهر/السنة الحالية | onCreateView، updateCalendar |
| rvCalendar | RecyclerView | شبكة تظهر أيام التقويم | onCreateView |
| adapter | CalendarAdapter | يدير قائمة الأيام للشبكة | onCreateView، المراقبة |
| currentCalendar | Calendar | يتتبع الشهر الذي يتم عرضه حاليًا | onCreateView، updateCalendar |

## 3. الأساليب (Methods)
* **onCreateView(LayoutInflater inflater, ...)**
    * **النوع:** Public
    * **المنطق:** يضخم التخطيط، ويعد الشبكة (7 أعمدة لأيام الأسبوع)، ويعالج أزرار التنقل بين الأشهر.
* **updateCalendar()**
    * **النوع:** Private
    * **المنطق:** يحدّث نص الرأس ويخبر `MoonViewModel` بتحميل البيانات للشهر المحدد.
* **padDays(List<MoonPhaseDay> days)**
    * **النوع:** Private
    * **المنطق:** يضيف مسافات فارغة (nulls) إلى بداية القائمة بحيث يتماشى اليوم الأول من الشهر مع اليوم الصحيح من الأسبوع (على سبيل المثال، إذا كان اليوم الأول هو الأربعاء).

## 4. دورة الحياة (Lifecycle)
* **onCreateView:** إعداد التخطيط.
* **onViewCreated:** يتصل بالبيانات ويحفز التحميل الأول.

## 5. التفاعل مع الواجهة
* **RecyclerView (rvCalendar):** يعرض شبكة الأعمدة السبعة.
* **ImageButtons (btnPrev, btnNext):** تغيير الشهر الحالي.
* **GridLayoutManager:** يضمن أن التقويم يبدو كجدول.

## 6. التفاعل مع المكونات الأخرى
* **MoonViewModel:** يجلب البيانات للسنة والشهر المحددين.
* **Calendar (Java Utility):** يستخدم لحسابات التاريخ.

## 7. المنطق العام للفئة
إنه "مخطط شهري". ينظم بيانات القمر في شبكة بحيث يمكنك رؤية الدورة بأكملها من البداية إلى النهاية بلمحة سريعة.
* **حالة الاستخدام:** التحقق من موعد البدر القادم هذا الشهر.

## 8. شرح مبسط
فكر في `CalendarFragment` على أنه **تقويم حائطي**. يمكنك قلب الصفحات لرؤية أشهر مختلفة، وكل يوم يحتوي على صورة صغيرة لشكل القمر في ذلك التاريخ.
