# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.kts.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Preserve the line number information for debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

-dontwarn lombok.NonNull
-dontwarn org.slf4j.impl.StaticLoggerBinder


# --- Azure IoT SDK & Dependencies Keep Rules ---

# Keep Azure IoT SDK classes and members intact
-keep class com.microsoft.azure.** { *; }
-dontwarn com.microsoft.azure.**

# Keep Eclipse Paho MQTT client (used by Azure IoT SDK)
-keep class org.eclipse.paho.client.mqttv3.** { *; }
-dontwarn org.eclipse.paho.client.mqttv3.**

# Gson specific rules (Azure SDK relies heavily on Gson for JSON serialization/deserialization)
-keepattributes Signature,Annotation*,EnclosingMethod,InnerClasses
-keep class com.google.gson.** { *; }
-dontwarn com.google.gson.**

# SLF4J warnings
-dontwarn org.slf4j.**