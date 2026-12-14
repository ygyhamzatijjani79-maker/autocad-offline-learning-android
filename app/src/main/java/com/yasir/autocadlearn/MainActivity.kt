package com.yasir.autocadlearn

import android.os.Bundle
import android.graphics.BitmapFactory
import android.content.pm.ActivityInfo
import android.app.Activity
import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.border
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF101214)
private val Panel = Color(0xFF1A1E22)
private val Panel2 = Color(0xFF23282E)
private val Red = Color(0xFFEF182B)
private val White = Color(0xFFF2F3F4)
private val Muted = Color(0xFF9AA3AA)
private val Green = Color(0xFF65C99A)

private const val PROGRESS_PREFS = "autocad_learning_progress"
private const val BOOKMARKS_KEY = "bookmarked_lessons"
private const val COMPLETED_KEY = "completed_lessons"

private fun readLessonSet(context: Context, key: String): Set<String> =
    context.getSharedPreferences(PROGRESS_PREFS, Context.MODE_PRIVATE)
        .getStringSet(key, emptySet())?.toSet() ?: emptySet()

private fun writeLessonSet(context: Context, key: String, values: Set<String>) {
    context.getSharedPreferences(PROGRESS_PREFS, Context.MODE_PRIVATE)
        .edit().putStringSet(key, values.toSet()).apply()
}

data class Lesson(
    val command: String,
    val alias: String,
    val title: String,
    val category: String,
    val purpose: String,
    val steps: List<String>,
    val note: String,
    val versions: List<String> = listOf("2024", "2025", "2026", "2027"),
    val where: String = "Command line; commonly also available from the ribbon or menus.",
    val avoid: String = "Do not use it when a different command is designed for the required geometry or workflow.",
    val limitation: String = "Exact prompts and interface placement can vary by release, workspace, platform and product edition.",
    val troubleshooting: String = "Check the command prompt, active workspace, selection and current drawing settings."
)

