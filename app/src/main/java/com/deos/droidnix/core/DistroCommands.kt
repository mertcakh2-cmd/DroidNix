package com.deos.droidnix.core

import com.deos.droidnix.model.DistroCatalog

object DistroCommands {
    private val allowed = DistroCatalog.all.map { it.id }.toSet()
    private val images = mapOf(
        "debian" to "debian:stable",
        "ubuntu" to "ubuntu:24.04",
        "alpine" to "alpine:latest",
        "archlinux" to "archlinux/archlinux"
    )

    fun bootstrap(): String = "pkg update -y && pkg install -y proot-distro"

    fun install(id: String): String {
        require(id in allowed) { "Unsupported distribution: $id" }
        val image = images.getValue(id)
        return "pkg update -y && pkg install -y proot-distro && proot-distro install $image --name $id"
    }

    fun start(id: String): String {
        require(id in allowed) { "Unsupported distribution: $id" }
        return "proot-distro login $id"
    }

    fun list(): String = "proot-distro list"
    fun doctor(): String = "uname -a; echo 'Termux prefix:'; echo \"${'$'}PREFIX\"; command -v proot-distro || true; df -h \"${'$'}HOME\""
}
