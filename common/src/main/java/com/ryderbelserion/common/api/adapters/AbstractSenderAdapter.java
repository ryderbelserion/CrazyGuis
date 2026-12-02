package com.ryderbelserion.common.api.adapters;

import com.ryderbelserion.common.CoreCraftPlugin;
import com.ryderbelserion.fusion.api.FusionProvider;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.core.api.registry.message.MessageRegistry;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import com.ryderbelserion.fusion.kyori.api.mods.ModRegistry;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public abstract class AbstractSenderAdapter<C, S> {

    protected final FusionKyori<S> fusion = (FusionKyori<S>) FusionProvider.api();

    protected final MessageRegistry messageRegistry = this.fusion.getMessageRegistry();

    protected final ModRegistry modRegistry = this.fusion.getModRegistry();

    protected final S sender;

    protected FusionKey locale;
    protected String name;
    protected UUID uuid;

    public AbstractSenderAdapter(@NonNull final S sender) {
        this.sender = sender;
    }

    public UUID getUniqueId() {
        return this.uuid;
    }

    public String getName() {
        return this.name;
    }

    public abstract void sendActionBar(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders);

    public abstract void sendMessage(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders);

    public abstract C getComponent(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders);

    public abstract String getMessage(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders);

    public String getMessage(@NonNull final FusionKey id) {
        return getMessage(id, Map.of());
    }

    public C getComponent(@NonNull final FusionKey id) {
        return getComponent(id, new HashMap<>());
    }

    public void sendActionBar(@NonNull final FusionKey id) {
        sendActionBar(id, new HashMap<>());
    }

    public void sendMessage(@NonNull final FusionKey id) {
        sendMessage(id, new HashMap<>());
    }

    public abstract <T> T getSender();

    public abstract boolean isConsole();

    public @NonNull final FusionKey getLocaleKey() {
        return this.locale;
    }

    @ApiStatus.Internal
    public void setLocale(@NonNull final String locale) {
        final String[] splitter = locale.contains("-") ? locale.split("-") : locale.split("_");

        final String language = splitter[0];
        final String country = splitter[1];

        final String value = "%s_%s.yml".formatted(language, country).toLowerCase();

        this.locale = isConsole() ? CoreCraftPlugin.default_locale : FusionKey.key(CoreCraftPlugin.namespace, value);
    }

    public String getLocale() {
        return getLocaleKey().asString();
    }
}