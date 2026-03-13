package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import ru.V5Minecraft.TooMuchTNT.TooMuchTNT;

public class EntityLoader {
    private static int id = 0;

    public static void init() {
        Render(EntityTNTx5Primed.class, "entitytntx5", 256, 1, false);
        Render(EntityTNTx20Primed.class, "entitytntx20", 256, 1, false);
        Render(EntityTNTx100Primed.class, "entitytntx100", 256, 1, false);
        Render(EntityTNTx500Primed.class, "entitytntx500", 256, 1, false);

        Render(EntityMeteorTNT2Primed.class, "entitymeteortnt", 1024, 1, false);

        Render(EntityFlatTNTPrimed.class, "entityflattnt", 256, 1, false);
        Render(EntityMiningFlatTNTPrimed.class, "entityminingflattnt", 256, 1, false);
        Render(EntityCompactTNTPrimed.class, "entitycompacttnt", 256, 1, false);

        Render(EntityHouseTNTPrimed.class, "entityhousetnt", 256, 1, false);
        Render(EntityWoodHouseTNTPrimed.class, "entitywoodhousetnt", 256, 1, true);
        Render(EntityBrickHouseTNTPrimed.class, "entitybrickhousetnt", 256, 1, false);

        Render(EntityFireTNTPrimed.class, "entityfiretnt", 256, 1, false);
        Render(EntitySnowTNTPrimed.class, "entitysnowtnt", 256, 1, false);
        Render(EntityOceanTNTPrimed.class, "entityoceantnt", 256, 1, false);

        Render(EntityHellFireTNTPrimed.class, "entityhellfiretnt", 256, 1, false);
        Render(EntityVaporizeTNTPrimed.class, "entityvaporizetnt", 256, 1, false);
        Render(EntityEnderTNTPrimed.class, "entityendertnt", 256, 1, false);

        Render(EntityNuclearTNTPrimed.class, "entitynucleartnt", 256, 1, false);

        Render(EntityDiggingTNTPrimed.class, "entitydiggingtnt", 256, 1, false);
        Render(EntityDrillingTNTPrimed.class, "entitydrillingtnt", 256, 1, false);

        Render(EntityGhostTNTPrimed.class, "entityghosttnt", 256, 1, false);
        Render(EntityMultiplyTNTPrimed.class, "entitymultiplytnt", 256, 1, false);

        Render(EntityCubicTNTPrimed.class, "entitycubictnt", 256, 1, false);

        Render(EntityEruptingTNTPrimed.class, "entityeruptingtnt", 512, 1, false);
        Render(EntityChemicalTNTPrimed.class, "entitychemicaltnt", 512, 1, false);
        Render(EntityChemicalMeltPrimed.class, "entitychemicalmelt", 512, 1, false);

        Render(EntityFloatingTNTPrimed.class, "entityfloatingtnt", 512, 1, false);
        Render(EntityIceTNTPrimed.class, "entityicetnt", 256, 1, false);

        Render(EntityTimerTNTPrimed.class, "entitytimertnt", 512, 1, false);
        Render(EntityReactionTNTPrimed.class, "entityreactiontnt", 512, 1, false);

        Render(EntityAnimalTNTPrimed.class, "entityanimaltnt", 256, 1, false);

        Render(EntitySandFireworkPrimed.class, "entitysandfirework", 512, 1, false);
        Render(EntitySandFireworkPrimed2.class, "entitysandfirework2", 512, 1, false);

        Render(EntityFloatingIslandTNTPrimed.class, "entityfloatingislandtnt", 256, 1, false);

        Render(EntityTNTFireworkPrimed.class, "entitytntfirework", 512, 1, false);
        Render(EntityTNTFirework2Primed.class, "entitytntfirework2", 512, 1, false);

        Render(EntityGravityTNTPrimed.class, "entitygravitytnt", 256, 1, false);

        Render(EntityMeteorShowerTNTPrimed2.class, "entitymeteorshowertnt", 1024, 1, false);

        Render(EntitySpiralTNTPrimed.class, "entityspiraltnt", 256, 1, false);
        Render(EntityGroveTNTPrimed.class, "entitygrovetnt", 256, 1, false);

        Render(EntityInvertedTNTPrimed.class, "entityinvertedtnt", 256, 1, false);
        Render(EntitySphereTNTPrimed.class, "entityspheretnt", 256, 1, false);

        Render(EntityArrowTNTPrimed.class, "entityarrowtnt", 256, 1, false);
        Render(EntityLightningTNTPrimed.class, "entitylightningtnt", 256, 1, false);

        Render(EntityCustomTNTPrimed.class, "entitycustomtnt", 512, 1, false);

        Render(EntityPickleHamPrimed.class, "entitypickleham", 1024, 1, false);
        Render(EntityPickleHam2Primed.class, "entitypickleham2", 1024, 1, false);
        Render(EntityPickleHam3Primed.class, "entitypickleham3", 1024, 1, false);

        Render(EntityUraniumPrimed.class, "entityuraniumprimed", 1024, 1, false);
        Render(EntityUranium2Primed.class, "entityuranium2primed", 1024, 1, false);

        Render(EntityMountainTopRemovalPrimed.class, "entitymountaintopremovalprimed", 512, 1, false);
        Render(EntityMankindsMarkPrimed.class, "entitymankindsmarkprimed", 512, 1, false);

        Render(EntityPoseidonsWavePrimed.class, "entityposeidonswaveprimed", 1024, 1, false);
        Render(EntityHellsGatePrimed.class, "entityhellsgateprimed", 1024, 1, false);

        Render(EntityDustBowlPrimed.class, "entitydustbowlprimed", 1024, 1, false);
        Render(EntityHexahedronPrimed.class, "entityhexahedronprimed", 1024, 1, false);

        Render(EntityPompeiiPrimed.class, "entitypompeiiprimed", 1024, 1, false);
        Render(EntityPompeiiRockPrimed.class, "entitypompeiirockprimed", 1024, 1, false);

        Render(EntityHeavensGatePrimed.class, "entityheavensgateprimed", 1024, 1, false);

        Render(EntityTheRevolutionPrimed.class, "entitytherevolutionprimed", 1024, 1, false);
        Render(EntityTheRevolutionPrimed2.class, "entitytherevolutionprimed2", 1024, 1, false);

        Render(EntityGlobalDisasterPrimed.class, "entityglobaldisasterprimed", 1024, 1, false);

        Render(EntityChicxulubPrimed.class, "entitychicxulubprimed", 1024, 1, false);
        Render(EntityAstroidPrimed.class, "entityastroidprimed", 1024, 1, false);
        Render(EntityAstroid2Primed.class, "entityastroid2primed", 1024, 1, false);

        Render(EntityDynamite.class, "entitydynamite", 512, 1, true);
        Render(EntityDynamitex5.class, "entitydynamitex5", 512, 1, true);
        Render(EntityDynamitex20.class, "entitydynamitex20", 512, 1, true);
        Render(EntityDynamitex100.class, "entitydynamitex100", 512, 1, true);
        Render(EntityDynamitex500.class, "entitydynamitex500", 512, 1, true);

        Render(EntityMeteorDynamite.class, "entitymeteordynamite", 512, 1, true);
        Render(EntityMeteorDynamitePrimed.class, "entitymeteordynamiteprimed", 512, 1, true);

        Render(EntityFlatDynamite.class, "entityflatdynamite", 512, 1, true);
        Render(EntityMiningFlatDynamite.class, "entityminingflatdynamite", 512, 1, true);

        Render(EntityCompactDynamite.class, "entitycompactdynamite", 512, 1, true);

        Render(EntityFireDynamite.class, "entityfiredynamite", 512, 1, true);
        Render(EntitySnowDynamite.class, "entitysnowdynamite", 512, 1, true);
        Render(EntityOceanDynamite.class, "entityoceandynamite", 512, 1, true);

        Render(EntityHellFireDynamite.class, "entityhellfiredynamite", 512, 1, true);
        Render(EntityVaporizeDynamite.class, "entityvaporizedynamite", 512, 1, true);

        Render(EntityEnderDynamite.class, "entityenderdynamite", 512, 1, true);
        Render(EntityNuclearDynamite.class, "entitynucleardynamiteprimed", 512, 1, true);

        Render(EntityDiggingDynamite.class, "entitydiggingdynamiteprimed", 512, 1, true);
        Render(EntityGhostDynamite.class, "entityghostdynamiteprimed", 512, 1, true);

        Render(EntityCubicDynamite.class, "entitycubicdynamiteprimed", 512, 1, true);
        Render(EntityEruptingDynamite.class, "entityeruptingdynamiteprimed", 512, 1, true);

        Render(EntityChemicalDynamite.class, "entitychemicaldynamiteprimed", 512, 1, true);
        Render(EntityFloatingDynamite.class, "entityfloatingdynamiteprimed", 512, 1, true);

        Render(EntityIceDynamite.class, "entityicedynamiteprimed", 512, 1, true);
        Render(EntityTimerDynamite.class, "entitytimerdynamiteprimed", 512, 1, true);

        Render(EntityReactionDynamite.class, "entityreactiondynamiteprimed", 512, 1, true);
        Render(EntityAnimalDynamite.class, "entityanimaldynamiteprimed", 512, 1, true);

        Render(EntityFloatingIslandDynamite.class, "entityfloatingislanddynamiteprimed", 512, 1, true);

        Render(EntityDynamiteFirework.class, "entitydynamitefireworkprimed", 512, 1, true);

        Render(EntitySpiralDynamite.class, "entityspiraldynamiteprimed", 512, 1, true);
        Render(EntityGroveDynamite.class, "entitygrovedynamiteprimed", 512, 1, true);

        Render(EntitySphereDynamite.class, "entityspheredynamiteprimed", 512, 1, true);
        Render(EntityArrowDynamite.class, "entityarrowdynamiteprimed", 512, 1, true);

        Render(EntityLightningDynamite.class, "entitylightningdynamiteprimed", 512, 1, true);

        Render(EntityUranium.class, "entityuranium", 512, 1, true);
    }

    private static void Render(Class entityClass, String name, int trackingRange, int updateFrequency, boolean sendVelocity) {
        EntityRegistry.registerModEntity(new ResourceLocation(TooMuchTNT.MODID, name), entityClass, name, id++, TooMuchTNT.instance, trackingRange, updateFrequency, sendVelocity);
    }
}
