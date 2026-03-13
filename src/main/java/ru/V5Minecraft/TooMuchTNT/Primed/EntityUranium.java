package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionUranium2;

public class EntityUranium extends EntityThrowable {
    public EntityUranium(World par1World) {
        super(par1World);
    }

    public EntityUranium(World par1World, EntityLivingBase par2EntityLivingBase) {
        super(par1World, par2EntityLivingBase);
    }

    public EntityUranium(World par1World, double par2, double par4, double par6) {
        super(par1World, par2, par4, par6);
    }

    @Override
    protected void onImpact(RayTraceResult par1RayTraceResult) {
        if (par1RayTraceResult.entityHit != null) {
            byte b0 = 0;
            par1RayTraceResult.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), (float) b0);
        }

        for (int i = 0; i < 8; ++i) {
            super.world.spawnParticle(EnumParticleTypes.REDSTONE, super.posX, super.posY, super.posZ, 1.0D, 5.0D, 0.0D, new int[0]);
        }

        float f = ExplosionConstants.UraniumThrowablesize;
        ExplosionUranium2 explosion = new ExplosionUranium2(super.world, (Entity) null, super.posX, super.posY, super.posZ, f);
        explosion.doExplosionA();
        explosion.doExplosionB(true);
        this.setDead();
    }

    public void onUpdate() {
        super.onUpdate();
        float f3 = this.getGravityVelocity();
        super.motionY -= (double) f3 * 2.0D;
    }
}
