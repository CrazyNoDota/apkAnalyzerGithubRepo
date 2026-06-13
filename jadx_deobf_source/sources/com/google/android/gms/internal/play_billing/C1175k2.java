package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1175k2 extends AbstractC1166i1 {
    private static final C1175k2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private C1143c2 zzg;
    private C1147d2 zzh;

    static {
        C1175k2 c1175k2 = new C1175k2();
        zzb = c1175k2;
        AbstractC1166i1.m2518k(C1175k2.class, c1175k2);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m2531n(C1175k2 c1175k2, C1110S1 c1110s1) {
        c1175k2.zzf = c1110s1;
        c1175k2.zze = 2;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m2532o(C1175k2 c1175k2, C1116U1 c1116u1) {
        c1175k2.zzf = c1116u1;
        c1175k2.zze = 3;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m2533p(C1175k2 c1175k2, C1128Y1 c1128y1) {
        c1128y1.getClass();
        c1175k2.zzf = c1128y1;
        c1175k2.zze = 7;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m2534q(C1175k2 c1175k2, C1143c2 c1143c2) {
        c1143c2.getClass();
        c1175k2.zzg = c1143c2;
        c1175k2.zzd |= 1;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m2535r(C1175k2 c1175k2, C1187n2 c1187n2) {
        c1175k2.zzf = c1187n2;
        c1175k2.zze = 8;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m2536s(C1175k2 c1175k2, C1191o2 c1191o2) {
        c1175k2.zzf = c1191o2;
        c1175k2.zze = 4;
    }

    /* JADX INFO: renamed from: t */
    public static C1171j2 m2537t() {
        return (C1171j2) zzb.m2522f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C1110S1.class, C1116U1.class, C1191o2.class, C1135a2.class, "zzh", C1128Y1.class, C1187n2.class});
        }
        if (i4 == 3) {
            return new C1175k2();
        }
        if (i4 == 4) {
            return new C1171j2(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
