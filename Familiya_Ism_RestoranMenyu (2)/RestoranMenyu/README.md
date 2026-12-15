# Restoran va Kafe Menyu

"Mobil ilovalarni ishlab chiqish" fani loyihasi. Java + XML, tashqi kutubxonalarsiz.

## Imkoniyatlar
- 15 ta taom va ichimlik, 5 ta kategoriya
- Nom bo'yicha qidiruv
- Taom haqida batafsil oyna va miqdor tanlash
- Savat: miqdorni o'zgartirish, tozalash, jami summa (ilova yopilsa ham saqlanadi)
- Stol raqami bilan buyurtma berish (namoyish uchun, serverga yuborilmaydi)
- Telefon, planshet va yotiq holatga moslashuvchan interfeys

## Ishga tushirish
1. Android Studio -> Open -> `RestoranMenyu` papkasi
2. Gradle sinxronlanishini kuting (internet kerak)
3. Emulyator yoki telefonni tanlab, Run tugmasini bosing

minSdk 21 (Android 5.0), targetSdk 34, JDK 17.

## Tuzilishi
| Fayl | Vazifasi |
|---|---|
| MainActivity | Menyu, kategoriyalar, qidiruv |
| DetailActivity | Taom haqida ma'lumot |
| CartActivity | Savat va buyurtma |
| DishAdapter | Ro'yxat kartochkalari |
| MenuData, Dish | Menyu ma'lumotlari |
| Cart | Savatni saqlash (SharedPreferences) |
| res/layout | XML interfeyslar |
