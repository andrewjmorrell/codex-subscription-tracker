package com.example.subscriptioncostanalyzer.ui.subscriptions

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AddEditSubscriptionFormValidatorTest {

    @Test
    fun validate_requiresName() {
        assertEquals("Name is required.", AddEditSubscriptionFormValidator.validate("", "9.99"))
    }

    @Test
    fun validate_requiresPositiveAmount() {
        assertEquals("Amount must be positive.", AddEditSubscriptionFormValidator.validate("Spotify", "0"))
    }

    @Test
    fun validate_acceptsValidData() {
        assertNull(AddEditSubscriptionFormValidator.validate("Spotify", "9.99"))
    }
}
