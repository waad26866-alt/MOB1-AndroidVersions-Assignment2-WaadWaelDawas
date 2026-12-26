# AndroidVersions

An Android application built for **Mobile App Development 1 (Assignment 2)** that displays a vertical list of classic Android versions using `RecyclerView` and `CardView`.

## Features Implemented
- Vertical `RecyclerView` with `LinearLayoutManager` displaying 12 Android releases (Donut `1.6` through Oreo `8.0 – 8.1`).
- Custom `CardView` item layout using `ConstraintLayout` with version logo (`ImageView`), code name (`TextView`), and version number (`TextView`).
- `AndroidVersion` data model and custom `AndroidVersionAdapter` with ViewHolder pattern.
- Item click handling showing a `Toast` message in the format: `You selected: <CodeName> (<Version>)`.
- Alternating even/odd row background colors (`row_even` and `row_odd`) for readability.
- Sort button (`btnSort`) to toggle sorting between A-Z and Z-A and update the `RecyclerView`.
- ViewBinding (`ActivityMainBinding`) in `MainActivity`.

## Tech Stack
- Java
- Android SDK (`RecyclerView`, `CardView`, `ConstraintLayout`, ViewBinding)
- Android Studio

## Project Structure (Key Files)
- `app/src/main/java/com/example/androidversions/MainActivity.java`
- `app/src/main/java/com/example/androidversions/AndroidVersion.java`
- `app/src/main/java/com/example/androidversions/AndroidVersionAdapter.java`
- `app/src/main/res/layout/activity_main.xml`
- `app/src/main/res/layout/item_android_version.xml`
- `app/src/main/res/values/colors.xml`
## Drawable Resources
Version logos are stored locally in `app/src/main/res/drawable/` and referenced in `MainActivity.java` (e.g., `donat`, `eclair`, `froyo`, `gingerbread`, `honeycomb`, `ice`, `jelly`, `kitkat`, `lollipop`, `marshamelwo`, `nougat`, `oreo`).

## Demo Video
- Google Drive link:
- [https://drive.google.com/YOUR_VIDEO_LINK_HERE](https://drive.google.com/file/d/15nQlKBdqbvsWRt2LNQPS6vJpwwaWBaCW/view?usp=drivesdk)
