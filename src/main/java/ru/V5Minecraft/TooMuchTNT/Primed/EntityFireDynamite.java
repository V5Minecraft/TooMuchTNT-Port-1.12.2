package ru.V5Minecraft.TooMuchTNT.Primed;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Explosions.ExplosionFireDynamite;

public class EntityFireDynamite extends EntityThrowable {
    public EntityFireDynamite(World par1World) {
        super(par1World);
    }

    public EntityFireDynamite(World par1World, EntityLivingBase par2EntityLivingBase) {
        super(par1World, par2EntityLivingBase);
    }

    public EntityFireDynamite(World par1World, double par2, double par4, double par6) {
        super(par1World, par2, par4, par6);
    }

    protected void onImpact(RayTraceResult par1RayTraceResult) {
        if (par1RayTraceResult.entityHit != null) {
            byte b0 = 0;
            par1RayTraceResult.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), (float) b0);
        }

        for (int i = 0; i < 8; ++i) {
            super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
        }

        float f = ExplosionConstants.FireDynamitesize;
        ExplosionFireDynamite explosion = new ExplosionFireDynamite(super.world, (Entity) null, super.posX, super.posY, super.posZ, f);
        explosion.doExplosionA();
        explosion.doExplosionB(true);
        if (!super.world.isRemote) {
            this.setDead();
        }

    }

    public void onUpdate() {
        super.onUpdate();
        super.world.spawnParticle(EnumParticleTypes.FLAME, super.posX, super.posY + 0.3D, super.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
    }
}
