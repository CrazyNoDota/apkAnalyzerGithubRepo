package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1187n2 extends AbstractC1166i1 {
    private static final C1187n2 zzb;
    private int zzd;
    private C1122W1 zze;

    static {
        C1187n2 c1187n2 = new C1187n2();
        zzb = c1187n2;
        AbstractC1166i1.m2518k(C1187n2.class, c1187n2);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m2538n(C1187n2 c1187n2, C1122W1 c1122w1) {
        c1187n2.zze = c1122w1;
        c1187n2.zzd |= 1;
    }

    /* JADX INFO: renamed from: o */
    public static C1183m2 m2539o() {
        return (C1183m2) zzb.m2522f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i4 == 3) {
            return new C1187n2();
        }
        if (i4 == 4) {
            return new C1183m2(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
