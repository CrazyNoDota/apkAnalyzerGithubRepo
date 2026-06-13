package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1147d2 extends AbstractC1166i1 {
    private static final C1147d2 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        C1147d2 c1147d2 = new C1147d2();
        zzb = c1147d2;
        AbstractC1166i1.m2518k(C1147d2.class, c1147d2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i4 == 3) {
            return new C1147d2();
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
