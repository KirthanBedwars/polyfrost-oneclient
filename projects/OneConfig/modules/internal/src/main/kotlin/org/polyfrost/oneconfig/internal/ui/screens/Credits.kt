package org.polyfrost.oneconfig.internal.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.polyfrost.design.ui.components.Badge
import org.polyfrost.design.ui.components.CardBorder
import org.polyfrost.design.ui.components.EmptyState
import org.polyfrost.design.ui.components.ScrollContainer
import org.polyfrost.design.ui.components.SectionHeader
import org.polyfrost.design.ui.components.SectionHeaderDefaults
import org.polyfrost.design.ui.components.cardSurface
import org.polyfrost.design.ui.components.keyNavigable
import org.polyfrost.design.ui.internal.components.Icon
import org.polyfrost.design.ui.internal.components.accentGradientFill
import org.polyfrost.design.ui.internal.components.rememberAccentBrandTint
import org.polyfrost.design.ui.internal.components.rememberSvgResourcePainter
import org.polyfrost.design.ui.internal.themes.LocalTheme
import org.polyfrost.design.ui.theme.PolyTheme
import org.polyfrost.oneconfig.api.platform.v1.ModInfo
import org.polyfrost.oneconfig.api.platform.v1.Platform
import org.polyfrost.oneconfig.api.ui.v1.components.PlayerHead
import org.polyfrost.oneconfig.internal.ui.api.TranslationCredits
import org.polyfrost.oneconfig.internal.ui.components.Text
import org.polyfrost.oneconfig.internal.ui.components.translated
import org.polyfrost.oneconfig.internal.ui.search.searchMatches
import org.polyfrost.oneconfig.internal.ui.shell.PageGutter
import org.polyfrost.oneconfig.internal.ui.shell.pageSearchQuery
import java.util.UUID

private val oneConfigVersion: String? by lazy {
    runCatching {
        ModInfo.loadedMods.firstOrNull { it.id == "oneconfig" }?.version
    }.getOrNull()?.trim()?.takeIf { it.isNotEmpty() }
}

private class Person(val name: String, private val roleText: RoleText, uuid: String?) {
    val role: String get() = translated(roleText.key, roleText.fallback)

    val id: UUID = uuid?.let { UUID(java.lang.Long.parseUnsignedLong(it.substring(0, 16), 16), java.lang.Long.parseUnsignedLong(it.substring(16), 16)) }
        ?: UUID.nameUUIDFromBytes("OfflinePlayer:$name".toByteArray(Charsets.UTF_8))
}

private class RoleText(val key: String, val fallback: String)

private fun role(id: String, fallback: String) = RoleText("oneconfig.credits.role.$id", fallback)

private class Thanks(val icon: String, val title: String, val detail: String)

private val people = emptyList<Person>()

private val thankedPeople = emptyList<Person>()

private fun specialThanks(): List<Thanks> = emptyList()

@Composable
fun Credits() {
    val scrollState = rememberScrollState()
    val query = pageSearchQuery().trim().lowercase()
    val thanks = remember { specialThanks() }
    val shownPeople = remember(query) { if (query.isEmpty()) people else people.filter { searchMatches("${it.name} ${it.role}", query) } }
    val shownThankedPeople = remember(query) { if (query.isEmpty()) thankedPeople else thankedPeople.filter { searchMatches("${it.name} ${it.role}", query) } }
    val shownThanks = remember(query) { if (query.isEmpty()) thanks else thanks.filter { searchMatches("${it.title} ${it.detail}", query) } }

    ScrollContainer(scrollState, Modifier.fillMaxSize(), gutter = PageGutter, fadingEdges = true) {
        Column(
            modifier = Modifier.fillMaxWidth().keyNavigable().focusable().padding(start = PageGutter, bottom = PageGutter),
        ) {
            if (shownPeople.isNotEmpty()) {
                GroupHeading(translated("oneconfig.credits.people", "People"))
                PeopleGrid(shownPeople)
            }
            if (shownThankedPeople.isNotEmpty() || shownThanks.isNotEmpty()) {
                GroupHeading(translated("oneconfig.credits.thanks", "Special thanks"))
                if (shownThankedPeople.isNotEmpty()) PeopleGrid(shownThankedPeople)
                if (shownThanks.isNotEmpty()) {
                    Column(
                        Modifier.padding(top = if (shownThankedPeople.isEmpty()) 0.dp else 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        shownThanks.forEach { ThanksCard(it) }
                    }
                }
            }
            if (shownPeople.isEmpty() && shownThankedPeople.isEmpty() && shownThanks.isEmpty()) {
                Box(Modifier.fillMaxWidth().padding(top = 16.dp), contentAlignment = Alignment.Center) {
                    EmptyState(translated("oneconfig.credits.nomatch", "No credits match \"%s\"", query), icon = "search")
                }
            }
        }
    }
}

@Composable
private fun GroupHeading(title: String) {
    SectionHeader(
        title,
        contentPadding = PaddingValues(top = 24.dp, bottom = 10.dp, start = 2.dp),
        textStyle = SectionHeaderDefaults.labelStyle,
        color = PolyTheme.current.textColor.copy(0.8f),
    )
}

@Composable
private fun PeopleGrid(people: List<Person>) {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val fit = (maxWidth / 240.dp).toInt().coerceIn(1, 4)
        val columns = (fit downTo (fit - 1).coerceAtLeast(1)).firstOrNull { people.size % it == 0 } ?: fit
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            people.chunked(columns).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    row.forEach { PersonCard(it, Modifier.weight(1f)) }
                    repeat(columns - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun PersonCard(person: Person, modifier: Modifier = Modifier) {
    val theme = LocalTheme.current
    Row(
        modifier
            .height(72.dp)
            .cardSurface(border = CardBorder.Solid)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        PlayerHead(person.id, 40.dp, Modifier, shape = theme.buttonShape)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(person.name, theme.typography.bodyMedium, color = theme.textColor, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(person.role, color = theme.textColorSecondary, fontSize = theme.typography.small.fontSize, lineHeight = 16.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun ThanksCard(thanks: Thanks) {
    val theme = LocalTheme.current
    Row(
        Modifier.fillMaxWidth()
            .heightIn(min = 64.dp)
            .cardSurface(border = CardBorder.Solid)
            .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(Modifier.size(40.dp).background(theme.chipBackground, theme.buttonShape), contentAlignment = Alignment.Center) {
            Icon(thanks.icon, color = theme.textColor, modifier = Modifier.size(18.dp))
        }
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(thanks.title, theme.typography.bodyMedium, color = theme.textColor)
            Text(thanks.detail, color = theme.textColorSecondary, fontSize = theme.typography.small.fontSize, lineHeight = 18.sp)
        }
    }
}
