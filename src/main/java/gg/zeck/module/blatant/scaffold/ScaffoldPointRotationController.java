package gg.zeck.module.blatant.scaffold;

import gg.zeck.module.blatant.Scaffold;
import gg.zeck.rotation.PointRotationController;
import gg.zeck.utils.MathUtil;
import gg.zeck.utils.RotationUtil;
import gg.zeck.utils.datas.BlockCoordinate;
import gg.zeck.wrapper.impl.EntityPlayerSP;
import gg.zeck.wrapper.impl.EnumFacing;
import gg.zeck.wrapper.impl.GuiScreen;

public class ScaffoldPointRotationController
extends PointRotationController {
    private final int direction;
    private boolean speedInitialized;
    private final double[] placementPosition;
    private final Scaffold scaffold;


    public ScaffoldPointRotationController(Scaffold scaffold, double targetX, double targetY,
                                           double targetZ, int direction,
                                           double[] placementPosition) {
        super(targetX, targetY, targetZ);
        this.scaffold = scaffold;
        this.direction = direction;
        this.placementPosition = placementPosition;
        this.speedInitialized = false;
    }

    @Override
    public void update(EntityPlayerSP player, GuiScreen currentScreen) {
        if (currentScreen.isNotNull()) {
            return;
        }
        this.updateTargetRotation();
        this.updatePitch();
        EnumFacing facing = this.scaffold.getFacingForDirection(this.direction);
        if (RotationUtil.p(facing, new BlockCoordinate(MathUtil.floor(this.placementPosition[0]), MathUtil.floor(this.placementPosition[1]), MathUtil.floor(this.placementPosition[2])))) {
            if (!this.speedInitialized) {
                this.setSpeed(this.scaffold.getDirectionRotationSpeed(this.direction));
                this.speedInitialized = true;
            }
            this.updateYaw();
        }
    }
}
