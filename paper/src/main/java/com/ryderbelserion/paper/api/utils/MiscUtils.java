package com.ryderbelserion.paper.api.utils;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.paper.CrazyGuis;
import org.bukkit.entity.Player;
import java.util.Map;

public class MiscUtils {

    private static final CrazyGuis plugin = CrazyGuis.getPlugin();

    private static final FusionPaper fusion = plugin.getFusion();

    public static void sendServer(final Player player, final boolean isVelocity, final String server) {
        if (!isVelocity || server.isEmpty()) return;

        try {
            final ByteArrayDataOutput output = ByteStreams.newDataOutput();

            output.writeUTF("Connect");
            output.writeUTF(server);

            player.sendPluginMessage(plugin, "BungeeCord", output.toByteArray());
        } catch (final Exception exception) {
            fusion.log(Level.warn, "Failed to connect to {}", exception, Map.of("{}", server));
        }
    }
}