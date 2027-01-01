package com.deos.droidnix.ui

import android.content.Context
import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Architecture
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.DesktopWindows
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Memory
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Terminal
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deos.droidnix.R
import com.deos.droidnix.core.DistroCommands
import com.deos.droidnix.core.NativeInfo
import com.deos.droidnix.core.TermuxCommandBridge
import com.deos.droidnix.model.DistroCatalog
import com.deos.droidnix.model.LinuxDistro
import com.deos.droidnix.ui.components.GlassCard
import com.deos.droidnix.ui.decoration.AnimatedBackdrop
import com.deos.droidnix.ui.theme.Cyan
import com.deos.droidnix.ui.theme.Muted
import com.deos.droidnix.ui.theme.TextMain
import com.deos.droidnix.ui.theme.Violet

private enum class Tab(val label: String) { HOME("Home"), DISTROS("Distros"), DESKTOP("Desktop"), SETTINGS("Settings") }

@Composable
fun DroidNixApp() {
    var tab by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf(DistroCatalog.all.first()) }
    val context = LocalContext.current
    AnimatedBackdrop {
        Column(Modifier.fillMaxSize()) {
            AnimatedContent(modifier = Modifier.weight(1f), targetState = Tab.entries[tab], transitionSpec = { fadeIn() togetherWith fadeOut() }, label = "screen") { page ->
                when (page) {
                    Tab.HOME -> HomeScreen(selected, onInstall = { runTermux(context, DistroCommands.install(selected.id)) }, onStart = { runTermux(context, DistroCommands.start(selected.id)) }, onDoctor = { runTermux(context, DistroCommands.doctor()) }, onDistros = { tab = 1 })
                    Tab.DISTROS -> DistroScreen(selected, onSelect = { selected = it }, onInstall = { runTermux(context, DistroCommands.install(selected.id)) })
                    Tab.DESKTOP -> DesktopScreen(selected, onInstall = { runTermux(context, desktopInstallCommand(selected.id)) }, onStart = { runTermux(context, desktopStartCommand(selected.id)) })
                    Tab.SETTINGS -> SettingsScreen(context)
                }
            }
            NavigationBar(containerColor = Color(0xEE0D1321), tonalElevation = 0.dp) {
                Tab.entries.forEachIndexed { index, item ->
                    val icon = when (item) {
                        Tab.HOME -> Icons.Outlined.Dashboard
                        Tab.DISTROS -> Icons.Outlined.Architecture
                        Tab.DESKTOP -> Icons.Outlined.DesktopWindows
                        Tab.SETTINGS -> Icons.Outlined.Settings
                    }
                    NavigationBarItem(selected = tab == index, onClick = { tab = index }, icon = { Icon(icon, null) }, label = { Text(item.label, fontSize = 10.sp) })
                }
            }
        }
    }
}

private fun runTermux(context: Context, command: String) {
    try {
        TermuxCommandBridge.run(context, command)
        Toast.makeText(context, "Command sent to Termux", Toast.LENGTH_SHORT).show()
    } catch (error: Exception) {
        Toast.makeText(context, error.message ?: "Could not start Termux command", Toast.LENGTH_LONG).show()
    }
}

@Composable
private fun PageFrame(title: String, subtitle: String, content: @Composable () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp).padding(top = 44.dp, bottom = 10.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, color = TextMain, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Muted, fontSize = 13.sp)
        }
        content()
    }
}

