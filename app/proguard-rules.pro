-optimizationpasses 10
-keep class android.support.** { *; }
-keep interface android.support.** { *; }
-allowaccessmodification
#-repackageclasses 'com.nic.mparivahan'
#-repackageclasses 'com.nic.mparivahan.Account'
#-repackageclasses 'com.nic.mparivahan.VahanServices.VahanService'
#-repackageclasses 'com.nic.mparivahan.Echallan.Networking'
#-repackageclasses 'com.nic.mparivahan.Echallan'
#-repackageclasses 'com.nic.mparivahan.Account.View'

#-repackageclasses 'com.nic.mparivahan.VahanServices.VahanView'




-flattenpackagehierarchy 'com.nic.mparivahan'
-flattenpackagehierarchy 'com.nic.mparivahan.Account'
-flattenpackagehierarchy 'com.nic.mparivahan.Account.ViewModel'
-flattenpackagehierarchy 'com.nic.mparivahan.Account.ViewModel.Model'


-flattenpackagehierarchy 'com.nic.mparivahan.DB'

-repackageclasses com.zepto

#-flattenpackagehierarchy 'com.nic.mparivahan.Account'
#-flattenpackagehierarchy 'com.nic.mparivahan.VahanServices.VahanService'
#-flattenpackagehierarchy 'com.nic.mparivahan.Echallan.Networking'
#-flattenpackagehierarchy 'com.nic.mparivahan.Echallan'
#-flattenpackagehierarchy 'com.nic.mparivahan.Account.View'
#-flattenpackagehierarchy 'com.nic.mparivahan.VahanServices.VahanView'












#-dontusemixedcaseclassnames
#-dontskipnonpubliclibraryclasses
#-dontpreverify
#-verbose
#-repackageclasses 'temp'
#-optimizations !code/simplification/arithmetic
#-allowaccessmodification
#-flattenpackagehierarchy 'temp'
#-keep, allowobfuscation class com.nic.mparivahan.activity.*
#-keep, allowobfuscation class com.nic.mparivahan.wrapper.*
#-keep, allowobfuscation class com.nic.mparivahan.async.*
#-keep, allowobfuscation class com.nic.mparivahan.utility.*
#-keep, allowobfuscation class com.nic.mparivahan.parser.*
#-keep, allowobfuscation class com.nic.mparivahan.model.*
#-keep, allowobfuscation class com.nic.mparivahan.Volly_Internet_connection.*
#-keep, allowobfuscation class com.nic.mparivahan.*
#-keep, allowobfuscation class com.nic.mparivahan.constants.*
#-keep, allowobfuscation class com.nic.mparivahan.fragments.*
#
#-keep, allowobfuscation class com.nic.mparivahan.activity.SignInActivity*
#
#-keepclassmembers, allowobfuscation class * {
#    *;
#}
#
#-keep public class * extends android.support.v7.app.AppCompatActivity
#-keep public class * extends android.app.Activity
#-keep public class * extends android.os.AsyncTask
#-keep public class * extends android.app.Application
#-keep public class * extends android.app.Service
#-keep public class * extends android.content.BroadcastReceiver
#-keep public class * extends android.content.ContentProvider
#
#-keep public class * extends android.view.View {
#    public <init>(android.content.Context);
#    public <init>(android.content.Context, android.util.AttributeSet);
#    public <init>(android.content.Context, android.util.AttributeSet, int);
#    public void set*(...);
#}
#
#-keepclasseswithmembers class * {
#    public <init>(android.content.Context, android.util.AttributeSet);
#}
#
#-keepclasseswithmembers class * {
#    public <init>(android.content.Context, android.util.AttributeSet, int);
#}
#
#-keepclassmembers class * implements android.os.Parcelable {
#    static android.os.Parcelable$Creator CREATOR;
#}
#
#-keepclassmembers class **.R$* {
#    public static <fields>;
#}
#
## Keep fragments
#
#-keep public class * extends android.support.v4.app.Fragment
#-keep public class * extends android.app.Fragment
#
## Serializables
#
##-keepnames, allowobfuscation , includedescriptorclasses class * implements java.io.Serializable
#
#-keepclassmembers , allowobfuscation,includedescriptorclasses class * implements java.io.Serializable {
#    static final long serialVersionUID;
#    private static final java.io.ObjectStreamField[] serialPersistentFields;
#    !static !transient <fields>;
#    !private <fields>;
#    !private <methods>;
#    private void writeObject(java.io.ObjectOutputStream);
#    private void readObject(java.io.ObjectInputStream);
#    java.lang.Object writeReplace();
#    java.lang.Object readResolve();
#}
#
## Native Methods
#
##-keepclasseswithmembernames class * {    native <methods>; }
#
#
#-keepclasseswithmembernames, allowobfuscation,includedescriptorclasses class com.nic.mparivahan.wrapper.APIHelper {
# native <methods>;
# }
#
## Android Support Library
#
#-keep class android.** {*;}
#
## Button methods
#
#-keepclassmembers class * {
#
#public void *ButtonClicked(android.view.View);
#
#}
#
## Reflection
#
##-keepclassmembers class com.elsinga.sample.proguard.SensorDescriptionFragment {
#
##public void updateFields(com.elsinga.sample.proguard.SensorData);
#
##}
#
## Remove Logging
#-assumenosideeffects class android.util.Log {
#    public static *** e(...);
#    public static *** w(...);
#    public static *** wtf(...);
#    public static *** d(...);
#    public static *** v(...);
#}
#
##### -- Picasso --
# -dontwarn com.squareup.picasso.**
#
# #### -- OkHttp --
#
# -dontwarn com.squareup.okhttp.internal.**
#
# #### -- Apache Commons --
#
# -dontwarn org.apache.commons.logging.**
#
# -ignorewarnings
# -keep class * {
#     public private *;
#     }
#-keep, allowobfuscation class com.nic.mparivahan.Security.EncryptionInterceptor


