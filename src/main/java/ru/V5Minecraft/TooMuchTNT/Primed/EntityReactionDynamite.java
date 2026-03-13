package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionParticleChemical;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionReactionTNT;

public class EntityReactionDynamite extends EntityThrowable {
   public int fuse;

   public ExplosionReactionTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionReactionTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionReactionTNT explosion = new ExplosionReactionTNT(super.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      return explosion;
   }

   public EntityReactionDynamite(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.ReactionDynamitefuse;
   }

   public EntityReactionDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
      this.fuse = ExplosionConstants.ReactionDynamitefuse;
   }

   public EntityReactionDynamite(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void onImpact(RayTraceResult par1RayTraceResult) {
      if (par1RayTraceResult.entityHit != null) {
         byte b0 = 0;
         par1RayTraceResult.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), (float) b0);
      }

      for (int i = 0; i < 8; ++i) {
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.3D, super.posZ, 1.0D, 5.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.3D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
      }

      this.setVelocity(0.0D, 0.0D, 0.0D);
      this.fuse = 40;
   }

   public void onUpdate() {
      super.onUpdate();
      if (this.fuse-- <= 0) {
         this.setDead();
         float f = ExplosionConstants.ReactionDynamitesize;
         if (!super.world.isRemote) {
            this.createExplosion(this, super.posX, super.posY, super.posZ, f, true);
         }

         ExplosionParticleChemical explosion = new ExplosionParticleChemical(super.world, (Entity) null, super.posX, super.posY, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      } else {
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.3D, super.posZ, 1.0D, 5.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.3D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
      }

      if (this.fuse <= 40) {
         this.setVelocity(0.0D, 0.0D, 0.0D);
      }

      if (this.fuse == 39) {
         this.explode();
      }

      if (this.fuse == 36) {
         this.explode();
      }

      if (this.fuse == 33) {
         this.explode();
      }

      if (this.fuse == 30) {
         this.explode();
      }

      if (this.fuse == 27) {
         this.explode();
      }

      if (this.fuse == 24) {
         this.explode();
      }

      if (this.fuse == 21) {
         this.explode();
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
      double x = 15.0D * (double) (-((float) Math.sin((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random();
      double y = 15.0D * (Math.random() - 0.75D);
      double z = 15.0D * (double) (-((float) Math.cos((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random();
      double x2 = super.posX + x;
      double y2 = super.posY + y;
      double z2 = super.posZ + z;
      float f = ExplosionConstants.ReactionDynamitesize;
      if (!super.world.isRemote) {
         this.createExplosion(this, x2, y2, z2, f, true);
      }

      ExplosionParticleChemical explosion = new ExplosionParticleChemical(super.world, (Entity) null, x2, y2, z2, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
   }
}
