# kotlinx.serialization : garder les sérialiseurs générés des DTO.
-keepattributes *Annotation*, InnerClasses
-keepclassmembers @kotlinx.serialization.Serializable class io.github.pakzek.histoireswiki.** {
    *** Companion;
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class io.github.pakzek.histoireswiki.**$$serializer { *; }
