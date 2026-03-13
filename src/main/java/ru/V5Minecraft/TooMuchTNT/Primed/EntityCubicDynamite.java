package ru.V5Minecraft.TooMuchTNT.Primed;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionCubicTNT;

public class EntityCubicDynamite extends EntityThrowable {
   public ExplosionCubicTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionCubicTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionCubicTNT explosion = new ExplosionCubicTNT(super.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      Iterator iterator = super.world.playerEntities.iterator();

      while(iterator.hasNext()) {
         EntityPlayer entityplayer = (EntityPlayer)iterator.next();
         if (entityplayer.getDistanceSq(par2, par4, par6) < 4096.0D) {
            ((EntityPlayerMP)entityplayer).connection.sendPacket(new SPacketExplosion(par2, par4, par6, par8, explosion.affectedBlockPositions, (Vec3d) explosion.func_77277_b().get(entityplayer)));
         }
      }

      return explosion;
   }

   public EntityCubicDynamite(World par1World) {
      super(par1World);
   }

   public EntityCubicDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
      super(par1World, par2EntityLivingBase);
   }

   public EntityCubicDynamite(World par1World, double par2, double par4, double par6) {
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
         float f = ExplosionConstants.CubicTNTsize;
         this.createExplosion(this, super.posX + 0.0D, super.posY + 0.0D, super.posZ + 0.0D, f, true);
         this.createExplosion(this, super.posX + 1.0D, super.posY + 0.0D, super.posZ + 0.0D, f, true);
         this.createExplosion(this, super.posX + 0.0D, super.posY + 1.0D, super.posZ + 0.0D, f, true);
         this.createExplosion(this, super.posX + 0.0D, super.posY + 0.0D, super.posZ + 1.0D, f, true);
         this.createExplosion(this, super.posX - 1.0D, super.posY + 0.0D, super.posZ + 0.0D, f, true);
         this.createExplosion(this, super.posX + 0.0D, super.posY - 1.0D, super.posZ + 0.0D, f, true);
         this.createExplosion(this, super.posX + 0.0D, super.posY + 0.0D, super.posZ - 1.0D, f, true);
         this.createExplosion(this, super.posX + 1.0D, super.posY + 1.0D, super.posZ + 0.0D, f, true);
         this.createExplosion(this, super.posX + 1.0D, super.posY + 0.0D, super.posZ + 1.0D, f, true);
         this.createExplosion(this, super.posX + 0.0D, super.posY + 1.0D, super.posZ + 1.0D, f, true);
         this.createExplosion(this, super.posX + 1.0D, super.posY - 1.0D, super.posZ + 0.0D, f, true);
         this.createExplosion(this, super.posX + 1.0D, super.posY + 0.0D, super.posZ - 1.0D, f, true);
         this.createExplosion(this, super.posX - 1.0D, super.posY + 1.0D, super.posZ + 0.0D, f, true);
         this.createExplosion(this, super.posX - 1.0D, super.posY + 0.0D, super.posZ + 1.0D, f, true);
         this.createExplosion(this, super.posX - 1.0D, super.posY - 1.0D, super.posZ + 0.0D, f, true);
         this.createExplosion(this, super.posX - 1.0D, super.posY + 0.0D, super.posZ - 1.0D, f, true);
         this.createExplosion(this, super.posX + 0.0D, super.posY - 1.0D, super.posZ + 1.0D, f, true);
         this.createExplosion(this, super.posX + 0.0D, super.posY + 1.0D, super.posZ - 1.0D, f, true);
         this.createExplosion(this, super.posX + 0.0D, super.posY - 1.0D, super.posZ - 1.0D, f, true);
         this.createExplosion(this, super.posX + 1.0D, super.posY + 1.0D, super.posZ + 1.0D, f, true);
         this.createExplosion(this, super.posX + 1.0D, super.posY + 1.0D, super.posZ - 1.0D, f, true);
         this.createExplosion(this, super.posX + 1.0D, super.posY - 1.0D, super.posZ + 1.0D, f, true);
         this.createExplosion(this, super.posX + 1.0D, super.posY - 1.0D, super.posZ - 1.0D, f, true);
         this.createExplosion(this, super.posX - 1.0D, super.posY + 1.0D, super.posZ + 1.0D, f, true);
         this.createExplosion(this, super.posX - 1.0D, super.posY - 1.0D, super.posZ + 1.0D, f, true);
         this.createExplosion(this, super.posX - 1.0D, super.posY + 1.0D, super.posZ - 1.0D, f, true);
         this.createExplosion(this, super.posX - 1.0D, super.posY - 1.0D, super.posZ - 1.0D, f, true);
         this.setDead();
      }

   }

   public void onUpdate() {
      super.onUpdate();
      super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY + 0.3D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
   }
}
