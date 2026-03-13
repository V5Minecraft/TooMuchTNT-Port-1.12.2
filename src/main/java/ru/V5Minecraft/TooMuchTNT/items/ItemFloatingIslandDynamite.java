package ru.V5Minecraft.TooMuchTNT.items;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Primed.EntityFloatingIslandDynamite;

public class ItemFloatingIslandDynamite extends Item {
    public ItemFloatingIslandDynamite(String name) {
        this.setRegistryName(name);
        this.setUnlocalizedName(name);
        this.setCreativeTab(null);
        this.maxStackSize = 64;
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack itemstack = player.getHeldItem(hand);

        if (!player.capabilities.isCreativeMode) {
            itemstack.shrink(1);
        }

        world.playSound(null, player.posX, player.posY, player.posZ, SoundEvents.ENTITY_ARROW_SHOOT, SoundCategory.PLAYERS, 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));

        if (!world.isRemote) {
            Vec3d look = player.getLookVec();
            EntityFloatingIslandDynamite dynamite = new EntityFloatingIslandDynamite(world, player);
            dynamite.shoot(look.x, look.y, look.z, 1.5F, 1.0F);
            world.spawnEntity(dynamite);
        }

        return new ActionResult<>(EnumActionResult.SUCCESS, itemstack);
    }
}
