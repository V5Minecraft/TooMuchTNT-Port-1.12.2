package ru.V5Minecraft.TooMuchTNT.blocks;

import java.util.Random;
import net.minecraft.block.BlockNetherrack;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class MeteoriteBlock extends BlockNetherrack {
   public MeteoriteBlock(String name) {
      this.setHardness(3.0F);
      this.setResistance(5.0F);
      this.setSoundType(SoundType.STONE);
      this.setLightLevel(0.5F);
      this.setRegistryName(name);
      this.setUnlocalizedName(name);
      this.setCreativeTab(null);
   }

   public Item getItemDropped(IBlockState state, Random rand, int fortune) {
      return Items.GUNPOWDER;
   }

   public int quantityDropped(Random var1) {
      return 1;
   }

   public void onEntityCollidedWithBlock(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
      entityIn.attackEntityFrom(DamageSource.CACTUS, 1.0F);
      entityIn.setFire(5);
   }

   public MapColor getMapColor(IBlockState state, IBlockAccess world, BlockPos pos) {
      return MapColor.NETHERRACK;
   }
}
