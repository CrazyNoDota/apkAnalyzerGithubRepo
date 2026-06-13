package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class L1 extends N1 {
    public L1(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final double a(long j3, Object obj) {
        return Double.longBitsToDouble(this.f2914a.getLong(obj, j3));
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final float b(long j3, Object obj) {
        return Float.intBitsToFloat(this.f2914a.getInt(obj, j3));
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void c(Object obj, long j3, boolean z3) {
        if (O1.f2920g) {
            O1.b(obj, j3, z3 ? (byte) 1 : (byte) 0);
        } else {
            O1.c(obj, j3, z3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void d(Object obj, long j3, byte b3) {
        if (O1.f2920g) {
            O1.b(obj, j3, b3);
        } else {
            O1.c(obj, j3, b3);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void e(Object obj, long j3, double d3) {
        this.f2914a.putLong(obj, j3, Double.doubleToLongBits(d3));
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void f(Object obj, long j3, float f2) {
        this.f2914a.putInt(obj, j3, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final boolean g(long j3, Object obj) {
        return O1.f2920g ? O1.q(j3, obj) : O1.r(j3, obj);
    }
}
