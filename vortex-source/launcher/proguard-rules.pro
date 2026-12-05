# R8 / ProGuard rules for the Vortex APK.
# Keep JNI entry points and their owning class/member names stable.
-keepclasseswithmembernames,includedescriptorclasses class * {
    native <methods>;
}

# Preserve methods exposed to JavaScript through Android WebView.
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}

# Preserve annotations and generic metadata used by Android/runtime libraries.
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod
