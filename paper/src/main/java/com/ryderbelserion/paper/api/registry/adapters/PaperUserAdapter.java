package com.ryderbelserion.paper.api.registry.adapters;

import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.common.constants.Messages;
import com.ryderbelserion.common.api.user.IUser;
import com.ryderbelserion.common.CoreCraftPlugin;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import java.util.UUID;

public class PaperUserAdapter extends IUser {

    protected FusionKey locale;
    protected Player player;

    public PaperUserAdapter(@Nullable final CommandSender sender) {
        if (sender instanceof Player reference) {
            this.player = reference;

            setLocale(reference.locale().toString());
        }
    }

    public PaperUserAdapter() {
        this(null);
    }

    @Override
    public @NonNull final UUID getUniqueId() {
        return this.player == null ? CoreCraftPlugin.CONSOLE_UUID : this.player.getUniqueId();
    }

    @Override
    public @NonNull final String getUsername() {
        return this.player == null ? CoreCraftPlugin.CONSOLE_NAME : this.player.getName();
    }

    @Override
    public @NonNull final FusionKey getLocaleKey() {
        return this.player == null ? Messages.default_locale : this.locale;
    }

    @Override
    public void setLocale(@NonNull final String locale) {
        final String[] splitter = locale.contains("-") ? locale.split("-") : locale.split("_");

        final String language = splitter[0];
        final String country = splitter[1];

        final String value = "%s_%s.yml".formatted(language, country).toLowerCase();

        if (!value.equalsIgnoreCase("en_us.yml")) {
            this.locale = FusionKey.key(CoreCraftPlugin.namespace, value);
        }
    }
}