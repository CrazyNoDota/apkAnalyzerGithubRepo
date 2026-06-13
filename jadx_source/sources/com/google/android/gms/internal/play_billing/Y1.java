package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class Y1 extends AbstractC0221i1 {
    private static final Y1 zzb;

    static {
        Y1 y12 = new Y1();
        zzb = y12;
        AbstractC0221i1.k(Y1.class, y12);
    }

    public static Y1 n() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0000", null);
        }
        if (i4 == 3) {
            return new Y1();
        }
        if (i4 == 4) {
            return new X1(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
