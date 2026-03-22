package com.fittrack.app.ui.body

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.viewinterop.AndroidView
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.toArgb
import com.fittrack.app.ui.theme.FitTrackTheme

// ── Muscle → SVG group ID mapping ─────────────────────────────────────────────
val muscleToSvgIds: Map<String, List<String>> = mapOf(
    "Poitrine"    to listOf("chest_left", "chest_right"),
    "Dos"         to listOf("upper_back_left", "upper_back_right", "lower_back"),
    "Épaules"     to listOf("shoulder_left", "shoulder_right", "deltoid_left", "deltoid_right"),
    "Biceps"      to listOf("bicep_left", "bicep_right"),
    "Triceps"     to listOf("tricep_left", "tricep_right"),
    "Quadriceps"  to listOf("quad_left", "quad_right"),
    "Ischios"     to listOf("hamstring_left", "hamstring_right"),
    "Fessiers"    to listOf("glute_left", "glute_right"),
    "Mollets"     to listOf("calf_left", "calf_right"),
    "Abdominaux"  to listOf("abs_upper", "abs_lower", "oblique_left", "oblique_right"),
    "Trapèzes"    to listOf("trap_left", "trap_right"),
    "Avant-bras"  to listOf("forearm_left", "forearm_right"),
    "Full Body"   to listOf("chest_left", "chest_right", "upper_back_left", "upper_back_right", "quad_left", "quad_right", "shoulder_left", "shoulder_right")
)

@Composable
fun MuscleMapSvg(
    highlightedMuscles: List<String>,
    gender: String = "male",
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val highlightedIds = highlightedMuscles.flatMap { muscleToSvgIds[it] ?: emptyList() }.toSet()
    val svgHtml = buildBodyHtml(gender = gender, highlightedIds = highlightedIds)

    AndroidView(
        factory = {
            WebView(context).apply {
                webViewClient = WebViewClient()
                settings.javaScriptEnabled = true
                setBackgroundColor(android.graphics.Color.TRANSPARENT)
            }
        },
        update = { webView ->
            webView.loadDataWithBaseURL(null, svgHtml, "text/html", "UTF-8", null)
        },
        modifier = modifier
    )
}

private fun buildBodyHtml(gender: String, highlightedIds: Set<String>): String {
    val highlight = "#EF4444"
    val secondary = "#F97316"
    val neutral = "#374151"
    val skin = "#6B7280"

    // Build inline JS to colorize
    val jsColors = highlightedIds.joinToString("\n") { id ->
        """
        var el = document.getElementById('$id');
        if (el) { el.style.fill = '$highlight'; }
        """
    }

    return """
<!DOCTYPE html>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<style>
  body { margin:0; padding:0; background:transparent; display:flex; justify-content:center; align-items:center; }
  svg { width:100%; height:100%; }
  .muscle { fill: $neutral; transition: fill 0.3s; }
  .muscle.highlighted { fill: $highlight; }
  .muscle.secondary { fill: $secondary; }
  .outline { fill: none; stroke: #4B5563; stroke-width: 1.5; }
  .skin { fill: #4B5563; }
</style>
</head>
<body>
<!-- FRONT VIEW -->
<svg viewBox="0 0 200 480" xmlns="http://www.w3.org/2000/svg">
  <!-- Head -->
  <ellipse class="skin" cx="100" cy="38" rx="24" ry="30"/>
  <!-- Neck -->
  <rect class="skin" x="90" y="64" width="20" height="16"/>
  <!-- Torso outline -->
  <path class="skin" d="M60,80 L140,80 L148,200 L140,260 L60,260 L52,200 Z"/>
  
  <!-- Shoulders -->
  <ellipse id="shoulder_left" class="muscle" cx="52" cy="100" rx="18" ry="22"/>
  <ellipse id="shoulder_right" class="muscle" cx="148" cy="100" rx="18" ry="22"/>
  
  <!-- Deltoids (front) -->
  <ellipse id="deltoid_left" class="muscle" cx="55" cy="88" rx="14" ry="16"/>
  <ellipse id="deltoid_right" class="muscle" cx="145" cy="88" rx="14" ry="16"/>

  <!-- Chest -->
  <ellipse id="chest_left" class="muscle" cx="83" cy="118" rx="22" ry="28"/>
  <ellipse id="chest_right" class="muscle" cx="117" cy="118" rx="22" ry="28"/>
  
  <!-- Abs (upper) -->
  <rect id="abs_upper" class="muscle" x="82" y="150" width="36" height="28" rx="6"/>
  <!-- Abs (lower) -->
  <rect id="abs_lower" class="muscle" x="82" y="182" width="36" height="28" rx="6"/>
  <!-- Obliques -->
  <ellipse id="oblique_left" class="muscle" cx="68" cy="175" rx="12" ry="30"/>
  <ellipse id="oblique_right" class="muscle" cx="132" cy="175" rx="12" ry="30"/>
  
  <!-- Upper arm left -->
  <rect id="bicep_left" class="muscle" x="33" y="118" width="22" height="60" rx="10"/>
  <rect id="tricep_left" class="muscle" x="34" y="118" width="20" height="60" rx="10" style="fill:#2D3748;"/>

  <!-- Upper arm right -->
  <rect id="bicep_right" class="muscle" x="145" y="118" width="22" height="60" rx="10"/>
  <rect id="tricep_right" class="muscle" x="146" y="118" width="20" height="60" rx="10" style="fill:#2D3748;"/>

  <!-- Forearms -->
  <rect id="forearm_left" class="muscle" x="28" y="180" width="18" height="50" rx="8"/>
  <rect id="forearm_right" class="muscle" x="154" y="180" width="18" height="50" rx="8"/>

  <!-- Hips -->
  <path class="skin" d="M60,255 L140,255 L150,310 L50,310 Z"/>

  <!-- Quads -->
  <rect id="quad_left" class="muscle" x="58" y="260" width="36" height="100" rx="14"/>
  <rect id="quad_right" class="muscle" x="106" y="260" width="36" height="100" rx="14"/>

  <!-- Knees -->
  <ellipse class="skin" cx="76" cy="368" rx="18" ry="12"/>
  <ellipse class="skin" cx="124" cy="368" rx="18" ry="12"/>

  <!-- Calves (front) -->
  <rect id="calf_left" class="muscle" x="60" y="382" width="32" height="80" rx="12"/>
  <rect id="calf_right" class="muscle" x="108" y="382" width="32" height="80" rx="12"/>

  <!-- Trapèzes (visible from front, partial) -->
  <path id="trap_left" class="muscle" d="M60,80 Q80,72 100,78 L95,100 Q78,92 62,98 Z"/>
  <path id="trap_right" class="muscle" d="M140,80 Q120,72 100,78 L105,100 Q122,92 138,98 Z"/>

  <!-- Grid lines on abs -->
  <line x1="100" y1="150" x2="100" y2="210" stroke="#1F2937" stroke-width="1.5"/>
  <line x1="82" y1="164" x2="118" y2="164" stroke="#1F2937" stroke-width="1.5"/>
  <line x1="82" y1="178" x2="118" y2="178" stroke="#1F2937" stroke-width="1.5"/>
  <line x1="82" y1="196" x2="118" y2="196" stroke="#1F2937" stroke-width="1.5"/>
</svg>

<script>
$jsColors
</script>
</body>
</html>
    """.trimIndent()
}
