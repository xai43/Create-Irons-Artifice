package net.takhr.create_irons_artifice;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.takhr.create_irons_artifice.registry.ItemRegistry;

@Mod(Create_Irons_Artifice.MOD_ID)
public class Create_Irons_Artifice {
    public static final String MOD_ID = "create_irons_artifice";
    public Create_Irons_Artifice(IEventBus modEventBus, ModContainer modContainer) {
        ItemRegistry.register(modEventBus);
    }
}
