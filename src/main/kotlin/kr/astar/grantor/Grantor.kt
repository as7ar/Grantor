package kr.astar.grantor

import kr.astar.grantor.commands.PermissionCommands
import kr.astar.grantor.listener.BukkitListener
import org.bukkit.plugin.java.JavaPlugin

class Grantor : JavaPlugin() {
    companion object {
        lateinit var plugin: Grantor
            private set
    }

    override fun onLoad() {
        plugin=this
        saveDefaultConfig()
    }

    override fun onEnable() {
        getCommand("권한부여")?.apply {
            this.setExecutor(PermissionCommands())
            this.tabCompleter= PermissionCommands()
        }
        server.pluginManager.registerEvents(BukkitListener(), this)
    }
}
