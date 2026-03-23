# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.kts.

# Supabase / Ktor rules
-keep class io.github.jan.supabase.** { *; }
-keep class io.ktor.** { *; }

# Keep data classes used for serialization
-keep class com.clara.ciclo.data.remote.dto.** { *; }
