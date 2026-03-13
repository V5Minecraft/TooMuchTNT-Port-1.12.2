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
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionPickleHam2;

public class EntityPickleHam2Primed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;

   public EntityPickleHam2Primed(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.SandFirework2fuse;
      super.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      super.fallDistance = super.height / 2.0F;
   }

   public EntityPickleHam2Primed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * 3.141592653589793D * 2.0D);
      super.motionX = (double)(-((float)Math.sin((double)f)) * 0.75F);
      super.motionY = 1.0000000029802323D;
      super.motionZ = (double)(-((float)Math.cos((double)f)) * 0.75F);
      this.fuse = ExplosionConstants.SandFirework2fuse;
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
      super.motionY -= 0.05999999910593033D;
      this.move(MoverType.SELF, super.motionX, super.motionY, super.motionZ);
      super.motionX *= 0.9800000190734863D;
      super.motionY *= 0.9800000190734863D;
      super.motionZ *= 0.9800000190734863D;
      if (super.onGround) {
         super.motionX *= 0.0D;
         super.motionZ *= 0.0D;
         super.motionY *= -0.5D;
         this.setDead();
         this.explode();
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
      }

   }

   private void explode() {
      float f = ExplosionConstants.EasterEggsize;
      if (!super.world.isRemote) {
         ExplosionPickleHam2 explosion = new ExplosionPickleHam2(super.world, (Entity)null, super.posX, super.posY, super.posZ, f);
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
