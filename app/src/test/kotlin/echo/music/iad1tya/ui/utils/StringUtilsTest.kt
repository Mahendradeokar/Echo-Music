package echo.music.iad1tya.ui.utils

import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Test

class StringUtilsTest {
  @Test
  fun nearlyOneGiBDoesNotDisplayAsZero() {
    withLocale(Locale.US) {
      assertEquals("0.98 GB", formatFileSize(1000L * 1024 * 1024))
    }
  }

  @Test
  fun unitTransitionsKeepFractionalValues() {
    withLocale(Locale.US) {
      assertEquals("0.88 KB", formatFileSize(901))
      assertEquals("0.88 MB", formatFileSize(901L * 1024))
      assertEquals("0.88 GB", formatFileSize(901L * 1024 * 1024))
      assertEquals("0.88 TB", formatFileSize(901L * 1024 * 1024 * 1024))
      assertEquals("0.88 PB", formatFileSize(901L * 1024 * 1024 * 1024 * 1024))
    }
  }

  @Test
  fun zeroBytesAndWholeUnitsKeepCompactLabels() {
    withLocale(Locale.US) {
      assertEquals("0 B", formatFileSize(0))
      assertEquals("1 B", formatFileSize(1))
      assertEquals("900 B", formatFileSize(900))
      assertEquals("1 KB", formatFileSize(1024))
      assertEquals("1 MB", formatFileSize(1024L * 1024))
      assertEquals("900 MB", formatFileSize(900L * 1024 * 1024))
      assertEquals("1 GB", formatFileSize(1024L * 1024 * 1024))
      assertEquals("1 TB", formatFileSize(1024L * 1024 * 1024 * 1024))
      assertEquals("1 PB", formatFileSize(1024L * 1024 * 1024 * 1024 * 1024))
    }
  }

  @Test
  fun fractionalValuesUseUpToTwoDecimalPlaces() {
    withLocale(Locale.US) {
      assertEquals("1.5 KB", formatFileSize(1536))
      assertEquals("1.25 GB", formatFileSize(1280L * 1024 * 1024))
    }
  }

  @Test
  fun negativeValuesKeepTheirSign() {
    withLocale(Locale.US) {
      assertEquals("-1 B", formatFileSize(-1))
      assertEquals("-0.98 GB", formatFileSize(-1000L * 1024 * 1024))
    }
  }

  @Test
  fun extremeLongValuesDoNotOverflow() {
    withLocale(Locale.US) {
      assertEquals("8192 PB", formatFileSize(Long.MAX_VALUE))
      assertEquals("-8192 PB", formatFileSize(Long.MIN_VALUE))
    }
  }

  @Test
  fun fractionalLabelsUseTheCurrentLocale() {
    withLocale(Locale.GERMANY) {
      assertEquals("0,98 GB", formatFileSize(1000L * 1024 * 1024))
    }
  }

  private fun withLocale(locale: Locale, block: () -> Unit) {
    val previous = Locale.getDefault()
    try {
      Locale.setDefault(locale)
      block()
    } finally {
      Locale.setDefault(previous)
    }
  }
}
