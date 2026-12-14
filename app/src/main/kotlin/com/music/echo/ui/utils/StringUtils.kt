package echo.music.iad1tya.ui.utils

import java.text.DecimalFormat
import kotlin.math.absoluteValue

fun formatFileSize(sizeBytes: Long): String {
  val prefix = if (sizeBytes < 0) "-" else ""
  var result = sizeBytes.toDouble().absoluteValue
  var suffix = "B"
  if (result > 900) {
    suffix = "KB"
    result /= 1024
  }
  if (result > 900) {
    suffix = "MB"
    result /= 1024
  }
  if (result > 900) {
    suffix = "GB"
    result /= 1024
  }
  if (result > 900) {
    suffix = "TB"
    result /= 1024
  }
  if (result > 900) {
    suffix = "PB"
    result /= 1024
  }
  return "$prefix${DecimalFormat("0.##").format(result)} $suffix"
}

fun numberFormatter(n: Int) = DecimalFormat("#,###").format(n).replace(",", ".")
