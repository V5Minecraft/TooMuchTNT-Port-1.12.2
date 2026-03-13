package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionLightningTNT;

public class EntityLightningDynamite extends EntityThrowable {
   public int fuse;

   public ExplosionLightningTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionLightningTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionLightningTNT explosion = new ExplosionLightningTNT(super.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      return explosion;
   }

   public EntityLightningDynamite(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.ReactionDynamitefuse;
   }

   public EntityLightningDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
      this.fuse = ExplosionConstants.ReactionDynamitefuse;
   }

   public EntityLightningDynamite(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void onImpact(RayTraceResult par1RayTraceResult) {
      if (par1RayTraceResult.entityHit != null) {
         byte b0 = 0;
         par1RayTraceResult.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), (float)b0);
      }

      for(int i = 0; i < 8; ++i) {
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.3D, super.posZ, 1.5D, 1.5D, 0.8D, new int[0]);
      }

      this.setVelocity(0.0D, 0.0D, 0.0D);
      this.fuse = 19;
   }

   public void onUpdate() {
      super.onUpdate();
      if (this.fuse-- <= 0) {
         this.setDead();
         float f = ExplosionConstants.ReactionDynamitesize;
         if (!super.world.isRemote) {
            this.createExplosion(this, super.posX, super.posY, super.posZ, f, true);
         }
      } else {
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.3D, super.posZ, 1.5D, 1.5D, 0.8D, new int[0]);
      }

      if (this.fuse <= 19) {
         this.setVelocity(0.0D, 0.0D, 0.0D);
      }

      if (this.fuse == 18) {
         this.explode();
      }

      if (this.fuse == 15) {
         this.explode();
      }

      if (this.fuse == 12) {
         this.explode();
      }

      if (this.fuse == 9) {
         this.explode();
      }

      if (this.fuse == 6) {
         this.explode();
      }

      if (this.fuse == 3) {
         this.explode();
      }

   }

   private void explode() {
      int number = 10;
      double x = super.posX + (double)super.world.rand.nextInt(number) - (double)(number / 2);
      double z = super.posZ + (double)super.world.rand.nextInt(number) - (double)(number / 2);
      double y;
      if (super.world.getBlockState(new BlockPos(x, super.posY - 1.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 2.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 1.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 3.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 2.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 4.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 3.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 5.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 4.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 6.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 5.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 7.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 6.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 8.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 7.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 9.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 8.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 10.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 9.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 11.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 10.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 12.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 11.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY - 13.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY - 12.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY + 1.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY + 2.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY + 1.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY + 3.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY + 2.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY + 4.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY + 3.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY + 5.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY + 4.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY + 6.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY + 5.0D;
      } else if (super.world.getBlockState(new BlockPos(x, super.posY + 7.0D, z)).getBlock().getDefaultState().isFullBlock()) {
         y = super.posY + 6.0D;
      } else {
         y = super.posY;
      }

      float f = ExplosionConstants.LightningDynamitesize;
      this.createExplosion(this, x, y, z, f, true);
   }
}
