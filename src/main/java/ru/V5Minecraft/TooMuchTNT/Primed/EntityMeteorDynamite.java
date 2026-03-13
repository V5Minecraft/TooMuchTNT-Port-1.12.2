package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class EntityMeteorDynamite extends EntityThrowable {
   public EntityMeteorDynamite(World par1World) {
      super(par1World);
   }

   public EntityMeteorDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
   }

   public EntityMeteorDynamite(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void onImpact(RayTraceResult par1RayTraceResult) {
      if (par1RayTraceResult.entityHit != null) {
         byte b0 = 0;
         par1RayTraceResult.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), (float) b0);
      }

      for (int i = 0; i < 8; ++i) {
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
      }

      if (!super.world.isRemote) {
         EntityMeteorDynamitePrimed entity = new EntityMeteorDynamitePrimed(super.world, (double) ((float) super.posX), (double) ((float) super.posY + 256.0F + 0.5F), (double) ((float) super.posZ), this.getThrower());
         super.world.spawnEntity(entity);
         super.world.playSound(null, entity.posX, entity.posY, entity.posZ, SoundEvents.ENTITY_TNT_PRIMED, SoundCategory.BLOCKS, 1000.0F, 1000.0F);
         this.setDead();
      }
   }

   public void onUpdate() {
      super.onUpdate();
      super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX, super.posY + 0.3D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
   }
}
