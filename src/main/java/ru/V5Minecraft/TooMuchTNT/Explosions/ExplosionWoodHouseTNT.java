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
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumFacing.Plane;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import ru.V5Minecraft.TooMuchTNT.Config.ExplosionConstants;
import ru.V5Minecraft.TooMuchTNT.Primed.EntityWoodHouseTNTPrimed;

public class ExplosionWoodHouseTNT {
    public boolean isFlaming = true;
    public boolean DropsBlocks;
    public static final PropertyDirection FACING;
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

    public ExplosionWoodHouseTNT(World par1World, Entity par2Entity, double par3, double par5, double par7, float par9) {
        this.DropsBlocks = ExplosionConstants.DropsBlocks;
        this.isSmoking = true;
        this.field_77289_h = ExplosionConstants.HouseTNTsmoothness;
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
                            if (iblockstate.getMaterial() != Material.AIR) {
                                float f3 = this.exploder != null ? this.exploder.getExplosionResistance(this.TNT, this.worldObj, blockpos, iblockstate) : iblockstate.getBlock().getExplosionResistance(this.worldObj, blockpos, (Entity) null, this.TNT);
                                f1 -= (f3 + 0.3F) * f2;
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
                    double d10 = (1.0D - d7) * d9;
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
        this.worldObj.playSound(null, this.explosionX, this.explosionY, this.explosionZ, SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.BLOCKS, 4.0F, (1.0F + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2F) * 0.7F);
        if (this.explosionSize >= 2.0F && this.isSmoking) {
            this.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_HUGE, this.explosionX, this.explosionY, this.explosionZ, 1.0D, 0.0D, 0.0D, new int[0]);
        } else {
            this.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_LARGE, this.explosionX, this.explosionY, this.explosionZ, 1.0D, 0.0D, 0.0D, new int[0]);
        }