#-overloadaggressively
#-mergeinterfacesaggressively
#-repackageclasses 'com.nic.mparivahan'
#-keep class com.nic.mparivahan.Welcome.*
#-keep class com.nic.mparivahan.NexGenCons.*
#-keep class retrofit2.*
#-keep class com.nic.mparivahan.*
#-keep class com.nic.mparivahan.Conts.*
#-keep class com.nic.mparivahan.Welcome.NapixService

-keep class org.json.** { *; }
-optimizations !code/simplification/arithmetic
-keepattributes Signature, InnerClasses

-dontwarn org.xmlpull.v1.**
-dontnote org.xmlpull.v1.**
-keep class org.xmlpull.** { *; }
-keepclassmembers class org.xmlpull.** { *; }

-dontwarn android.content.res.**

-dontwarn com.squareup.picasso.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
-dontwarn retrofit2.**
-dontwarn org.codehaus.mojo.**
-keep class retrofit2.** { *; }
-keepattributes Signature
-keepattributes Exceptions
-keepattributes *Annotation*

-keepattributes RuntimeVisibleAnnotations
-keepattributes RuntimeInvisibleAnnotations
-keepattributes RuntimeVisibleParameterAnnotations
-keepattributes RuntimeInvisibleParameterAnnotations

-keepattributes EnclosingMethod

-keepclasseswithmembers class * {
    @retrofit2.* <methods>;
}

-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}
# fields. Proguard removes such information by default, keep it.
-keepattributes Signature

# This is also needed for R8 in compat mode since multiple
# optimizations will remove the generic signature such as class
# merging and argument removal. See:
# https://r8.googlesource.com/r8/+/refs/heads/main/compatibility-faq.md#troubleshooting-gson-gson
-keep class com.google.gson.reflect.TypeToken { *; }
-keep class * extends com.google.gson.reflect.TypeToken

# Optional. For using GSON @Expose annotation
-keepattributes AnnotationDefault,RuntimeVisibleAnnotations

 -keep,allowshrinking interface retrofit2.Call
 -keep,allowshrinking class retrofit2.Response
 -keep,allowshrinking class kotlin.coroutines.Continuation

#-dontshrink
#-dontoptimize


-dontwarn com.google.android.play.core.integrity.IntegrityManager
-dontwarn com.google.android.play.core.integrity.IntegrityManagerFactory
-dontwarn com.google.android.play.core.integrity.IntegrityTokenRequest$Builder
-dontwarn com.google.android.play.core.integrity.IntegrityTokenRequest
-dontwarn com.google.android.play.core.integrity.IntegrityTokenResponse

-keep class com.nic.mparivahan.Welcome.SplashScreen { public void logStatus(); }
-dontoptimize



















