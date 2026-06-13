package com.google.crypto.tink.shaded.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1282l0 extends AbstractC1286n0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f3374b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1282l0(Unsafe unsafe, int i3) {
        super(unsafe);
        this.f3374b = i3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: c */
    public final boolean mo2864c(long j3, Object obj) {
        switch (this.f3374b) {
            case 0:
                if (AbstractC1288o0.f3385g) {
                    if (AbstractC1288o0.m2892h(j3, obj) == 0) {
                    }
                } else if (AbstractC1288o0.m2893i(j3, obj) == 0) {
                }
                break;
            default:
                if (AbstractC1288o0.f3385g) {
                    if (AbstractC1288o0.m2892h(j3, obj) == 0) {
                    }
                } else if (AbstractC1288o0.m2893i(j3, obj) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: d */
    public final byte mo2865d(long j3, Object obj) {
        switch (this.f3374b) {
            case 0:
                if (!AbstractC1288o0.f3385g) {
                }
                break;
            default:
                if (!AbstractC1288o0.f3385g) {
                }
                break;
        }
        return AbstractC1288o0.m2893i(j3, obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: e */
    public final double mo2866e(long j3, Object obj) {
        switch (this.f3374b) {
        }
        return Double.longBitsToDouble(m2878h(j3, obj));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: f */
    public final float mo2867f(long j3, Object obj) {
        switch (this.f3374b) {
        }
        return Float.intBitsToFloat(m2877g(j3, obj));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: k */
    public final void mo2868k(Object obj, long j3, boolean z3) {
        switch (this.f3374b) {
            case 0:
                if (!AbstractC1288o0.f3385g) {
                    AbstractC1288o0.m2901q(obj, j3, z3 ? (byte) 1 : (byte) 0);
                } else {
                    AbstractC1288o0.m2900p(obj, j3, z3 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!AbstractC1288o0.f3385g) {
                    AbstractC1288o0.m2901q(obj, j3, z3 ? (byte) 1 : (byte) 0);
                } else {
                    AbstractC1288o0.m2900p(obj, j3, z3 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: l */
    public final void mo2869l(Object obj, long j3, byte b3) {
        switch (this.f3374b) {
            case 0:
                if (!AbstractC1288o0.f3385g) {
                    AbstractC1288o0.m2901q(obj, j3, b3);
                } else {
                    AbstractC1288o0.m2900p(obj, j3, b3);
                }
                break;
            default:
                if (!AbstractC1288o0.f3385g) {
                    AbstractC1288o0.m2901q(obj, j3, b3);
                } else {
                    AbstractC1288o0.m2900p(obj, j3, b3);
                }
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: m */
    public final void mo2870m(Object obj, long j3, double d3) {
        switch (this.f3374b) {
            case 0:
                m2882p(obj, j3, Double.doubleToLongBits(d3));
                break;
            default:
                m2882p(obj, j3, Double.doubleToLongBits(d3));
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: n */
    public final void mo2871n(Object obj, long j3, float f2) {
        switch (this.f3374b) {
            case 0:
                m2881o(Float.floatToIntBits(f2), j3, obj);
                break;
            default:
                m2881o(Float.floatToIntBits(f2), j3, obj);
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: s */
    public final boolean mo2872s() {
        switch (this.f3374b) {
        }
        return false;
    }
}
