package com.futsch1.medtimer.core.common.helpers

private const val WJ = "\u2060"
private val breakAfter = Regex("[/\\\\\\-–—,;:]")

/** Makes [this] a single unbreakable run. */
fun String.noLineBreaks(): String =
    replace(' ', '\u00A0') // Replace spaces with NBSP
        .replace(breakAfter) { it.value + WJ } // Add word joiner after break characters
