package com.clara.ciclo

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for CiclO.
 * Annotated with @HiltAndroidApp to trigger Hilt's code generation.
 */
@HiltAndroidApp
class CicloApplication : Application()
