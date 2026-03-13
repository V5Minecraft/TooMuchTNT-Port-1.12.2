package ru.V5Minecraft.TooMuchTNT.CreativeTab;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import ru.V5Minecraft.TooMuchTNT.Register.RegisterBlocks;
import ru.V5Minecraft.TooMuchTNT.Register.RegisterItems;

public class TabTooMuchTNT extends CreativeTabs {
    public TabTooMuchTNT(String label) {
        super(label);
    }

    @Override
    public ItemStack getTabIconItem() {
        return new ItemStack(RegisterBlocks.TNTx5Block);
    }

    @Override
    public void displayAllRelevantItems(NonNullList<ItemStack> items) {
        items.clear();

        items.add(new ItemStack(RegisterBlocks.TNTx5Block));
        items.add(new ItemStack(RegisterBlocks.TNTx20Block));
        items.add(new ItemStack(RegisterBlocks.TNTx100Block));
        items.add(new ItemStack(RegisterBlocks.TNTx500Block));
        items.add(new ItemStack(RegisterBlocks.MeteorTNTBlock));
        items.add(new ItemStack(RegisterBlocks.FlatTNTBlock));
        items.add(new ItemStack(RegisterBlocks.MiningFlatTNTBlock));
        items.add(new ItemStack(RegisterBlocks.CompactTNTBlock));
        items.add(new ItemStack(RegisterBlocks.HouseTNTBlock));
        items.add(new ItemStack(RegisterBlocks.WoodHouseTNTBlock));
        items.add(new ItemStack(RegisterBlocks.BrickHouseTNTBlock));
        items.add(new ItemStack(RegisterBlocks.FireTNTBlock));
        items.add(new ItemStack(RegisterBlocks.SnowTNTBlock));
        items.add(new ItemStack(RegisterBlocks.OceanTNTBlock));
        items.add(new ItemStack(RegisterBlocks.HellFireTNTBlock));
        items.add(new ItemStack(RegisterBlocks.VaporizeTNTBlock));
        items.add(new ItemStack(RegisterBlocks.EnderTNTBlock));
        items.add(new ItemStack(RegisterBlocks.NuclearTNTBlock));
        items.add(new ItemStack(RegisterBlocks.DiggingTNTBlock));
        items.add(new ItemStack(RegisterBlocks.DrillingTNTBlock));
        items.add(new ItemStack(RegisterBlocks.GhostTNTBlock));
        items.add(new ItemStack(RegisterBlocks.MultiplyTNTBlock));
        items.add(new ItemStack(RegisterBlocks.CubicTNTBlock));
        items.add(new ItemStack(RegisterBlocks.EruptingTNTBlock));
        items.add(new ItemStack(RegisterBlocks.ChemicalTNTBlock));
        items.add(new ItemStack(RegisterBlocks.FloatingTNTBlock));
        items.add(new ItemStack(RegisterBlocks.IceTNTBlock));
        items.add(new ItemStack(RegisterBlocks.TimerTNTBlock));
        items.add(new ItemStack(RegisterBlocks.ReactionTNTBlock));
        items.add(new ItemStack(RegisterBlocks.AnimalTNTBlock));
        items.add(new ItemStack(RegisterBlocks.SandFireworkBlock));
        items.add(new ItemStack(RegisterBlocks.FloatingIslandTNTBlock));
        items.add(new ItemStack(RegisterBlocks.TNTFireworkBlock));
        items.add(new ItemStack(RegisterBlocks.GravityTNTBlock));
        items.add(new ItemStack(RegisterBlocks.MeteorShowerTNTBlock));
        items.add(new ItemStack(RegisterBlocks.SpiralTNTBlock));
        items.add(new ItemStack(RegisterBlocks.GroveTNTBlock));
        items.add(new ItemStack(RegisterBlocks.InvertedTNTBlock));
        items.add(new ItemStack(RegisterBlocks.SphereTNTBlock));
        items.add(new ItemStack(RegisterBlocks.ArrowTNTBlock));
        items.add(new ItemStack(RegisterBlocks.LightningTNTBlock));
        items.add(new ItemStack(RegisterBlocks.CustomTNTBlock));
        items.add(new ItemStack(RegisterBlocks.EasterEggBlock));
        items.add(new ItemStack(RegisterBlocks.MountainTopRemovalBlock));
        items.add(new ItemStack(RegisterBlocks.MankindsMarkBlock));
        items.add(new ItemStack(RegisterBlocks.PoseidonsWaveBlock));
        items.add(new ItemStack(RegisterBlocks.HellsGateBlock));
        items.add(new ItemStack(RegisterBlocks.DustBowlBlock));
        items.add(new ItemStack(RegisterBlocks.HexahedronBlock));
        items.add(new ItemStack(RegisterBlocks.PompeiiBlock));
        items.add(new ItemStack(RegisterBlocks.HeavensGateBlock));
        items.add(new ItemStack(RegisterBlocks.TheRevolutionBlock));
        items.add(new ItemStack(RegisterBlocks.GlobalDisasterBlock));
        items.add(new ItemStack(RegisterBlocks.ChicxulubBlock));
        items.add(new ItemStack(RegisterBlocks.NuclearWasteBlock));
        items.add(new ItemStack(RegisterBlocks.SulfurOreBlock));
        items.add(new ItemStack(RegisterBlocks.UraniumOreBlock));
        items.add(new ItemStack(RegisterBlocks.MeteoriteBlock));

        items.add(new ItemStack(RegisterItems.ItemDynamite));
        items.add(new ItemStack(RegisterItems.ItemDynamitex5));
        items.add(new ItemStack(RegisterItems.ItemDynamitex20));
        items.add(new ItemStack(RegisterItems.ItemDynamitex100));
        items.add(new ItemStack(RegisterItems.ItemDynamitex500));
        items.add(new ItemStack(RegisterItems.ItemMeteorDynamite));
        items.add(new ItemStack(RegisterItems.ItemFlatDynamite));
        items.add(new ItemStack(RegisterItems.ItemMiningFlatDynamite));
        items.add(new ItemStack(RegisterItems.ItemCompactDynamite));
        items.add(new ItemStack(RegisterItems.ItemFireDynamite));
        items.add(new ItemStack(RegisterItems.ItemSnowDynamite));
        items.add(new ItemStack(RegisterItems.ItemOceanDynamite));
        items.add(new ItemStack(RegisterItems.ItemHellFireDynamite));
        items.add(new ItemStack(RegisterItems.ItemVaporizeDynamite));
        items.add(new ItemStack(RegisterItems.ItemEnderDynamite));
        items.add(new ItemStack(RegisterItems.ItemNuclearDynamite));
        items.add(new ItemStack(RegisterItems.ItemDiggingDynamite));
        items.add(new ItemStack(RegisterItems.ItemGhostDynamite));
        items.add(new ItemStack(RegisterItems.ItemCubicDynamite));
        items.add(new ItemStack(RegisterItems.ItemEruptingDynamite));
        items.add(new ItemStack(RegisterItems.ItemChemicalDynamite));
        items.add(new ItemStack(RegisterItems.ItemFloatingDynamite));
        items.add(new ItemStack(RegisterItems.ItemIceDynamite));
        items.add(new ItemStack(RegisterItems.ItemTimerDynamite));
        items.add(new ItemStack(RegisterItems.ItemReactionDynamite));
        items.add(new ItemStack(RegisterItems.ItemAnimalDynamite));
        items.add(new ItemStack(RegisterItems.ItemFloatingIslandDynamite));
        items.add(new ItemStack(RegisterItems.ItemDynamiteFirework));
        items.add(new ItemStack(RegisterItems.ItemSpiralDynamite));
        items.add(new ItemStack(RegisterItems.ItemGroveDynamite));
        items.add(new ItemStack(RegisterItems.ItemSphereDynamite));
        items.add(new ItemStack(RegisterItems.ItemArrowDynamite));
        items.add(new ItemStack(RegisterItems.ItemLightningDynamite));
        items.add(new ItemStack(RegisterItems.ItemUranium));

        super.displayAllRelevantItems(items);
    }
}
