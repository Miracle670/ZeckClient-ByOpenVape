package gg.zeck.module.blatant.clutch;

import gg.zeck.module.blatant.Clutch;
import gg.zeck.module.utility.clutch.BlockPathSearchStrategy;
import gg.zeck.module.utility.clutch.ClutchPlacementPathUtils;
import gg.zeck.module.utility.clutch.PlacementTarget;
import gg.zeck.utils.BlockUtil;
import gg.zeck.utils.Vec3d;
import gg.zeck.utils.datas.BlockData;
import gg.zeck.wrapper.impl.Block;
import gg.zeck.wrapper.impl.EntityPlayerSP;
import gg.zeck.wrapper.impl.World;
import java.util.ArrayList;
import java.util.Vector;

public class ClutchPlacementSearchStrategy implements BlockPathSearchStrategy<PlacementTarget> {
    private final int extraDepth;
    private final World world;
    private final EntityPlayerSP player;
    private final ArrayList<Vec3d> candidatePositions;
    private final Clutch clutch;
    private final int verticalDepth;
    private final int baseDepth;

    public ClutchPlacementSearchStrategy(Clutch clutch, int baseDepth, int verticalDepth, int extraDepth,
                                         World world, EntityPlayerSP player,
                                         ArrayList<Vec3d> candidatePositions) {
        this.clutch = clutch;
        this.baseDepth = baseDepth;
        this.verticalDepth = verticalDepth;
        this.extraDepth = extraDepth;
        this.world = world;
        this.player = player;
        this.candidatePositions = candidatePositions;
    }

    @Override
    public boolean isValidBlock(BlockData blockData) {
        Block block = this.world.getBlockByPos(blockData.D(), blockData.B(), blockData.G());
        return BlockUtil.u(block);
    }

    @Override
    public int scorePath(Vector<PlacementTarget> path, int depth) {
        return this.clutch.scorePlacementPath(this.candidatePositions, this.world, path);
    }

    @Override
    public int getMaxDepth() {
        return this.baseDepth + this.verticalDepth + this.extraDepth;
    }

    @Override
    public boolean canVisit(BlockData blockData) {
        return ClutchPlacementPathUtils.isPlacementSpaceClear(this.world, this.player, blockData)
                && !this.clutch.getPlacedBlocks().Y(blockData);
    }
}
