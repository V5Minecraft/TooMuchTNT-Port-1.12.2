package ru.V5Minecraft.TooMuchTNT.blocks;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Primed.EntityMeteorShowerTNTPrimed;

public class MeteorShowerTNTBlock extends Block {
   public MeteorShowerTNTBlock(String name) {
      super(Material.TNT);
      this.setUnlocalizedName(name);
      this.setRegistryName(name);
      this.setCreativeTab(null);
   }

   @SideOnly(Side.CLIENT)
   public void onBlockAdded(World worldIn, BlockPos pos, IBlockState state) {
      super.onBlockAdded(worldIn, pos, state);
      if (worldIn.isBlockPowered(pos)) {
         this.onBlockDestroyedByPlayer(worldIn, pos, state);
         worldIn.setBlockToAir(pos);
      }

   }

   public void onNeighborBlockChange(World worldIn, BlockPos pos, IBlockState state, Block neighborBlock) {
      if (worldIn.isBlockPowered(pos)) {
         this.onBlockDestroyedByPlayer(worldIn, pos, state);
         worldIn.setBlockToAir(pos);
      }

   }

   public int quantityDropped(Random par1Random) {
      return 1;
   }

   public void onBlockDestroyedByExplosion(World worldIn, BlockPos pos, Explosion explosionIn) {
      if (!worldIn.isRemote) {
         EntityMeteorShowerTNTPrimed entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 200.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 300.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 400.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 500.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 600.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 700.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 800.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 900.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 1000.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 1100.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 1200.0F), (double) ((float) pos.getZ() + 0.5F), explosionIn.getExplosivePlacedBy());
         worldIn.spawnEntity(entitytntprimed);
      }
   }

   public void explode(World worldIn, BlockPos pos, IBlockState state, EntityLivingBase igniter) {
      if (!worldIn.isRemote) {
         EntityMeteorShowerTNTPrimed entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 200.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
         worldIn.playSound(null, entitytntprimed.posX, entitytntprimed.posY, entitytntprimed.posZ, SoundEvents.ENTITY_TNT_PRIMED, SoundCategory.BLOCKS, 1000.0F, 2.0F);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 300.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 400.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 500.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 600.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 700.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 800.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 900.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 1000.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 1100.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
         entitytntprimed = new EntityMeteorShowerTNTPrimed(worldIn, (double) ((float) pos.getX() + 0.5F), (double) ((float) pos.getY() + 1200.0F), (double) ((float) pos.getZ() + 0.5F), igniter);
         worldIn.spawnEntity(entitytntprimed);
      }
   }

   public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      ItemStack itemstack = playerIn.getHeldItem(hand);
      if (!itemstack.isEmpty() && (itemstack.getItem() == Items.FLINT_AND_STEEL || itemstack.getItem() == Items.FIRE_CHARGE)) {
         this.explode(worldIn, pos, state, playerIn);
         worldIn.setBlockState(pos, Blocks.AIR.getDefaultState(), 11);
         if (itemstack.getItem() == Items.FLINT_AND_STEEL) {
            itemstack.damageItem(1, playerIn);
         } else if (!playerIn.capabilities.isCreativeMode) {
            itemstack.shrink(1);
         }

         return true;
      } else {
         return super.onBlockActivated(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
      }
   }

   public void onEntityCollidedWithBlock(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
      if (!worldIn.isRemote && entityIn instanceof EntityArrow) {
         EntityArrow entityarrow = (EntityArrow) entityIn;
         if (entityarrow.isBurning()) {
            this.explode(worldIn, pos, state, entityarrow.shootingEntity instanceof EntityLivingBase ? (EntityLivingBase) entityarrow.shootingEntity : null);
            worldIn.setBlockToAir(pos);
         }
      }
   }

   public boolean canDropFromExplosion(Explosion explosionIn) {
      return false;
   }
}