private val lessons = listOf(
    Lesson("LINE", "L", "Draw straight line segments", "Draw",
        "Creates connected straight-line segments between points.",
        listOf("Start LINE by typing L or LINE, then press Enter.", "Specify the first point in the drawing area.", "Specify the next point. Continue to add segments.", "Press Enter to finish the command."),
        "Use LINE for separate straight segments. For a continuous connected outline, compare it with PLINE."),
    Lesson("CIRCLE", "C", "Create a circle", "Draw",
        "Creates a circle using a centre and radius, diameter, or other supported definition.",
        listOf("Start CIRCLE by typing C and pressing Enter.", "Specify the circle centre.", "Enter a radius or choose another command-line option.", "Press Enter to complete the circle."),
        "Check the current drawing units before entering a precise radius."),
    Lesson("RECTANG", "REC", "Draw a rectangle", "Draw",
        "Creates a closed rectangular polyline from two opposite corners.",
        listOf("Type REC and press Enter.", "Specify the first corner.", "Specify the opposite corner or enter dimensions using the command options.", "Press Enter to finish."),
        "For accurate dimensions, use coordinate input rather than estimating with the cursor."),
    Lesson("PLINE", "PL", "Create a connected polyline", "Draw",
        "Creates one connected object made from line and/or arc segments.",
        listOf("Type PL and press Enter.", "Specify the starting point.", "Add successive vertices.", "Use command options such as Arc or Width when appropriate.", "Press Enter to finish."),
        "A polyline behaves as one object; use PEDIT when you need to edit its vertices or properties."),
    Lesson("MOVE", "M", "Move objects", "Modify",
        "Moves selected objects by a specified displacement or from a base point to a destination.",
        listOf("Type M and press Enter.", "Select the objects and press Enter.", "Specify a base point.", "Specify the second point or enter a displacement."),
        "MOVE changes location; it does not create a duplicate. Use COPY when the original must remain."),
    Lesson("COPY", "CO", "Copy objects", "Modify",
        "Creates duplicates of selected objects at a specified destination.",
        listOf("Type CO and press Enter.", "Select objects and press Enter.", "Specify a base point.", "Specify one or more destination points.", "Press Enter to finish."),
        "Multiple copies may be placed before ending the command."),
    Lesson("OFFSET", "O", "Create parallel or concentric geometry", "Modify",
        "Creates parallel curves or concentric circles at a specified distance.",
        listOf("Type O and press Enter.", "Enter the offset distance.", "Select the object.", "Click the side where the new object should appear.", "Continue or press Enter to finish."),
        "OFFSET requires a meaningful distance and a suitable source object."),
    Lesson("TRIM", "TR", "Trim geometry to boundaries", "Modify",
        "Shortens objects so they end precisely at cutting edges.",
        listOf("Type TR and press Enter.", "Select cutting edges if prompted, then press Enter.", "Select the portions to remove.", "Press Enter to finish."),
        "A cutting edge must intersect or otherwise define a valid trimming boundary."),
    Lesson("EXTEND", "EX", "Extend objects to boundaries", "Modify",
        "Lengthens selected objects until they meet a boundary edge.",
        listOf("Type EX and press Enter.", "Choose boundary edges if prompted and press Enter.", "Select the object ends to extend.", "Press Enter to finish."),
        "EXTEND is conceptually opposite to TRIM."),
    Lesson("FILLET", "F", "Round a corner", "Modify",
        "Connects two objects with an arc of a specified radius.",
        listOf("Type F and press Enter.", "Choose the Radius option and enter a value if needed.", "Select the first object.", "Select the second object."),
        "A radius of zero can create a sharp corner; check trimming settings and object geometry."),
    Lesson("LAYER", "LA", "Manage drawing layers", "Layers",
        "Opens layer management so objects can be organized by name, colour, linetype, and state.",
        listOf("Type LA and press Enter.", "Create a descriptive layer name.", "Set its colour and linetype.", "Make the layer current before drawing related objects.", "Use visibility, freeze, and lock controls as needed."),
        "A layer is an organizational property, not a physical drawing boundary. Avoid putting an entire drawing on one layer."),
    Lesson("ZOOM", "Z", "Change the drawing view", "View",
        "Changes magnification and the visible area without changing object geometry.",
        listOf("Type Z and press Enter.", "Choose an option such as Extents or Window.", "Follow the command-line prompt.", "Use the mouse wheel for quick zooming when available."),
        "Zoom changes the view only. It does not scale the actual drawing objects."),
    Lesson("DIM", "DIM", "Create dimensions", "Annotation",
        "Creates dimension annotations based on selected geometry or points.",
        listOf("Start DIM.", "Select the geometry or specify the required points.", "Position the dimension line.", "Review the dimension style and displayed precision."),
        "Dimension appearance and precision depend on the active dimension style and drawing settings."),
    Lesson("ERASE", "E", "Remove drawing objects", "Modify", "Deletes selected objects from the drawing.", listOf("Type E and press Enter.", "Select the objects to remove.", "Press Enter to confirm the selection."), "Use UNDO immediately if you erase the wrong objects."),
    Lesson("ROTATE", "RO", "Rotate selected objects", "Modify", "Turns selected objects around a chosen base point by an angle.", listOf("Type RO and press Enter.", "Select objects and press Enter.", "Specify a base point.", "Enter an angle or specify a rotation point."), "Check angle units and direction before entering a precise value."),
    Lesson("SCALE", "SC", "Resize objects proportionally", "Modify", "Enlarges or reduces selected objects by a scale factor.", listOf("Type SC and press Enter.", "Select objects and press Enter.", "Choose a base point.", "Enter a scale factor; 2 doubles and 0.5 halves the size."), "SCALE changes geometry size; it is not a substitute for changing the view with ZOOM."),
    Lesson("MIRROR", "MI", "Create a mirrored copy", "Modify", "Creates a reflected copy across a defined mirror line.", listOf("Type MI and press Enter.", "Select objects and press Enter.", "Specify the first and second points of the mirror line.", "Choose whether to erase the source objects."), "Check the erase-source option so the original is retained when required."),
    Lesson("ARRAY", "AR", "Create repeated object patterns", "Modify", "Creates rectangular, polar or path-based repeated arrangements.", listOf("Type ARRAY and press Enter.", "Choose the required array type.", "Select source objects.", "Set rows, columns, spacing, centre or path options.", "Review the preview and confirm."), "Associative arrays can be edited later; understand whether the workflow needs an associative result."),
    Lesson("HATCH", "H", "Fill a bounded area with a pattern", "Annotation", "Fills an enclosed area or selected boundary objects with a hatch pattern, solid fill or gradient.", listOf("Type H and press Enter.", "Choose a pattern and scale.", "Pick an internal point or select boundary objects.", "Adjust angle, origin and island detection as needed.", "Confirm the hatch."), "Open boundaries and inappropriate scale values commonly cause hatch problems."),
    Lesson("OSNAP", "OSNAP", "Use precise object snap points", "Settings", "Temporarily or persistently snaps the cursor to exact geometric points such as endpoints, midpoints and centres.", listOf("Toggle Object Snap with F3.", "Open drafting settings to choose snap modes.", "Hover near the required geometry.", "Select the displayed snap marker."), "Too many active snap modes can make point selection confusing."),
    Lesson("ORTHO", "F8", "Constrain cursor movement", "Settings", "Restricts cursor movement to horizontal and vertical directions relative to the current drawing coordinate system.", listOf("Toggle Ortho with F8.", "Start a drawing or modification command.", "Move the cursor horizontally or vertically.", "Enter a distance or pick the point."), "Ortho is a constraint aid, not a replacement for coordinate precision."),
    Lesson("UNITS", "UN", "Set drawing measurement formats", "Settings", "Controls linear and angular display formats and insertion scale settings.", listOf("Type UNITS and press Enter.", "Choose linear type and precision.", "Choose angular type and precision.", "Set insertion scale to match the drawing workflow.", "Confirm the dialog."), "Changing displayed units does not automatically resize existing geometry."),
    Lesson("BLOCK", "B", "Combine objects into a reusable block", "Blocks", "Defines a named block from selected objects and a base point.", listOf("Type B and press Enter.", "Enter a block name.", "Choose a base point.", "Select objects and confirm.", "Choose whether to retain, convert or delete source geometry."), "Choose a useful base point and clear name for future insertion."),
    Lesson("INSERT", "I", "Insert a block or drawing", "Blocks", "Places a block definition or external drawing into the current drawing.", listOf("Type INSERT and press Enter.", "Choose a block or drawing source.", "Specify insertion point.", "Set scale and rotation if prompted.", "Place the block."), "Check units and insertion scale when blocks appear unexpectedly large or small."),
    Lesson("EXPLODE", "X", "Separate compound objects", "Modify", "Breaks supported compound objects into their component objects.", listOf("Type X and press Enter.", "Select supported objects.", "Press Enter to complete."), "Exploding can remove useful block or polyline behaviour; keep a source copy when needed."),
    Lesson("MATCHPROP", "MA", "Copy object properties", "Modify", "Applies selected properties from a source object to destination objects.", listOf("Type MA and press Enter.", "Select the source object.", "Select destination objects.", "Press Enter to finish."), "Review property settings when only some properties should be transferred."),
    Lesson("MTEXT", "T", "Create multiline text", "Annotation", "Creates paragraph-style text with formatting in a defined text boundary.", listOf("Type MTEXT and press Enter.", "Specify opposite corners for the text boundary.", "Enter and format the text.", "Close the text editor to finish."), "Use a suitable text style and annotative settings for the drawing scale."),
    Lesson("PLOT", "PLOT", "Print or publish a drawing sheet", "Output", "Opens plotting controls for selecting a printer, paper size, plot area, scale and plot style.", listOf("Type PLOT and press Enter.", "Choose a page setup or printer.", "Select paper size and plot area.", "Set plot scale and orientation.", "Preview, then plot or save to PDF."), "Always preview lineweights, margins and scale before producing a final sheet."),
    Lesson("XREF", "XR", "Attach and manage external references", "Files", "Manages external drawing references linked into the current drawing.", listOf("Type XREF and press Enter.", "Choose Attach DWG.", "Browse to the reference drawing.", "Set path, insertion point, scale and rotation.", "Review the reference in the palette."), "Keep reference paths organized; moving source files can break links."),
    Lesson("2024 FEATURE: MARKUP ASSIST", "—", "Understand Markup Import and Assist", "Version updates", "AutoCAD 2024 introduced markup-related workflows to bring feedback into a drawing and assist with interpreting markups.", listOf("Open the Markup Import workflow in a supported AutoCAD 2024 environment.", "Import a supported markup image or PDF.", "Review detected markups and suggested changes.", "Verify every suggested change manually before applying it."), "Feature availability and supported input formats depend on product, update and platform.", listOf("2024")),
    Lesson("2025.1 FEATURE: MLEADERLAYER", "—", "Set a default layer for new multileaders", "Version updates", "The MLEADERLAYER system variable specifies the default layer for new multileaders in supported AutoCAD 2025.1 documentation.", listOf("Open the command line.", "Enter MLEADERLAYER.", "Set the documented layer value for the intended workflow.", "Create a multileader and verify its layer."), "Confirm the installed update and product edition; this is a system variable, not a keyboard shortcut.", listOf("2025")),
    Lesson("2025.1 FEATURE: BCONVERT", "—", "Convert repeated geometry to blocks", "Version updates", "BCONVERT supports conversion workflows for repeated geometry; its 2025.1 behaviour and related settings are release-specific.", listOf("Review the drawing for repeated geometry.", "Start BCONVERT in a supported release.", "Review candidate groups and conversion options.", "Inspect resulting blocks and verify geometry."), "Check the 2025.1 documentation for changed defaults and existing-block inclusion behaviour.", listOf("2025")),
    Lesson("2026 FEATURE: SMART BLOCKS", "—", "Search and convert repeated geometry", "Version updates", "AutoCAD 2026 documentation describes Smart Blocks search/convert and detect/convert workflows.", listOf("Open the Smart Blocks tools in a supported AutoCAD 2026 release.", "Choose search/convert or detect/convert as appropriate.", "Review detected geometry groups.", "Confirm only the intended groups are converted."), "This feature may depend on product entitlement, update level and connected capabilities.", listOf("2026")),
    Lesson("2026 FEATURE: CONNECTED SUPPORT FILES", "—", "Understand connected support files", "Version updates", "AutoCAD 2026 introduced connected support-file workflows for managed support content.", listOf("Review the support-file locations configured for the installation.", "Identify whether the drawing environment uses connected or local support files.", "Check access and synchronization status.", "Do not assume connected content is available without its required connection."), "The lesson is stored offline; the connected service itself is not made offline by this app.", listOf("2026")),
    Lesson("2027 FEATURE: GEOMETRY CLEANUP", "—", "Review geometry cleanup tools", "Version updates", "AutoCAD 2027 release information includes Geometry Cleanup capabilities.", listOf("Open the Geometry Cleanup workflow in a supported AutoCAD 2027 installation.", "Review the geometry conditions the tool can address.", "Inspect proposed changes before applying them.", "Validate the resulting geometry and dimensions."), "Do not apply cleanup blindly to production drawings; verify the results.", listOf("2027")),
    Lesson("2027 FEATURE: CONNECTED REFERENCES", "—", "Relink moved or renamed references", "Version updates", "AutoCAD 2027 connected-reference workflows can suggest paths when referenced drawings on Forma Data Management are moved or renamed.", listOf("Open the External References palette.", "Review the suggested path for a missing reference.", "Confirm that the suggested file is the correct source.", "Accept the path and verify the reference updates."), "This is a connected service workflow; it cannot be performed offline simply because this guide is offline.", listOf("2027"))
)


