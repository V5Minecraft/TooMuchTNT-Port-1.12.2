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
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionChicxulubCrater;

public class EntityChicxulub2Primed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;
   public static double x;
   public static double y;

   public EntityChicxulub2Primed(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.MeteorTNTfuse;
      super.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      super.fallDistance = super.height / 2.0F;
      x = 1.0D;
      y = 1.0D;
   }

   public EntityChicxulub2Primed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * 3.141592653589793D * 2.0D);
      super.motionX = 0.0D;
      super.motionY = 0.0D;
      super.motionZ = 0.0D;
      this.fuse = ExplosionConstants.MeteorTNTfuse;
      super.prevPosX = par2;
      super.prevPosY = par4;
      super.prevPosZ = par6;
      this.tntPlacedBy = par8EntityLivingBase;
      x = 1.0D;
      y = 1.0D;
   }

   protected void entityInit() {
   }

   protected boolean canTriggerWalking() {
      return false;
   }

   public boolean canBeCollidedWith() {
      return !super.isDead;
   }

   public void onUpdate() {
      super.prevPosX = super.posX;
      super.prevPosY = super.posY;
      super.prevPosZ = super.posZ;
      super.motionY -= 0.015D;
      this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
      super.motionX *= 0.9800000190734863D;
      super.motionY *= 0.9800000190734863D;
      super.motionZ *= 0.9800000190734863D;
      if (super.onGround) {
         super.motionX *= 0.699999988079071D;
         super.motionZ *= 0.699999988079071D;
         super.motionY *= -0.5D;
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         if (!super.world.isRemote) {
            this.explode();
         }
      } else {
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
      }

   }

   private void explode() {
      float f = ExplosionConstants.ChicxulubCratersize;
      ExplosionChicxulubCrater explosion = new ExplosionChicxulubCrater(super.world, (Entity)null, super.posX, super.posY, super.posZ, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
   }

   protected void writeEntityToNBT(NBTTagCompound par1NBTTagCompound) {
      par1NBTTagCompound.setByte("Fuse", (byte)this.fuse);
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
