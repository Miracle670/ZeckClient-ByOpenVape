package gg.zeck.module.render.trajectories;

import gg.zeck.module.render.proj.ArrowProjectile;

public class WideArrowProjectile extends ArrowProjectile {
    @Override
    public float getCollisionRadius() {
        return 0.5f;
    }
}
