package com.applemusicktv.ui.theme

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AmTokensTest {
    @Test
    fun accentMatchesAppleMusicRed() {
        assertEquals(AppleRed, AmTokens.Colors.accent)
    }

    @Test
    fun focusScaleExceedsRestScale() {
        assertTrue(AmTokens.FOCUSED_SCALE > 1.0f)
        assertTrue(AmTokens.PRESSED_SCALE < 1.0f)
    }

    @Test
    fun spacingScaleIsStrictlyIncreasing() {
        assertTrue(AmTokens.Spacing.xs < AmTokens.Spacing.sm)
        assertTrue(AmTokens.Spacing.sm < AmTokens.Spacing.md)
        assertTrue(AmTokens.Spacing.md < AmTokens.Spacing.lg)
        assertTrue(AmTokens.Spacing.lg < AmTokens.Spacing.xl)
    }
}
