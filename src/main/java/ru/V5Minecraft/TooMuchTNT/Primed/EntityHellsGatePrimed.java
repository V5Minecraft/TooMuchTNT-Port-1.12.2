package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionHellsGate;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionParticleFire;

public class EntityHellsGatePrimed extends Entity {
   public int fuse;
   private EntityLivingBase tntPlacedBy;
   BlockPos spawn;
   public static final PropertyEnum AXIS;

   public EntityHellsGatePrimed(World par1World) {
      super(par1World);
      this.spawn = super.world.getSpawnPoint();
      this.fuse = ExplosionConstants.HellsGatefuse;
      super.preventEntitySpawning = true;
      this.setSize(0.98F, 0.98F);
      super.fallDistance = super.height / 2.0F;
   }

   public EntityHellsGatePrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
      this(par1World);
      this.setPosition(par2, par4, par6);
      float f = (float)(Math.random() * 3.141592653589793D * 2.0D);
      super.motionX = (double)(-((float)Math.sin((double)f)) * 0.02F);
      super.motionY = 0.20000000298023224D;
      super.motionZ = (double)(-((float)Math.cos((double)f)) * 0.02F);
      this.fuse = ExplosionConstants.HellsGatefuse;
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

      if (this.fuse == 100) {
         this.ghastScream();
      }

      if (this.fuse == 88) {
         this.ghastScream();
      }

      if (this.fuse == 76) {
         this.ghastScream();
      }

      if (this.fuse == 68) {
         this.ghastScream();
      }

      if (this.fuse == 60) {
         this.ghastScream();
      }

      if (this.fuse == 52) {
         this.ghastScream();
      }

      if (this.fuse == 44) {
         this.ghastScream();
      }

      if (this.fuse == 40) {
         this.ghastScream();
      }

      if (this.fuse == 36) {
         this.ghastScream();
      }

      if (this.fuse == super.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == super.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == super.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == super.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == super.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == super.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == super.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse == super.world.rand.nextInt(32)) {
         this.ghastScream();
      }

      if (this.fuse-- <= 0) {
         this.ghastScream();
         this.setDead();
         this.explode();
         super.world.setSpawnPoint(new BlockPos(super.posX, super.posY, super.posZ));
      } else {
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.5D, super.posZ, 0.4D * (double)(-((float)Math.sin((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.tan((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), 0.4D * (double)(-((float)Math.cos((double)((float)(Math.random() * 3.141592653589793D * 2.0D))))), new int[0]);
         this.setFire(15);
         int current = (int)super.world.getWorldTime();
         int random = super.rand.nextInt(6);
         short shift;
         if (random == 0) {
            shift = -960;
         } else {
            shift = 480;
         }

         int time = current + shift;
         super.world.setWorldTime((long)time);
         BlockPos var5 = super.world.getSpawnPoint();
      }

   }

   private void explode() {
      float f = ExplosionConstants.HellsGatesize;
      if (!super.world.isRemote) {
         ExplosionHellsGate explosion = new ExplosionHellsGate(super.world, (Entity)null, super.posX, super.posY, super.posZ, f);
         explosion.doExplosionA();
         explosion.doExplosionB(true);
      }

      ExplosionParticleFire explosion = new ExplosionParticleFire(super.world, (Entity)null, super.posX, super.posY, super.posZ, f);
      explosion.doExplosionA();
      explosion.doExplosionB(true);
      this.portal();
   }

   private void portal() {
      if (!super.world.isRemote) {
         int rand = super.world.rand.nextInt(2);
         System.out.println(rand);
         if (rand == 0) {
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X), 2);
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X), 2);
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X), 2);
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X), 2);
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X), 2);
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.X), 2);
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 2.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
         } else {
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ + 1)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ - 1)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ + 2)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ - 1)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ - 1)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ - 1)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ - 1)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ + 2)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ + 2)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ + 2)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ + 2)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ + 1)), Blocks.OBSIDIAN.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z), 2);
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z), 2);
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z), 2);
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ + 1)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z), 2);
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ + 1)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z), 2);
            super.world.setBlockState(new BlockPos(super.posX, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ + 1)), Blocks.PORTAL.getDefaultState().withProperty(AXIS, Axis.Z), 2);
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ + 2)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ + 2)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ + 2)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ + 2)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ + 2)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX + 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight), (double)((int)super.posZ + 2)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ - 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ + 2)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ + 2)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ + 2)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ + 2)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 4), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 1), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 2), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
            super.world.setBlockState(new BlockPos(super.posX - 1.0D, (double)((int)super.posY + ExplosionConstants.FloatingIslandHeight + 3), (double)((int)super.posZ + 1)), Blocks.AIR.getDefaultState());
         }
      }

   }

   private void ghastScream() {
       this.world.playSound(null, this.posX, this.posY, this.posZ, SoundEvents.ENTITY_GHAST_SCREAM, SoundCategory.HOSTILE, 6.0F, 1.0F);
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

   static {
      AXIS = PropertyEnum.create("axis", Axis.class, new Axis[]{Axis.X, Axis.Z});
   }
}
