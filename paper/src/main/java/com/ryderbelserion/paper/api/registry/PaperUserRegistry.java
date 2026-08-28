package com.ryderbelserion.paper.api.registry;

import com.ryderbelserion.common.api.registry.interfaces.IUserRegistry;
import com.ryderbelserion.common.api.user.IUser;
import com.ryderbelserion.common.CoreCraftPlugin;
import com.ryderbelserion.paper.CrazyGuis;
import com.ryderbelserion.paper.api.registry.adapters.PaperUserAdapter;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.NullUnmarked;
import org.jspecify.annotations.Nullable;
import java.util.*;

@NullMarked
public final class PaperUserRegistry implements IUserRegistry<Player> {

    private final Map<UUID, PaperUserAdapter> users = new HashMap<>();

    private final CrazyGuis plugin = CrazyGuis.getPlugin();

    @Override
    public void init() {
        this.users.put(CoreCraftPlugin.CONSOLE_UUID, new PaperUserAdapter());
    }

    @Override
    @NullUnmarked
    public @Nullable PaperUserAdapter addUser(@NonNull final Player player) {
        final PaperUserAdapter adapter = new PaperUserAdapter(player);

        return this.users.putIfAbsent(player.getUniqueId(), adapter);
    }

    @Override
    public PaperUserAdapter removeUser(final UUID uuid) {
        return this.users.remove(uuid);
    }

    @Override
    public Optional<PaperUserAdapter> getUser(final UUID uuid) {
        final Server server = this.plugin.getServer();

        final Player player = server.getPlayer(uuid);

        if (!this.users.containsKey(uuid) && player != null) {
            return Optional.ofNullable(addUser(player));
        }

        return Optional.of(this.users.get(uuid));
    }

    @Override
    public IUser getConsole() {
        return this.users.get(CoreCraftPlugin.CONSOLE_UUID);
    }
}