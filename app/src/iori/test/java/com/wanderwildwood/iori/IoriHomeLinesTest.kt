package com.wanderwildwood.iori

import com.github.gezimos.inkos.data.HomeAppUiState
import com.github.gezimos.inkos.services.NotificationManager.NotificationInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Test

class IoriHomeLinesTest {
    private fun line(id: Int, pkg: String, info: NotificationInfo? = null) =
        HomeAppUiState(id = id, label = pkg, font = null, color = 0, notificationInfo = info, activityPackage = pkg)

    private fun info(count: Int) = NotificationInfo(count, "Ada Whitlock", "Hello", null, 1L)

    @Test
    fun `nothing changed gives the same list back`() {
        val apps = listOf(line(0, "a", info(1)), line(1, "b"))
        assertSame(apps, IoriHomeLines.withNotifications(apps, mapOf("a" to info(1), "not.on.home" to info(3))))
    }

    @Test
    fun `a new notification changes its own line only`() {
        val apps = listOf(line(0, "a"), line(1, "b"))
        val next = IoriHomeLines.withNotifications(apps, mapOf("b" to info(2)))
        assertNotSame(apps, next)
        assertSame(apps[0], next[0])
        assertEquals(info(2), next[1].notificationInfo)
        assertEquals("b", next[1].label)
    }

    @Test
    fun `one that is gone leaves its line`() {
        val next = IoriHomeLines.withNotifications(listOf(line(0, "a", info(1))), emptyMap())
        assertNull(next[0].notificationInfo)
    }

    @Test
    fun `an app that is on home twice changes on both lines`() {
        val next = IoriHomeLines.withNotifications(listOf(line(0, "a"), line(1, "b"), line(2, "a")), mapOf("a" to info(1)))
        assertEquals(listOf(info(1), null, info(1)), next.map { it.notificationInfo })
    }
}
