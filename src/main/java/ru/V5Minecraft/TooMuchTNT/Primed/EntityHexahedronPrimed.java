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
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionHexahedron;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionHexahedron2;

public class EntityHexahedronPrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;

   public EntityHexahedronPrimed(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.Hexahedronfuse;
      super.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      super.fallDistance = super.height / 2.0F;
   }

   public EntityHexahedronPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * 3.141592653589793D * 2.0D);
      super.motionX = (double)(-((float)Math.sin((double)f)) * 0.02F);
      super.motionY = 0.20000000298023224D;
      super.motionZ = (double)(-((float)Math.cos((double)f)) * 0.02F);
      this.fuse = ExplosionConstants.Hexahedronfuse;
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

      if (this.fuse == this.fuse / 2) {
         float f = ExplosionConstants.TNTx20size;
         ExplosionHexahedron2 explosion = new ExplosionHexahedron2(super.world, (Entity)null, super.posX + 0.0D, super.posY + 2.5D, super.posZ + 0.0D, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         this.explode();
      } else {
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY + 2.5D, super.posZ + 2.0D, -0.5D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY + 2.5D, super.posZ + 2.0D, 0.0D, -0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY + 2.5D, super.posZ + 2.0D, 0.0D, 0.0D, -0.5D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY - 1.5D, super.posZ - 2.0D, 0.5D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY - 1.5D, super.posZ - 2.0D, 0.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY - 1.5D, super.posZ - 2.0D, 0.0D, 0.0D, 0.5D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY + 2.5D, super.posZ + 2.0D, 0.5D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY + 2.5D, super.posZ + 2.0D, 0.0D, -0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY + 2.5D, super.posZ + 2.0D, 0.0D, 0.0D, -0.5D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY - 1.5D, super.posZ + 2.0D, -0.5D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY - 1.5D, super.posZ + 2.0D, 0.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY - 1.5D, super.posZ + 2.0D, 0.0D, 0.0D, -0.5D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY + 2.5D, super.posZ - 2.0D, -0.5D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY + 2.5D, super.posZ - 2.0D, 0.0D, -0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY + 2.5D, super.posZ - 2.0D, 0.0D, 0.0D, 0.5D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY - 1.5D, super.posZ + 2.0D, 0.5D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY - 1.5D, super.posZ + 2.0D, 0.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY - 1.5D, super.posZ + 2.0D, 0.0D, 0.0D, -0.5D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY + 2.5D, super.posZ - 2.0D, 0.5D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY + 2.5D, super.posZ - 2.0D, 0.0D, -0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY + 2.5D, super.posZ - 2.0D, 0.0D, 0.0D, 0.5D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY - 1.5D, super.posZ - 2.0D, -0.5D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY - 1.5D, super.posZ - 2.0D, 0.0D, 0.5D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY - 1.5D, super.posZ - 2.0D, 0.0D, 0.0D, 0.5D, new int[0]);
      }

   }

   private void explode() {
      float f = ExplosionConstants.HouseTNTsize;
      ExplosionHexahedron explosion1 = new ExplosionHexahedron(super.world, (Entity)null, super.posX + 0.0D, super.posY - 10.0D, super.posZ + 0.0D, f);
      explosion1.doExplosionA();
      explosion1.doExplosionB(true);
      ExplosionHexahedron explosion2 = new ExplosionHexahedron(super.world, (Entity)null, super.posX + 0.0D, super.posY - 5.0D, super.posZ + 0.0D, f);
      explosion2.doExplosionA();
      explosion2.doExplosionB(true);
      ExplosionHexahedron explosion3 = new ExplosionHexahedron(super.world, (Entity)null, super.posX + 0.0D, super.posY + 0.0D, super.posZ + 0.0D, f);
      explosion3.doExplosionA();
      explosion3.doExplosionB(true);
      ExplosionHexahedron explosion4 = new ExplosionHexahedron(super.world, (Entity)null, super.posX + 0.0D, super.posY + 5.0D, super.posZ + 0.0D, f);
      explosion4.doExplosionA();
      explosion4.doExplosionB(true);
      ExplosionHexahedron explosion5 = new ExplosionHexahedron(super.world, (Entity)null, super.posX + 0.0D, super.posY + 10.0D, super.posZ + 0.0D, f);
      explosion5.doExplosionA();
      explosion5.doExplosionB(true);
   }

   protected void writeEntityToNBT(NBTTagCompound par1NBTTagCompound) {
      par1NBTTagCompound.setByte("Fuse", (byte)this.fuse);
   }

   protected void readEntityFromNBT(NBTTagCompound par1NBTTagCompound) {
      this.fuse = par1NBTTagCompound.getByte("Fuse");
   }

   @SideOnly(Side.CLIENT)
   public float getShadowSize() {
      return 1.0F;
   }

   public EntityLivingBase func_94083_c() {
      return this.tntPlacedBy;
   }
}
