package ru.V5Minecraft.TooMuchTNT.Explosions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Primed.EntityAnimalTNTPrimed;
import ru.V5Minecraft.TooMuchTNT.Register.RegisterBlocks;

public class ExplosionAnimalTNT {
    public boolean isFlaming = false;
    public boolean DropsBlocks;
    public boolean isSmoking;
    private int field_77289_h;
    private Random explosionRNG;
    private World worldObj;
    public double explosionX;
    public double explosionY;
    public double explosionZ;
    public Entity exploder;
    public float explosionSize;
    public List affectedBlockPositions;
    private Map field_77288_k;
    private Explosion TNT;

    public ExplosionAnimalTNT(World par1World, Entity par2Entity, double par3, double par5, double par7, float par9) {
        this.DropsBlocks = ExplosionConstants.DropsBlocks;
        this.isSmoking = true;
        this.field_77289_h = ExplosionConstants.AnimalTNTsmoothness;
        this.explosionRNG = new Random();
        this.affectedBlockPositions = new ArrayList();
        this.field_77288_k = new HashMap();
        this.TNT = new Explosion(this.worldObj, this.exploder, this.explosionX, this.explosionY, this.explosionZ, this.explosionSize, this.affectedBlockPositions);
        this.worldObj = par1World;
        this.exploder = par2Entity;
        this.explosionSize = par9;
        this.explosionX = par3;
        this.explosionY = par5;
        this.explosionZ = par7;
    }

    public void doExplosionA() {
        float f = this.explosionSize;
        HashSet hashset = new HashSet();

        int i;
        int j;
        int k;
        double d0;
        double d1;
        double d2;
        for (i = 0; i < this.field_77289_h; ++i) {
            for (j = 0; j < this.field_77289_h; ++j) {
                for (k = 0; k < this.field_77289_h; ++k) {
                    if (i == 0 || i == this.field_77289_h - 1 || j == 0 || j == this.field_77289_h - 1 || k == 0 || k == this.field_77289_h - 1) {
                        double d3 = (double) ((float) i / ((float) this.field_77289_h - 1.0F) * 2.0F - 1.0F);
                        double d4 = (double) ((float) j / ((float) this.field_77289_h - 1.0F) * 2.0F - 1.0F);
                        double d5 = (double) ((float) k / ((float) this.field_77289_h - 1.0F) * 2.0F - 1.0F);
                        double d6 = Math.sqrt(d3 * d3 + d4 * d4 + d5 * d5);
                        d3 /= d6;
                        d4 /= d6;
                        d5 /= d6;
                        float f1 = this.explosionSize * (0.7F + this.worldObj.rand.nextFloat() * 0.6F);
                        d0 = this.explosionX;
                        d1 = this.explosionY;
                        d2 = this.explosionZ;

                        for (float f2 = 0.3F; f1 > 0.0F; f1 -= f2 * 0.75F) {
                            BlockPos blockpos = new BlockPos(d0, d1, d2);
                            int l = MathHelper.floor(d0);
                            int i1 = MathHelper.floor(d1);
                            int j1 = MathHelper.floor(d2);
                            IBlockState iblockstate = this.worldObj.getBlockState(blockpos);
                            if (iblockstate.getMaterial() != Material.AIR && iblockstate.getBlock() != RegisterBlocks.AnimalTNTBlock) {
                                float f3 = this.exploder != null ? this.exploder.getExplosionResistance(this.TNT, this.worldObj, blockpos, iblockstate) : iblockstate.getBlock().getExplosionResistance(this.worldObj, blockpos, (Entity) null, this.TNT);
                                f1 -= (f3 + 1000.0F) * f2;
                            }

                            if (f1 > 0.0F && (this.exploder == null || this.exploder.canExplosionDestroyBlock(this.TNT, this.worldObj, blockpos, iblockstate, f1))) {
                                hashset.add(blockpos);
                            }

                            d0 += d3 * (double) f2;
                            d1 += d4 * (double) f2;
                            d2 += d5 * (double) f2;
                        }
                    }
                }
            }
        }

        this.affectedBlockPositions.addAll(hashset);
        this.explosionSize *= 2.0F;
        i = MathHelper.floor(this.explosionX - (double) this.explosionSize - 1.0D);
        j = MathHelper.floor(this.explosionX + (double) this.explosionSize + 1.0D);
        k = MathHelper.floor(this.explosionY - (double) this.explosionSize - 1.0D);
        int l1 = MathHelper.floor(this.explosionY + (double) this.explosionSize + 1.0D);
        int i2 = MathHelper.floor(this.explosionZ - (double) this.explosionSize - 1.0D);
        int j2 = MathHelper.floor(this.explosionZ + (double) this.explosionSize + 1.0D);
        List list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this.exploder, new AxisAlignedBB((double) i, (double) k, (double) i2, (double) j, (double) l1, (double) j2));
        Vec3d vec3 = new Vec3d(this.explosionX, this.explosionY, this.explosionZ);

