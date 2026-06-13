package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1159g2 extends AbstractC1166i1 {
    private static final C1159g2 zzb;
    private int zzd;
    private int zze;

    static {
        C1159g2 c1159g2 = new C1159g2();
        zzb = c1159g2;
        AbstractC1166i1.m2518k(C1159g2.class, c1159g2);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m2510n(C1159g2 c1159g2, int i3) {
        c1159g2.zze = i3 - 1;
        c1159g2.zzd |= 1;
    }

    /* JADX INFO: renamed from: o */
    public static C1151e2 m2511o() {
        return (C1151e2) zzb.m2522f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C1112T0.f3074g});
        }
        if (i4 == 3) {
            return new C1159g2();
        }
        if (i4 == 4) {
            return new C1151e2(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
