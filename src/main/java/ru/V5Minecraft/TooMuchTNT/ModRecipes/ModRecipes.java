package ru.V5Minecraft.TooMuchTNT.ModRecipes;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;
import ru.V5Minecraft.TooMuchTNT.Register.RegisterBlocks;
import ru.V5Minecraft.TooMuchTNT.Register.RegisterItems;

import java.util.function.BiConsumer;

public class ModRecipes {
    public static void registerRecipes() {
        BiConsumer<ItemStack, Object[]> addShaped = (output, params) -> {
            String id = "toomuchtnt:" + output.getItem().getRegistryName().getResourcePath();
            GameRegistry.addShapedRecipe(new ResourceLocation(id), new ResourceLocation("toomuchtnt"), output, params);
        };

        BiConsumer<ItemStack, Object[]> addShapeless = (output, ingredients) -> {
            String id = "toomuchtnt:" + output.getItem().getRegistryName().getResourcePath();
            net.minecraft.item.crafting.Ingredient[] ingr = new net.minecraft.item.crafting.Ingredient[ingredients.length];
            for (int i = 0; i < ingredients.length; i++) {
                Object obj = ingredients[i];
                if (obj instanceof ItemStack) {
                    ingr[i] = net.minecraft.item.crafting.Ingredient.fromStacks((ItemStack) obj);
                } else if (obj instanceof Item) {
                    ingr[i] = net.minecraft.item.crafting.Ingredient.fromItem((Item) obj);
                } else if (obj instanceof Block) {
                    ingr[i] = net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack((Block) obj));
                }
            }
            GameRegistry.addShapelessRecipe(new ResourceLocation(id), new ResourceLocation("toomuchtnt"), output, ingr);
        };

