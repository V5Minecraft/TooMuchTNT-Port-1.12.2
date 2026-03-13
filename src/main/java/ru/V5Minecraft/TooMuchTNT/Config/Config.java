package ru.V5Minecraft.TooMuchTNT.Config;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

public class Config {
    public static Configuration config;

    public static void init(File file) {
        config = new Configuration(file);
        load();
    }

    public static void load() {

        String damage = "explosion damage on player";
        String fuse = "fuse lengths";
        String other = "other";
        String custom = "settings for customtnt";
        String customAdv = "settings for customtnt advanced";

        ExplosionConstants.ChemicalTNTdamage = config.getFloat("ChemicalTNT damage", damage, (float) ExplosionConstants.ChemicalTNTdamage, 0, 100, "");
        ExplosionConstants.Chicxulubdamage = config.getFloat("Chicxulub damage", damage, (float) ExplosionConstants.Chicxulubdamage, 0, 100, "");
        ExplosionConstants.CompactTNTdamage = config.getFloat("CompactTNT damage", damage, (float) ExplosionConstants.CompactTNTdamage, 0, 100, "");
        ExplosionConstants.EruptingTNTdamage = config.getFloat("EruptingTNT damage", damage, (float) ExplosionConstants.EruptingTNTdamage, 0, 100, "");
        ExplosionConstants.MeteorShowerTNTdamage = config.getFloat("MeteorShowerTNT damage", damage, (float) ExplosionConstants.MeteorShowerTNTdamage, 0, 100, "");
        ExplosionConstants.NuclearTNTdamage = config.getFloat("NuclearTNT damage", damage, (float) ExplosionConstants.NuclearTNTdamage, 0, 100, "");
        ExplosionConstants.ReactionTNTdamage = config.getFloat("ReactionTNT damage", damage, (float) ExplosionConstants.ReactionTNTdamage, 0, 100, "");
        ExplosionConstants.SpiralTNTdamage = config.getFloat("SpiralTNT damage", damage, (float) ExplosionConstants.SpiralTNTdamage, 0, 100, "");

        ExplosionConstants.TNTx100damage = config.getFloat("TNTx100 damage", damage, (float) ExplosionConstants.TNTx100damage, 0, 100, "");
        ExplosionConstants.TNTx20damage = config.getFloat("TNTx20 damage", damage, (float) ExplosionConstants.TNTx20damage, 0, 100, "");
        ExplosionConstants.TNTx5damage = config.getFloat("TNTx5 damage", damage, (float) ExplosionConstants.TNTx5damage, 0, 100, "");
        ExplosionConstants.TNTx500damage = config.getFloat("TNTx500 damage", damage, (float) ExplosionConstants.TNTx500damage, 0, 100, "");

        ExplosionConstants.AnimalTNTfuse = config.getInt("AnimalTNT fuse", fuse, ExplosionConstants.AnimalTNTfuse, 0, 10000, "");
        ExplosionConstants.ArrowTNTfuse = config.getInt("ArrowTNT fuse", fuse, ExplosionConstants.ArrowTNTfuse, 0, 10000, "");
        ExplosionConstants.BrickHouseTNTfuse = config.getInt("BrickHouseTNT fuse", fuse, ExplosionConstants.BrickHouseTNTfuse, 0, 10000, "");

        ExplosionConstants.ChemicalTNTfuse = config.getInt("ChemicalTNT fuse", fuse, ExplosionConstants.ChemicalTNTfuse, 0, 10000, "");
        ExplosionConstants.CompactTNTfuse = config.getInt("CompactTNT fuse", fuse, ExplosionConstants.CompactTNTfuse, 0, 10000, "");
        ExplosionConstants.CubicTNTfuse = config.getInt("CubicTNT fuse", fuse, ExplosionConstants.CubicTNTfuse, 0, 10000, "");

        ExplosionConstants.DiggingTNTfuse = config.getInt("DiggingTNT fuse", fuse, ExplosionConstants.DiggingTNTfuse, 0, 10000, "");
        ExplosionConstants.DrillingTNTfuse = config.getInt("DrillingTNT fuse", fuse, ExplosionConstants.DrillingTNTfuse, 0, 10000, "");
        ExplosionConstants.DustBowlfuse = config.getInt("Dust Bowl fuse", fuse, ExplosionConstants.DustBowlfuse, 0, 10000, "");

        ExplosionConstants.DynamiteFireworkfuse = config.getInt("DynamiteFirework fuse", fuse, ExplosionConstants.DynamiteFireworkfuse, 0, 10000, "");
        ExplosionConstants.EnderTNTfuse = config.getInt("EnderTNT fuse", fuse, ExplosionConstants.EnderTNTfuse, 0, 10000, "");

        ExplosionConstants.FireTNTfuse = config.getInt("FireTNT fuse", fuse, ExplosionConstants.FireTNTfuse, 0, 10000, "");
        ExplosionConstants.FlatTNTfuse = config.getInt("FlatTNT fuse", fuse, ExplosionConstants.FlatTNTfuse, 0, 10000, "");

        ExplosionConstants.FloatingDynamitefuse = config.getInt("FloatingDynamite fuse", fuse, ExplosionConstants.FloatingDynamitefuse, 0, 10000, "");
        ExplosionConstants.FloatingIslandTNTfuse = config.getInt("FloatingIslandTNT fuse", fuse, ExplosionConstants.FloatingIslandTNTfuse, 0, 10000, "");
        ExplosionConstants.FloatingTNTfuse = config.getInt("FloatingTNT fuse", fuse, ExplosionConstants.FloatingTNTfuse, 0, 10000, "");

        ExplosionConstants.GhostDynamitefuse = config.getInt("GhostDynamite fuse", fuse, ExplosionConstants.GhostDynamitefuse, 0, 10000, "");
        ExplosionConstants.GhostTNTfuse = config.getInt("GhostTNT fuse", fuse, ExplosionConstants.GhostTNTfuse, 0, 10000, "");

        ExplosionConstants.GlobalDisasterfuse = config.getInt("Global Disaster fuse", fuse, ExplosionConstants.GlobalDisasterfuse, 0, 10000, "");
        ExplosionConstants.GravityTNTfuse = config.getInt("GravityTNT fuse", fuse, ExplosionConstants.GravityTNTfuse, 0, 10000, "");

        ExplosionConstants.GroveTNTfuse = config.getInt("GroveTNT fuse", fuse, ExplosionConstants.GroveTNTfuse, 0, 10000, "");
        ExplosionConstants.HeavensGatefuse = config.getInt("Heaven's Gate fuse", fuse, ExplosionConstants.HeavensGatefuse, 0, 10000, "");

        ExplosionConstants.HellsGatefuse = config.getInt("Hell's Gate fuse", fuse, ExplosionConstants.HellsGatefuse, 0, 10000, "");
        ExplosionConstants.HellFireTNTfuse = config.getInt("HellFireTNT fuse", fuse, ExplosionConstants.HellFireTNTfuse, 0, 10000, "");

        ExplosionConstants.Hexahedronfuse = config.getInt("Hexahedron fuse", fuse, ExplosionConstants.Hexahedronfuse, 0, 10000, "");
        ExplosionConstants.HouseTNTfuse = config.getInt("HouseTNT fuse", fuse, ExplosionConstants.HouseTNTfuse, 0, 10000, "");

        ExplosionConstants.IceTNTfuse = config.getInt("IceTNT fuse", fuse, ExplosionConstants.IceTNTfuse, 0, 10000, "");
        ExplosionConstants.InvertedTNTfuse = config.getInt("InvertedTNT fuse", fuse, ExplosionConstants.InvertedTNTfuse, 0, 10000, "");

        ExplosionConstants.LightningTNTfuse = config.getInt("LightningTNT fuse", fuse, ExplosionConstants.LightningTNTfuse, 0, 10000, "");
        ExplosionConstants.MankindsMarkfuse = config.getInt("Mankind'sMark fuse", fuse, ExplosionConstants.MankindsMarkfuse, 0, 10000, "");

        ExplosionConstants.MiningFlatTNTfuse = config.getInt("MiningFlatTNT fuse", fuse, ExplosionConstants.MiningFlatTNTfuse, 0, 10000, "");
        ExplosionConstants.MountainTopRemovalfuse = config.getInt("MountainTopRemoval fuse", fuse, ExplosionConstants.MountainTopRemovalfuse, 0, 10000, "");

        ExplosionConstants.MultiplyTNTfuse = config.getInt("MultiplyTNT fuse", fuse, ExplosionConstants.MultiplyTNTfuse, 0, 10000, "");
        ExplosionConstants.NuclearTNTfuse = config.getInt("NuclearTNT fuse", fuse, ExplosionConstants.NuclearTNTfuse, 0, 10000, "");

        ExplosionConstants.OceanTNTfuse = config.getInt("OceanTNT fuse", fuse, ExplosionConstants.OceanTNTfuse, 0, 10000, "");
        ExplosionConstants.Pompeiifuse = config.getInt("Pompeii fuse", fuse, ExplosionConstants.Pompeiifuse, 0, 10000, "");

        ExplosionConstants.PoseidonsWavefuse = config.getInt("PoseidonsWave fuse", fuse, ExplosionConstants.PoseidonsWavefuse, 0, 10000, "");
        ExplosionConstants.ReactionTNTfuse = config.getInt("ReactionTNT fuse", fuse, ExplosionConstants.ReactionTNTfuse, 0, 10000, "");

        ExplosionConstants.SnowTNTfuse = config.getInt("SnowTNT fuse", fuse, ExplosionConstants.SnowTNTfuse, 0, 10000, "");
        ExplosionConstants.SphereTNTfuse = config.getInt("SphereTNT fuse", fuse, ExplosionConstants.SphereTNTfuse, 0, 10000, "");

        ExplosionConstants.TNTx100fuse = config.getInt("TNTx100f fuse", fuse, ExplosionConstants.TNTx100fuse, 0, 10000, "");
        ExplosionConstants.TNTx20fuse = config.getInt("TNTx20 fuse", fuse, ExplosionConstants.TNTx20fuse, 0, 10000, "");
        ExplosionConstants.TNTx5fuse = config.getInt("TNTx5 fuse", fuse, ExplosionConstants.TNTx5fuse, 0, 10000, "");
        ExplosionConstants.TNTx500fuse = config.getInt("TNTx500 fuse", fuse, ExplosionConstants.TNTx500fuse, 0, 10000, "");

        ExplosionConstants.TimerDynamitefuse = config.getInt("TimerDynamite fuse", fuse, ExplosionConstants.TimerDynamitefuse, 0, 10000, "");
        ExplosionConstants.TimerTNTfuse = config.getInt("TimerTNT fuse", fuse, ExplosionConstants.TimerTNTfuse, 0, 10000, "");

        ExplosionConstants.VaporizeTNTfuse = config.getInt("VaporizeTNT fuse", fuse, ExplosionConstants.VaporizeTNTfuse, 0, 10000, "");
        ExplosionConstants.WoodHouseTNTfuse = config.getInt("WoodHouseTNT fuse", fuse, ExplosionConstants.WoodHouseTNTfuse, 0, 10000, "");

        ExplosionConstants.DropsBlocks = config.getBoolean("Do all TNT's leave destroyed blocks", other, ExplosionConstants.DropsBlocks, "");
        ExplosionConstants.MeteorTNThasLava = config.getBoolean("Does MeteorTNT leave Lava", other, ExplosionConstants.MeteorTNThasLava, "");
        ExplosionConstants.MeteorTNThasObsidian = config.getBoolean("Does MeteorTNT leave Obsidian", other, ExplosionConstants.MeteorTNThasObsidian, "");

        ExplosionConstants.EruptingTNTjumpHeight = config.getFloat("EruptingTNT jump height", other, (float) ExplosionConstants.EruptingTNTjumpHeight, 0, 100, "");
        ExplosionConstants.EruptingTNTleavesFire = config.getBoolean("EruptingTNT leaves fire", other, ExplosionConstants.EruptingTNTleavesFire, "");

        ExplosionConstants.FloatingIslandHeight = config.getInt("FloatingIsland spawn height", other, ExplosionConstants.FloatingIslandHeight, 0, 255, "");
        ExplosionConstants.christmas = config.getBoolean("GroveTNT explodes Christmas trees", other, ExplosionConstants.christmas, "");
        ExplosionConstants.EasterEggTNTinGame = config.getBoolean("Is EasterEgg in the game", other, ExplosionConstants.EasterEggTNTinGame, "");

        ExplosionConstants.CustomTNTfuseLength = config.getInt("01) CustomTNT fuse length", custom, ExplosionConstants.CustomTNTfuseLength, 0, 10000, "");
        ExplosionConstants.CustomTNTsize = config.getInt("02) CustomTNT explosion size", custom, ExplosionConstants.CustomTNTsize, 0, 10000, "");
        ExplosionConstants.CustomTNTexplosionSmoothness = config.getInt("03) CustomTNT explosion smoothness", custom, ExplosionConstants.CustomTNTexplosionSmoothness, 1, 512, "");
        ExplosionConstants.CustomTNTdoesDamageToPlayer = config.getBoolean("04) CustomTNT does damage to player", custom, ExplosionConstants.CustomTNTdoesDamageToPlayer, "");
        ExplosionConstants.CustomTNTifDamageToPlayer_damageAmount = config.getFloat("05) CustomTNT if tnt does damage how powerful", custom, (float) ExplosionConstants.CustomTNTifDamageToPlayer_damageAmount, 0, 100, "");
        ExplosionConstants.CustomTNTPlayerKnockBack = config.getFloat("06) CustomTNT player knock back from explosion", custom, (float) ExplosionConstants.CustomTNTPlayerKnockBack, 0, 100, "");
        ExplosionConstants.CustomTNTexplodesOnImpactToGround = config.getBoolean("07) CustomTNT explodes on impact to ground", custom, ExplosionConstants.CustomTNTexplodesOnImpactToGround, "");
        ExplosionConstants.CustomTNTfallsThroughBlocks = config.getBoolean("08) CustomTNT can fall through blocks", custom, ExplosionConstants.CustomTNTfallsThroughBlocks, "");
        ExplosionConstants.CustomTNTactsLikeFlatTNT_changeToZero = config.getInt("09) CustomTNT acts like FlatTNT (change 1 to 0)", custom, ExplosionConstants.CustomTNTactsLikeFlatTNT_changeToZero, 0, 10, "");
        ExplosionConstants.CustomTNTallBlocksHaveWeakResistance = config.getBoolean("10) CustomTNT most blocks have weak resistance", custom, ExplosionConstants.CustomTNTallBlocksHaveWeakResistance, "");
        ExplosionConstants.CustomTNTplacesBlocksAfterExplosion = config.getBoolean("11) CustomTNT places blocks after explosion", custom, ExplosionConstants.CustomTNTplacesBlocksAfterExplosion, "");
        ExplosionConstants.CustomTNTtypeOfBlockPlaced = config.getInt("12) CustomTNT if 11 is true what block ID", custom, ExplosionConstants.CustomTNTtypeOfBlockPlaced, 0, 4096, "");
        ExplosionConstants.CustomTNThowCommonIsBlock = config.getInt("13) CustomTNT if 11 is true how common is block placed", custom, ExplosionConstants.CustomTNThowCommonIsBlock, 0, 10, "");
        ExplosionConstants.CustomTNThowHighWillBlocksPlacedByExplosionBeStacked = config.getInt("14) CustomTNT if 11 is true how high are the blocks stacked", custom, ExplosionConstants.CustomTNThowHighWillBlocksPlacedByExplosionBeStacked, 0, 256, "");

        ExplosionConstants.CustomTNTleavesDestroyedBlocks = config.getBoolean("15) CustomTNT drops destroyed blocks", customAdv, ExplosionConstants.CustomTNTleavesDestroyedBlocks, "");
        ExplosionConstants.CustomTNTifLeavesDestroyedBlocks_RatioOfBlocksDestroyedGetsDropped = config.getFloat("16) CustomTNT drop ratio", customAdv, (float) ExplosionConstants.CustomTNTifLeavesDestroyedBlocks_RatioOfBlocksDestroyedGetsDropped, 0, 1, "");
        ExplosionConstants.CustomTNTexplosionWidth = config.getFloat("17) CustomTNT explosion width", customAdv, (float) ExplosionConstants.CustomTNTexplosionWidth, 0, 100, "");
        ExplosionConstants.CustomTNTexplosionHeight = config.getFloat("18) CustomTNT explosion height", customAdv, (float) ExplosionConstants.CustomTNTexplosionHeight, 0, 100, "");
        ExplosionConstants.CustomTNTexplosionLength = config.getFloat("19) CustomTNT explosion length", customAdv, (float) ExplosionConstants.CustomTNTexplosionLength, 0, 100, "");
        ExplosionConstants.CustomTNTspawnXcoordinate = config.getInt("20) CustomTNT spawn X offset", customAdv, ExplosionConstants.CustomTNTspawnXcoordinate, -1000, 1000, "");
        ExplosionConstants.CustomTNTspawnYcoordinate = config.getInt("21) CustomTNT spawn Y offset", customAdv, ExplosionConstants.CustomTNTspawnYcoordinate, -1000, 1000, "");
        ExplosionConstants.CustomTNTspawnZcoordinate = config.getInt("22) CustomTNT spawn Z offset", customAdv, ExplosionConstants.CustomTNTspawnZcoordinate, -1000, 1000, "");
        ExplosionConstants.CustomTNTjumpHeight = config.getFloat("23) CustomTNT jump height", customAdv, (float) ExplosionConstants.CustomTNTjumpHeight, 0, 100, "");
        ExplosionConstants.CustomTNTradiusOfMovementOnXaxis = config.getInt("24) CustomTNT random X radius", customAdv, ExplosionConstants.CustomTNTradiusOfMovementOnXaxis, 0, 100, "");
        ExplosionConstants.CustomTNTradiusOfMovementOnZaxis = config.getInt("25) CustomTNT random Z radius", customAdv, ExplosionConstants.CustomTNTradiusOfMovementOnZaxis, 0, 100, "");
        ExplosionConstants.CustomTNTfallingSpeed = config.getFloat("26) CustomTNT falling speed", customAdv, (float) ExplosionConstants.CustomTNTfallingSpeed, 0, 100, "");
        ExplosionConstants.CustomTNTplacesSecondaryBlocksAfterExplosion = config.getBoolean("27) CustomTNT places secondary blocks", customAdv, ExplosionConstants.CustomTNTplacesSecondaryBlocksAfterExplosion, "");
        ExplosionConstants.CustomTNTsecondaryTypeOfBlockPlaced = config.getInt("28) CustomTNT secondary block ID", customAdv, ExplosionConstants.CustomTNTsecondaryTypeOfBlockPlaced, 0, 4096, "");
        ExplosionConstants.CustomTNThowCommonIsBlock2 = config.getInt("29) CustomTNT secondary block chance", customAdv, ExplosionConstants.CustomTNThowCommonIsBlock2, 0, 10, "");
        ExplosionConstants.CustomTNTplacesTertiaryBlocksAfterExplosion = config.getBoolean("30) CustomTNT places tertiary blocks", customAdv, ExplosionConstants.CustomTNTplacesTertiaryBlocksAfterExplosion, "");
        ExplosionConstants.CustomTNTtertiaryTypeOfBlockPlaced = config.getInt("31) CustomTNT tertiary block ID", customAdv, ExplosionConstants.CustomTNTtertiaryTypeOfBlockPlaced, 0, 4096, "");
        ExplosionConstants.CustomTNThowCommonIsBlock3 = config.getInt("32) CustomTNT tertiary block chance", customAdv, ExplosionConstants.CustomTNThowCommonIsBlock3, 0, 10, "");

        if (config.hasChanged()) config.save();
    }
}
