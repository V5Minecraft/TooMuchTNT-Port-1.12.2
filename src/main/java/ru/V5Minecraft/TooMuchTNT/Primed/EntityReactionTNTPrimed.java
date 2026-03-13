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
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionParticleChemical;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionReactionTNT;

public class EntityReactionTNTPrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;

   public ExplosionReactionTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionReactionTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionReactionTNT explosion = new ExplosionReactionTNT(super.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      return explosion;
   }

   public EntityReactionTNTPrimed(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.ReactionTNTfuse;
      super.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      super.fallDistance = super.height / 2.0F;
   }

   public EntityReactionTNTPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float) (Math.random() * 3.141592653589793D * 2.0D);
      super.motionX = (double) (-((float) Math.sin((double) f)) * 0.02F);
      super.motionY = 0.20000000298023224D;
      super.motionZ = (double) (-((float) Math.cos((double) f)) * 0.02F);
      this.fuse = ExplosionConstants.ReactionTNTfuse;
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
         super.motionY *= 0.0D;
      }

      if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 99) {
         super.motionX *= 0.0D;
         super.motionY += 0.03399999910593033D;
         super.motionZ *= 0.0D;
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 100) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 103) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 106) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 109) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 112) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 115) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 118) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 121) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 124) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 127) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 130) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 133) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 136) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 139) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 142) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 145) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 148) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 151) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 154) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 157) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 160) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 163) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 166) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 169) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 172) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 175) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 178) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 181) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 184) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 187) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 190) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 193) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 196) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 199) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 202) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 205) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 208) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 211) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 214) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 217) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 220) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 223) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 226) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 229) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 231) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 234) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 237) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 240) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 243) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 246) {
         this.explode();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 100) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 103) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 106) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 109) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 112) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 115) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 118) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 121) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 124) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 127) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 130) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 133) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 136) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 139) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 142) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 145) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 148) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 151) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 154) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 157) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 160) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 163) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 166) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 169) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 172) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 175) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 178) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 181) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 184) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 187) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 190) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 193) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 196) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 199) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 202) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 205) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 208) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 211) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 214) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 217) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 220) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 223) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 226) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 229) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 231) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 234) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 237) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 240) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 243) {
         this.explode1();
      }

      if (this.fuse == ExplosionConstants.ReactionTNTfuse - 246) {
         this.explode1();
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         this.explode();
      } else {
         if (this.fuse <= ExplosionConstants.ReactionTNTfuse && this.fuse >= ExplosionConstants.ReactionTNTfuse - 5) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 5 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 10) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.1D, super.posZ + 0.2D, 0.5D, 2.0D, 2.0D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 10 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 15) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.2D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 15 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 20) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.3D, super.posZ - 0.2D, 0.5D, 2.0D, 2.0D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 20 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 25) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.2D, super.posY + 1.0D, super.posZ - 0.2D, 1.0D, 5.0D, 0.0D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 25 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 30) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.3D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 30 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 35) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.1D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 35 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 40) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.2D, super.posY + 1.1D, super.posZ + 0.2D, 0.5D, 2.0D, 2.0D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 40 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 45) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 45 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 50) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.3D, super.posZ - 0.4D, 0.2D, 0.5D, 0.2D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 50 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 55) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.1D, super.posZ - 0.2D, 1.0D, 5.0D, 0.0D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 55 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 60) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.2D, super.posY + 1.1D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 60 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 65) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.2D, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 65 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 70) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.1D, super.posZ + 0.4D, 1.0D, 5.0D, 0.0D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 70 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 75) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.2D, super.posY + 1.0D, super.posZ - 0.1D, 0.5D, 2.0D, 2.0D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 75 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 80) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.4D, super.posY + 1.1D, super.posZ - 0.4D, 0.2D, 0.5D, 0.2D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 80 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 85) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.4D, super.posY + 1.0D, super.posZ - 0.2D, 0.5D, 2.0D, 2.0D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 85 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 90) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.2D, super.posY + 1.3D, super.posZ + 0.2D, 1.0D, 5.0D, 0.0D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 90 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 95) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.2D, super.posY + 1.1D, super.posZ - 0.2D, 0.2D, 0.5D, 0.2D, new int[0]);
         }

         if (this.fuse <= ExplosionConstants.ReactionTNTfuse - 95 && this.fuse >= ExplosionConstants.ReactionTNTfuse - 100) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.3D, super.posY + 1.3D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
         }
      }

   }

   private void explode() {
      double x = 30.0D * (double) (-((float) Math.sin((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random();
      double y = 30.0D * (double) (-((float) Math.tan((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random();
      double z = 30.0D * (double) (-((float) Math.cos((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random();
      double x2 = super.posX + x;
      double y2 = super.posY + y;
      double z2 = super.posZ + z;
      float f = ExplosionConstants.ReactionTNTsize;
      if (!super.world.isRemote) {
         this.createExplosion(this, x2, y2, z2, f, true);
      }

      ExplosionParticleChemical explosion = new ExplosionParticleChemical(super.world, (Entity) null, x2, y2, z2, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
   }

   private void explode1() {
      double x = 30.0D * (double) (-((float) Math.sin((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random();
      double y = 30.0D * (double) (-((float) Math.tan((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random();
      double z = 30.0D * (double) (-((float) Math.cos((double) ((float) (Math.random() * 3.141592653589793D * 2.0D))))) * Math.random();
      double x2 = super.posX + x;
      double y2 = super.posY + y;
      double z2 = super.posZ + z;
      float f = ExplosionConstants.ReactionTNTsize;
      if (!super.world.isRemote) {
         this.createExplosion(this, x2, y2, z2, f, true);
      }

      ExplosionParticleChemical explosion = new ExplosionParticleChemical(super.world, (Entity) null, x2, y2, z2, f);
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
