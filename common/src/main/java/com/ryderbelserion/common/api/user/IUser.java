package com.ryderbelserion.common.api.user;

import com.ryderbelserion.fusion.api.objects.FusionKey;
import org.jspecify.annotations.NullMarked;
import java.util.UUID;

@NullMarked
public abstract class IUser {

    public abstract String getUsername();

    public abstract UUID getUniqueId();

    public abstract FusionKey getLocaleKey();

    /**
     * Internal use only.
     *
     * @param locale the language i.e. en-US
     */
    public abstract void setLocale(final String locale);

    public String getLocale() {
        return getLocaleKey().asString();
    }
}