        addShaped.accept(new ItemStack(RegisterBlocks.TNTx5Block, 1), new Object[]{"##", "##", '#', Blocks.TNT});
        addShaped.accept(new ItemStack(RegisterBlocks.TNTx20Block, 1), new Object[]{"##", "##", '#', RegisterBlocks.TNTx5Block});
        addShaped.accept(new ItemStack(RegisterBlocks.TNTx100Block, 1), new Object[]{"##", "##", '#', RegisterBlocks.TNTx20Block});
        addShaped.accept(new ItemStack(RegisterBlocks.TNTx500Block, 1), new Object[]{"##", "##", '#', RegisterBlocks.TNTx100Block});
        addShaped.accept(new ItemStack(RegisterBlocks.MeteorTNTBlock, 1), new Object[]{"XXX", "XMX", "X#X", '#', RegisterBlocks.TNTx500Block, 'X', Blocks.OBSIDIAN, 'M', Items.LAVA_BUCKET});
        addShaped.accept(new ItemStack(RegisterBlocks.FlatTNTBlock, 1), new Object[]{"#", "X", '#', RegisterBlocks.TNTx20Block, 'X', Blocks.OBSIDIAN});
        addShaped.accept(new ItemStack(RegisterBlocks.MiningFlatTNTBlock, 1), new Object[]{"XXX", "M#M", "XXX", '#', RegisterBlocks.FlatTNTBlock, 'X', Blocks.TORCH, 'M', RegisterBlocks.TNTx5Block});
        addShaped.accept(new ItemStack(RegisterBlocks.CompactTNTBlock, 1), new Object[]{"XXX", "X#X", "XXX", '#', RegisterBlocks.TNTx5Block, 'X', Blocks.TNT});
        addShaped.accept(new ItemStack(RegisterBlocks.HouseTNTBlock, 1), new Object[]{"XXX", "G#G", "XMX", '#', RegisterBlocks.TNTx5Block, 'X', Blocks.COBBLESTONE, 'M', Blocks.CRAFTING_TABLE, 'G', Blocks.GLASS});
        addShaped.accept(new ItemStack(RegisterBlocks.WoodHouseTNTBlock, 1), new Object[]{"XXX", "M#M", "XXX", '#', RegisterBlocks.HouseTNTBlock, 'X', Blocks.PLANKS, 'M', Items.GOLD_INGOT});
        addShaped.accept(new ItemStack(RegisterBlocks.BrickHouseTNTBlock, 1), new Object[]{"XXX", "M#M", "XXX", '#', RegisterBlocks.HouseTNTBlock, 'X', Blocks.BRICK_BLOCK, 'M', Items.DIAMOND});
        addShaped.accept(new ItemStack(RegisterBlocks.OceanTNTBlock, 1), new Object[]{" X ", "X#X", " X ", '#', RegisterBlocks.TNTx100Block, 'X', Items.WATER_BUCKET});
        addShaped.accept(new ItemStack(RegisterBlocks.HellFireTNTBlock, 1), new Object[]{" M ", "X#X", " M ", '#', RegisterBlocks.FireTNTBlock, 'X', RegisterBlocks.TNTx20Block, 'M', Items.GHAST_TEAR});
        addShaped.accept(new ItemStack(RegisterBlocks.HellFireTNTBlock, 1), new Object[]{" M ", "X#X", " M ", '#', RegisterBlocks.FireTNTBlock, 'M', RegisterBlocks.TNTx20Block, 'X', Items.GHAST_TEAR});
        addShaped.accept(new ItemStack(RegisterBlocks.VaporizeTNTBlock, 1), new Object[]{" X ", "X#X", " X ", '#', RegisterBlocks.TNTx20Block, 'X', Items.BUCKET});
        addShaped.accept(new ItemStack(RegisterBlocks.NuclearTNTBlock, 1), new Object[]{"X#X", "#M#", "X#X", '#', RegisterBlocks.TNTx20Block, 'X', Items.GLOWSTONE_DUST, 'M', Blocks.GOLD_BLOCK});
        addShaped.accept(new ItemStack(RegisterBlocks.DiggingTNTBlock, 1), new Object[]{"#", "#", "X", '#', RegisterBlocks.TNTx5Block, 'X', Items.WATER_BUCKET});
        addShaped.accept(new ItemStack(RegisterBlocks.DrillingTNTBlock, 1), new Object[]{"#", "X", '#', RegisterBlocks.DiggingTNTBlock, 'X', RegisterBlocks.TNTx100Block});
        addShaped.accept(new ItemStack(RegisterBlocks.MultiplyTNTBlock, 1), new Object[]{"MXM", "X#X", "MXM", '#', RegisterBlocks.TNTx5Block, 'X', Items.GOLD_INGOT, 'M', new ItemStack(Items.DYE, 1, 15)});
        addShaped.accept(new ItemStack(RegisterBlocks.CubicTNTBlock, 1), new Object[]{"XXX", "X#X", "XXX", '#', RegisterBlocks.TNTx5Block, 'X', Blocks.COBBLESTONE});
        addShaped.accept(new ItemStack(RegisterBlocks.TimerTNTBlock, 1), new Object[]{"X", "#", '#', RegisterBlocks.TNTx5Block, 'X', Items.REDSTONE});
        addShaped.accept(new ItemStack(RegisterBlocks.SandFireworkBlock, 1), new Object[]{"XXX", "X#X", "XMX", '#', RegisterBlocks.TNTx5Block, 'X', Blocks.SAND, 'M', Items.FIREWORK_CHARGE});
        addShaped.accept(new ItemStack(RegisterBlocks.FloatingIslandTNTBlock, 1), new Object[]{"X#X", '#', RegisterBlocks.FloatingTNTBlock, 'X', RegisterBlocks.MultiplyTNTBlock});
        addShaped.accept(new ItemStack(RegisterBlocks.TNTFireworkBlock, 1), new Object[]{"XXX", "X#X", "XMX", '#', RegisterBlocks.TNTx5Block, 'X', RegisterBlocks.CompactTNTBlock, 'M', Items.FIREWORK_CHARGE});
        addShaped.accept(new ItemStack(RegisterBlocks.MeteorShowerTNTBlock, 1), new Object[]{" X ", "X#X", " X ", '#', RegisterBlocks.EruptingTNTBlock, 'X', RegisterBlocks.CompactTNTBlock});
        addShaped.accept(new ItemStack(RegisterBlocks.GroveTNTBlock, 1), new Object[]{"MMM", "F#F", "XXX", '#', RegisterBlocks.TNTx5Block, 'X', Blocks.DIRT, 'M', Blocks.SAPLING, 'F', new ItemStack(Items.DYE, 1, 15)});
        addShaped.accept(new ItemStack(RegisterBlocks.InvertedTNTBlock, 1), new Object[]{" X ", "X#X", " X ", '#', RegisterBlocks.TNTx100Block, 'X', RegisterBlocks.MultiplyTNTBlock});
        addShaped.accept(new ItemStack(RegisterBlocks.SphereTNTBlock, 1), new Object[]{"# #", " X ", "# #", '#', Blocks.COBBLESTONE, 'X', RegisterBlocks.TNTx100Block});
        addShaped.accept(new ItemStack(RegisterBlocks.ArrowTNTBlock, 1), new Object[]{"###", "#X#", "###", '#', Items.ARROW, 'X', RegisterBlocks.TNTx5Block});
        addShaped.accept(new ItemStack(RegisterBlocks.EasterEggBlock, 1), new Object[]{"M#M", "XXX", "P#P", '#', RegisterBlocks.TNTx20Block, 'X', new ItemStack(Items.DYE, 1, 15), 'M', Items.MELON_SEEDS, 'P', Items.PUMPKIN_SEEDS});

