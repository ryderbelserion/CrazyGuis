package com.ryderbelserion.paper.api;

import com.ryderbelserion.fusion.core.api.registry.message.MessageRegistry;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.fusion.paper.builders.commands.PaperCommand;
import com.ryderbelserion.fusion.paper.builders.gui.GuiManager;
import com.ryderbelserion.paper.CrazyGuis;
import com.ryderbelserion.paper.api.registry.PaperUserRegistry;
import com.ryderbelserion.paper.api.registry.adapters.PaperSenderAdapter;
import com.ryderbelserion.paper.api.registry.items.MenuRegistry;

public abstract class CoreCraftCommand extends PaperCommand {

    protected final CrazyGuis instance = CrazyGuis.getPlugin();

    protected final CoreCraftPaper platform = this.instance.getPlatform();

    protected final FusionPaper fusion = this.platform.getFusion();

    protected final PaperSenderAdapter adapter = this.platform.getSenderAdapter();

    protected final MessageRegistry messageRegistry = this.fusion.getMessageRegistry();

    protected final PaperUserRegistry userRegistry = this.platform.getUserRegistry();

    protected final GuiManager guiManager = this.platform.getGuiManager();

    protected final MenuRegistry menuRegistry = this.platform.getMenuRegistry();

}