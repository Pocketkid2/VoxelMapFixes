package mod.acgaming.vmfixes.util;

import javax.annotation.Nullable;

import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;

/**
 * Read-only stand-in for a world that contains one block state in one biome everywhere.
 * Lets block color handlers be asked for a biome tint without touching real chunk data.
 */
public class FakeTintAccess implements IBlockAccess
{
    private final IBlockState blockState;
    private final Biome biome;
    private final WorldType worldType;

    public FakeTintAccess(IBlockState blockState, Biome biome, WorldType worldType)
    {
        this.blockState = blockState;
        this.biome = biome;
        this.worldType = worldType;
    }

    @Nullable
    @Override
    public TileEntity getTileEntity(BlockPos pos)
    {
        return null;
    }

    @Override
    public int getCombinedLight(BlockPos pos, int lightValue)
    {
        return 0;
    }

    @Override
    public IBlockState getBlockState(BlockPos pos)
    {
        return this.blockState;
    }

    @Override
    public boolean isAirBlock(BlockPos pos)
    {
        return false;
    }

    @Override
    public Biome getBiome(BlockPos pos)
    {
        return this.biome;
    }

    @Override
    public int getStrongPower(BlockPos pos, EnumFacing direction)
    {
        return 0;
    }

    @Override
    public WorldType getWorldType()
    {
        return this.worldType;
    }

    @Override
    public boolean isSideSolid(BlockPos pos, EnumFacing side, boolean _default)
    {
        return _default;
    }
}
