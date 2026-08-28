package com.ryderbelserion.common.api.registry.interfaces;

import com.ryderbelserion.common.api.user.IUser;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.NullUnmarked;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.UUID;

@NullMarked
public interface IUserRegistry<S> {

    Optional<? extends IUser> getUser(final UUID uuid);

    IUser removeUser(final UUID uuid);

    @NullUnmarked
    @Nullable
    IUser addUser(final S player);

    IUser getConsole();

    void init();

}