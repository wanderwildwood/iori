package com.wanderwildwood.iori

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class IoriKompaktOSTest {
    @Test fun theFirstRefreshIsNeverLeftOut() {
        assertFalse(IoriKompaktOS.justRefreshed(now = 100, last = 0))
    }

    @Test fun aSecondRefreshOnTheWayHomeIsLeftOut() {
        assertTrue(IoriKompaktOS.justRefreshed(now = 60_000, last = 60_000))
        assertTrue(IoriKompaktOS.justRefreshed(now = 60_499, last = 60_000))
    }

    @Test fun theNextPageRefreshesAgain() {
        assertFalse(IoriKompaktOS.justRefreshed(now = 60_500, last = 60_000))
    }
}
