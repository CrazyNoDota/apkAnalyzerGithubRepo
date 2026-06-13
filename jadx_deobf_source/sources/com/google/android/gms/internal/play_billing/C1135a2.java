package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1135a2 extends AbstractC1166i1 {
    private static final C1135a2 zzb;
    private int zzd;
    private int zzf;
    private C1122W1 zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private InterfaceC1178l1 zzg = C1170j1.f3173j;
    private InterfaceC1182m1 zzh = C1066D1.f3003j;

    static {
        C1135a2 c1135a2 = new C1135a2();
        zzb = c1135a2;
        AbstractC1166i1.m2518k(C1135a2.class, c1135a2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", C1112T0.f3073f, "zzg", C1112T0.f3072e, "zzh", C1179l2.class, "zzi", "zzj", "zzk"});
        }
        if (i4 == 3) {
            return new C1135a2();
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
