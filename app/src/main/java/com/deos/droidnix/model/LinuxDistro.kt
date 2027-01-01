package com.deos.droidnix.model

data class LinuxDistro(
    val id: String,
    val name: String,
    val version: String,
    val description: String,
    val accent: Long,
    val badge: String
)

object DistroCatalog {
    val all = listOf(
        LinuxDistro("debian", "Debian", "Stable", "A dependable base for development and servers.", 0xFFEA6B67, "STABLE"),
        LinuxDistro("ubuntu", "Ubuntu", "LTS", "A friendly general-purpose Linux environment.", 0xFFE58A52, "POPULAR"),
        LinuxDistro("alpine", "Alpine", "Minimal", "A compact system for lightweight workloads.", 0xFF5B9CF6, "LIGHT"),
        LinuxDistro("archlinux", "Arch Linux", "Rolling", "A flexible environment for hands-on users.", 0xFF60B5A6, "ADVANCED")
    )
}
