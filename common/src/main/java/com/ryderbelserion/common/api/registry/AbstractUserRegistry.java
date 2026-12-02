package com.ryderbelserion.common.api.registry;

import com.ryderbelserion.common.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import org.jspecify.annotations.NonNull;
import java.util.Optional;
import java.util.UUID;

public interface AbstractUserRegistry<C, S, A extends AbstractSenderAdapter<C, S>, F extends FusionKyori<S>> {

    Optional<A> getUser(@NonNull final UUID uuid);

    A removeUser(@NonNull final UUID uuid);

    A addUser(@NonNull final S player);

    A getConsole();

    void init();

}