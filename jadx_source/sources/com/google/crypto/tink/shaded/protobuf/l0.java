package com.google.crypto.tink.shaded.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3228b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(Unsafe unsafe, int i3) {
        super(unsafe);
        this.f3228b = i3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final boolean c(long j3, Object obj) {
        switch (this.f3228b) {
            case 0:
                if (o0.f3238g) {
                    if (o0.h(j3, obj) == 0) {
                    }
                } else if (o0.i(j3, obj) == 0) {
                }
                break;
            default:
                if (o0.f3238g) {
                    if (o0.h(j3, obj) == 0) {
                    }
                } else if (o0.i(j3, obj) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final byte d(long j3, Object obj) {
        switch (this.f3228b) {
            case 0:
                if (!o0.f3238g) {
                }
                break;
            default:
                if (!o0.f3238g) {
                }
                break;
        }
        return o0.i(j3, obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final double e(long j3, Object obj) {
        switch (this.f3228b) {
        }
        return Double.longBitsToDouble(h(j3, obj));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final float f(long j3, Object obj) {
        switch (this.f3228b) {
        }
        return Float.intBitsToFloat(g(j3, obj));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final void k(Object obj, long j3, boolean z3) {
        switch (this.f3228b) {
            case 0:
                if (!o0.f3238g) {
                    o0.q(obj, j3, z3 ? (byte) 1 : (byte) 0);
                } else {
                    o0.p(obj, j3, z3 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!o0.f3238g) {
                    o0.q(obj, j3, z3 ? (byte) 1 : (byte) 0);
                } else {
                    o0.p(obj, j3, z3 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final void l(Object obj, long j3, byte b3) {
        switch (this.f3228b) {
            case 0:
                if (!o0.f3238g) {
                    o0.q(obj, j3, b3);
                } else {
                    o0.p(obj, j3, b3);
                }
                break;
            default:
                if (!o0.f3238g) {
                    o0.q(obj, j3, b3);
                } else {
                    o0.p(obj, j3, b3);
                }
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final void m(Object obj, long j3, double d3) {
        switch (this.f3228b) {
            case 0:
                p(obj, j3, Double.doubleToLongBits(d3));
                break;
            default:
                p(obj, j3, Double.doubleToLongBits(d3));
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final void n(Object obj, long j3, float f2) {
        switch (this.f3228b) {
            case 0:
                o(Float.floatToIntBits(f2), j3, obj);
                break;
            default:
                o(Float.floatToIntBits(f2), j3, obj);
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public final boolean s() {
        switch (this.f3228b) {
        }
        return false;
    }
}
