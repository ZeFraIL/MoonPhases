# CalendarFragment

## 1. מידע כללי
* **שם המחלקה:** CalendarFragment
* **סוג:** Fragment (פרגמנט)
* **מטרה:** מציגה לוח שנה חודשי המראה את מופע הירח עבור כל יום. היא מאפשרת למשתמשים לדפדף בין חודשים שונים.
* **אינטראקציות:** `MoonViewModel`, `CalendarAdapter`, `RecyclerView`.

## 2. משתנים
| שם | סוג | מטרה | היכן בשימוש |
|---|---|---|---|
| viewModel | MoonViewModel | גישה לנתוני הירח | onViewCreated, updateCalendar |
| tvMonthYear | TextView | כותרת המראה את החודש/שנה הנוכחיים | onCreateView, updateCalendar |
| rvCalendar | RecyclerView | רשת (Grid) המראה את ימי לוח השנה | onCreateView |
| adapter | CalendarAdapter | מנהל את רשימת הימים עבור הרשת | onCreateView, תצפית |
| currentCalendar | Calendar | עוקב אחר החודש המוצג כרגע | onCreateView, updateCalendar |

## 3. מתודות
* **onCreateView(LayoutInflater inflater, ...)**
    * **סוג:** Public
    * **לוגיקה:** מנפחת את ה-layout, מגדירה את הרשת (7 עמודות לימי השבוע), ומטפלת בכפתורי הניווט בין החודשים.
* **updateCalendar()**
    * **סוג:** Private
    * **לוגיקה:** מעדכנת את טקסט הכותרת ואומרת ל-`MoonViewModel` לטעון נתונים עבור החודש הנבחר.
* **padDays(List<MoonPhaseDay> days)**
    * **סוג:** Private
    * **לוגיקה:** מוסיפה רווחים ריקים (null) לתחילת הרשימה כך שה-1 בחודש יתיישר עם היום הנכון בשבוע (לדוגמה, אם ה-1 בחודש נופל על יום רביעי).

## 4. מחזור חיים (Lifecycle)
* **onCreateView:** הגדרת ממשק המשתמש.
* **onViewCreated:** חיבור לנתונים והפעלת טעינה ראשונה.

## 5. אינטראקציה עם ממשק המשתמש
* **RecyclerView (rvCalendar):** מציג את רשת 7 העמודות.
* **ImageButtons (btnPrev, btnNext):** כפתורים לשינוי החודש הנוכחי.
* **GridLayoutManager:** מבטיח שלוח השנה ייראה כמו טבלה.

## 6. אינטראקציה עם רכיבים אחרים
* **MoonViewModel:** שולפת נתונים עבור שנה וחודש ספציפיים.
* **Calendar (Java Utility):** משמשת לחישובי תאריכים.

## 7. לוגיקה כללית של המחלקה
זהו "מתכנן חודשי". היא מארגנת את נתוני הירח ברשת כך שניתן לראות את כל המחזור מהתחלה ועד הסוף במבט חטוף.
* **מקרה בוחן:** בדיקה מתי יהיה הירח המלא הבא החודש.

## 8. הסבר מופשט
חשבו על `CalendarFragment` כעל **לוח שנה לתלייה על הקיר**. ניתן לדפדף בדפים כדי לראות חודשים שונים, ובכל יום יש תמונה קטנה של איך הירח נראה באותו תאריך.