@Composable
private fun HomeScreen(selected: LinuxDistro, onInstall: () -> Unit, onStart: () -> Unit, onDoctor: () -> Unit, onDistros: () -> Unit) {
    PageFrame("Linux, without limits.", "A Linux workspace for your Android device.") {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 16.dp)) {
            item {
                GlassCard(Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("DROIDNIX / CONTROL CENTER", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                            Text("Your pocket\nLinux machine.", color = TextMain, fontSize = 25.sp, lineHeight = 30.sp, fontWeight = FontWeight.Bold)
                            Text("Install a distro, set up a desktop, and launch a terminal.", color = Muted, fontSize = 12.sp)
                        }
                        Image(painterResource(R.drawable.ic_droidnix), null, Modifier.size(88.dp))
                    }
                    Spacer(Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(onClick = onInstall, modifier = Modifier.weight(1f).height(48.dp), shape = RoundedCornerShape(15.dp), colors = ButtonDefaults.buttonColors(containerColor = Violet)) {
                            Icon(Icons.Outlined.CloudDownload, null); Spacer(Modifier.width(7.dp)); Text("Install ${selected.name}", fontWeight = FontWeight.SemiBold)
                        }
                        OutlinedButton(onClick = onDistros, modifier = Modifier.height(48.dp), shape = RoundedCornerShape(15.dp)) { Text("Explore") }
                    }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard("ARCHITECTURE", architectureLabel(), Icons.Outlined.Memory, Modifier.weight(1f))
                    StatCard("RUNTIME", "PRoot", Icons.Outlined.Terminal, Modifier.weight(1f))
                }
            }
            item {
                GlassCard(Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("SELECTED ENVIRONMENT", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                            Text(selected.name, color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            Text("${selected.version}  ·  ${selected.description}", color = Muted, fontSize = 11.sp)
                        }
                        Box(Modifier.clip(CircleShape).background(Color(selected.accent).copy(alpha = .16f)).padding(12.dp)) { Icon(Icons.Outlined.CheckCircle, null, tint = Color(selected.accent)) }
                    }
                    Spacer(Modifier.height(15.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ActionPill("Launch shell", Icons.Outlined.PlayArrow, Modifier.weight(1f), onStart)
                        ActionPill("Device check", Icons.Outlined.Tune, Modifier.weight(1f), onDoctor)
                    }
                }
            }
            item {
                GlassCard(Modifier.fillMaxWidth()) {
                    Text("QUICK START", color = TextMain, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(Modifier.height(8.dp))
                    StepLine("01", "Prepare Termux", "Install the PRoot runtime")
                    StepLine("02", "Choose a distro", "Debian, Ubuntu, Alpine or Arch")
                    StepLine("03", "Build your workspace", "Add XFCE and launch with Termux:X11")
                }
            }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier) {
    GlassCard(modifier) {
        Icon(icon, null, tint = Cyan, modifier = Modifier.size(19.dp))
        Spacer(Modifier.height(10.dp))
        Text(label, color = Muted, fontSize = 9.sp, letterSpacing = 1.sp, fontWeight = FontWeight.Bold)
        Text(value, color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ActionPill(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Surface(modifier = modifier.clip(RoundedCornerShape(14.dp)).clickable(onClick = onClick), color = Color(0xFF242E49), shape = RoundedCornerShape(14.dp)) {
        Row(Modifier.padding(vertical = 12.dp, horizontal = 10.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            Icon(icon, null, tint = Cyan, modifier = Modifier.size(17.dp)); Spacer(Modifier.width(7.dp)); Text(label, color = TextMain, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun StepLine(number: String, title: String, detail: String) {
    Row(Modifier.fillMaxWidth().padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(number, color = Violet, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) { Text(title, color = TextMain, fontSize = 13.sp, fontWeight = FontWeight.SemiBold); Text(detail, color = Muted, fontSize = 11.sp) }
    }
}

@Composable
private fun DistroScreen(selected: LinuxDistro, onSelect: (LinuxDistro) -> Unit, onInstall: () -> Unit) {
    PageFrame("Distributions", "Pick the Linux environment that fits your workflow.") {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 18.dp)) {
            items(DistroCatalog.all) { distro ->
                val isSelected = distro.id == selected.id
                GlassCard(Modifier.fillMaxWidth().clickable { onSelect(distro) }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(48.dp).clip(RoundedCornerShape(15.dp)).background(Color(distro.accent).copy(alpha = .16f)), contentAlignment = Alignment.Center) {
                            Text(distro.name.take(1), color = Color(distro.accent), fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.width(13.dp))
                        Column(Modifier.weight(1f)) {
                            Text(distro.name, color = TextMain, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("${distro.version}  ·  ${distro.description}", color = Muted, fontSize = 11.sp)
                        }
                        if (isSelected) Icon(Icons.Outlined.CheckCircle, null, tint = Cyan)
                    }
                    if (isSelected) Text("SELECTED", color = Cyan, fontSize = 9.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
                }
            }
            item { Button(onClick = onInstall, modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Violet)) { Icon(Icons.Outlined.CloudDownload, null); Spacer(Modifier.width(8.dp)); Text("Install ${selected.name}") } }
        }
    }
}

@Composable
private fun DesktopScreen(selected: LinuxDistro, onInstall: () -> Unit, onStart: () -> Unit) {
    PageFrame("Desktop workspace", "XFCE desktop over Termux:X11.") {
        GlassCard(Modifier.fillMaxWidth()) {
            Box(Modifier.fillMaxWidth().height(128.dp).clip(RoundedCornerShape(20.dp)).background(Brush.linearGradient(listOf(Color(0xFF25205B), Color(0xFF132A45), Color(0xFF123B3B)))), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) { Icon(Icons.Outlined.DesktopWindows, null, tint = Color.White, modifier = Modifier.size(42.dp)); Text("XFCE  ·  X11", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold); Text("A lightweight desktop session", color = Color.White.copy(alpha = .7f), fontSize = 11.sp) }
            }
            Spacer(Modifier.height(16.dp))
            Text("Target: ${selected.name}", color = TextMain, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            Text("This setup installs XFCE packages inside the selected root filesystem.", color = Muted, fontSize = 12.sp)
            Spacer(Modifier.height(14.dp))
            Button(onClick = onInstall, modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(15.dp), colors = ButtonDefaults.buttonColors(containerColor = Violet)) { Text("Install XFCE") }
            OutlinedButton(onClick = onStart, modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(15.dp)) { Text("Launch desktop") }
        }
        GlassCard(Modifier.fillMaxWidth()) {
            Text("REQUIREMENTS", color = TextMain, fontWeight = FontWeight.Bold)
            Text("• Termux + PRoot-Distro\n• Termux:X11 Android app\n• x11-repo and termux-x11-nightly packages\n• Enough free storage for the distro and desktop", color = Muted, fontSize = 12.sp, lineHeight = 20.sp)
        }
    }
}

@Composable
private fun SettingsScreen(context: Context) {
    PageFrame("Settings & diagnostics", "Runtime details and integration requirements.") {
        GlassCard(Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Outlined.Info, null, tint = Cyan); Spacer(Modifier.width(9.dp)); Text("DEVICE INFORMATION", color = TextMain, fontWeight = FontWeight.Bold) }
            Spacer(Modifier.height(12.dp))
            InfoRow("Android", android.os.Build.VERSION.RELEASE ?: "Unknown")
            InfoRow("Supported ABIs", android.os.Build.SUPPORTED_ABIS.joinToString())
            InfoRow("Native uname", architectureLabel())
            InfoRow("Termux", if (TermuxCommandBridge.isTermuxInstalled(context)) "Detected" else "Not detected")
        }
        GlassCard(Modifier.fillMaxWidth()) {
            Text("TERMUX CONNECTION", color = TextMain, fontWeight = FontWeight.Bold)
            Text("Enable allow-external-apps=true in ~/.termux/termux.properties, restart Termux, then grant DroidNix the 'Run commands in Termux environment' permission in Android app settings.", color = Muted, fontSize = 12.sp, lineHeight = 19.sp)
            Spacer(Modifier.height(12.dp))
            Button(onClick = { runTermux(context, DistroCommands.bootstrap()) }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Violet)) { Text("Prepare Termux runtime") }
        }
        GlassCard(Modifier.fillMaxWidth()) {
            Text("ABOUT DROIDNIX", color = TextMain, fontWeight = FontWeight.Bold)
            Text("An independent Android frontend for Termux + PRoot-Distro. Not affiliated with Andronix, Termux or any Linux distribution.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 5.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Muted, fontSize = 12.sp)
        Text(value, color = TextMain, fontSize = 12.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f, fill = false))
    }
}

private fun architectureLabel(): String = try { NativeInfo.cpuAbi() } catch (_: Throwable) { android.os.Build.SUPPORTED_ABIS.firstOrNull() ?: "unknown" }

private fun desktopInstallCommand(id: String): String = "pkg install -y proot-distro && proot-distro login $id -- /bin/sh -lc 'if command -v apt-get >/dev/null 2>&1; then export DEBIAN_FRONTEND=noninteractive; apt-get update && apt-get install -y xfce4 dbus-x11; elif command -v apk >/dev/null 2>&1; then apk update && apk add xfce4 dbus; elif command -v pacman >/dev/null 2>&1; then pacman -Sy --noconfirm xfce4 dbus; else echo Unsupported package manager; exit 1; fi'"

private fun desktopStartCommand(id: String): String = "am start --user 0 -n com.termux.x11/com.termux.x11.MainActivity >/dev/null 2>&1 || true; proot-distro login $id --shared-tmp --shared-x11 -- /bin/sh -lc 'export DISPLAY=:0; startxfce4'"
