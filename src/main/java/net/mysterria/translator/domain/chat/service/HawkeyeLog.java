package net.mysterria.translator.domain.chat.service;

import gg.moonrise.hawkeye.api.HawkeyeApi;
import gg.moonrise.hawkeye.entity.action.Action;
import gg.moonrise.hawkeye.entity.actor.Actor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class HawkeyeLog {

    private HawkeyeLog() {
    }

    public static void chat(Player sender, String text) {
        if (!Bukkit.getPluginManager().isPluginEnabled("Hawkeye")) {
            return;
        }
        HawkeyeApi api = Bukkit.getServicesManager().load(HawkeyeApi.class);
        if (api != null) {
            api.logMessage(Action.CHAT, Actor.player(sender.getUniqueId(), sender.getName()), sender.getLocation(), text);
        }
    }
}