        for (int k2 = 0; k2 < list.size(); ++k2) {
            Entity entity = (Entity) list.get(k2);
            double d7 = entity.getDistance(this.explosionX, this.explosionY, this.explosionZ) / (double) this.explosionSize;
            if (d7 <= 1.0D) {
                d0 = entity.posX - this.explosionX;
                d1 = entity.posY + (double) entity.getEyeHeight() - this.explosionY;
                d2 = entity.posZ - this.explosionZ;
                double d8 = (double) MathHelper.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
                if (d8 != 0.0D) {
                    d0 /= d8;
                    d1 /= d8;
                    d2 /= d8;
                    double d9 = (double) this.worldObj.getBlockDensity(vec3, entity.getEntityBoundingBox());
                    double d10 = (1.5D - d7) * d9;
                    if (entity instanceof EntityLivingBase) {
                      double d11 = EnchantmentProtection.getBlastDamageReduction((EntityLivingBase) entity, d10);
                        entity.motionX += d0 * d11;
                        entity.motionY += d1 * d11;
                        entity.motionZ += d2 * d11;
                        if (entity instanceof EntityPlayer) {
                            this.field_77288_k.put((EntityPlayer) entity, new Vec3d(d0 * d10, d1 * d10, d2 * d10));
                        }
                    }
                }
            }
        }