        addShapeless.accept(new ItemStack(RegisterBlocks.FireTNTBlock, 1), new Object[]{Items.FLINT_AND_STEEL, RegisterBlocks.TNTx5Block});
        addShapeless.accept(new ItemStack(RegisterBlocks.SnowTNTBlock, 1), new Object[]{Blocks.SNOW, RegisterBlocks.TNTx5Block});
        addShapeless.accept(new ItemStack(RegisterBlocks.EnderTNTBlock, 1), new Object[]{Items.ENDER_PEARL, Blocks.TNT});
        addShapeless.accept(new ItemStack(RegisterBlocks.GhostTNTBlock, 1), new Object[]{Items.MILK_BUCKET, RegisterBlocks.TNTx20Block});
        addShapeless.accept(new ItemStack(RegisterBlocks.EruptingTNTBlock, 1), new Object[]{RegisterBlocks.CompactTNTBlock, Items.FIRE_CHARGE});
        addShapeless.accept(new ItemStack(RegisterBlocks.ChemicalTNTBlock, 1), new Object[]{RegisterBlocks.TNTx100Block, Items.WATER_BUCKET, Items.GUNPOWDER, Items.REDSTONE});
        addShapeless.accept(new ItemStack(RegisterBlocks.FloatingTNTBlock, 1), new Object[]{RegisterBlocks.TNTx20Block, Items.FEATHER});
        addShapeless.accept(new ItemStack(RegisterBlocks.IceTNTBlock, 1), new Object[]{RegisterBlocks.TNTx20Block, Items.SNOWBALL, Items.WATER_BUCKET});
        addShapeless.accept(new ItemStack(RegisterBlocks.ReactionTNTBlock, 1), new Object[]{RegisterBlocks.ChemicalTNTBlock, RegisterBlocks.CompactTNTBlock});
        addShapeless.accept(new ItemStack(RegisterBlocks.AnimalTNTBlock, 1), new Object[]{Blocks.TNT, Items.PORKCHOP, Items.ROTTEN_FLESH, Items.CHICKEN, Items.BEEF});
        addShapeless.accept(new ItemStack(RegisterBlocks.GravityTNTBlock, 1), new Object[]{RegisterBlocks.EnderTNTBlock, Items.APPLE});
        addShapeless.accept(new ItemStack(RegisterBlocks.SpiralTNTBlock, 1), new Object[]{RegisterBlocks.EruptingTNTBlock, RegisterBlocks.FloatingTNTBlock});
        addShapeless.accept(new ItemStack(RegisterBlocks.NuclearWasteBlock, 2), new Object[]{Items.GLOWSTONE_DUST, Items.SLIME_BALL});
        addShapeless.accept(new ItemStack(Blocks.SAND, 32), new Object[]{Items.WATER_BUCKET, Blocks.COBBLESTONE, Blocks.COBBLESTONE, Blocks.COBBLESTONE, Blocks.COBBLESTONE, Blocks.COBBLESTONE, Blocks.COBBLESTONE, Blocks.COBBLESTONE, Blocks.COBBLESTONE});
        addShapeless.accept(new ItemStack(RegisterBlocks.MountainTopRemovalBlock, 1), new Object[]{RegisterBlocks.FlatTNTBlock, RegisterItems.ItemUranium});
        addShapeless.accept(new ItemStack(RegisterBlocks.MankindsMarkBlock, 1), new Object[]{RegisterBlocks.HouseTNTBlock, RegisterItems.ItemUranium});
        addShapeless.accept(new ItemStack(RegisterBlocks.PoseidonsWaveBlock, 1), new Object[]{RegisterBlocks.OceanTNTBlock, RegisterItems.ItemUranium});
        addShapeless.accept(new ItemStack(RegisterBlocks.HellsGateBlock, 1), new Object[]{RegisterBlocks.HellFireTNTBlock, RegisterItems.ItemUranium});
        addShapeless.accept(new ItemStack(RegisterBlocks.DustBowlBlock, 1), new Object[]{RegisterBlocks.VaporizeTNTBlock, RegisterItems.ItemUranium});
        addShapeless.accept(new ItemStack(RegisterBlocks.HexahedronBlock, 1), new Object[]{RegisterBlocks.CubicTNTBlock, RegisterItems.ItemUranium});
        addShapeless.accept(new ItemStack(RegisterBlocks.PompeiiBlock, 1), new Object[]{RegisterBlocks.EruptingTNTBlock, RegisterItems.ItemUranium});
        addShapeless.accept(new ItemStack(RegisterBlocks.HeavensGateBlock, 1), new Object[]{RegisterBlocks.FloatingIslandTNTBlock, RegisterItems.ItemUranium});
        addShapeless.accept(new ItemStack(RegisterBlocks.TheRevolutionBlock, 1), new Object[]{RegisterBlocks.SpiralTNTBlock, RegisterItems.ItemUranium});
        addShapeless.accept(new ItemStack(RegisterBlocks.ChicxulubBlock, 1), new Object[]{RegisterBlocks.MeteorTNTBlock, RegisterItems.ItemUranium});
        addShapeless.accept(new ItemStack(RegisterBlocks.GlobalDisasterBlock, 1), new Object[]{RegisterBlocks.SphereTNTBlock, RegisterItems.ItemUranium});

