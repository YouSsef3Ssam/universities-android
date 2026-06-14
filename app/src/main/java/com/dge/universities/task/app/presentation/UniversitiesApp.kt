package com.dge.universities.task.app.presentation

import android.app.Application
import com.dge.universities.task.app.BuildConfig
import com.pluto.Pluto
import com.pluto.plugins.logger.PlutoLoggerPlugin
import com.pluto.plugins.logger.PlutoTimberTree
import com.pluto.plugins.network.PlutoNetworkPlugin
import com.pluto.plugins.rooms.db.PlutoRoomsDatabasePlugin
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class UniversitiesApp : Application() {
    override fun onCreate() {
        super.onCreate()
        installTimber()
        installPluto(this)
    }

    private fun installTimber() {
        if (BuildConfig.DEBUG) {
            Timber.plant(PlutoTimberTree())
        }
    }

    private fun installPluto(application: Application) {
        Pluto
            .Installer(application)
            .addPlugin(PlutoNetworkPlugin())
            .addPlugin(PlutoLoggerPlugin())
            .addPlugin(PlutoRoomsDatabasePlugin())
            .install()
    }
}