        this.explosionSize = f;
    }

    public void doExplosionB(boolean par1) {
        EntitySkeleton entitySkeleton;
        if (!this.worldObj.isRemote) {
            entitySkeleton = new EntitySkeleton(this.worldObj);
            entitySkeleton.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entitySkeleton);
        }

        EntityCreeper entityCreeper;
        if (!this.worldObj.isRemote) {
            entityCreeper = new EntityCreeper(this.worldObj);
            entityCreeper.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityCreeper);
        }

        EntityZombie entityZombie;
        if (!this.worldObj.isRemote) {
            entityZombie = new EntityZombie(this.worldObj);
            entityZombie.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityZombie);
        }

        EntityEnderman entityEnderman;
        if (!this.worldObj.isRemote) {
            entityEnderman = new EntityEnderman(this.worldObj);
            entityEnderman.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityEnderman);
        }

        EntityPig entityPig;
        if (!this.worldObj.isRemote) {
            entityPig = new EntityPig(this.worldObj);
            entityPig.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityPig);
        }

        EntityCow entityCow;
        if (!this.worldObj.isRemote) {
            entityCow = new EntityCow(this.worldObj);
            entityCow.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityCow);
        }

        EntityChicken entityChicken;
        if (!this.worldObj.isRemote) {
            entityChicken = new EntityChicken(this.worldObj);
            entityChicken.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityChicken);
        }

        EntitySpider entitySpider;
        if (!this.worldObj.isRemote) {
            entitySpider = new EntitySpider(this.worldObj);
            entitySpider.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entitySpider);
        }

        EntitySlime entitySlime;
        if (!this.worldObj.isRemote) {
            entitySlime = new EntitySlime(this.worldObj);
            entitySlime.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entitySlime);
        }

        EntityPigZombie entityPigZombie;
        if (!this.worldObj.isRemote) {
            entityPigZombie = new EntityPigZombie(this.worldObj);
            entityPigZombie.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityPigZombie);
        }

        EntitySheep entitySheep;
        if (!this.worldObj.isRemote) {
            entitySheep = new EntitySheep(this.worldObj);
            entitySheep.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entitySheep);
        }

        EntityWolf entityWolf;
        if (!this.worldObj.isRemote) {
            entityWolf = new EntityWolf(this.worldObj);
            entityWolf.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityWolf);
        }

        EntityMooshroom entityMooshroom;
        if (!this.worldObj.isRemote) {
            entityMooshroom = new EntityMooshroom(this.worldObj);
            entityMooshroom.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityMooshroom);
        }

        EntityOcelot entityOcelot;
        if (!this.worldObj.isRemote) {
            entityOcelot = new EntityOcelot(this.worldObj);
            entityOcelot.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityOcelot);
        }

        EntityBlaze entityBlaze;
        if (!this.worldObj.isRemote) {
            entityBlaze = new EntityBlaze(this.worldObj);
            entityBlaze.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityBlaze);
        }

        EntityMagmaCube entityMagmaCube;
        if (!this.worldObj.isRemote) {
            entityMagmaCube = new EntityMagmaCube(this.worldObj);
            entityMagmaCube.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityMagmaCube);
        }

        EntityCaveSpider entityCaveSpider;
        if (!this.worldObj.isRemote) {
            entityCaveSpider = new EntityCaveSpider(this.worldObj);
            entityCaveSpider.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityCaveSpider);
        }

        EntityVillager entityVillager;
        if (!this.worldObj.isRemote) {
            entityVillager = new EntityVillager(this.worldObj);
            entityVillager.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityVillager);
        }

        EntityRabbit entityRabbit;
        if (!this.worldObj.isRemote) {
            entityRabbit = new EntityRabbit(this.worldObj);
            entityRabbit.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityRabbit);
        }

        EntityHorse entityHorse;
        if (!this.worldObj.isRemote) {
            entityHorse = new EntityHorse(this.worldObj);
            entityHorse.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityHorse);
        }

        if (!this.worldObj.isRemote) {
            entitySkeleton = new EntitySkeleton(this.worldObj);
            entitySkeleton.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entitySkeleton);
        }

        if (!this.worldObj.isRemote) {
            entityCreeper = new EntityCreeper(this.worldObj);
            entityCreeper.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityCreeper);
        }

        if (!this.worldObj.isRemote) {
            entityZombie = new EntityZombie(this.worldObj);
            entityZombie.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityZombie);
        }

        if (!this.worldObj.isRemote) {
            entityEnderman = new EntityEnderman(this.worldObj);
            entityEnderman.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityEnderman);
        }

        if (!this.worldObj.isRemote) {
            entityPig = new EntityPig(this.worldObj);
            entityPig.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityPig);
        }

        if (!this.worldObj.isRemote) {
            entityCow = new EntityCow(this.worldObj);
            entityCow.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityCow);
        }

        if (!this.worldObj.isRemote) {
            entityChicken = new EntityChicken(this.worldObj);
            entityChicken.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityChicken);
        }

        if (!this.worldObj.isRemote) {
            entitySpider = new EntitySpider(this.worldObj);
            entitySpider.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entitySpider);
        }

        if (!this.worldObj.isRemote) {
            entitySlime = new EntitySlime(this.worldObj);
            entitySlime.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entitySlime);
        }

        if (!this.worldObj.isRemote) {
            entityPigZombie = new EntityPigZombie(this.worldObj);
            entityPigZombie.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityPigZombie);
        }

        if (!this.worldObj.isRemote) {
            entitySheep = new EntitySheep(this.worldObj);
            entitySheep.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entitySheep);
        }

        if (!this.worldObj.isRemote) {
            entityWolf = new EntityWolf(this.worldObj);
            entityWolf.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityWolf);
        }

        if (!this.worldObj.isRemote) {
            entityMooshroom = new EntityMooshroom(this.worldObj);
            entityMooshroom.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityMooshroom);
        }

        if (!this.worldObj.isRemote) {
            entityOcelot = new EntityOcelot(this.worldObj);
            entityOcelot.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityOcelot);
        }

        if (!this.worldObj.isRemote) {
            entityBlaze = new EntityBlaze(this.worldObj);
            entityBlaze.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityBlaze);
        }

        if (!this.worldObj.isRemote) {
            entityMagmaCube = new EntityMagmaCube(this.worldObj);
            entityMagmaCube.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityMagmaCube);
        }

        if (!this.worldObj.isRemote) {
            entityCaveSpider = new EntityCaveSpider(this.worldObj);
            entityCaveSpider.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityCaveSpider);
        }

        if (!this.worldObj.isRemote) {
            entityVillager = new EntityVillager(this.worldObj);
            entityVillager.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityVillager);
        }

        if (!this.worldObj.isRemote) {
            entityRabbit = new EntityRabbit(this.worldObj);
            entityRabbit.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityRabbit);
        }

        if (!this.worldObj.isRemote) {
            entityHorse = new EntityHorse(this.worldObj);
            entityHorse.setLocationAndAngles(this.explosionX, this.explosionY, this.explosionZ, 0.0F, 0.0F);
            this.worldObj.spawnEntity(entityHorse);
        }

        this.worldObj.playSound(null, this.explosionX, this.explosionY, this.explosionZ, SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.BLOCKS, 4.0F, (1.0F + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2F) * 0.7F);
        if (this.explosionSize >= 2.0F && this.isSmoking) {
            this.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_HUGE, this.explosionX, this.explosionY, this.explosionZ, 1.0D, 0.0D, 0.0D, new int[0]);
        } else {
            this.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_HUGE, this.explosionX, this.explosionY, this.explosionZ, 1.0D, 0.0D, 0.0D, new int[0]);
        }

        BlockPos blockpos;
        Iterator iterator;
        if (this.isSmoking) {
            iterator = this.affectedBlockPositions.iterator();

            while (iterator.hasNext()) {
                blockpos = (BlockPos) iterator.next();
                IBlockState iblockstate = this.worldObj.getBlockState(blockpos);
                Block block = iblockstate.getBlock();
                if (par1) {
                    double d0 = (double) ((float) blockpos.getX() + this.worldObj.rand.nextFloat());
                    double d1 = (double) ((float) blockpos.getY() + this.worldObj.rand.nextFloat());
                    double d2 = (double) ((float) blockpos.getZ() + this.worldObj.rand.nextFloat());
                    double d3 = d0 - this.explosionX;
                    double d4 = d1 - this.explosionY;
                    double d5 = d2 - this.explosionZ;
                    double d6 = (double) MathHelper.sqrt(d3 * d3 + d4 * d4 + d5 * d5);
                    d3 /= d6;
                    d4 /= d6;
                    d5 /= d6;
                    double d7 = 0.5D / (d6 / (double) this.explosionSize + 0.1D);
                    d7 *= (double) (this.worldObj.rand.nextFloat() * this.worldObj.rand.nextFloat() + 0.3F);
                    d3 *= d7;
                    d4 *= d7;
                    d5 *= d7;
                    this.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_NORMAL, (d0 + this.explosionX * 1.0D) / 2.0D, (d1 + this.explosionY * 1.0D) / 2.0D, (d2 + this.explosionZ * 1.0D) / 2.0D, d3, d4, d5, new int[0]);
                    this.worldObj.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, d0, d1, d2, d3, d4, d5, new int[0]);
                }

                if (iblockstate.getMaterial() != Material.AIR) {
                    if (this.DropsBlocks && block.canDropFromExplosion(this.TNT)) {
                        block.dropBlockAsItemWithChance(this.worldObj, blockpos, this.worldObj.getBlockState(blockpos), 1.0F / this.explosionSize, 0);
                    }

                    block.onBlockExploded(this.worldObj, blockpos, this.TNT);
                }
            }
        }

        if (this.isFlaming) {
            iterator = this.affectedBlockPositions.iterator();

            while (iterator.hasNext()) {
                blockpos = (BlockPos) iterator.next();
                int i = blockpos.getX();
                int j = blockpos.getY();
                int k = blockpos.getZ();
                BlockPos blockpos1 = new BlockPos(i, j, k);
                BlockPos blockpos2 = new BlockPos(i, j - 1, k);
                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR && this.worldObj.getBlockState(blockpos2).isFullBlock() && this.explosionRNG.nextInt(3) == 0) {
                    this.worldObj.setBlockState(new BlockPos(i, j, k), Blocks.FIRE.getDefaultState());
                }
            }
        }
    }

    public Map func_77277_b() {
        return this.field_77288_k;
    }

    public EntityLivingBase func_94613_c() {
        return this.exploder == null ? null : (this.exploder instanceof EntityAnimalTNTPrimed ? ((EntityAnimalTNTPrimed) this.exploder).func_94083_c() : (this.exploder instanceof EntityLivingBase ? (EntityLivingBase) this.exploder : null));
    }
}
