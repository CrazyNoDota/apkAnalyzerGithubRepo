package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0929f0 extends AbstractC0933h0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f2588b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0929f0(Unsafe unsafe, int i3) {
        super(unsafe);
        this.f2588b = i3;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: c */
    public final boolean mo1945c(long j3, Object obj) {
        switch (this.f2588b) {
            case 0:
                if (!AbstractC0935i0.f2615g) {
                }
                break;
            default:
                if (!AbstractC0935i0.f2615g) {
                }
                break;
        }
        return AbstractC0935i0.m1986c(j3, obj);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: d */
    public final double mo1946d(long j3, Object obj) {
        switch (this.f2588b) {
        }
        return Double.longBitsToDouble(m1966g(j3, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: e */
    public final float mo1947e(long j3, Object obj) {
        switch (this.f2588b) {
        }
        return Float.intBitsToFloat(m1965f(j3, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: j */
    public final void mo1948j(Object obj, long j3, boolean z3) {
        switch (this.f2588b) {
            case 0:
                if (!AbstractC0935i0.f2615g) {
                    AbstractC0935i0.m1995l(obj, j3, z3 ? (byte) 1 : (byte) 0);
                } else {
                    AbstractC0935i0.m1994k(obj, j3, z3 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!AbstractC0935i0.f2615g) {
                    AbstractC0935i0.m1995l(obj, j3, z3 ? (byte) 1 : (byte) 0);
                } else {
                    AbstractC0935i0.m1994k(obj, j3, z3 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: k */
    public final void mo1949k(Object obj, long j3, byte b3) {
        switch (this.f2588b) {
            case 0:
                if (!AbstractC0935i0.f2615g) {
                    AbstractC0935i0.m1995l(obj, j3, b3);
                } else {
                    AbstractC0935i0.m1994k(obj, j3, b3);
                }
                break;
            default:
                if (!AbstractC0935i0.f2615g) {
                    AbstractC0935i0.m1995l(obj, j3, b3);
                } else {
                    AbstractC0935i0.m1994k(obj, j3, b3);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: l */
    public final void mo1950l(Object obj, long j3, double d3) {
        switch (this.f2588b) {
            case 0:
                m1970o(obj, j3, Double.doubleToLongBits(d3));
                break;
            default:
                m1970o(obj, j3, Double.doubleToLongBits(d3));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: m */
    public final void mo1951m(Object obj, long j3, float f2) {
        switch (this.f2588b) {
            case 0:
                m1969n(Float.floatToIntBits(f2), j3, obj);
                break;
            default:
                m1969n(Float.floatToIntBits(f2), j3, obj);
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: r */
    public final boolean mo1952r() {
        switch (this.f2588b) {
        }
        return false;
    }
}
