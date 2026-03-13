package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionArrowDynamite;

public class EntityArrowDynamite extends EntityThrowable {
   public ExplosionArrowDynamite createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionArrowDynamite newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionArrowDynamite explosion = new ExplosionArrowDynamite(super.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      return explosion;
   }

   public EntityArrowDynamite(World par1World) {
      super(par1World);
   }

   public EntityArrowDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
   }

   public EntityArrowDynamite(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void onImpact(RayTraceResult par1RayTraceResult) {
      if (par1RayTraceResult.entityHit != null) {
         byte b0 = 0;
         par1RayTraceResult.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), (float)b0);
      }

      for(int i = 0; i < 8; ++i) {
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
      }

      if (!super.world.isRemote) {
         float f = ExplosionConstants.ArrowDynamitesize;
         this.createExplosion(this, super.posX, super.posY, super.posZ, f, true);
         this.setDead();
      }

   }

   public void onUpdate() {
      super.onUpdate();
      super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY + 0.3D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
   }
}
