package ru.V5Minecraft.TooMuchTNT.Primed;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionCustomTNT;

public class EntityCustomTNTPrimed extends Entity {
    public int fuse;
    private EntityLivingBase tntPlacedBy;
    public boolean onImpact;
    public boolean GhostTNT;

    public ExplosionCustomTNT createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
        return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
    }

    public ExplosionCustomTNT newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
        ExplosionCustomTNT explosion = new ExplosionCustomTNT(super.world, par1Entity, par2, par4, par6, par8);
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

    public EntityCustomTNTPrimed(World par1World) {
        super(par1World);
        this.onImpact = ExplosionConstants.CustomTNTexplodesOnImpactToGround;
        this.GhostTNT = ExplosionConstants.CustomTNTfallsThroughBlocks;
        this.fuse = ExplosionConstants.CustomTNTfuseLength;
        super.preventEntitySpawning = true;
        this.setSize(0.98F, 0.98F);
        if (this.GhostTNT) {
            super.fallDistance = super.height / 2.0F - 60.0F;
        } else {
            super.fallDistance = super.height / 2.0F;
        }

    }

    public EntityCustomTNTPrimed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
        this(par1World);
        this.setPosition(par2, par4, par6);
        float f = (float) (Math.random() * 3.141592653589793D * 2.0D);
        super.motionX = (double) (-((float) Math.sin((double) f)) * 0.02F * 1.0F * (float) ExplosionConstants.CustomTNTradiusOfMovementOnXaxis);
        super.motionY = 0.20000000298023224D * ExplosionConstants.CustomTNTjumpHeight;
        super.motionZ = (double) (-((float) Math.cos((double) f)) * 0.02F * 1.0F * (float) ExplosionConstants.CustomTNTradiusOfMovementOnXaxis);
        this.fuse = ExplosionConstants.CustomTNTfuseLength;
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
        super.motionY -= 0.03999999910593033D * ExplosionConstants.CustomTNTfallingSpeed;
        this.move(MoverType.SELF, super.motionX, super.motionY, super.motionZ);
        super.motionX *= 0.9800000190734863D;
        super.motionY *= 0.9800000190734863D;
        super.motionZ *= 0.9800000190734863D;
        if (super.onGround) {
            super.motionX *= 0.699999988079071D;
            super.motionZ *= 0.699999988079071D;
            super.motionY *= -0.5D;
        }

        if (this.onImpact && super.onGround) {
            float f = (float) ExplosionConstants.CustomTNTsize;
            ExplosionCustomTNT explosion = new ExplosionCustomTNT(super.world, (Entity) null, super.posX, super.posY, super.posZ, f);
            explosion.doExplosionA();
            explosion.doExplosionB(true);
            this.setDead();
        }

        if (this.fuse-- <= 0) {
            this.setDead();
            if (!super.world.isRemote) {
                this.explode();
            }
        } else {
            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 10) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 10 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 20) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 5.0D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 20 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 30) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 30 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 40) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 0.5D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 40 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 50) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 50 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 60) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 2.0D, 0.5D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 60 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 70) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 2.0D, 2.0D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 70 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 80) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, -2.0D, -2.0D, -2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 80 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 90) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 90 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 100) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 5.0D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 100 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 110) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 110 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 120) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 0.5D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 120 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 130) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 130 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 140) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 2.0D, 0.5D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 140 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 150) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 2.0D, 2.0D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 150 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 160) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, -2.0D, -2.0D, -2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 160 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 170) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 170 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 180) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 5.0D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 180 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 190) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 190 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 200) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 0.5D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 200 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 210) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 210 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 220) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 2.0D, 0.5D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 220 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 230) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 2.0D, 2.0D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 230 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 240) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, -2.0D, -2.0D, -2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 240 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 250) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 250 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 260) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 5.0D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 260 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 270) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 270 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 280) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 0.5D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 280 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 290) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 290 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 300) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 2.0D, 0.5D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 300 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 310) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 2.0D, 2.0D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 310 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 320) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, -2.0D, -2.0D, -2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 320 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 360) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 360 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 400) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 5.0D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 400 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 440) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.5D, 2.0D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 440 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 480) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 4.0D, 0.5D, 0.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 480 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 520) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.2D, 0.5D, 0.2D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 520 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 560) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 2.0D, 0.5D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 560 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 600) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 2.0D, 2.0D, 2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 600 && this.fuse >= ExplosionConstants.CustomTNTfuseLength - 640) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, -2.0D, -2.0D, -2.0D, new int[0]);
            }

            if (this.fuse <= ExplosionConstants.CustomTNTfuseLength - 640) {
                super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY + 1.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            }
        }

    }

    private void explode() {
        float f = 1.0F * (float) ExplosionConstants.CustomTNTsize;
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
