package ru.V5Minecraft.TooMuchTNT.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.Random;

public class NuclearWasteBlock extends Block {
    private static final AxisAlignedBB AABB = new AxisAlignedBB(0.0D, 0.0D, 0.0D, 1.0D, 0.125D, 1.0D);

    public NuclearWasteBlock(String name) {
        super(Material.SNOW);
        this.setTickRandomly(true);
        this.setRegistryName(name);
        this.setUnlocalizedName(name);
        this.setCreativeTab(null);
    }

    @SideOnly(Side.CLIENT)
    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return rand.nextInt(4) == 0 ? Items.SLIME_BALL : null;
    }

    public void onEntityCollidedWithBlock(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
        entityIn.attackEntityFrom(DamageSource.CACTUS, 1.0F);
        if (entityIn instanceof EntityLivingBase) {
            ((EntityLivingBase) entityIn).addPotionEffect(new PotionEffect(MobEffects.POISON, 150, 0));
        }
    }

    @SideOnly(Side.CLIENT)
    public void randomDisplayTick(IBlockState state, World worldIn, BlockPos pos, Random rand) {
        super.randomDisplayTick(state, worldIn, pos, rand);
        if (rand.nextInt(10) == 0) {
            worldIn.spawnParticle(EnumParticleTypes.REDSTONE, (double) pos.getX() + rand.nextDouble(), (double) pos.getY() + 0.30000001192092896D, (double) pos.getZ() + rand.nextDouble(), 1.0D, 5.0D, 0.0D, new int[0]);
        }
    }

    @Override
    public MapColor getMapColor(IBlockState state, IBlockAccess world, BlockPos pos) {
        return MapColor.LIME;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        return AABB;
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        return AABB;
    }

    @Override
    public boolean isOpaqueCube(IBlockState p_149662_1_) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState p_149686_1_) {
        return false;
    }

    @Override
    public boolean canPlaceBlockAt(World worldIn, BlockPos pos) {
        BlockPos down = pos.down();
        IBlockState state = worldIn.getBlockState(down);
        Block block = state.getBlock();

        if (block == Blocks.ICE || block == Blocks.PACKED_ICE) {
            return false;
        }

        if (block.isLeaves(state, worldIn, down)) {
            return true;
        }

        return state.isOpaqueCube();
    }

    public void neighborChanged(IBlockState iBlockState, World worldIn, BlockPos pos, Block neighborBlock, BlockPos blockPos) { //IBlockState p_189540_1_, World p_189540_2_, BlockPos p_189540_3_, Block p_189540_4_, BlockPos p_189540_5_
        this.checkAndDropBlock(worldIn, pos, iBlockState);
    }

    private boolean checkAndDropBlock(World worldIn, BlockPos p_176314_2_, IBlockState iBlockState) {
        if (!this.canPlaceBlockAt(worldIn, p_176314_2_)) {
            worldIn.setBlockToAir(p_176314_2_);
            return false;
        } else {
            return true;
        }
    }

    public void harvestBlock(World worldIn, EntityPlayer player, BlockPos pos, IBlockState state, TileEntity te, ItemStack itemStack) {
        super.harvestBlock(worldIn, player, pos, state, te, itemStack);
        worldIn.setBlockToAir(pos);
    }

    public int quantityDropped(Random random) {
        return 1;
    }

    public void updateTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
        if (worldIn.getLightFor(EnumSkyBlock.BLOCK, pos) > 11) {
            worldIn.setBlockToAir(pos);
        }
    }

    @SideOnly(Side.CLIENT)
    public boolean shouldSideBeRendered(IBlockState iBlockState, IBlockAccess iBlockAccess, BlockPos pos, EnumFacing side) {
        return side == EnumFacing.UP ? true : super.shouldSideBeRendered(iBlockState, iBlockAccess, pos, side);
    }
}
