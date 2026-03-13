package ru.V5Minecraft.TooMuchTNT.Primed;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionPompeii;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionPompeiiLava;

public class EntityPompeiiPrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;

   public ExplosionPompeii createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionPompeii newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionPompeii explosion = new ExplosionPompeii(super.world, par1Entity, par2, par4, par6, par8);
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

   public EntityPompeiiPrimed(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.Pompeiifuse + 140;
      super.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      super.fallDistance = super.height / 2.0F;
   }

   public EntityPompeiiPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * 3.141592653589793D * 2.0D);
      super.motionX = (double)(-((float)Math.sin((double)f)) * 0.02F);
      super.motionY = 0.20000000298023224D;
      super.motionZ = (double)(-((float)Math.cos((double)f)) * 0.02F);
      this.fuse = ExplosionConstants.Pompeiifuse + 140;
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
      if (this.fuse == 140) {
         this.Rock32();
      }

      if (this.fuse == 130) {
         this.Rock8();
      }

      if (this.fuse == 120) {
         this.Rock32();
      }

      if (this.fuse == 110) {
         this.Rock8();
      }

      if (this.fuse == 100) {
         this.Rock32();
      }

      if (this.fuse == 90) {
         this.Rock8();
      }

      if (this.fuse == 80) {
         this.Rock32();
      }

      if (this.fuse == 70) {
         this.Rock8();
      }

      if (this.fuse == 60) {
         this.Rock32();
      }

      if (this.fuse == 50) {
         this.Rock8();
      }

      if (this.fuse == 40) {
         this.Rock32();
      }

      if (this.fuse == 30) {
         this.Rock8();
      }

      if (this.fuse == 20) {
         this.Rock32();
      }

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
         super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX, super.posY + 1.4D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.2D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 1.0D, super.posZ, 0.05D, 0.1D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 1.0D, super.posZ, -0.05D, 0.1D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.1D, 0.05D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.1D, -0.05D, new int[0]);
      }

   }

   private void explode() {
      float f = ExplosionConstants.Pompeiisize;
      float f1 = ExplosionConstants.PompeiiLavasize;
      this.createExplosion(this, super.posX, super.posY, super.posZ, f, true);
      ExplosionPompeiiLava explosion = new ExplosionPompeiiLava(super.world, (Entity)null, super.posX, super.posY + 5.0D, super.posZ, f1);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
   }

   public void Rock32() {
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      super.world.playSound(null, super.posX, super.posY, super.posZ, SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.BLOCKS, 10.0F, (1.0F + (super.world.rand.nextFloat() - super.world.rand.nextFloat()) * 0.2F) * 0.7F);
      super.world.playSound(null, super.posX, super.posY, super.posZ, SoundEvents.BLOCK_FIRE_EXTINGUISH, SoundCategory.BLOCKS, 20.0F, (1.0F + (super.world.rand.nextFloat() - super.world.rand.nextFloat()) * 0.2F) * 0.7F);
   }

   public void Rock8() {
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      this.Rock();
      super.world.playSound(null, super.posX, super.posY, super.posZ, SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.BLOCKS, 4.0F, (1.0F + (super.world.rand.nextFloat() - super.world.rand.nextFloat()) * 0.2F) * 0.7F);
      super.world.playSound(null, super.posX, super.posY, super.posZ, SoundEvents.BLOCK_FIRE_EXTINGUISH, SoundCategory.BLOCKS, 10.0F, (1.0F + (super.world.rand.nextFloat() - super.world.rand.nextFloat()) * 0.2F) * 0.7F);
   }

   public void Rock() {
      if (!super.world.isRemote) {
         EntityPompeiiRockPrimed entitytntprimed = new EntityPompeiiRockPrimed(super.world, super.posX, super.posY + 2.0D, super.posZ, (EntityLivingBase)null);
         super.world.spawnEntity(entitytntprimed);
         float f = (float)(Math.random() * 3.141592653589793D * 2.0D);
         entitytntprimed.motionX = (double)(-((float)Math.sin((double)f)) * 2.5F) * (Math.random() + 0.25D);
         entitytntprimed.motionY = Math.abs(4.0D * Math.random()) + 2.5D;
         entitytntprimed.motionZ = (double)(-((float)Math.cos((double)f)) * 2.5F) * (Math.random() + 0.25D);
      }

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
