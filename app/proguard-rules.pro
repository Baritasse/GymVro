-keepattributes *Annotation*
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}
-keep class com.fittrack.app.data.entity.** { *; }
-keep class * extends androidx.room.RoomDatabase
-dontwarn okhttp3.**
