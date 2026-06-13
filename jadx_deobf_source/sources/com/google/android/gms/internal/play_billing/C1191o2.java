package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1191o2 extends AbstractC1166i1 {
    private static final C1191o2 zzb;
    private int zzd;
    private int zze;

    static {
        C1191o2 c1191o2 = new C1191o2();
        zzb = c1191o2;
        AbstractC1166i1.m2518k(C1191o2.class, c1191o2);
    }

    /* JADX INFO: renamed from: n */
    public static C1191o2 m2540n() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C1112T0.f3076i});
        }
        if (i4 == 3) {
            return new C1191o2();
        }
        if (i4 == 4) {
            return new C1125X1(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
