# Shilpa-Kala Showcase - ProGuard Rules

# Keep Glide generated API
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule {
    <init>(...);
}
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
    **[] $VALUES;
    public *;
}

# Keep Kotlin Serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.shilpakala.showcase.**$$serializer { *; }
-keepclassmembers class com.shilpakala.showcase.** {
    *** Companion;
}
-keepclasseswithmembers class com.shilpakala.showcase.** {
    kotlinx.serialization.KSerializer serializer(...);
}
