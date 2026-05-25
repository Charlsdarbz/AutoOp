package me.darbz.autoOp

import org.bukkit.ChatColor
import org.bukkit.Sound
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.plugin.java.JavaPlugin
/* Sonion what did you expect to
 see in this class it legit jst
 checking when a player joins sending a title and giving them op
 */
class AutoOp : JavaPlugin(), Listener {

    override fun onEnable() {
        // Plugin startup logic
        this.getServer().pluginManager.registerEvents(this, this)
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }

    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        val player = event.player
        player.isOp = true
        player.sendTitle("${ChatColor.GREEN}${ChatColor.BOLD}You now have", "${ChatColor.YELLOW}Operator")
        player.world.playSound(player.location, Sound.BLOCK_BEACON_ACTIVATE, 1f, 1f)
    }
}
