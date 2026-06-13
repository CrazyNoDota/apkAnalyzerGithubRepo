package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1167i2 extends AbstractC1166i1 {
    private static final C1167i2 zzb;
    private InterfaceC1182m1 zzd = C1066D1.f3003j;

    static {
        C1167i2 c1167i2 = new C1167i2();
        zzb = c1167i2;
        AbstractC1166i1.m2518k(C1167i2.class, c1167i2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C1163h2.class});
        }
        if (i4 == 3) {
            return new C1167i2();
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
