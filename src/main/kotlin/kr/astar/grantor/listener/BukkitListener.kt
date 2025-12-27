package kr.astar.grantor.listener

import kr.astar.grantor.Grantor
import kr.astar.grantor.commands.PermissionCommands
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent

class BukkitListener: Listener {
    @EventHandler
    fun onJoin(e: PlayerJoinEvent) {
        val p = e.player
        val list = Grantor.plugin.config.getStringList("permissions.${p.uniqueId}")

        val att = p.addAttachment(Grantor.plugin)
        PermissionCommands.PermissionManager.attachments[p.uniqueId] = att

        list.forEach { att.setPermission(it, true) }
    }

}