private fun loadBundledLessons(context: Context): List<Lesson> {
    return try {
        val json = context.assets.open("catalogue/lessons.json").bufferedReader().use { it.readText() }
        val entries = JSONObject(json).getJSONArray("lessons")
        (0 until entries.length()).map { index ->
            val item = entries.getJSONObject(index)
            val name = item.optString("name", "LESSON")
            val versions = item.optJSONArray("versions")?.toStringList() ?: listOf("2024", "2025", "2026", "2027")
            val platforms = item.optJSONArray("platforms")?.toStringList() ?: listOf("Windows desktop")
            val products = item.optJSONArray("products")?.toStringList() ?: listOf("AutoCAD")
            val stepsText = item.optString("steps", "Review the command prompt and follow the on-screen instructions.")
            Lesson(
                command = name,
                alias = item.optString("alias", "—"),
                title = name.replace('_', ' ').lowercase().replaceFirstChar { it.uppercase() },
                category = item.optString("category", "General").let { raw -> if (raw.firstOrNull()?.isDigit() == true || raw.contains("feature", true) || raw.contains("system variable", true)) "Version updates" else raw.replaceFirstChar { it.uppercase() } },
                purpose = item.optString("purpose", "Lesson description not yet available."),
                steps = stepsText.split(Regex("(?<=[.;])\\s+|\\s*;\\s*")).filter { it.isNotBlank() },
                note = "Source: ${item.optString("sourceTitle", "Autodesk documentation")} · Verified: ${item.optString("verifiedOn", "date not recorded")}.",
                versions = versions,
                where = (if (item.optString("category").equals("Shortcuts", true)) "Keyboard: ${item.optString("alias", "see key reference")}. " else if (item.optString("category").equals("Settings", true)) "Command line: enter ${name} to inspect or change this setting. " else "Command line: enter ${name} and press Enter. Ribbon and menu locations vary by workspace and release. ") + "Product: ${products.joinToString()} · Platform: ${platforms.joinToString()}. ${item.optString("availability", "")}",
                avoid = item.optString("whenNotToUse", "Check the command's intended purpose before using it."),
                limitation = "Availability and behaviour may vary by product, platform, edition and update. See: ${item.optString("sourceUrl", "https://help.autodesk.com/")}",
                troubleshooting = "If the command is unavailable, verify the product edition, installed update, workspace and command prompt."
            )
        }
    } catch (_: Exception) {
        lessons
    }
}

private fun JSONArray.toStringList(): List<String> =
    (0 until length()).mapNotNull { index -> optString(index).takeIf { it.isNotBlank() } }


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AutoCadLearningApp(loadBundledLessons(this@MainActivity)) }
    }
}

