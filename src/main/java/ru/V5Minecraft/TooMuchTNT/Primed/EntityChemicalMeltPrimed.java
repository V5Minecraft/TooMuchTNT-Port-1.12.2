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
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionChemicalMelt;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionParticleChemical;

public class EntityChemicalMeltPrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;

   public ExplosionChemicalMelt createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
      return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
   }

   public ExplosionChemicalMelt newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
      ExplosionChemicalMelt explosion = new ExplosionChemicalMelt(super.world, par1Entity, par2, par4, par6, par8);
      explosion.isSmoking = par10;
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      if (!par10) {
         explosion.affectedBlockPositions.clear();
      }

      return explosion;
   }

   public EntityChemicalMeltPrimed(World par1World) {
      super(par1World);
      this.fuse = ExplosionConstants.ChemicalMeltfuse;
      super.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      super.fallDistance = super.height / 2.0F;
   }

   public EntityChemicalMeltPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * 3.141592653589793D * 2.0D);
      super.motionX = (double)(-((float)Math.sin((double)f)) * 1.0F) * Math.random();
      super.motionY = Math.abs(0.5D * Math.random()) + Math.abs(Math.random() * 0.5D);
      super.motionZ = (double)(-((float)Math.cos((double)f)) * 1.0F) * Math.random();
      this.fuse = ExplosionConstants.ChemicalMeltfuse;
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
      super.motionY -= 0.10999999910593034D;
      this.move(MoverType.SELF, super.motionX, super.motionY, super.motionZ);
      super.motionX *= 0.9800000190734863D;
      super.motionY *= 0.9800000190734863D;
      super.motionZ *= 0.9800000190734863D;
      if (super.onGround) {
         super.motionX *= 0.699999988079071D;
         super.motionZ *= 0.699999988079071D;
         super.motionY *= -0.5D;
         this.explode();
      }

      if (super.collided) {
         this.explode();
      }

      if (this.fuse-- <= 0) {
         this.setDead();
         this.explode();
      } else {
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.5D, super.posZ, 1.0D, 5.0D, 0.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX + 0.2D, super.posY + 0.5D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX - 0.2D, super.posY + 0.5D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.5D, super.posZ + 0.2D, 0.2D, 0.5D, 0.2D, new int[0]);
         super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 0.5D, super.posZ - 0.2D, 0.2D, 0.5D, 0.2D, new int[0]);
      }

   }

   private void explode() {
      float f = ExplosionConstants.ChemicalMeltsize;
      if (!super.world.isRemote) {
         this.createExplosion(this, super.posX, super.posY, super.posZ, f, true);
      }

      if (super.rand.nextInt(50) == 0) {
         ExplosionParticleChemical explosion = new ExplosionParticleChemical(super.world, (Entity)null, super.posX, super.posY, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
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
