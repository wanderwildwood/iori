package com.wanderwildwood.iori

import com.wanderwildwood.iori.IoriLight.Step
import org.junit.Assert.assertEquals
import org.junit.Test

class IoriLightTest {
    @Test fun manualNeverWritesTheMode() {
        for (level in listOf(0, 1, 2, 20, 255)) {
            assertEquals(Step(null, false), IoriLight.goingOff(false, level, false))
            assertEquals(Step(null, false), IoriLight.comingBack(false, level, false))
        }
    }

    @Test fun offPausesAutomaticAndBackResumesIt() {
        assertEquals(Step(false, true), IoriLight.goingOff(true, 80, false))
        assertEquals(Step(true, false), IoriLight.comingBack(false, 1, true))
    }

    @Test fun offWritesTheModeEvenWhereAutomaticIsAtItsLowest() {
        assertEquals(Step(false, true), IoriLight.goingOff(true, 1, false))
    }

    @Test fun offTwiceStillRemembersAutomatic() {
        assertEquals(Step(null, true), IoriLight.goingOff(false, 1, true))
    }

    @Test fun aLevelSetElsewhereMeanwhileIsLeftInManual() {
        assertEquals(Step(null, false), IoriLight.comingBack(false, 90, true))
        assertEquals(Step(null, false), IoriLight.goingOff(false, 90, true))
    }

    @Test fun automaticSwitchedOnElsewhereMeanwhileIsLeftAlone() {
        assertEquals(Step(null, false), IoriLight.comingBack(true, 1, true))
    }
}