        addShapeless.accept(new ItemStack(RegisterItems.ItemDynamite, 4), new Object[]{Blocks.TNT});
        addShapeless.accept(new ItemStack(RegisterItems.ItemDynamitex5, 4), new Object[]{RegisterBlocks.TNTx5Block});
        addShapeless.accept(new ItemStack(RegisterItems.ItemDynamitex20, 4), new Object[]{RegisterBlocks.TNTx20Block});
        addShapeless.accept(new ItemStack(RegisterItems.ItemDynamitex100, 4), new Object[]{RegisterBlocks.TNTx100Block});
        addShapeless.accept(new ItemStack(RegisterItems.ItemDynamitex500, 4), new Object[]{RegisterBlocks.TNTx500Block});
        addShapeless.accept(new ItemStack(RegisterItems.ItemMeteorDynamite, 4), new Object[]{RegisterBlocks.MeteorTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemFlatDynamite, 4), new Object[]{RegisterBlocks.FlatTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemMiningFlatDynamite, 4), new Object[]{RegisterBlocks.MiningFlatTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemCompactDynamite, 4), new Object[]{RegisterBlocks.CompactTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemFireDynamite, 4), new Object[]{RegisterBlocks.FireTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemSnowDynamite, 4), new Object[]{RegisterBlocks.SnowTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemOceanDynamite, 4), new Object[]{RegisterBlocks.OceanTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemHellFireDynamite, 4), new Object[]{RegisterBlocks.HellFireTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemVaporizeDynamite, 4), new Object[]{RegisterBlocks.VaporizeTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemEnderDynamite, 4), new Object[]{RegisterBlocks.EnderTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemNuclearDynamite, 4), new Object[]{RegisterBlocks.NuclearTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemDiggingDynamite, 2), new Object[]{RegisterBlocks.DiggingTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemGhostDynamite, 2), new Object[]{RegisterBlocks.GhostTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemCubicDynamite, 4), new Object[]{RegisterBlocks.CubicTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemEruptingDynamite, 4), new Object[]{RegisterBlocks.EruptingTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemChemicalDynamite, 2), new Object[]{RegisterBlocks.ChemicalTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemFloatingDynamite, 4), new Object[]{RegisterBlocks.FloatingTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemIceDynamite, 4), new Object[]{RegisterBlocks.IceTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemReactionDynamite, 4), new Object[]{RegisterBlocks.TimerTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemAnimalDynamite, 4), new Object[]{RegisterBlocks.TimerTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemFloatingIslandDynamite, 4), new Object[]{RegisterBlocks.TimerTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemDynamiteFirework, 4), new Object[]{RegisterBlocks.TNTFireworkBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemSpiralDynamite, 3), new Object[]{RegisterBlocks.SpiralTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemGroveDynamite, 4), new Object[]{RegisterBlocks.GroveTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemSphereDynamite, 4), new Object[]{RegisterBlocks.SphereTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemArrowDynamite, 4), new Object[]{RegisterBlocks.ArrowTNTBlock});
        addShapeless.accept(new ItemStack(RegisterItems.ItemLightningDynamite, 4), new Object[]{RegisterBlocks.LightningTNTBlock});
    }
}
