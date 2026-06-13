package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2468b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(Unsafe unsafe, int i3) {
        super(unsafe);
        this.f2468b = i3;
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final boolean c(long j3, Object obj) {
        switch (this.f2468b) {
            case 0:
                if (!i0.f2492g) {
                }
                break;
            default:
                if (!i0.f2492g) {
                }
                break;
        }
        return i0.c(j3, obj);
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final double d(long j3, Object obj) {
        switch (this.f2468b) {
        }
        return Double.longBitsToDouble(g(j3, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final float e(long j3, Object obj) {
        switch (this.f2468b) {
        }
        return Float.intBitsToFloat(f(j3, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final void j(Object obj, long j3, boolean z3) {
        switch (this.f2468b) {
            case 0:
                if (!i0.f2492g) {
                    i0.l(obj, j3, z3 ? (byte) 1 : (byte) 0);
                } else {
                    i0.k(obj, j3, z3 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!i0.f2492g) {
                    i0.l(obj, j3, z3 ? (byte) 1 : (byte) 0);
                } else {
                    i0.k(obj, j3, z3 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final void k(Object obj, long j3, byte b3) {
        switch (this.f2468b) {
            case 0:
                if (!i0.f2492g) {
                    i0.l(obj, j3, b3);
                } else {
                    i0.k(obj, j3, b3);
                }
                break;
            default:
                if (!i0.f2492g) {
                    i0.l(obj, j3, b3);
                } else {
                    i0.k(obj, j3, b3);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final void l(Object obj, long j3, double d3) {
        switch (this.f2468b) {
            case 0:
                o(obj, j3, Double.doubleToLongBits(d3));
                break;
            default:
                o(obj, j3, Double.doubleToLongBits(d3));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final void m(Object obj, long j3, float f2) {
        switch (this.f2468b) {
            case 0:
                n(Float.floatToIntBits(f2), j3, obj);
                break;
            default:
                n(Float.floatToIntBits(f2), j3, obj);
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.h0
    public final boolean r() {
        switch (this.f2468b) {
        }
        return false;
    }
}
