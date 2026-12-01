package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MMouseHelper;
import gg.zeck.wrapper.Wrapper;

public class MouseHelper
extends Wrapper {
    public void D(boolean bl) {
        MMouseHelper.w(MouseHelper.zeckInstance.getMappings().qI, this.I, bl);
    }

    public int getDeltaX() {
        return MMouseHelper.N(MouseHelper.zeckInstance.getMappings().qI, this.I);
    }

    public int getDeltaY() {
        return MMouseHelper.J(MouseHelper.zeckInstance.getMappings().qI, this.I);
    }

    public MouseHelper(Object object) {
        super(object);
    }

    public int z() {
        return MMouseHelper.x(MouseHelper.zeckInstance.getMappings().qI, this.I);
    }


    public void H(int n) {
        MMouseHelper.r(MouseHelper.zeckInstance.getMappings().qI, this.I, n);
    }

    public void Q() {
        this.D(!this.x());
    }

    public boolean x() {
        return MMouseHelper.H$src$Z$1w8ze45(MouseHelper.zeckInstance.getMappings().qI, this.I);
    }

    public int e() {
        return MMouseHelper.H(MouseHelper.zeckInstance.getMappings().qI, this.I);
    }

    public boolean z$src$Z$14t0goe() {
        return MMouseHelper.E(MouseHelper.zeckInstance.getMappings().qI, this.I);
    }

    public int R() {
        return MMouseHelper.t(MouseHelper.zeckInstance.getMappings().qI, this.I);
    }

    public void a(int n) {
        MMouseHelper.i(MouseHelper.zeckInstance.getMappings().qI, this.I, n);
    }

    public long e$src$J$14hgru1() {
        return MMouseHelper.T(MouseHelper.zeckInstance.getMappings().qI, this.I);
    }

    public int I() {
        return MMouseHelper.z(MouseHelper.zeckInstance.getMappings().qI, this.I);
    }

    public int k(int n, boolean bl) {
        return MMouseHelper.m(MouseHelper.zeckInstance.getMappings().qI, this.I, n, bl);
    }

    public int P() {
        return MMouseHelper.M(MouseHelper.zeckInstance.getMappings().qI, this.I);
    }
}

