package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1199q2 extends AbstractC1166i1 {
    private static final C1199q2 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;

    static {
        C1199q2 c1199q2 = new C1199q2();
        zzb = c1199q2;
        AbstractC1166i1.m2518k(C1199q2.class, c1199q2);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m2559n(C1199q2 c1199q2) {
        c1199q2.zzd |= 2;
        c1199q2.zzf = true;
    }

    /* JADX INFO: renamed from: o */
    public static C1195p2 m2560o() {
        return (C1195p2) zzb.m2522f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i4 == 3) {
            return new C1199q2();
        }
        if (i4 == 4) {
            return new C1195p2(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
