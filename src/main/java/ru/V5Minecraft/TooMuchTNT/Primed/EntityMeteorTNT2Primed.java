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
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionMeteorTNT;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionMeteorTNT2;

public class EntityMeteorTNT2Primed extends Entity {
    public int fuse;
    private EntityLivingBase tntPlacedBy;
    ExplosionMeteorTNT meteor;

    public ExplosionMeteorTNT2 createExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9) {
        return this.newExplosion(par1Entity, par2, par4, par6, par8, par9, par9);
    }

    public ExplosionMeteorTNT2 newExplosion(Entity par1Entity, double par2, double par4, double par6, float par8, boolean par9, boolean par10) {
        ExplosionMeteorTNT2 explosion = new ExplosionMeteorTNT2(super.world, par1Entity, par2, par4, par6, par8);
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

    public EntityMeteorTNT2Primed(World par1World) {
        super(par1World);
        this.fuse = ExplosionConstants.MeteorTNTfuse;
        super.preventEntitySpawning = true;
        this.setSize(4.9F, 4.9F);
        super.fallDistance = super.height / 8.0F;
    }

    public EntityMeteorTNT2Primed(World par1World, double par2, double par4, double par6, EntityLivingBase par8EntityLivingBase) {
        this(par1World);
        this.setPosition(par2, par4, par6);
        float f = (float) (Math.random() * 3.141592653589793D * 2.0D);
        super.motionX = (double) (-((float) Math.sin((double) f)) * 0.02F);
        super.motionY = 0.0D;
        super.motionZ = (double) (-((float) Math.cos((double) f)) * 0.02F);
        this.fuse = ExplosionConstants.MeteorTNTfuse;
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
        super.motionY -= 0.17D;
        this.move(MoverType.SELF, super.motionX, super.motionY, super.motionZ);
        super.motionX *= 0.0D;
        super.motionY *= 0.9800000190734863D;
        super.motionZ *= 0.0D;
        if (super.onGround) {
            super.motionX *= 0.0D;
            super.motionZ *= 0.0D;
            super.motionY *= -1.5D;
            this.setDead();
            float f = ExplosionConstants.MeteorTNTsize;
            if (!super.world.isRemote) {
                this.createExplosion(this, super.posX, super.posY + 35.0D, super.posZ, f, true);
            }
        }

        if (this.fuse-- <= 0) {
            this.setDead();
        } else {
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX, super.posY + 7.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX + 3.0D, super.posY + 2.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX, super.posY + 4.0D, super.posZ + 3.0D, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX - 3.0D, super.posY + 4.0D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX, super.posY + 5.0D, super.posZ - 3.0D, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX + 3.0D, super.posY + 4.3D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX, super.posY + 2.0D, super.posZ + 3.0D, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX - 3.0D, super.posY + 4.0D, super.posZ + 2.0D, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX + 1.0D, super.posY + 3.5D, super.posZ - 3.0D, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX + 3.0D, super.posY + 6.5D, super.posZ + 3.0D, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.LAVA, super.posX - 3.0D, super.posY + 4.5D, super.posZ - 3.0D, 0.0D, 0.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY + 7.0D, super.posZ, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 1.0D, super.posY + 7.0D, super.posZ, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY + 7.0D, super.posZ + 1.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 1.0D, super.posY + 7.0D, super.posZ, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY + 7.0D, super.posZ - 1.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 1.0D, super.posY + 7.0D, super.posZ + 1.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 1.0D, super.posY + 7.0D, super.posZ + 1.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 1.0D, super.posY + 7.0D, super.posZ - 1.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 1.0D, super.posY + 7.0D, super.posZ - 1.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 3.0D, super.posY + 7.0D, super.posZ, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 3.0D, super.posY + 7.0D, super.posZ, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY + 7.0D, super.posZ + 3.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX, super.posY + 7.0D, super.posZ - 3.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY + 7.0D, super.posZ + 2.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX + 2.0D, super.posY + 7.0D, super.posZ - 2.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY + 7.0D, super.posZ + 2.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, super.posX - 2.0D, super.posY + 7.0D, super.posZ - 2.0D, 0.0D, 1.0D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX + 0.5D, super.posY + 7.0D, super.posZ, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX + 3.0D, super.posY + 2.0D, super.posZ + 1.0D, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX + 1.0D, super.posY + 4.0D, super.posZ + 3.0D, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX - 3.0D, super.posY + 4.0D, super.posZ + 1.0D, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 5.0D, super.posZ - 3.0D, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX + 3.0D, super.posY + 4.3D, super.posZ, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 2.0D, super.posZ + 3.0D, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX - 3.0D, super.posY + 4.0D, super.posZ + 2.0D, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX + 2.0D, super.posY - 0.5D, super.posZ - 3.0D, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX + 3.0D, super.posY + 6.5D, super.posZ + 2.0D, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX - 3.0D, super.posY - 1.0D, super.posZ - 3.0D, 0.0D, 0.5D, 0.0D, new int[0]);
            super.world.spawnParticle(EnumParticleTypes.EXPLOSION_HUGE, super.posX, super.posY + 3.5D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            this.setFire(15);
        }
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
