package com.ryderbelserion.paper.api.objects;

import com.ryderbelserion.fusion.paper.builders.folia.FoliaScheduler;
import com.ryderbelserion.fusion.paper.builders.folia.Scheduler;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class Clock extends FoliaScheduler {

    private final int initialSeconds;
    private int timeLeft;

    public Clock(final JavaPlugin plugin, final int initialSeconds) {
        super(plugin, Scheduler.global_scheduler);

        this.initialSeconds = initialSeconds;
        this.timeLeft = initialSeconds;
    }

    @Override
    public void run() {
        if (this.timeLeft < 1) {
            cancel();

            return;
        }

        this.timeLeft--;
    }

    public int getInitialSeconds() {
        return this.initialSeconds;
    }

    public int getTimeLeft() {
        return this.timeLeft;
    }

    public Clock schedule() {
        runAtFixedRate(1, 20);

        return this;
    }
}