package gg.zeck.module.utility.clutch;

import gg.zeck.module.utility.BlockIn;
import gg.zeck.utils.BlockUtil;
import gg.zeck.utils.datas.BlockData;
import gg.zeck.wrapper.impl.Block;
import gg.zeck.wrapper.impl.World;
import java.util.Vector;

public class ClutchSolidBlockPathSearchStrategy
implements BlockPathSearchStrategy<BlockPlacementNode> {
    final World world;
    final BlockIn blockIn;

    @Override
    public int scorePath(Vector<BlockPlacementNode> path) {
        return this.blockIn.computePathCost(this.world, path);
    }

    @Override
    public boolean isValidBlock(BlockData blockData) {
        Block block = this.world.getBlockByPos(blockData.D(), blockData.B(), blockData.G());
        return BlockUtil.f(block);
    }

    public ClutchSolidBlockPathSearchStrategy(BlockIn blockIn, World world) {
        this.blockIn = blockIn;
        this.world = world;
    }

    @Override
    public int getMaxDepth() {
        return 4;
    }
}

