package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.L1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1090L1 extends AbstractC1096N1 {
    public C1090L1(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1096N1
    /* JADX INFO: renamed from: a */
    public final double mo2345a(long j3, Object obj) {
        return Double.longBitsToDouble(this.f3053a.getLong(obj, j3));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1096N1
    /* JADX INFO: renamed from: b */
    public final float mo2346b(long j3, Object obj) {
        return Float.intBitsToFloat(this.f3053a.getInt(obj, j3));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1096N1
    /* JADX INFO: renamed from: c */
    public final void mo2347c(Object obj, long j3, boolean z3) {
        if (AbstractC1099O1.f3060g) {
            AbstractC1099O1.m2356b(obj, j3, z3 ? (byte) 1 : (byte) 0);
        } else {
            AbstractC1099O1.m2357c(obj, j3, z3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1096N1
    /* JADX INFO: renamed from: d */
    public final void mo2348d(Object obj, long j3, byte b3) {
        if (AbstractC1099O1.f3060g) {
            AbstractC1099O1.m2356b(obj, j3, b3);
        } else {
            AbstractC1099O1.m2357c(obj, j3, b3);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1096N1
    /* JADX INFO: renamed from: e */
    public final void mo2349e(Object obj, long j3, double d3) {
        this.f3053a.putLong(obj, j3, Double.doubleToLongBits(d3));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1096N1
    /* JADX INFO: renamed from: f */
    public final void mo2350f(Object obj, long j3, float f2) {
        this.f3053a.putInt(obj, j3, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1096N1
    /* JADX INFO: renamed from: g */
    public final boolean mo2351g(long j3, Object obj) {
        return AbstractC1099O1.f3060g ? AbstractC1099O1.m2371q(j3, obj) : AbstractC1099O1.m2372r(j3, obj);
    }
}
