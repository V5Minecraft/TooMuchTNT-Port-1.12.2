package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionChemicalDynamite;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionParticleChemical;

public class EntityChemicalDynamite extends EntityThrowable {
   public ExplosionChemicalDynamite createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionChemicalDynamite newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionChemicalDynamite explosion = new ExplosionChemicalDynamite(super.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      return explosion;
   }

   public EntityChemicalDynamite(World par1World) {
      super(par1World);
   }

   public EntityChemicalDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
   }

   public EntityChemicalDynamite(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void onImpact(RayTraceResult par1RayTraceResult) {
      if (par1RayTraceResult.entityHit != null) {
         byte b0 = 0;
         par1RayTraceResult.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), (float)b0);
      }

      for(int i = 0; i < 8; ++i) {
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
      }

      float f = ExplosionConstants.ChemicalDynamitesize;
      if (!super.world.isRemote) {
         this.createExplosion(this, super.posX, super.posY, super.posZ, f, true);
      }

      ExplosionParticleChemical explosion = new ExplosionParticleChemical(super.world, (Entity)null, super.posX, super.posY, super.posZ, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
   }

   public void onUpdate() {
      super.onUpdate();
      super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.3D, super.posZ, 1.0D, 5.0D, 0.0D, new int[0]);
      super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.3D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
   }
}
