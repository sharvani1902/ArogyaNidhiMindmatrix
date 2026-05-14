plugins {
    id("com.android.application") version "8.5.2" apply false
    id("org.jetbrains.kotlin.android") version "2.0.20" apply false // Use 2.0.20 for better compatibility
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.20" apply false

    // Use this stable KSP version instead:
    id("com.google.devtools.ksp") version "2.0.20-1.0.25" apply false

    id("com.google.gms.google-services") version "4.4.4" apply false
}