package kr.astar.grantor.commands

import kr.astar.grantor.Grantor
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import org.bukkit.command.Command
import org.bukkit.command.CommandSender
import org.bukkit.command.TabExecutor
import org.bukkit.permissions.PermissionAttachment
import java.util.*

class PermissionCommands : TabExecutor {

    object PermissionManager {
        val attachments = mutableMapOf<UUID, PermissionAttachment>()
    }


    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {

        if (args.size < 3) {
            sender.sendMessage(Component.text("사용법: /권한부여 <추가|제거> <player> <permission>", NamedTextColor.RED))
            return true
        }

        val action = args[0]
        val target = Bukkit.getOfflinePlayer(args[1])
        val perm = args[2]

        val player = target.player
        if (player == null) {
            sender.sendMessage(Component.text("플레이어가 오프라인입니다", NamedTextColor.RED))
            return true
        }

        val attachment = PermissionManager.attachments.getOrPut(player.uniqueId) {
            player.addAttachment(Grantor.plugin)
        }

        val path = "permissions.${player.uniqueId}"
        val list = Grantor.plugin.config.getStringList(path).toMutableList()

        when (action.lowercase()) {
            "추가" -> {
                attachment.setPermission(perm, true)
                if (!list.contains(perm)) list.add(perm)
                sender.sendMessage(Component.text("권한 추가 완료", NamedTextColor.GREEN))
            }

            "제거" -> {
                attachment.setPermission(perm, false)
                list.remove(perm)
                sender.sendMessage(Component.text("권한 제거 완료", NamedTextColor.GREEN))
            }

            else -> {
                sender.sendMessage(Component.text("추가 또는 제거만 가능합니다", NamedTextColor.RED))
                return true
            }
        }

        Grantor.plugin.config.set(path, list)
        Grantor.plugin.saveConfig()
        return true
    }

    override fun onTabComplete(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): List<String> {

        return when (args.size) {
            1 -> listOf("추가", "제거")
            2 -> Bukkit.getOnlinePlayers().map { it.name }
            3 -> Bukkit.getPluginManager().permissions.map { it.name }
            else -> emptyList()
        }
    }
}
