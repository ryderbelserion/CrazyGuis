package com.ryderbelserion.common.api.registry.interfaces;

import org.jspecify.annotations.NullMarked;
import java.util.UUID;

@NullMarked
public interface IContextRegistry<P> {

    UUID getUUID(final P player);

}