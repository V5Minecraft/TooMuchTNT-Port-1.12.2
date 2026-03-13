package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionNuclearDynamite;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionNuclearTNT2;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionParticleNuclear;

public class EntityNuclearDynamite extends EntityThrowable {
   public EntityNuclearDynamite(World par1World) {
      super(par1World);
   }

   public EntityNuclearDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
   }

   public EntityNuclearDynamite(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void onImpact(RayTraceResult par1RayTraceResult) {
      if (par1RayTraceResult.entityHit != null) {
         byte b0 = 0;
         par1RayTraceResult.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), (float)b0);
      }

      for(int i = 0; i < 8; ++i) {
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY, super.posZ, 1.0D, 5.0D, 0.0D, new int[0]);
      }

      float f = ExplosionConstants.NuclearDynamitesize;
      if (!super.world.isRemote) {
         ExplosionNuclearDynamite explosion = new ExplosionNuclearDynamite(super.world, (Entity)null, super.posX, super.posY, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      ExplosionParticleNuclear explosion = new ExplosionParticleNuclear(super.world, (Entity)null, super.posX, super.posY, super.posZ, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      float f1 = 15.0F;
      ExplosionNuclearTNT2 explosion1 = new ExplosionNuclearTNT2(super.world, (Entity)null, super.posX + 30.0D, super.posY + 5.0D, super.posZ, f1);
      explosion1.doExplosionA();
      explosion1.doExplosionB(true);
      ExplosionNuclearTNT2 explosion2 = new ExplosionNuclearTNT2(super.world, (Entity)null, super.posX - 30.0D, super.posY + 5.0D, super.posZ, f1);
      explosion2.doExplosionA();
      explosion2.doExplosionB(true);
      ExplosionNuclearTNT2 explosion3 = new ExplosionNuclearTNT2(super.world, (Entity)null, super.posX, super.posY + 5.0D, super.posZ + 30.0D, f1);
      explosion3.doExplosionA();
      explosion3.doExplosionB(true);
      ExplosionNuclearTNT2 explosion4 = new ExplosionNuclearTNT2(super.world, (Entity)null, super.posX, super.posY + 5.0D, super.posZ - 30.0D, f1);
      explosion4.doExplosionA();
      explosion4.doExplosionB(true);
      this.setDead();
   }

   public void onUpdate() {
      super.onUpdate();
      super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.3D, super.posZ, 1.0D, 5.0D, 0.0D, new int[0]);
   }
}
