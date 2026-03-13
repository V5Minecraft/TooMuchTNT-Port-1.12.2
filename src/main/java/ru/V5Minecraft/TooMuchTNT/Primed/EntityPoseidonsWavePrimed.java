package ru.V5Minecraft.TooMuchTNT.Primed;

import java.util.Iterator;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.WorldInfo;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionPoseidonsWave;

public class EntityPoseidonsWavePrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;

   public ExplosionPoseidonsWave createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionPoseidonsWave newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionPoseidonsWave explosion = new ExplosionPoseidonsWave(super.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      Iterator iterator = super.world.playerEntities.iterator();

      while (iterator.hasNext()) {
         EntityPlayer entityplayer = (EntityPlayer) iterator.next();
         if (entityplayer.getDistanceSq(par2, par4, par6) < 4096.0D) {
            ((EntityPlayerMP) entityplayer).connection.sendPacket(new SPacketExplosion(par2, par4, par6, par8, explosion.affectedBlockPositions, (Vec3d) explosion.func_77277_b().get(entityplayer)));
         }
      }

      return explosion;
   }

   public EntityPoseidonsWavePrimed(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.PoseidonsWavefuse;
      super.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      super.fallDistance = super.height / 2.0F;
   }

   public EntityPoseidonsWavePrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float) (Math.random() * 3.141592653589793D * 2.0D);
      super.motionX = (double) (-((float) Math.sin((double) f)) * 0.02F);
      super.motionY = 0.20000000298023224D;
      super.motionZ = (double) (-((float) Math.cos((double) f)) * 0.02F);
      this.fuse = ExplosionConstants.PoseidonsWavefuse;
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
         if (!super.world.isRemote) {
            this.explode();
         }
      } else {
         double x = 4.0D * (double) (-((float) Math.sin((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random();
         double y = 4.0D * (double) (-((float) Math.tan((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random() + 0.5D;
         double z = 4.0D * (double) (-((float) Math.cos((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random();
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.WATER_SPLASH, super.posX + x, super.posY + y, super.posZ + z, 0.0D, 0.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
      }

   }

   private void explode() {
      int i = 1000;
      if (!super.world.isRemote) {
         MinecraftServer server = super.world.getMinecraftServer();
         if (server != null) {
            WorldServer worldserver = server.getWorld(0);
            WorldInfo worldinfo = worldserver.getWorldInfo();
            worldinfo.setRainTime(i);
            worldinfo.setThunderTime(i);
            worldinfo.setRaining(true);
            worldinfo.setThundering(true);
         }
      }
      float f = ExplosionConstants.PoseidonsWavesize;
      this.createExplosion(this, super.posX, super.posY, super.posZ, f, true);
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
