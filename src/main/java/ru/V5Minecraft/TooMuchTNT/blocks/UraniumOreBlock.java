package ru.V5Minecraft.TooMuchTNT.blocks;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Enchantments;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Primed.EntityUranium2Primed;
import ru.V5Minecraft.TooMuchTNT.Primed.EntityUraniumPrimed;
import ru.V5Minecraft.TooMuchTNT.Register.RegisterItems;

public class UraniumOreBlock extends Block {
    private ThreadLocal<EntityPlayer> harvesters = new ThreadLocal();

    public UraniumOreBlock(String name) {
        super(Material.ROCK);
        this.setRegistryName(name);
        this.setUnlocalizedName(name);
        this.setCreativeTab(null);
    }

    @SideOnly(Side.CLIENT)
    public void onBlockDestroyedByExplosion(World worldIn, BlockPos pos, Explosion explosionIn) {
        if (!worldIn.isRemote) {
            EntityUraniumPrimed entitytntprimed = new EntityUraniumPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 0.5F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy(), 2.0F);
            entitytntprimed.fuse += 2;
            worldIn.spawnEntity(entitytntprimed);
        }
    }

    public void explode(World worldIn, BlockPos pos, EntityLivingBase igniter) {
        if (!worldIn.isRemote) {
            EntityUranium2Primed entitytntprimed = new EntityUranium2Primed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 0.5F), (double) ((float) pos.getZ() + 0.5F), igniter);
            worldIn.spawnEntity(entitytntprimed);
            worldIn.playSound(null, entitytntprimed.posX, entitytntprimed.posY, entitytntprimed.posZ, SoundEvents.ENTITY_ITEM_BREAK, SoundCategory.PLAYERS, 1.0F, 1.0F);
        }
    }

    public void onEntityCollidedWithBlock(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
        if (!worldIn.isRemote && entityIn instanceof EntityArrow) {
            EntityArrow entityarrow = (EntityArrow) entityIn;
            if (entityarrow.isBurning()) {
                this.explode(worldIn, pos, entityarrow.shootingEntity instanceof EntityLivingBase ? (EntityLivingBase) entityarrow.shootingEntity : null);
                worldIn.setBlockToAir(pos);
            }
        }
    }

    public boolean canDropFromExplosion(Explosion explosionIn) {
        return false;
    }

    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return RegisterItems.ItemUranium;
    }

    public int quantityDropped(Random var1) {
        return 1;
    }

    public void harvestBlock(World worldIn, EntityPlayer player, BlockPos pos, IBlockState state, TileEntity te, ItemStack itemStack) {
        Random ran = new Random();
        int explodeChance = ran.nextInt(2);
        System.out.println(explodeChance);
        int i;
        if (explodeChance == 0) {
            i = pos.getX();
            int j = pos.getY();
            int k = pos.getZ();
            EntityUraniumPrimed entitytntprimed = new EntityUraniumPrimed(worldIn, (double) ((float) i + 0.5F), (double) ((float) j + 0.5F), (double) ((float) k + 0.5F), player, ExplosionConstants.Uraniumsize);
            worldIn.spawnEntity(entitytntprimed);
            worldIn.playSound(null, entitytntprimed.posX, entitytntprimed.posY, entitytntprimed.posZ, SoundEvents.ENTITY_ITEM_BREAK, SoundCategory.PLAYERS, 1.0F, 1.0F);
        } else {
            this.harvesters.set(player);
            i = EnchantmentHelper.getEnchantmentLevel(Enchantments.FORTUNE, player.getHeldItemMainhand());
            this.dropBlockAsItem(worldIn, pos, state, i);
            this.harvesters.set((EntityPlayer) null);
        }
    }
}