        Iterator iterator;
        BlockPos blockpos;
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
                int im3 = blockpos.getX() - 3;
                int im2 = blockpos.getX() - 2;
                int im1 = blockpos.getX() - 1;
                int i = blockpos.getX();
                int i1 = blockpos.getX() + 1;
                int i2 = blockpos.getX() + 2;
                int i3 = blockpos.getX() + 3;
                int i4 = blockpos.getX() + 4;
                int j = blockpos.getY();
                int k = blockpos.getZ();
                BlockPos blockpos1 = new BlockPos(i, j, k);
                int wood = this.worldObj.rand.nextInt(7);
                IBlockState a = Blocks.AIR.getDefaultState();
                IBlockState planks = Blocks.PLANKS.getStateFromMeta(wood);
                int k1;
                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k - 3;
                    this.B(new BlockPos(im1, j, k1), a);
                    this.B(new BlockPos(im2, j, k1), a);
                    this.B(new BlockPos(im3, j, k1), a);
                    this.B(new BlockPos(i, j, k1), a);
                    this.B(new BlockPos(i1, j, k1), a);
                    this.B(new BlockPos(i2, j, k1), a);
                    this.B(new BlockPos(i3, j, k1), a);
                    this.B(new BlockPos(i4, j, k1), a);
                }

                int j1;
                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k - 3;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k - 3;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    k1 = k - 3;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 4;
                    k1 = k - 3;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 5;
                    k1 = k - 3;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k - 2;
                    this.B(new BlockPos(im1, j, k1), a);
                    this.B(new BlockPos(im2, j, k1), a);
                    this.B(new BlockPos(im3, j, k1), a);
                    this.B(new BlockPos(i, j, k1), a);
                    this.B(new BlockPos(i1, j, k1), a);
                    this.B(new BlockPos(i2, j, k1), a);
                    this.B(new BlockPos(i3, j, k1), a);
                    this.B(new BlockPos(i4, j, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k - 2;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k - 2;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    k1 = k - 2;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 4;
                    k1 = k - 2;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 5;
                    k1 = k - 2;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k - 1;
                    this.B(new BlockPos(im1, j, k1), a);
                    this.B(new BlockPos(im2, j, k1), a);
                    this.B(new BlockPos(im3, j, k1), a);
                    this.B(new BlockPos(i, j, k1), a);
                    this.B(new BlockPos(i1, j, k1), a);
                    this.B(new BlockPos(i2, j, k1), a);
                    this.B(new BlockPos(i3, j, k1), a);
                    this.B(new BlockPos(i4, j, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k - 1;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k - 1;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    k1 = k - 1;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 4;
                    k1 = k - 1;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 5;
                    k1 = k - 1;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    this.B(new BlockPos(im1, j, k), a);
                    this.B(new BlockPos(im2, j, k), a);
                    this.B(new BlockPos(im3, j, k), a);
                    this.B(new BlockPos(i, j, k), a);
                    this.B(new BlockPos(i1, j, k), a);
                    this.B(new BlockPos(i2, j, k), a);
                    this.B(new BlockPos(i3, j, k), a);
                    this.B(new BlockPos(i4, j, k), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    this.B(new BlockPos(im1, j1, k), a);
                    this.B(new BlockPos(im2, j1, k), a);
                    this.B(new BlockPos(im3, j1, k), a);
                    this.B(new BlockPos(i, j1, k), a);
                    this.B(new BlockPos(i1, j1, k), a);
                    this.B(new BlockPos(i2, j1, k), a);
                    this.B(new BlockPos(i3, j1, k), a);
                    this.B(new BlockPos(i4, j1, k), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    this.B(new BlockPos(im1, j1, k), a);
                    this.B(new BlockPos(im2, j1, k), a);
                    this.B(new BlockPos(im3, j1, k), a);
                    this.B(new BlockPos(i, j1, k), a);
                    this.B(new BlockPos(i1, j1, k), a);
                    this.B(new BlockPos(i2, j1, k), a);
                    this.B(new BlockPos(i3, j1, k), a);
                    this.B(new BlockPos(i4, j1, k), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    this.B(new BlockPos(im1, j1, k), a);
                    this.B(new BlockPos(im2, j1, k), a);
                    this.B(new BlockPos(im3, j1, k), a);
                    this.B(new BlockPos(i, j1, k), a);
                    this.B(new BlockPos(i1, j1, k), a);
                    this.B(new BlockPos(i2, j1, k), a);
                    this.B(new BlockPos(i3, j1, k), a);
                    this.B(new BlockPos(i4, j1, k), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 4;
                    this.B(new BlockPos(im1, j1, k), a);
                    this.B(new BlockPos(im2, j1, k), a);
                    this.B(new BlockPos(im3, j1, k), a);
                    this.B(new BlockPos(i, j1, k), a);
                    this.B(new BlockPos(i1, j1, k), a);
                    this.B(new BlockPos(i2, j1, k), a);
                    this.B(new BlockPos(i3, j1, k), a);
                    this.B(new BlockPos(i4, j1, k), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 5;
                    this.B(new BlockPos(im1, j1, k), a);
                    this.B(new BlockPos(im2, j1, k), a);
                    this.B(new BlockPos(im3, j1, k), a);
                    this.B(new BlockPos(i, j1, k), a);
                    this.B(new BlockPos(i1, j1, k), a);
                    this.B(new BlockPos(i2, j1, k), a);
                    this.B(new BlockPos(i3, j1, k), a);
                    this.B(new BlockPos(i4, j1, k), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k + 1;
                    this.B(new BlockPos(im1, j, k1), a);
                    this.B(new BlockPos(im2, j, k1), a);
                    this.B(new BlockPos(im3, j, k1), a);
                    this.B(new BlockPos(i, j, k1), a);
                    this.B(new BlockPos(i1, j, k1), a);
                    this.B(new BlockPos(i2, j, k1), a);
                    this.B(new BlockPos(i3, j, k1), a);
                    this.B(new BlockPos(i4, j, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k + 1;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k + 1;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    k1 = k + 1;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 4;
                    k1 = k + 1;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 5;
                    k1 = k + 1;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k + 2;
                    this.B(new BlockPos(im1, j, k1), a);
                    this.B(new BlockPos(im2, j, k1), a);
                    this.B(new BlockPos(im3, j, k1), a);
                    this.B(new BlockPos(i, j, k1), a);
                    this.B(new BlockPos(i1, j, k1), a);
                    this.B(new BlockPos(i2, j, k1), a);
                    this.B(new BlockPos(i3, j, k1), a);
                    this.B(new BlockPos(i4, j, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k + 2;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k + 2;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    k1 = k + 2;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 4;
                    k1 = k + 2;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 5;
                    k1 = k + 2;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k + 3;
                    this.B(new BlockPos(im1, j, k1), a);
                    this.B(new BlockPos(im2, j, k1), a);
                    this.B(new BlockPos(im3, j, k1), a);
                    this.B(new BlockPos(i, j, k1), a);
                    this.B(new BlockPos(i1, j, k1), a);
                    this.B(new BlockPos(i2, j, k1), a);
                    this.B(new BlockPos(i3, j, k1), a);
                    this.B(new BlockPos(i4, j, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k + 3;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k + 3;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    k1 = k + 3;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 4;
                    k1 = k + 3;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 5;
                    k1 = k + 3;
                    this.B(new BlockPos(im1, j1, k1), a);
                    this.B(new BlockPos(im2, j1, k1), a);
                    this.B(new BlockPos(im3, j1, k1), a);
                    this.B(new BlockPos(i, j1, k1), a);
                    this.B(new BlockPos(i1, j1, k1), a);
                    this.B(new BlockPos(i2, j1, k1), a);
                    this.B(new BlockPos(i3, j1, k1), a);
                    this.B(new BlockPos(i4, j1, k1), a);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j - 1;
                    this.B1(new BlockPos(i, j1, k), planks, 3);
                    this.B1(new BlockPos(im3, j1, k), planks, 3);
                    this.B1(new BlockPos(im2, j1, k), planks, 3);
                    this.B1(new BlockPos(im1, j1, k), planks, 3);
                    this.B1(new BlockPos(i1, j1, k), planks, 3);
                    this.B1(new BlockPos(i2, j1, k), planks, 3);
                    this.B1(new BlockPos(i3, j1, k), planks, 3);
                    this.B1(new BlockPos(i4, j1, k), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j - 1;
                    k1 = k - 1;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j - 1;
                    k1 = k - 2;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j - 1;
                    k1 = k - 3;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j - 1;
                    k1 = k + 1;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j - 1;
                    k1 = k + 2;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j - 1;
                    k1 = k + 3;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k - 3;
                    this.B1(new BlockPos(i, j, k1), planks, 3);
                    this.B1(new BlockPos(im3, j, k1), planks, 3);
                    this.B1(new BlockPos(im2, j, k1), planks, 3);
                    this.B1(new BlockPos(i1, j, k1), planks, 3);
                    this.B1(new BlockPos(i2, j, k1), planks, 3);
                    this.B1(new BlockPos(i3, j, k1), planks, 3);
                    this.B1(new BlockPos(i4, j, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k + 3;
                    this.B1(new BlockPos(i, j, k1), planks, 3);
                    this.B1(new BlockPos(im3, j, k1), planks, 3);
                    this.B1(new BlockPos(im2, j, k1), planks, 3);
                    this.B1(new BlockPos(im1, j, k1), planks, 3);
                    this.B1(new BlockPos(i1, j, k1), planks, 3);
                    this.B1(new BlockPos(i2, j, k1), planks, 3);
                    this.B1(new BlockPos(i3, j, k1), planks, 3);
                    this.B1(new BlockPos(i4, j, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k - 3;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k + 3;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k - 3;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k + 3;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    k1 = k - 2;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    k1 = k + 2;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 4;
                    k1 = k - 1;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 4;
                    k1 = k + 1;
                    this.B1(new BlockPos(i, j1, k1), planks, 3);
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(im2, j1, k1), planks, 3);
                    this.B1(new BlockPos(im1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i1, j1, k1), planks, 3);
                    this.B1(new BlockPos(i2, j1, k1), planks, 3);
                    this.B1(new BlockPos(i3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 5;
                    this.B1(new BlockPos(i, j1, k), planks, 3);
                    this.B1(new BlockPos(im3, j1, k), planks, 3);
                    this.B1(new BlockPos(im2, j1, k), planks, 3);
                    this.B1(new BlockPos(im1, j1, k), planks, 3);
                    this.B1(new BlockPos(i1, j1, k), planks, 3);
                    this.B1(new BlockPos(i2, j1, k), planks, 3);
                    this.B1(new BlockPos(i3, j1, k), planks, 3);
                    this.B1(new BlockPos(i4, j1, k), planks, 3);
                }

                if (ExplosionConstants.christmas) {
                    if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                        j1 = j + 3;
                        k1 = k - 3;
                        this.B(new BlockPos(i, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i4, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                    }

                    if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                        j1 = j + 3;
                        k1 = k + 3;
                        this.B(new BlockPos(i, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i4, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                    }

                    if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                        j1 = j + 4;
                        k1 = k - 2;
                        this.B(new BlockPos(i, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i4, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                    }

                    if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                        j1 = j + 4;
                        k1 = k + 2;
                        this.B(new BlockPos(i, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i4, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                    }

                    if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                        j1 = j + 5;
                        k1 = k - 1;
                        this.B(new BlockPos(i, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i4, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                    }

                    if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                        j1 = j + 5;
                        k1 = k + 1;
                        this.B(new BlockPos(i, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i1, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i2, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i3, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i4, j1, k1), Blocks.SNOW_LAYER.getDefaultState());
                    }

                    if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                        j1 = j + 6;
                        this.B(new BlockPos(i, j1, k), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im3, j1, k), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im2, j1, k), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(im1, j1, k), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i1, j1, k), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i2, j1, k), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i3, j1, k), Blocks.SNOW_LAYER.getDefaultState());
                        this.B(new BlockPos(i4, j1, k), Blocks.SNOW_LAYER.getDefaultState());
                    }
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    this.B1(new BlockPos(im3, j, k), planks, 3);
                    this.B1(new BlockPos(i4, j, k), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 4;
                    this.B1(new BlockPos(im3, j1, k), planks, 3);
                    this.B1(new BlockPos(i4, j1, k), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    this.B1(new BlockPos(im3, j1, k), planks, 3);
                    this.B1(new BlockPos(i4, j1, k), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    k1 = k - 1;
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 3;
                    k1 = k + 1;
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k - 2;
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k + 2;
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k - 2;
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k + 2;
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k - 2;
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k + 2;
                    this.B1(new BlockPos(im3, j1, k1), planks, 3);
                    this.B1(new BlockPos(i4, j1, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k - 2;
                    this.B1(new BlockPos(im3, j, k1), planks, 3);
                    this.B1(new BlockPos(i4, j, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k + 2;
                    this.B1(new BlockPos(im3, j, k1), planks, 3);
                    this.B1(new BlockPos(i4, j, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k - 1;
                    this.B1(new BlockPos(im3, j, k1), planks, 3);
                    this.B1(new BlockPos(i4, j, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    k1 = k + 1;
                    this.B1(new BlockPos(im3, j, k1), planks, 3);
                    this.B1(new BlockPos(i4, j, k1), planks, 3);
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k - 1;
                    this.B(new BlockPos(im3, j1, k1), Blocks.GLASS.getDefaultState());
                    this.B(new BlockPos(i4, j1, k1), Blocks.GLASS.getDefaultState());
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    k1 = k + 1;
                    this.B(new BlockPos(im3, j1, k1), Blocks.GLASS.getDefaultState());
                    this.B(new BlockPos(i4, j1, k1), Blocks.GLASS.getDefaultState());
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 1;
                    this.B(new BlockPos(im3, j1, k), Blocks.GLASS.getDefaultState());
                    this.B(new BlockPos(i4, j1, k), Blocks.GLASS.getDefaultState());
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k - 1;
                    this.B(new BlockPos(im3, j1, k1), Blocks.GLASS.getDefaultState());
                    this.B(new BlockPos(i4, j1, k1), Blocks.GLASS.getDefaultState());
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    k1 = k + 1;
                    this.B(new BlockPos(im3, j1, k1), Blocks.GLASS.getDefaultState());
                    this.B(new BlockPos(i4, j1, k1), Blocks.GLASS.getDefaultState());
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    j1 = j + 2;
                    this.B(new BlockPos(im3, j1, k), Blocks.GLASS.getDefaultState());
                    this.B(new BlockPos(i4, j1, k), Blocks.GLASS.getDefaultState());
                }

                if (this.worldObj.getBlockState(blockpos1).getMaterial() == Material.AIR) {
                    System.out.println(wood);
                    if (wood == 0) {
                        this.B1(new BlockPos(im1, j, k - 3), Blocks.OAK_DOOR.getStateFromMeta(1), 3);
                        this.B1(new BlockPos(im1, j + 1, k - 3), Blocks.OAK_DOOR.getStateFromMeta(10), 3);
                    } else if (wood == 1) {
                        this.B1(new BlockPos(im1, j, k - 3), Blocks.SPRUCE_DOOR.getStateFromMeta(1), 3);
                        this.B1(new BlockPos(im1, j + 1, k - 3), Blocks.SPRUCE_DOOR.getStateFromMeta(10), 3);
                    } else if (wood == 2) {
                        this.B1(new BlockPos(im1, j, k - 3), Blocks.BIRCH_DOOR.getStateFromMeta(1), 3);
                        this.B1(new BlockPos(im1, j + 1, k - 3), Blocks.BIRCH_DOOR.getStateFromMeta(10), 3);
                    } else if (wood == 3) {
                        this.B1(new BlockPos(im1, j, k - 3), Blocks.JUNGLE_DOOR.getStateFromMeta(1), 3);
                        this.B1(new BlockPos(im1, j + 1, k - 3), Blocks.JUNGLE_DOOR.getStateFromMeta(10), 3);
                    } else if (wood == 4) {
                        this.B1(new BlockPos(im1, j, k - 3), Blocks.ACACIA_DOOR.getStateFromMeta(1), 3);
                        this.B1(new BlockPos(im1, j + 1, k - 3), Blocks.ACACIA_DOOR.getStateFromMeta(10), 3);
                    } else if (wood == 5) {
                        this.B1(new BlockPos(im1, j, k - 3), Blocks.DARK_OAK_DOOR.getStateFromMeta(1), 3);
                        this.B1(new BlockPos(im1, j + 1, k - 3), Blocks.DARK_OAK_DOOR.getStateFromMeta(10), 3);
                    } else {
                        this.B1(new BlockPos(im1, j, k - 3), Blocks.OAK_DOOR.getStateFromMeta(1), 3);
                        this.B1(new BlockPos(im1, j + 1, k - 3), Blocks.OAK_DOOR.getStateFromMeta(10), 3);
                    }

                    this.B(new BlockPos(im1, j, k + 2), Blocks.FURNACE.getDefaultState().withProperty(FACING, EnumFacing.NORTH));
                    this.B(new BlockPos(im2, j, k + 2), Blocks.CRAFTING_TABLE.getDefaultState());
                    this.B(new BlockPos(im2, j + 1, k + 2), Blocks.TORCH.getStateFromMeta(1));
                    this.B(new BlockPos(im2, j + 1, k - 2), Blocks.TORCH.getStateFromMeta(1));
                    this.B(new BlockPos(i3, j + 1, k + 2), Blocks.TORCH.getStateFromMeta(2));
                    this.B(new BlockPos(i3, j + 1, k - 2), Blocks.TORCH.getStateFromMeta(2));
                    this.B1(new BlockPos(i2, j, k - 2), Blocks.BED.getStateFromMeta(3), 3);
                    this.B1(new BlockPos(i3, j, k - 2), Blocks.BED.getStateFromMeta(11), 3);
                }
            }
        }
    }

    public boolean B(BlockPos pos, IBlockState state) {
        return this.worldObj.setBlockState(pos, state);
    }

    public boolean B1(BlockPos pos, IBlockState newState, int flags) {
        return this.worldObj.setBlockState(pos, newState, flags);
    }

    public Map func_77277_b() {
        return this.field_77288_k;
    }

    public EntityLivingBase func_94613_c() {
        return this.exploder == null ? null : (this.exploder instanceof EntityWoodHouseTNTPrimed ? ((EntityWoodHouseTNTPrimed) this.exploder).func_94083_c() : (this.exploder instanceof EntityLivingBase ? (EntityLivingBase) this.exploder : null));
    }

    static {
        FACING = PropertyDirection.create("facing", Plane.HORIZONTAL);
    }
}
