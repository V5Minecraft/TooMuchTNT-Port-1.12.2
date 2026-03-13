package ru.V5Minecraft.TooMuchTNT.WorldGenerator;

import java.util.Random;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.fml.common.IWorldGenerator;
import ru.V5Minecraft.TooMuchTNT.Register.RegisterBlocks;

public class WorldGeneratorTooMuchTNT implements IWorldGenerator {
    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
        int dimension = world.provider.getDimension();
        switch (dimension) {
            case -1:
                this.generateNether(world, random, chunkX * 16, chunkZ * 16);
                break;
            case 0:
                this.generateSurface(world, random, chunkX * 16, chunkZ * 16);
                break;
            case 1:
                this.generateEnd(world, random, chunkX * 16, chunkZ * 16);
                break;
        }
    }

    private void generateEnd(World world, Random random, int chunkX, int chunkZ) {
    }

    private void generateSurface(World world, Random random, int chunkX, int chunkZ) {
        int i;
        int xCoord;
        int yCoord;
        int zCoord;
        BlockPos blockpos;
        for (i = 0; i < 4; ++i) {
            xCoord = chunkX + random.nextInt(4);
            yCoord = random.nextInt(64);
            zCoord = chunkZ + random.nextInt(4);
            blockpos = new BlockPos(xCoord, yCoord, zCoord);
            (new WorldGenMinable(RegisterBlocks.SulfurOreBlock.getDefaultState(), 10)).generate(world, random, blockpos);
        }

        for (i = 0; i < 1; ++i) {
            xCoord = chunkX + random.nextInt(4);
            yCoord = random.nextInt(48);
            zCoord = chunkZ + random.nextInt(4);
            blockpos = new BlockPos(xCoord, yCoord, zCoord);
            (new WorldGenMinable(RegisterBlocks.UraniumOreBlock.getDefaultState(), 4)).generate(world, random, blockpos);
        }
    }

    private void generateNether(World world, Random random, int chunkX, int chunkZ) {
    }
}
