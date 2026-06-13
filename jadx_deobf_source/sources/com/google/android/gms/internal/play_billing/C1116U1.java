package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.U1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1116U1 extends AbstractC1166i1 {
    private static final C1116U1 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;

    static {
        C1116U1 c1116u1 = new C1116U1();
        zzb = c1116u1;
        AbstractC1166i1.m2518k(C1116U1.class, c1116u1);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m2394n(C1116U1 c1116u1, C1159g2 c1159g2) {
        c1116u1.zzf = c1159g2;
        c1116u1.zze = 2;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m2395o(C1116U1 c1116u1, C1199q2 c1199q2) {
        c1116u1.zzf = c1199q2;
        c1116u1.zze = 3;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m2396p(C1116U1 c1116u1, int i3) {
        c1116u1.zzg = i3 - 1;
        c1116u1.zzd |= 1;
    }

    /* JADX INFO: renamed from: q */
    public static C1113T1 m2397q() {
        return (C1113T1) zzb.m2522f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C1112T0.f3070c, C1159g2.class, C1199q2.class, C1167i2.class});
        }
        if (i4 == 3) {
            return new C1116U1();
        }
        if (i4 == 4) {
            return new C1113T1(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
