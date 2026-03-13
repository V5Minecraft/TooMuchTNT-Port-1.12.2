package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionGravityTNT;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionGravityTNT2;

public class EntityGravityTNTPrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;

   public EntityGravityTNTPrimed(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.GravityTNTfuse;
      super.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      super.fallDistance = super.height / 2.0F;
   }

   public EntityGravityTNTPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float) (Math.random() * 3.141592653589793D * 2.0D);
      super.motionX = (double) (-((float) Math.sin((double) f)) * 0.02F);
      super.motionY = 0.20000000298023224D;
      super.motionZ = (double) (-((float) Math.cos((double) f)) * 0.02F);
      this.fuse = ExplosionConstants.GravityTNTfuse;
      super.prevPosX = par2;
      super.prevPosY = par4;
      super.prevPosZ = par6;
      this.tntPlacedBy = par8EntityLivingBase;
   }

   protected void entityInit() {
   }

   protected boolean canTriggerWalking() {
      return true;
   }

   public boolean canBeCollidedWith() {
      return !super.isDead;
   }

   public void onUpdate() {
      super.prevPosX = super.posX;
      super.prevPosY = super.posY;
      super.prevPosZ = super.posZ;
      --super.motionY;
      this.move(MoverType.SELF, super.motionX, super.motionY, super.motionZ);
      super.motionX *= 0.9800000190734863D;
      super.motionY *= 0.9800000190734863D;
      super.motionZ *= 0.9800000190734863D;
      if (super.onGround) {
         super.motionX *= 0.699999988079071D;
         super.motionZ *= 0.699999988079071D;
         super.motionY *= -0.5D;
      }

      float f;
      ExplosionGravityTNT explosion;
      if (this.fuse == ExplosionConstants.GravityTNTfuse - 100) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 103) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 106) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 109) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 112) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 115) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 118) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 121) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 124) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 127) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 130) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 133) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 136) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 139) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 142) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 145) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 148) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 151) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 154) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 157) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 160) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 163) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 166) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 169) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 172) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 175) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 178) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 181) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 184) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 187) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 190) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 193) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse == ExplosionConstants.GravityTNTfuse - 196) {
         f = ExplosionConstants.GravityTNTsize;
         explosion = new ExplosionGravityTNT(super.world, (Entity) null, super.posX, super.posY + 2.0D, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         this.explode();
      } else {
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 1.0D, super.posY + 0.5D, super.posZ, -0.1D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 1.0D, super.posY + 0.5D, super.posZ, 0.1D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY + 0.5D, super.posZ + 1.0D, 0.0D, 0.0D, -0.1D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY + 0.5D, super.posZ - 1.0D, 0.0D, 0.0D, 0.1D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 0.7D, super.posY + 0.5D, super.posZ + 0.7D, -0.07D, 0.0D, -0.07D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 0.7D, super.posY + 0.5D, super.posZ + 0.7D, 0.07D, 0.0D, -0.07D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 0.7D, super.posY + 0.5D, super.posZ - 0.7D, -0.07D, 0.0D, 0.07D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 0.7D, super.posY + 0.5D, super.posZ - 0.7D, 0.07D, 0.0D, 0.07D, new int[0]);
      }

   }

   private void explode() {
      float f = ExplosionConstants.GravityTNTsize;
      ExplosionGravityTNT2 explosion = new ExplosionGravityTNT2(super.world, (Entity) null, super.posX, super.posY, super.posZ, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
   }

   protected void writeEntityToNBT(NBTTagCompound par1NBTTagCompound) {
      par1NBTTagCompound.setByte("Fuse", (byte) this.fuse);
   }

   protected void readEntityFromNBT(NBTTagCompound par1NBTTagCompound) {
      this.fuse = par1NBTTagCompound.getByte("Fuse");
   }

   @SideOnly(Side.CLIENT)
   public float getShadowSize() {
      return 0.0F;
   }

   public EntityLivingBase func_94083_c() {
      return this.tntPlacedBy;
   }
}
