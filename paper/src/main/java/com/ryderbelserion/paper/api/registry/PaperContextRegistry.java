package com.ryderbelserion.paper.api.registry;

import com.ryderbelserion.common.api.registry.interfaces.IContextRegistry;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import java.util.UUID;

@NullMarked
public final class PaperContextRegistry implements IContextRegistry<Player> {

    @Override
    public UUID getUUID(final Player player) {
        return player.getUniqueId();
    }
}