@Composable
fun AutoCadLearningApp(lessons: List<Lesson> = emptyList()) {
    var query by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("All") }
    var selected by remember { mutableStateOf<Lesson?>(null) }
    var tab by remember { mutableStateOf("Home") }
    var selectedVersion by remember { mutableStateOf("2027") }
    val context = androidx.compose.ui.platform.LocalContext.current
    var bookmarks by remember { mutableStateOf(readLessonSet(context, BOOKMARKS_KEY)) }
    var completed by remember { mutableStateOf(readLessonSet(context, COMPLETED_KEY)) }
    val categories = listOf("All", "Saved", "Completed", "Draw", "Modify", "Layers", "View", "Annotation", "Settings", "Blocks", "Output", "Files", "Inquiry", "Selection", "Layouts", "3D", "Shortcuts", "Version updates", "Customization", "2D Constraints", "Utilities", "Interface")
    val filtered = lessons.filter {
        (selectedVersion == "All" || selectedVersion in it.versions) &&
        (category == "All" || (category == "Saved" && it.command in bookmarks) || (category == "Completed" && it.command in completed) || it.category == category) &&
        (query.isBlank() || listOf(it.command, it.alias, it.title, it.purpose, it.category, it.note, it.where, it.avoid, it.limitation, it.troubleshooting).plus(it.steps).any { s -> s.contains(query, true) })
    }
    fun toggleBookmark(lesson: Lesson) {
        bookmarks = if (lesson.command in bookmarks) bookmarks - lesson.command else bookmarks + lesson.command
        writeLessonSet(context, BOOKMARKS_KEY, bookmarks)
    }
    fun toggleCompleted(lesson: Lesson) {
        completed = if (lesson.command in completed) completed - lesson.command else completed + lesson.command
        writeLessonSet(context, COMPLETED_KEY, completed)
    }

    BackHandler(enabled = selected != null || tab != "Home") {
        if (selected != null) selected = null else tab = "Home"
    }
    MaterialTheme(colorScheme = darkColorScheme(background=Bg,surface=Panel,primary=Red,onBackground=White,onSurface=White,secondary=Green)) {
        Surface(Modifier.fillMaxSize(),color=Bg) {
            if (tab == "Workspace" && selected == null) {
                WorkspaceScreen(onExit={tab="Home"})
            } else {
                Column(Modifier.fillMaxSize()) {
                    Header(onSettings={tab="Settings"})
                    when {
                        selected != null -> {
                            VersionSelector(selectedVersion){selectedVersion=it}
                            LessonDetail(selected!!,selectedVersion,selected!!.command in bookmarks,selected!!.command in completed,{toggleBookmark(selected!!)},{toggleCompleted(selected!!)}){selected=null}
                        }
                        tab == "Library" -> {
                            VersionSelector(selectedVersion){selectedVersion=it}
                            LibraryScreen(query,{query=it},category,{category=it},selectedVersion,filtered){selected=it}
                        }
                        tab == "Settings" -> SettingsScreen(selectedVersion)
                        else -> HomeScreen(
                            query,{query=it},category,{category=it},selectedVersion,filtered,
                            onSelect={selected=it},onOpenLibrary={tab="Library"},onOpenWorkspace={tab="Workspace"},onSettings={tab="Settings"}
                        )
                    }
                    BottomBar(tab){item->
                        selected=null
                        when(item) {
                            "Favorites"->{tab="Library";category="Saved"}
                            "History"->{tab="Library";category="Completed"}
                            "About"->tab="Settings"
                            else->tab=item
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun Header(onSettings: () -> Unit) {
    val context=LocalContext.current
    val logo=remember {
        runCatching { context.assets.open("images/autocad-logo.png").use { BitmapFactory.decodeStream(it).asImageBitmap() } }.getOrNull()
    }
    Row(Modifier.fillMaxWidth().background(Color(0xFF080B10)).padding(horizontal=17.dp,vertical=11.dp),verticalAlignment=Alignment.CenterVertically) {
        if(logo!=null) Image(logo,contentDescription="AutoCAD mark",modifier=Modifier.size(68.dp),contentScale=ContentScale.Fit)
        else Canvas(Modifier.size(68.dp)) {
            val p=Path().apply{moveTo(size.width*.5f,size.height*.03f);lineTo(size.width*.98f,size.height*.93f);lineTo(size.width*.72f,size.height*.93f);lineTo(size.width*.5f,size.height*.48f);lineTo(size.width*.28f,size.height*.93f);lineTo(size.width*.02f,size.height*.93f);close()}
            drawPath(p,Red)
            val cut=Path().apply{moveTo(size.width*.5f,size.height*.59f);lineTo(size.width*.63f,size.height*.86f);lineTo(size.width*.37f,size.height*.86f);close()}
            drawPath(cut,Color(0xFF080B10))
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment=Alignment.CenterVertically){Text("Auto",color=White,fontWeight=FontWeight.Bold,fontSize=25.sp);Text("CAD",color=Red,fontWeight=FontWeight.Black,fontSize=25.sp)}
            Text("Complete Learning Guide",color=White,fontSize=12.sp,fontWeight=FontWeight.SemiBold)
            Text("Learn  •  Practice  •  Master",color=Muted,fontSize=10.sp)
        }
        Column(horizontalAlignment=Alignment.End) {
            Row(Modifier.background(Color(0xFF10251F),RoundedCornerShape(30.dp)).clickable{onSettings()}.padding(horizontal=10.dp,vertical=8.dp),verticalAlignment=Alignment.CenterVertically) {
                Text("●",color=Green,fontSize=10.sp);Spacer(Modifier.width(5.dp));Text("100% Offline",color=Green,fontSize=10.sp,fontWeight=FontWeight.Bold)
            }
            Text("⚙",color=White,fontSize=22.sp,modifier=Modifier.clickable{onSettings()}.padding(top=2.dp))
        }
    }
}

@Composable
private fun VersionSelector(selected: String, onSelect: (String) -> Unit) {
    Row(Modifier.fillMaxWidth().background(Color(0xFF101318)).horizontalScroll(rememberScrollState()).padding(horizontal = 14.dp, vertical = 9.dp), horizontalArrangement = Arrangement.spacedBy(7.dp), verticalAlignment = Alignment.CenterVertically) {
        Text("VERSION", color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        listOf("All", "2024", "2025", "2026", "2027").forEach { version ->
            val active = selected == version
            Box(Modifier.border(1.dp, if (active) Red else Color(0xFF454B56), RoundedCornerShape(10.dp)).background(if (active) Red else Color.Transparent, RoundedCornerShape(10.dp)).clickable { onSelect(version) }.padding(horizontal = 17.dp, vertical = 9.dp)) {
                Text(version, color = White, fontSize = 13.sp, fontWeight = if (active) FontWeight.Bold else FontWeight.Medium)
            }
        }
    }
}

@Composable
private fun HomeScreen(
    query: String, onQuery: (String) -> Unit, category: String, onCategory: (String) -> Unit,
    selectedVersion: String, filtered: List<Lesson>, savedCount: Int, completedCount: Int,
    onSelect: (Lesson) -> Unit, onOpenLibrary: () -> Unit, onOpenWorkspace: () -> Unit
) {
    val featured = filtered.firstOrNull { it.command == "LINE" } ?: filtered.firstOrNull()
    LazyColumn(Modifier.fillMaxWidth(), contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 12.dp, bottom = 20.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        item { HeroBanner(selectedVersion) }
        item { SearchBox(query, onQuery) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                StatCard("LESSONS IN VIEW", filtered.size.toString(), "Selected release", Modifier.weight(1f))
                StatCard("YOUR PROGRESS", completedCount.toString() + " DONE", savedCount.toString() + " saved", Modifier.weight(1f))
            }
        }
        item {
            Text("LEARNING CATEGORIES", color = White, fontSize = 13.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 7.dp))
            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    CategoryCard("›_", "Commands", "Command reference", Modifier.weight(1f)) { onCategory("All"); onOpenLibrary() }
                    CategoryCard("🔧", "Tools", "Drawing tools", Modifier.weight(1f)) { onCategory("Draw"); onOpenLibrary() }
                    CategoryCard("⌨", "Shortcuts", "Keys & aliases", Modifier.weight(1f)) { onCategory("Shortcuts"); onOpenLibrary() }
                    CategoryCard("⚙", "Settings", "System variables", Modifier.weight(1f)) { onCategory("Settings"); onOpenLibrary() }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    CategoryCard("▣", "2D Drawing", "Drafting", Modifier.weight(1f)) { onCategory("Draw"); onOpenLibrary() }
                    CategoryCard("◇", "3D Modeling", "3D concepts", Modifier.weight(1f)) { onCategory("3D"); onOpenLibrary() }
                    CategoryCard("▱", "Layers", "Layer control", Modifier.weight(1f)) { onCategory("Layers"); onOpenLibrary() }
                    CategoryCard("▦", "More Topics", "Explore all", Modifier.weight(1f)) { onCategory("All"); onOpenLibrary() }
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth().border(1.dp, Color(0xFF454B56), RoundedCornerShape(15.dp)), colors = CardDefaults.cardColors(containerColor = Color(0xFF11151C)), shape = RoundedCornerShape(15.dp)) {
                Column(Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.width(4.dp).height(22.dp).background(Red, RoundedCornerShape(3.dp)))
                        Spacer(Modifier.width(8.dp))
                        Text("FEATURED LESSONS", color = White, fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.weight(1f))
                        Text("VIEW ALL  →", color = Red, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { onOpenLibrary() })
                    }
                    Spacer(Modifier.height(9.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        CadThumbnail(Modifier.weight(1.1f).height(132.dp))
                        Column(Modifier.weight(1f)) {
                            Text(if (featured == null) "AutoCAD Learning Path" else "The " + featured.command + " Command", color = White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            Text(featured?.purpose ?: "Build your AutoCAD skills from beginner to advanced.", color = Muted, fontSize = 10.sp, lineHeight = 14.sp)
                            listOf("Function & purpose", "Step-by-step guide", "Visual demonstration", "Examples & tips").forEach {
                                Row(Modifier.padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text("●", color = Red, fontSize = 9.sp); Spacer(Modifier.width(5.dp)); Text(it, color = White, fontSize = 9.sp)
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            Button(onClick = { if (featured != null) onSelect(featured) else onOpenLibrary() }, modifier = Modifier.fillMaxWidth().height(37.dp), shape = RoundedCornerShape(22.dp), colors = ButtonDefaults.buttonColors(containerColor = Red), contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)) {
                                Text("▶  START LEARNING", fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("CONTINUE LEARNING", color = White, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.weight(1f))
                Text("VIEW ALL  →", color = Red, fontSize = 10.sp, modifier = Modifier.clickable { onOpenLibrary() })
            }
        }
        items(filtered.take(5)) { lesson -> LessonRow(lesson) { onSelect(lesson) } }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(14.dp)) {
                Column(Modifier.padding(14.dp)) {
                    Text("INTERACTIVE AUTOCAD WORKSPACE", color = Red, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Text("Explore the ribbon, drawing area and command line", color = White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Button(onClick = onOpenWorkspace, colors = ButtonDefaults.buttonColors(containerColor = Red)) { Text("OPEN WORKSPACE") }
                }
            }
        }
    }
}

@Composable
private fun HeroBanner(version: String) {
    Box(Modifier.fillMaxWidth().height(142.dp).clip(RoundedCornerShape(14.dp)).background(Color(0xFF071426)).border(1.dp, Color(0xFF454B56), RoundedCornerShape(14.dp))) {
        Canvas(Modifier.fillMaxSize()) {
            val w = size.width; val h = size.height
            for (x in 0..18) drawLine(Color(0x183C8ACB), Offset(x * w / 18f, 0f), Offset(x * w / 18f, h), 1f)
            for (y in 0..8) drawLine(Color(0x183C8ACB), Offset(0f, y * h / 8f), Offset(w, y * h / 8f), 1f)
            val bx = w * .53f; val by = h * .18f
            drawRect(Color(0xFF142D4A), Offset(bx, by), Size(w * .43f, h * .66f))
            for (r in 0..3) for (c in 0..5) {
                val x = bx + c * w * .071f; val y = by + r * h * .145f
                drawRect(Color(0xFF1D466B), Offset(x, y), Size(w * .058f, h * .115f))
                drawRect(Color(0xFFB6CDE0), Offset(x, y), Size(w * .058f, h * .115f), style = Stroke(1f))
                drawRect(Color(0x44F5A34A), Offset(x + 3, y + 3), Size(w * .047f, h * .095f))
            }
            drawLine(Red, Offset(bx, by), Offset(w * .96f, by), 3f)
            drawLine(Red, Offset(bx, h * .83f), Offset(w * .96f, h * .83f), 3f)
        }
        Column(Modifier.align(Alignment.CenterStart).fillMaxWidth(.61f).padding(start = 16.dp, top = 8.dp, bottom = 8.dp)) {
            Text("YOUR COMPLETE", color = White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("AutoCAD Learning", color = Red, fontSize = 20.sp, fontWeight = FontWeight.Black)
            Text("COMPANION", color = White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text("From Basics to Advanced • " + version + " • 100% Offline", color = White, fontSize = 9.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun CadThumbnail(modifier: Modifier = Modifier) {
    Column(modifier.background(Color(0xFF080D16), RoundedCornerShape(9.dp)).border(1.dp, Color(0xFF454B56), RoundedCornerShape(9.dp)).padding(5.dp)) {
        Row(Modifier.fillMaxWidth().background(Color(0xFF202B3A)).padding(4.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            listOf("Home", "Insert", "Annotate").forEach { Text(it, color = White, fontSize = 6.sp) }
        }
        Canvas(Modifier.weight(1f).fillMaxWidth()) {
            val cell = 16f
            for (x in 0..(size.width / cell).toInt()) drawLine(Color(0x223C75A8), Offset(x * cell, 0f), Offset(x * cell, size.height), .6f)
            for (y in 0..(size.height / cell).toInt()) drawLine(Color(0x223C75A8), Offset(0f, y * cell), Offset(size.width, y * cell), .6f)
            val p = Path().apply {
                moveTo(size.width * .12f, size.height * .18f); lineTo(size.width * .86f, size.height * .18f)
                lineTo(size.width * .86f, size.height * .82f); lineTo(size.width * .12f, size.height * .82f); close()
                moveTo(size.width * .12f, size.height * .48f); lineTo(size.width * .86f, size.height * .48f)
                moveTo(size.width * .45f, size.height * .18f); lineTo(size.width * .45f, size.height * .82f)
                moveTo(size.width * .65f, size.height * .48f); lineTo(size.width * .65f, size.height * .82f)
            }
            drawPath(p, Color(0xFFE3EAF2), style = Stroke(2f))
        }
        Text("Command: _LINE   Specify first point:", color = Color(0xFFE1E8EF), fontSize = 6.sp, modifier = Modifier.fillMaxWidth().background(Color(0xFF252D38)).padding(3.dp))
    }
}

@Composable
private fun SearchBox(value: String, onValue: (String) -> Unit) {
    Row(Modifier.fillMaxWidth().height(48.dp).background(Panel2, RoundedCornerShape(13.dp)).border(1.dp, Color(0xFF454B56), RoundedCornerShape(13.dp)).padding(start = 13.dp), verticalAlignment = Alignment.CenterVertically) {
        Text("⌕", color = Muted, fontSize = 23.sp); Spacer(Modifier.width(9.dp))
        BasicTextField(value = value, onValueChange = onValue, singleLine = true, textStyle = androidx.compose.ui.text.TextStyle(color = White, fontSize = 13.sp), modifier = Modifier.weight(1f), decorationBox = { inner ->
            if (value.isEmpty()) Text("Search tools, commands or tutorials...", color = Muted, fontSize = 11.sp)
            inner()
        })
        Box(Modifier.fillMaxHeight().width(50.dp).background(Red), contentAlignment = Alignment.Center) { Text("⌕", color = White, fontSize = 25.sp, fontWeight = FontWeight.Bold) }
    }
}

@Composable
private fun StatCard(label: String, value: String, note: String, modifier: Modifier) {
    Column(modifier.background(Panel, RoundedCornerShape(12.dp)).padding(13.dp)) {
        Text(label, color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        Text(value, color = White, fontSize = 21.sp, fontWeight = FontWeight.ExtraBold)
        Text(note, color = Muted, fontSize = 10.sp)
    }
}

@Composable
private fun CategoryCard(icon: String, title: String, subtitle: String, modifier: Modifier, onClick: () -> Unit) {
    Column(modifier.height(96.dp).background(Color(0xFF191D24), RoundedCornerShape(11.dp)).border(1.dp, Color(0xFF454B56), RoundedCornerShape(11.dp)).clickable(onClick = onClick).padding(horizontal = 5.dp, vertical = 8.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text(icon, color = Red, fontSize = 20.sp, fontWeight = FontWeight.Black)
        Spacer(Modifier.height(4.dp))
        Text(title, color = White, fontSize = 9.sp, fontWeight = FontWeight.Bold, maxLines = 1)
        Text(subtitle, color = Muted, fontSize = 7.sp, maxLines = 2, lineHeight = 9.sp)
    }
}

@Composable
private fun LessonRow(lesson: Lesson, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).clickable(onClick = onClick).padding(13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(42.dp).background(Panel2, RoundedCornerShape(9.dp)), contentAlignment = Alignment.Center) {
            Text(lesson.alias, color = Red, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(lesson.command, color = White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text(lesson.title, color = Muted, fontSize = 11.sp)
        }
        Text("›", color = Muted, fontSize = 24.sp)
    }
}

@Composable
private fun LibraryScreen(
    query: String, onQuery: (String) -> Unit, category: String, onCategory: (String) -> Unit,
    selectedVersion: String, filtered: List<Lesson>, onSelect: (Lesson) -> Unit
) {
    Column(Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
        Text("COMMAND LIBRARY", color = White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(top = 18.dp))
        Text("Browse lessons for AutoCAD $selectedVersion.", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(13.dp))
        SearchBox(query, onQuery)
        Spacer(Modifier.height(10.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
            listOf("All", "Saved", "Completed", "Draw", "Modify", "Layers", "View", "Annotation", "Settings", "Blocks", "Output", "Files", "Inquiry", "Selection", "Layouts", "3D", "Shortcuts", "Version updates", "Customization", "2D Constraints", "Utilities", "Interface").forEach { item ->
                FilterChip(selected = category == item, onClick = { onCategory(item) }, label = { Text(item) })
            }
        }
        Text("${filtered.size} lessons", color = Muted, fontSize = 11.sp, modifier = Modifier.padding(vertical = 8.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(bottom = 16.dp)) {
            items(filtered) { LessonRow(it) { onSelect(it) } }
        }
    }
}

@Composable
private fun LessonDetail(lesson: Lesson, selectedVersion: String, isBookmarked: Boolean, isCompleted: Boolean, onToggleBookmark: () -> Unit, onToggleCompleted: () -> Unit, onBack: () -> Unit) {
    LazyColumn(
        Modifier.fillMaxSize().padding(horizontal = 18.dp),
        contentPadding = PaddingValues(vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("‹  BACK TO LIBRARY", color = Red, fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.clickable { onBack() })
            Spacer(Modifier.height(12.dp))
            Text(lesson.command, color = White, fontSize = 29.sp, fontWeight = FontWeight.ExtraBold)
            Text("Alias shown: ${lesson.alias}     •     ${lesson.category}", color = Red, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onToggleBookmark, modifier = Modifier.weight(1f)) {
                    Text(if (isBookmarked) "★ SAVED" else "☆ SAVE LESSON", fontSize = 10.sp)
                }
                Button(onClick = onToggleCompleted, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = if (isCompleted) Green else Red)) {
                    Text(if (isCompleted) "✓ COMPLETED" else "MARK COMPLETE", fontSize = 10.sp, color = White)
                }
            }
        }
        item { InfoPanel("WHAT IT DOES", lesson.purpose) }
        item { InfoPanel("ALIASES & SHORTCUTS", "The alias shown here is a learning reference, not a guarantee that every installation uses the same shortcut. Command aliases can be changed in the PGP file or by user profile; ribbon locations and keyboard shortcuts can also differ by platform, workspace and release. Type the full command name if an alias does not work.") }
        item {
            Text("HOW TO USE IT", color = White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            lesson.steps.forEachIndexed { index, step ->
                Row(Modifier.padding(top = 10.dp), verticalAlignment = Alignment.Top) {
                    Box(Modifier.size(25.dp).background(Red, RoundedCornerShape(50)), contentAlignment = Alignment.Center) {
                        Text("${index + 1}", color = White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }
                    Spacer(Modifier.width(10.dp))
                    Text(step, color = White, fontSize = 13.sp, modifier = Modifier.weight(1f))
                }
            }
        }
        item { InfoPanel("WHERE TO FIND IT", lesson.where) }
        item { InfoPanel("WHEN NOT TO USE IT", lesson.avoid) }
        item { InfoPanel("LIMITATIONS", lesson.limitation) }
        item { InfoPanel("IMPORTANT NOTE", lesson.note) }
        item { InfoPanel("TROUBLESHOOTING", lesson.troubleshooting) }
        item { InfoPanel("VERSION COMPATIBILITY", "This lesson is tagged for: ${lesson.versions.joinToString(", ")}. Current filter: $selectedVersion. Confirm the exact product, platform and update level before relying on release-specific behaviour.") }
    }
}

@Composable
private fun InfoPanel(title: String, body: String) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).padding(15.dp)) {
        Text(title, color = Red, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Spacer(Modifier.height(7.dp))
        Text(body, color = White, fontSize = 13.sp, lineHeight = 19.sp)
    }
}

private data class DemoEntity(val type: String, val start: Offset, val end: Offset)

@Composable
private fun WorkspaceScreen(onExit: () -> Unit) {
    val activity = LocalContext.current as? Activity
    DisposableEffect(Unit) {
        val previous = activity?.requestedOrientation ?: ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        onDispose { activity?.requestedOrientation = previous }
    }
    var ribbon by remember { mutableStateOf("Home") }
    var tool by remember { mutableStateOf("LINE") }
    var grid by remember { mutableStateOf(true) }
    var snap by remember { mutableStateOf(false) }
    var ortho by remember { mutableStateOf(false) }
    var osnap by remember { mutableStateOf(true) }
    var properties by remember { mutableStateOf(true) }
    var command by remember { mutableStateOf("") }
    var prompt by remember { mutableStateOf("Type a command or choose a ribbon tool.") }
    var zoom by remember { mutableFloatStateOf(1f) }
    var pan by remember { mutableStateOf(Offset.Zero) }
    var shapes by remember { mutableStateOf(listOf<DemoEntity>()) }
    var saveDialog by remember { mutableStateOf(false) }
    val keyboard = LocalSoftwareKeyboardController.current
    val tools = when (ribbon) {
        "Insert" -> listOf("INSERT","BLOCK","XREF","PDFIMPORT","ATTACH","WBLOCK")
        "Annotate" -> listOf("DIM","MTEXT","HATCH","MLEADER","TABLE","CENTERLINE")
        "View" -> listOf("ZOOM","PAN","3DORBIT","REGEN","UCS","VIEW")
        "Manage" -> listOf("LAYER","PROPERTIES","UNITS","OPTIONS","OPEN","SAVE")
        else -> listOf("LINE","PLINE","CIRCLE","RECTANG","ARC","MOVE","COPY","ROTATE","OFFSET","TRIM","ERASE")
    }
    fun execute(raw: String) {
        val cmd = raw.trim().uppercase().substringBefore(" ")
        command = ""; keyboard?.hide()
        when (cmd) {
            "L","LINE" -> { tool="LINE"; prompt="LINE — drag to specify start and end points." }
            "C","CIRCLE" -> { tool="CIRCLE"; prompt="CIRCLE — drag from centre to radius." }
            "REC","RECTANG","RECTANGLE" -> { tool="RECTANG"; prompt="RECTANG — drag opposite corners." }
            "PL","PLINE","POLYLINE" -> { tool="PLINE"; prompt="PLINE — drag a segment in this practice demo." }
            "M","MOVE" -> { tool="MOVE"; prompt="MOVE — drag to move the last object." }
            "CO","COPY" -> { tool="COPY"; prompt="COPY — drag to duplicate the last object." }
            "E","ERASE","DELETE" -> { tool="ERASE"; shapes=shapes.dropLast(1); prompt="ERASE — last practice object erased." }
            "Z","ZOOM" -> { tool="ZOOM"; zoom=(zoom*1.25f).coerceAtMost(4f); prompt="ZOOM — use + / − or Extents." }
            "P","PAN" -> { tool="PAN"; prompt="PAN — drag the canvas to move the view." }
            "RO","ROTATE" -> { tool="ROTATE"; prompt="ROTATE — drag to preview rotation." }
            "O","OFFSET" -> { tool="OFFSET"; prompt="OFFSET — choose an object for offset preview." }
            "TR","TRIM" -> { tool="TRIM"; prompt="TRIM — tap to remove the last practice object." }
            "LA","LAYER" -> { ribbon="Manage"; prompt="Layer Properties Manager — learning simulation." }
            "PR","PROPERTIES" -> { properties=!properties; prompt="Properties palette toggled." }
            "U","UNDO" -> { shapes=shapes.dropLast(1); prompt="UNDO — last practice action reversed." }
            "REDO" -> prompt="REDO — redo history is not included in this demo."
            "N","NEW" -> { shapes=emptyList(); prompt="NEW — blank practice drawing." }
            "S","SAVE","QSAVE" -> { saveDialog=true; prompt="SAVE — practice workflow only; no file is written." }
            "OPEN" -> prompt="OPEN — sample file browser preview; no DWG is loaded."
            "H","HATCH" -> { tool="HATCH"; prompt="HATCH — hatch preview selected." }
            "DIM" -> { tool="DIM"; prompt="DIM — dimension preview selected." }
            "HELP","F1" -> prompt="Try LINE, CIRCLE, RECTANG, MOVE, COPY, ERASE, ZOOM, PAN, NEW or SAVE."
            else -> prompt="Unknown demo command: " + cmd + " — type HELP for commands."
        }
    }
    if (saveDialog) AlertDialog(
        onDismissRequest={saveDialog=false},
        title={Text("Save drawing")},
        text={Text("This is a learning simulator. You can practise the Save workflow, but no DWG/DXF file will be created or stored.")},
        confirmButton={TextButton(onClick={saveDialog=false}){Text("OK")}},
        dismissButton={TextButton(onClick={saveDialog=false}){Text("CANCEL")}}
    )

    Column(Modifier.fillMaxSize().background(Color(0xFF20252B)).padding(3.dp)) {
        Row(Modifier.fillMaxWidth().height(34.dp).background(Color(0xFF15191E)), verticalAlignment=Alignment.CenterVertically) {
            Text("A",color=Red,fontSize=25.sp,fontWeight=FontWeight.Black,modifier=Modifier.padding(horizontal=10.dp))
            Text("AutoCAD",color=White,fontSize=14.sp,fontWeight=FontWeight.Bold)
            Text("  •  PRACTICE DRAWING",color=Muted,fontSize=8.sp,modifier=Modifier.weight(1f))
            TextButton(onClick=onExit){Text("✕ EXIT",color=Red,fontSize=10.sp)}
        }
        Row(Modifier.fillMaxWidth().height(27.dp).background(Color(0xFF292F36)),verticalAlignment=Alignment.CenterVertically) {
            listOf("File","Edit","View","Insert","Format","Tools","Draw","Dimension","Modify","Window","Help").forEach { menu ->
                Text(menu,color=White,fontSize=8.sp,modifier=Modifier.clickable {
                    when(menu){"File"->ribbon="Manage";"View"->ribbon="View";"Insert"->ribbon="Insert";"Draw"->ribbon="Home";"Dimension"->ribbon="Annotate"}
                }.padding(horizontal=5.dp,vertical=5.dp))
            }
        }
        Row(Modifier.fillMaxWidth().background(Color(0xFF353B43)).padding(horizontal=10.dp,vertical=5.dp),horizontalArrangement=Arrangement.spacedBy(18.dp)) {
            listOf("Home","Insert","Annotate","View","Manage").forEach { tab ->
                Text(tab.uppercase(),color=if(ribbon==tab)Red else White,fontSize=9.sp,fontWeight=FontWeight.Bold,modifier=Modifier.clickable{ribbon=tab})
            }
        }
        Row(Modifier.fillMaxWidth().height(46.dp).background(Color(0xFF252A31)).horizontalScroll(rememberScrollState()).padding(4.dp),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
            tools.forEach { item ->
                Column(Modifier.width(52.dp).fillMaxHeight().clip(RoundedCornerShape(4.dp)).background(if(tool==item)Red else Color.Transparent).clickable {
                    when(item) {
                        "SAVE"->saveDialog=true
                        "OPEN"->prompt="OPEN — sample file browser preview."
                        "PROPERTIES"->properties=!properties
                        "ZOOM"->{tool=item;zoom=(zoom*1.2f).coerceAtMost(4f)}
                        else->{tool=item;prompt=item+" — use the practice drawing area."}
                    }
                }.padding(2.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center) {
                    Text(when(item){"LINE"->"╱";"CIRCLE"->"◯";"RECTANG"->"□";"MOVE"->"✥";"COPY"->"▣";"ERASE"->"⌫";"ZOOM"->"⌕";"PAN"->"✋";"SAVE"->"▣";else->"◇"},color=White,fontSize=16.sp)
                    Text(item,color=if(tool==item)White else Muted,fontSize=7.sp,maxLines=1)
                }
            }
        }
        Row(Modifier.weight(1f).fillMaxWidth()) {
            Column(Modifier.weight(1f).fillMaxHeight()) {
                Canvas(Modifier.weight(1f).fillMaxWidth().background(Color(0xFF101820))
                    .pointerInput(tool,zoom,pan) {
                        detectTapGestures {
                            when(tool) {
                                "ERASE","TRIM"->{shapes=shapes.dropLast(1);prompt=tool+" — last practice object removed."}
                                "HATCH"->prompt="HATCH — enclosed area preview selected."
                                "DIM"->prompt="DIM — dimension preview selected."
                            }
                        }
                    }
                    .pointerInput(tool,zoom,pan) {
                        var start=Offset.Zero; var last=Offset.Zero
                        detectDragGestures(onDragStart={start=it;last=it},onDrag={change,_->change.consume();last=change.position},onDragEnd={
                            val p1=Offset((start.x-pan.x)/zoom,(start.y-pan.y)/zoom)
                            val p2=Offset((last.x-pan.x)/zoom,(last.y-pan.y)/zoom)
                            when(tool) {
                                "PAN"->{pan=pan+(last-start);prompt="PAN — view moved."}
                                "LINE","PLINE","RECTANG","CIRCLE","ARC"->{shapes=shapes+DemoEntity(if(tool=="PLINE")"LINE" else tool,p1,p2);prompt=tool+" — object drawn on practice canvas."}
                                "MOVE"->{if(shapes.isNotEmpty())shapes=shapes.dropLast(1)+shapes.last().let{it.copy(start=it.start+(p2-p1),end=it.end+(p2-p1))};prompt="MOVE — last object moved."}
                                "COPY"->{if(shapes.isNotEmpty())shapes=shapes+shapes.last().let{it.copy(start=it.start+(p2-p1),end=it.end+(p2-p1))};prompt="COPY — practice copy created."}
                                "ROTATE"->prompt="ROTATE — preview completed."
                                "OFFSET"->prompt="OFFSET — preview completed."
                                "ZOOM"->{zoom=(zoom*1.2f).coerceAtMost(4f);prompt="ZOOM — magnification changed."}
                            }
                        })
                    }) {
                    drawRect(Color(0xFF101820),Offset.Zero,size)
                    if(grid){val step=28f*zoom;var x=pan.x%step;while(x<size.width){drawLine(Color(0xFF293744),Offset(x,0f),Offset(x,size.height),.7f);x+=step};var y=pan.y%step;while(y<size.height){drawLine(Color(0xFF293744),Offset(0f,y),Offset(size.width,y),.7f);y+=step}}
                    withTransform({translate(pan.x,pan.y);scale(zoom,zoom,Offset.Zero)}) {
                        shapes.forEach { item ->
                            when(item.type) {
                                "LINE"->drawLine(Color(0xFFE8ECEF),item.start,item.end,2f)
                                "RECTANG"->drawRect(Color(0xFFE8ECEF),Offset(minOf(item.start.x,item.end.x),minOf(item.start.y,item.end.y)),Size(kotlin.math.abs(item.end.x-item.start.x),kotlin.math.abs(item.end.y-item.start.y)),style=Stroke(2f))
                                "CIRCLE"->drawCircle(Color(0xFFE8ECEF),(item.end-item.start).getDistance(),item.start,style=Stroke(2f))
                                "ARC"->drawLine(Color(0xFFE8ECEF),item.start,item.end,2f)
                            }
                        }
                    }
                    drawLine(Red,Offset(20f,size.height-22f),Offset(53f,size.height-22f),3f)
                    drawLine(Green,Offset(20f,size.height-22f),Offset(20f,size.height-55f),3f)
                }
                Row(Modifier.fillMaxWidth().height(27.dp).background(Color(0xFF30363E)),horizontalArrangement=Arrangement.SpaceEvenly,verticalAlignment=Alignment.CenterVertically) {
                    listOf("GRID" to grid,"SNAP" to snap,"ORTHO" to ortho,"OSNAP" to osnap).forEach{(name,on)->
                        Text(name,color=if(on)Green else Muted,fontSize=8.sp,fontWeight=FontWeight.Bold,modifier=Modifier.clickable{when(name){"GRID"->grid=!grid;"SNAP"->snap=!snap;"ORTHO"->ortho=!ortho;"OSNAP"->osnap=!osnap}}.padding(4.dp))
                    }
                    Text("MODEL",color=White,fontSize=8.sp)
                }
                Row(Modifier.fillMaxWidth().height(32.dp).background(Color(0xFF15191E)),verticalAlignment=Alignment.CenterVertically) {
                    Text("Command:",color=Green,fontSize=9.sp,modifier=Modifier.padding(start=7.dp))
                    BasicTextField(command,{command=it},Modifier.weight(1f).padding(horizontal=7.dp),singleLine=true,textStyle=androidx.compose.ui.text.TextStyle(color=White,fontSize=10.sp),keyboardOptions=KeyboardOptions(imeAction=ImeAction.Done),keyboardActions=KeyboardActions(onDone={execute(command)}),decorationBox={inner->if(command.isEmpty())Text(prompt,color=Muted,fontSize=9.sp,maxLines=1);inner()})
                    TextButton(onClick={execute(command)}){Text("ENTER",color=Red,fontSize=8.sp)}
                }
            }
            if(properties) Column(Modifier.width(138.dp).fillMaxHeight().background(Color(0xFF252A31)).padding(8.dp)) {
                Row(verticalAlignment=Alignment.CenterVertically){Text("PROPERTIES",color=Red,fontSize=9.sp,fontWeight=FontWeight.Bold,modifier=Modifier.weight(1f));Text("×",color=White,modifier=Modifier.clickable{properties=false})}
                listOf("General","Colour","ByLayer","Layer","0","Linetype","Continuous","Lineweight","Default","Practice objects: "+shapes.size).forEach{Text(it,color=if(it=="General")White else Muted,fontSize=8.sp,modifier=Modifier.padding(top=10.dp))}
            }
        }
        Row(Modifier.fillMaxWidth().height(28.dp).background(Color(0xFF15191E)),verticalAlignment=Alignment.CenterVertically) {
            Text("MODEL",color=White,fontSize=8.sp,modifier=Modifier.padding(horizontal=12.dp))
            Text("LAYOUT1",color=Muted,fontSize=8.sp,modifier=Modifier.padding(horizontal=10.dp))
            Spacer(Modifier.weight(1f))
            TextButton(onClick={zoom=(zoom*1.2f).coerceAtMost(4f)}){Text("+",color=White)}
            TextButton(onClick={zoom=(zoom/1.2f).coerceAtLeast(.25f)}){Text("−",color=White)}
            TextButton(onClick={zoom=1f;pan=Offset.Zero}){Text("EXTENTS",color=White,fontSize=8.sp)}
            Text("PRACTICE ONLY — NO DWG FILE",color=Green,fontSize=8.sp,modifier=Modifier.padding(horizontal=8.dp))
        }
    }
}

@Composable
private fun CadPreview(modifier: Modifier = Modifier, showGrid: Boolean = true, activeTool: String = "LINE") {
    Canvas(modifier.background(Color(0xFF171C20))) {
        if (showGrid) {
            val step = 34.dp.toPx()
            var x = 0f
            while (x < size.width) {
                drawLine(Color(0xFF293239), Offset(x, 0f), Offset(x, size.height), 1f)
                x += step
            }
            var y = 0f
            while (y < size.height) {
                drawLine(Color(0xFF293239), Offset(0f, y), Offset(size.width, y), 1f)
                y += step
            }
        }
        val cx = size.width * .5f
        val cy = size.height * .48f
        val w = size.width * .48f
        val h = size.height * .34f
        val stroke = 2.dp.toPx()
        val white = Color(0xFFE2E5E7)
        when (activeTool) {
            "LINE" -> {
                val path = Path().apply {
                    moveTo(cx - w * .42f, cy + h * .35f)
                    lineTo(cx - w * .12f, cy - h * .38f)
                    lineTo(cx + w * .12f, cy + h * .18f)
                    lineTo(cx + w * .42f, cy - h * .32f)
                }
                drawPath(path, white, style = Stroke(stroke))
                drawCircle(Red, 4.dp.toPx(), Offset(cx - w * .42f, cy + h * .35f))
                drawCircle(Green, 4.dp.toPx(), Offset(cx + w * .42f, cy - h * .32f))
            }
            "CIRCLE" -> {
                drawCircle(white, minOf(w, h) * .48f, Offset(cx, cy), style = Stroke(stroke))
                drawLine(Red, Offset(cx - 8.dp.toPx(), cy), Offset(cx + 8.dp.toPx(), cy), stroke)
                drawLine(Red, Offset(cx, cy - 8.dp.toPx()), Offset(cx, cy + 8.dp.toPx()), stroke)
            }
            "RECTANG" -> drawRect(white, Offset(cx - w * .45f, cy - h * .45f), Size(w * .9f, h * .9f), style = Stroke(stroke))
            "OFFSET" -> {
                drawRect(white, Offset(cx - w * .38f, cy - h * .42f), Size(w * .76f, h * .84f), style = Stroke(stroke))
                drawRect(Green, Offset(cx - w * .25f, cy - h * .29f), Size(w * .5f, h * .58f), style = Stroke(stroke))
            }
            "MOVE" -> {
                drawRect(white, Offset(cx - w * .35f, cy - h * .25f), Size(w * .42f, h * .5f), style = Stroke(stroke))
                drawRect(Green, Offset(cx + w * .02f, cy - h * .25f), Size(w * .42f, h * .5f), style = Stroke(stroke))
                drawLine(Red, Offset(cx - w * .05f, cy), Offset(cx + w * .05f, cy), stroke)
                drawLine(Red, Offset(cx + w * .05f, cy), Offset(cx + w * .01f, cy - 5.dp.toPx()), stroke)
                drawLine(Red, Offset(cx + w * .05f, cy), Offset(cx + w * .01f, cy + 5.dp.toPx()), stroke)
            }
            "DIM" -> {
                drawRect(white, Offset(cx - w * .38f, cy - h * .28f), Size(w * .76f, h * .56f), style = Stroke(stroke))
                val dy = cy + h * .52f
                drawLine(Green, Offset(cx - w * .38f, dy), Offset(cx + w * .38f, dy), stroke)
                drawLine(Green, Offset(cx - w * .38f, dy), Offset(cx - w * .31f, dy - 4.dp.toPx()), stroke)
                drawLine(Green, Offset(cx - w * .38f, dy), Offset(cx - w * .31f, dy + 4.dp.toPx()), stroke)
                drawLine(Green, Offset(cx + w * .38f, dy), Offset(cx + w * .31f, dy - 4.dp.toPx()), stroke)
                drawLine(Green, Offset(cx + w * .38f, dy), Offset(cx + w * .31f, dy + 4.dp.toPx()), stroke)
            }
            "HATCH" -> {
                val left = cx - w * .4f
                val top = cy - h * .4f
                val boxW = w * .8f
                val boxH = h * .8f
                drawRect(white, Offset(left, top), Size(boxW, boxH), style = Stroke(stroke))
                for (i in 0..8) {
                    val offset = i * boxW / 8f
                    drawLine(Red, Offset(left + offset, top + boxH), Offset((left + offset + boxH).coerceAtMost(left + boxW), top + (boxH - offset).coerceAtLeast(top)), 1.dp.toPx())
                }
            }
            "3DORBIT" -> {
                val top = Offset(cx, cy - h * .45f)
                val left = Offset(cx - w * .34f, cy - h * .2f)
                val right = Offset(cx + w * .34f, cy - h * .2f)
                val mid = Offset(cx, cy + h * .05f)
                val lowLeft = Offset(cx - w * .34f, cy + h * .3f)
                val lowRight = Offset(cx + w * .34f, cy + h * .3f)
                drawLine(white, top, left, stroke); drawLine(white, top, right, stroke)
                drawLine(white, left, mid, stroke); drawLine(white, right, mid, stroke)
                drawLine(white, left, lowLeft, stroke); drawLine(white, right, lowRight, stroke)
                drawLine(white, mid, Offset(cx, cy + h * .55f), stroke)
                drawLine(white, lowLeft, Offset(cx, cy + h * .55f), stroke)
                drawLine(white, lowRight, Offset(cx, cy + h * .55f), stroke)
                drawLine(Green, Offset(cx - w * .42f, cy + h * .48f), Offset(cx + w * .42f, cy + h * .48f), 1.dp.toPx())
            }
            else -> {
                drawRect(white, Offset(cx - w / 2, cy - h / 2), Size(w, h), style = Stroke(stroke))
                drawLine(white, Offset(cx - w / 2, cy), Offset(cx + w / 2, cy), 1.5.dp.toPx())
                drawLine(white, Offset(cx, cy - h / 2), Offset(cx, cy + h / 2), 1.5.dp.toPx())
                drawCircle(Color(0xFF62B9E8), size.minDimension * .10f, Offset(cx, cy), style = Stroke(1.5.dp.toPx()))
            }
        }
        drawLine(Red, Offset(22f, size.height - 28f), Offset(62f, size.height - 28f), 2.dp.toPx(), cap = StrokeCap.Round)
        drawLine(Green, Offset(22f, size.height - 28f), Offset(22f, size.height - 68f), 2.dp.toPx(), cap = StrokeCap.Round)
    }
}

@Composable
private fun SettingsScreen(selectedVersion: String) {
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("APP SETTINGS", color = White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
        InfoPanel("OFFLINE MODE", "All lessons in this app are designed to be stored on your device. No internet connection is required to read the bundled learning content.")
        InfoPanel("AUTOCAD VERSION", "Selected learning path: $selectedVersion. Choose a release from the selector above. Release-specific feature lessons are separated from shared command fundamentals.")
        InfoPanel("LEARNING CONTENT", "Text lessons and vector illustrations only. No video lessons and no live CAD editing.")
        InfoPanel("YOUR LEARNING PROGRESS", "Saved lessons and completed lessons are stored locally on this device. Bookmarks: ${readLessonSet(androidx.compose.ui.platform.LocalContext.current, BOOKMARKS_KEY).size}. Completed: ${readLessonSet(androidx.compose.ui.platform.LocalContext.current, COMPLETED_KEY).size}. No account or cloud sync is used.")
        InfoPanel("APP VERSION", "Early development build 0.1.0")
    }
}

@Composable
private fun BottomBar(current: String, onSelect: (String) -> Unit) {
    val items = listOf(Triple("Home", "⌂", "Home"), Triple("Library", "▤", "My Learning"), Triple("Favorites", "★", "Favorites"), Triple("History", "◷", "History"), Triple("Settings", "▦", "About"))
    Row(Modifier.fillMaxWidth().background(Color(0xFF11151C)).navigationBarsPadding().padding(top = 7.dp, bottom = 5.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
        items.forEach { (tab, glyph, label) ->
            Column(Modifier.weight(1f).clickable { onSelect(tab) }.padding(vertical = 3.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(glyph, color = if (current == tab) Red else Muted, fontSize = 21.sp)
                Text(label, color = if (current == tab) White else Muted, fontSize = 8.sp, maxLines = 1)
                Spacer(Modifier.height(3.dp))
                Box(Modifier.width(34.dp).height(2.dp).background(if (current == tab) Red else Color.Transparent, RoundedCornerShape(2.dp)))
            }
        }
    }
}

