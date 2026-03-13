package ru.V5Minecraft.TooMuchTNT.Render;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Primed.*;

@Mod.EventBusSubscriber(Side.CLIENT)
public class EntityTNTRegister {
    @SideOnly(Side.CLIENT)
    public static void register() {
        RenderingRegistry.registerEntityRenderingHandler(EntityTNTx5Primed.class, RenderTNTx5Primed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTNTx20Primed.class, RenderTNTx20Primed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTNTx100Primed.class, RenderTNTx100Primed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTNTx500Primed.class, RenderTNTx500Primed::new);

        RenderingRegistry.registerEntityRenderingHandler(EntityChicxulubPrimed.class, RenderChicxulubPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityAstroidPrimed.class, RenderAstroidPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityAstroid2Primed.class, RenderAstroid2Primed::new);

        RenderingRegistry.registerEntityRenderingHandler(EntityOceanTNTPrimed.class, RenderOceanTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityBrickHouseTNTPrimed.class, RenderBrickHouseTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFireTNTPrimed.class, RenderFireTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntitySnowTNTPrimed.class, RenderSnowTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityGroveTNTPrimed.class, RenderGroveTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityNuclearTNTPrimed.class, RenderNuclearTNTPrimed::new);

        RenderingRegistry.registerEntityRenderingHandler(EntityHouseTNTPrimed.class, RenderHouseTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFlatTNTPrimed.class, RenderFlatTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityWoodHouseTNTPrimed.class, RenderWoodHouseTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityAnimalTNTPrimed.class, RenderAnimalTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityGlobalDisasterPrimed.class, RenderGlobalDisasterPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityMeteorTNT2Primed.class, RenderMeteorTNTPrimed::new);

        RenderingRegistry.registerEntityRenderingHandler(EntityCustomTNTPrimed.class, RenderCustomTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityDiggingTNTPrimed.class, RenderDiggingTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityDrillingTNTPrimed.class, RenderDrillingTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityEruptingTNTPrimed.class, RenderEruptingTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityHellsGatePrimed.class, RenderHellsGatePrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityHeavensGatePrimed.class, RenderHeavensGatePrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityInvertedTNTPrimed.class, RenderInvertedTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityMultiplyTNTPrimed.class, RenderMultiplyTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntitySphereTNTPrimed.class, RenderSphereTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTimerTNTPrimed.class, RenderTimerTNTPrimed::new);

        RenderingRegistry.registerEntityRenderingHandler(EntityTNTFireworkPrimed.class, RenderTNTFireworkPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTNTFirework2Primed.class, RenderTNTFirework2Primed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityHellFireTNTPrimed.class, RenderHellFireTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityVaporizeTNTPrimed.class, RenderVaporizeTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityEnderTNTPrimed.class, RenderEnderTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityGhostTNTPrimed.class, RenderGhostTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityCubicTNTPrimed.class, RenderCubicTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityChemicalTNTPrimed.class, RenderChemicalTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFloatingTNTPrimed.class, RenderFloatingTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityIceTNTPrimed.class, RenderIceTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityReactionTNTPrimed.class, RenderReactionTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntitySandFireworkPrimed.class, RenderSandFireworkPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntitySandFireworkPrimed2.class, RenderSandFireworkPrimed2::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFloatingIslandTNTPrimed.class, RenderFloatingIslandTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityGravityTNTPrimed.class, RenderGravityTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityMeteorShowerTNTPrimed2.class, RenderMeteorShowerTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntitySpiralTNTPrimed.class, RenderSpiralTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityArrowTNTPrimed.class, RenderArrowTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityLightningTNTPrimed.class, RenderLightningTNTPrimed::new);

        RenderingRegistry.registerEntityRenderingHandler(EntityChemicalMeltPrimed.class, RenderChemicalMeltPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPompeiiRockPrimed.class, RenderPompeiiRockPrimed::new);

        RenderingRegistry.registerEntityRenderingHandler(EntityDynamite.class, m -> new RenderDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityDynamitex5.class, m -> new RenderDynamitex5(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityDynamitex20.class, m -> new RenderDynamitex20(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityDynamitex100.class, m -> new RenderDynamitex100(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityDynamitex500.class, m -> new RenderDynamitex500(m, Minecraft.getMinecraft().getRenderItem()));

        RenderingRegistry.registerEntityRenderingHandler(EntityUranium.class, m -> new RenderUranium(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityFireDynamite.class, m -> new RenderFireDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityMeteorDynamite.class, m -> new RenderMeteorDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityFlatDynamite.class, m -> new RenderFlatDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityMiningFlatDynamite.class, m -> new RenderMiningFlatDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityCompactDynamite.class, m -> new RenderCompactDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntitySnowDynamite.class, m -> new RenderSnowDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityOceanDynamite.class, m -> new RenderOceanDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityHellFireDynamite.class, m -> new RenderHellFireDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityVaporizeDynamite.class, m -> new RenderVaporizeDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityEnderDynamite.class, m -> new RenderEnderDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityNuclearDynamite.class, m -> new RenderNuclearDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityDiggingDynamite.class, m -> new RenderDiggingDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityGhostDynamite.class, m -> new RenderGhostDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityCubicDynamite.class, m -> new RenderCubicDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityEruptingDynamite.class, m -> new RenderEruptingDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityChemicalDynamite.class, m -> new RenderChemicalDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityFloatingDynamite.class, m -> new RenderFloatingDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityIceDynamite.class, m -> new RenderIceDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityTimerDynamite.class, m -> new RenderTimerDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityReactionDynamite.class, m -> new RenderReactionDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityAnimalDynamite.class, m -> new RenderAnimalDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityFloatingIslandDynamite.class, m -> new RenderFloatingIslandDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityDynamiteFirework.class, m -> new RenderDynamiteFirework(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntitySpiralDynamite.class, m -> new RenderSpiralDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityGroveDynamite.class, m -> new RenderGroveDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntitySphereDynamite.class, m -> new RenderSphereDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityArrowDynamite.class, m -> new RenderArrowDynamite(m, Minecraft.getMinecraft().getRenderItem()));
        RenderingRegistry.registerEntityRenderingHandler(EntityLightningDynamite.class, m -> new RenderLightningDynamite(m, Minecraft.getMinecraft().getRenderItem()));

        RenderingRegistry.registerEntityRenderingHandler(EntityDustBowlPrimed.class, RenderDustBowlPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPickleHamPrimed.class, RenderPickleHamPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPickleHam2Primed.class, RenderPickleHam2Primed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPickleHam3Primed.class, RenderPickleHam3Primed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPompeiiPrimed.class, RenderPompeiiPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPoseidonsWavePrimed.class, RenderPoseidonsWavePrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityMankindsMarkPrimed.class, RenderMankindsMarkPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityHexahedronPrimed.class, RenderHexahedronPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTheRevolutionPrimed.class, RenderTheRevolutionPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTheRevolutionPrimed2.class, RenderTheRevolutionPrimed2::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityMeteorDynamitePrimed.class, RenderMeteorDynamitePrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityMiningFlatTNTPrimed.class, RenderMiningFlatTNTPrimed::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityMountainTopRemovalPrimed.class, RenderMountainTopRemovalPrimed::new);
    }
}
