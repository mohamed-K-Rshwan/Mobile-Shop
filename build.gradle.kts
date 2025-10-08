// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {

    alias(libs.plugins.android.application) version "8.3.0" apply false
    alias(libs.plugins.kotlin.android) version "1.9.22" apply false
    alias(libs.plugins.google.gms.google.services) version "4.4.0" apply false
}

buildscript {
    dependencies {
        classpath("com.google.gms:google-services:4.3.15")
    }
}

