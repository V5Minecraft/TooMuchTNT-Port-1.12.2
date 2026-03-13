package ru.V5Minecraft.TooMuchTNT;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;
import ru.V5Minecraft.TooMuchTNT.Config.Config;
import ru.V5Minecraft.TooMuchTNT.CreativeTab.TabTooMuchTNT;
import ru.V5Minecraft.TooMuchTNT.ModRecipes.ModRecipes;
import ru.V5Minecraft.TooMuchTNT.Primed.EntityLoader;
import ru.V5Minecraft.TooMuchTNT.Proxy.CommonProxy;
import ru.V5Minecraft.TooMuchTNT.WorldGenerator.WorldGeneratorTooMuchTNT;

@Mod(modid = TooMuchTNT.MODID, name = "TooMuchTNT", version = "1.12.2-1.0")
public class TooMuchTNT {
    public static final String MODID = "toomuchtnt";

    public static SoundEvent IMPACT;

    public static final TabTooMuchTNT tabTooMuchTNT = new TabTooMuchTNT("tabTooMuchTNT");

    @Mod.Instance("toomuchtnt")
    public static TooMuchTNT instance;

    @SidedProxy(clientSide = "ru.V5Minecraft.TooMuchTNT.Proxy.ClientProxy", serverSide = "ru.V5Minecraft.TooMuchTNT.Proxy.CommonProxy")
    public static CommonProxy proxy;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
        EntityLoader.init();
        GameRegistry.registerWorldGenerator(new WorldGeneratorTooMuchTNT(), 1);
        Config.init(event.getSuggestedConfigurationFile());

        IMPACT = new SoundEvent(new ResourceLocation("toomuchtnt", "impact")).setRegistryName("impact");
        ForgeRegistries.SOUND_EVENTS.register(IMPACT);
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
        ModRecipes.registerRecipes();
    }

    @EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }
}
