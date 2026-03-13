package ru.V5Minecraft.TooMuchTNT.Register;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.items.*;

public class RegisterItems {
    public static Item ItemDynamite = new ItemDynamite("Dynamite");
    public static Item ItemDynamitex5 = new ItemDynamitex5("Dynamitex5");
    public static Item ItemDynamitex20 = new ItemDynamitex20("Dynamitex20");
    public static Item ItemDynamitex100 = new ItemDynamitex100("Dynamitex100");
    public static Item ItemDynamitex500 = new ItemDynamitex500("Dynamitex500");
    public static Item ItemMeteorDynamite = new ItemMeteorDynamite("MeteorDynamite");
    public static Item ItemFlatDynamite = new ItemFlatDynamite("FlatDynamite");
    public static Item ItemMiningFlatDynamite = new ItemMiningFlatDynamite("MiningFlatDynamite");
    public static Item ItemCompactDynamite = new ItemCompactDynamite("CompactDynamite");
    public static Item ItemFireDynamite = new ItemFireDynamite("FireDynamite");
    public static Item ItemSnowDynamite = new ItemSnowDynamite("SnowDynamite");
    public static Item ItemOceanDynamite = new ItemOceanDynamite("OceanDynamite");
    public static Item ItemHellFireDynamite = new ItemHellFireDynamite("HellFireDynamite");
    public static Item ItemVaporizeDynamite = new ItemVaporizeDynamite("VaporizeDynamite");
    public static Item ItemEnderDynamite = new ItemEnderDynamite("EnderDynamite");
    public static Item ItemNuclearDynamite = new ItemNuclearDynamite("NuclearDynamite");
    public static Item ItemDiggingDynamite = new ItemDiggingDynamite("DiggingDynamite");
    public static Item ItemGhostDynamite = new ItemGhostDynamite("GhostDynamite");
    public static Item ItemCubicDynamite = new ItemCubicDynamite("CubicDynamite");
    public static Item ItemEruptingDynamite = new ItemEruptingDynamite("EruptingDynamite");
    public static Item ItemChemicalDynamite = new ItemChemicalDynamite("ChemicalDynamite");
    public static Item ItemFloatingDynamite = new ItemFloatingDynamite("FloatingDynamite");
    public static Item ItemIceDynamite = new ItemIceDynamite("IceDynamite");
    public static Item ItemTimerDynamite = new ItemTimerDynamite("TimerDynamite");
    public static Item ItemReactionDynamite = new ItemReactionDynamite("ReactionDynamite");
    public static Item ItemAnimalDynamite = new ItemAnimalDynamite("AnimalDynamite");
    public static Item ItemFloatingIslandDynamite = new ItemFloatingIslandDynamite("FloatingIslandDynamite");
    public static Item ItemDynamiteFirework = new ItemDynamiteFirework("DynamiteFirework");
    public static Item ItemSpiralDynamite = new ItemSpiralDynamite("SpiralDynamite");
    public static Item ItemGroveDynamite = new ItemGroveDynamite("GroveDynamite");
    public static Item ItemSphereDynamite = new ItemSphereDynamite("SphereDynamite");
    public static Item ItemArrowDynamite = new ItemArrowDynamite("ArrowDynamite");
    public static Item ItemLightningDynamite = new ItemLightningDynamite("LightningDynamite");
    public static Item ItemUranium = new ItemUranium("Uranium");

    public static void register() {
        setRegister(ItemDynamite);
        setRegister(ItemDynamitex5);
        setRegister(ItemDynamitex20);
        setRegister(ItemDynamitex100);
        setRegister(ItemDynamitex500);
        setRegister(ItemMeteorDynamite);
        setRegister(ItemFlatDynamite);
        setRegister(ItemMiningFlatDynamite);
        setRegister(ItemCompactDynamite);
        setRegister(ItemFireDynamite);
        setRegister(ItemSnowDynamite);
        setRegister(ItemOceanDynamite);
        setRegister(ItemHellFireDynamite);
        setRegister(ItemVaporizeDynamite);
        setRegister(ItemEnderDynamite);
        setRegister(ItemNuclearDynamite);
        setRegister(ItemDiggingDynamite);
        setRegister(ItemGhostDynamite);
        setRegister(ItemCubicDynamite);
        setRegister(ItemEruptingDynamite);
        setRegister(ItemChemicalDynamite);
        setRegister(ItemFloatingDynamite);
        setRegister(ItemIceDynamite);
        setRegister(ItemTimerDynamite);
        setRegister(ItemReactionDynamite);
        setRegister(ItemAnimalDynamite);
        setRegister(ItemFloatingIslandDynamite);
        setRegister(ItemDynamiteFirework);
        setRegister(ItemSpiralDynamite);
        setRegister(ItemGroveDynamite);
        setRegister(ItemSphereDynamite);
        setRegister(ItemArrowDynamite);
        setRegister(ItemLightningDynamite);
        setRegister(ItemUranium);
    }

    @SideOnly(Side.CLIENT)
    public static void registerRender() {
        setRender(ItemDynamite);
        setRender(ItemDynamitex5);
        setRender(ItemDynamitex20);
        setRender(ItemDynamitex100);
        setRender(ItemDynamitex500);
        setRender(ItemMeteorDynamite);
        setRender(ItemFlatDynamite);
        setRender(ItemMiningFlatDynamite);
        setRender(ItemCompactDynamite);
        setRender(ItemFireDynamite);
        setRender(ItemSnowDynamite);
        setRender(ItemOceanDynamite);
        setRender(ItemHellFireDynamite);
        setRender(ItemVaporizeDynamite);
        setRender(ItemEnderDynamite);
        setRender(ItemNuclearDynamite);
        setRender(ItemDiggingDynamite);
        setRender(ItemGhostDynamite);
        setRender(ItemCubicDynamite);
        setRender(ItemEruptingDynamite);
        setRender(ItemChemicalDynamite);
        setRender(ItemFloatingDynamite);
        setRender(ItemIceDynamite);
        setRender(ItemTimerDynamite);
        setRender(ItemReactionDynamite);
        setRender(ItemAnimalDynamite);
        setRender(ItemFloatingIslandDynamite);
        setRender(ItemDynamiteFirework);
        setRender(ItemSpiralDynamite);
        setRender(ItemGroveDynamite);
        setRender(ItemSphereDynamite);
        setRender(ItemArrowDynamite);
        setRender(ItemLightningDynamite);
        setRender(ItemUranium);
    }

    private static void setRegister(Item item) {
        ForgeRegistries.ITEMS.register(item);
    }

    @SideOnly(Side.CLIENT)
    private static void setRender(Item item) {
        Minecraft.getMinecraft().getRenderItem().getItemModelMesher().register(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }
}
