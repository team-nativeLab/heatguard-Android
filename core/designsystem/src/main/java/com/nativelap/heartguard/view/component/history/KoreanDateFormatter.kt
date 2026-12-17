package com.nativelap.heartguard.view.component.history

import java.time.format.DateTimeFormatter
import java.util.Locale

fun koreanDateFormatter(pattern: String): DateTimeFormatter = DateTimeFormatter.ofPattern(pattern, Locale.KOREAN)
