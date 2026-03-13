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
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionParticleHam;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionPickleHam;

public class EntityPickleHamPrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;

   public EntityPickleHamPrimed(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.EasterEggfuse;
      super.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      super.fallDistance = super.height / 2.0F;
   }

   public EntityPickleHamPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * 3.141592653589793D * 2.0D);
      super.motionX = (double)(-((float)Math.sin((double)f)) * 0.02F);
      super.motionY = 0.20000000298023224D;
      super.motionZ = (double)(-((float)Math.cos((double)f)) * 0.02F);
      this.fuse = ExplosionConstants.EasterEggfuse;
      super.prevPosX = par2;
      super.prevPosY = par4;
      super.prevPosZ = par6;
      this.tntPlacedBy = par8EntityLivingBase;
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
      super.motionY -= 0.03999999910593033D;
      this.move(MoverType.SELF, super.motionX, super.motionY, super.motionZ);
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
         this.explode();
      } else {
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.0D, super.posZ + 0.4D, 4.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.0D, super.posZ + 0.4D, 4.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.0D, super.posZ - 0.4D, 4.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.0D, super.posZ - 0.4D, 4.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.5D, super.posY + 0.9D, super.posZ, 4.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.5D, super.posY + 0.9D, super.posZ, 4.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.9D, super.posZ + 0.5D, 4.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.9D, super.posZ - 0.5D, 4.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 2.2D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 2.2D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 2.2D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 2.2D, super.posY + 1.2D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 2.2D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 2.0D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 1.8D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 2.0D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 1.8D, super.posY + 1.2D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 2.0D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.8D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 1.0D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 1.2D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 1.4D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 1.2D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 1.0D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.8D, super.posY + 1.2D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 1.0D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 1.2D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 1.4D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.2D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.2D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.2D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.2D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.8D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.8D, super.posY + 1.2D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.8D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.8D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.8D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 1.0D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 1.2D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 1.0D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 1.6D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 1.6D, super.posY + 1.2D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 1.6D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 1.6D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 1.6D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 1.8D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 2.0D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 2.2D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 2.4D, super.posY + 1.8D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 2.4D, super.posY + 1.6D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 2.4D, super.posY + 1.4D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 2.4D, super.posY + 1.2D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 2.4D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
      }

   }

   private void explode() {
      float f = ExplosionConstants.EasterEggsize;
      if (!super.world.isRemote) {
         ExplosionPickleHam explosion = new ExplosionPickleHam(super.world, (Entity)null, super.posX, super.posY, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      ExplosionParticleHam explosion = new ExplosionParticleHam(super.world, (Entity)null, super.posX, super.posY, super.posZ, f);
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
