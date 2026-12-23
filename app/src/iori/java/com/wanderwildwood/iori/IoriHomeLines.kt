package com.wanderwildwood.iori

import com.github.gezimos.inkos.data.HomeAppUiState
import com.github.gezimos.inkos.services.NotificationManager.NotificationInfo

/** The app lines on the home page. */
object IoriHomeLines {
    /**
     * [apps] with each line's notification as [info] has it now. Lines that stay the same are the
     * same objects, and when none changes the list itself is returned, so nothing is drawn again.
     */
    fun withNotifications(
        apps: List<HomeAppUiState>,
        info: Map<String, NotificationInfo>
    ): List<HomeAppUiState> {
        if (apps.all { it.notificationInfo == info[it.activityPackage] }) return apps
        return apps.map {
            val now = info[it.activityPackage]
            if (it.notificationInfo == now) it else it.copy(notificationInfo = now)
        }
    }
}
