package org.vita3k.emulator.data

import java.util.Locale

/**
 * Identifies the regional releases of A.O.T. Wings of Freedom for PlayStation Vita.
 *
 * Matching is deliberately based on Vita title IDs rather than a translated display
 * title, which can vary with the installed package's language and region.
 */
object AotGameCatalog {
    const val GAME_TITLE = "A.O.T. WINGS OF FREEDOM"

    data class Release(
        val titleId: String,
        val region: String
    )

    val supportedReleases: List<Release> = listOf(
        Release("PCSB00898", "EUROPE / AUSTRALIA"),
        Release("PCSE00812", "NORTH AMERICA"),
        Release("PCSG00762", "JAPAN"),
        Release("PCSH00253", "ASIA"),
        Release("PCSH00257", "KOREA")
    )

    private val normalizedIds: Set<String> =
        supportedReleases.mapTo(mutableSetOf()) { normalizeTitleId(it.titleId) }

    fun normalizeTitleId(value: String): String =
        value.uppercase(Locale.ROOT).filter(Char::isLetterOrDigit)

    fun isSupportedTitleId(titleId: String): Boolean =
        normalizeTitleId(titleId) in normalizedIds

    fun matchingApps(apps: List<AppInfo>): List<AppInfo> =
        apps.filter { isSupportedTitleId(it.titleId) }

    /**
     * When more than one regional copy is installed, prefer the one most recently
     * played. This is deterministic and does not silently choose by localized title.
     */
    fun findInstalledGame(apps: List<AppInfo>): AppInfo? =
        matchingApps(apps).maxWithOrNull(
            compareBy<AppInfo> { it.lastPlayed }
                .thenBy { normalizeTitleId(it.titleId) }
        )

    fun regionFor(titleId: String): String =
        supportedReleases.firstOrNull {
            normalizeTitleId(it.titleId) == normalizeTitleId(titleId)
        }?.region ?: "UNKNOWN REGION"
}
