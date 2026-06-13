package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class U0 {
    protected int zza;

    public abstract int a(F1 f12);

    public final byte[] b() {
        try {
            AbstractC0221i1 abstractC0221i1 = (AbstractC0221i1) this;
            int iE = abstractC0221i1.e();
            byte[] bArr = new byte[iE];
            C0200b1 c0200b1 = new C0200b1(bArr, iE);
            F1 f1A = C1.f2859c.a(abstractC0221i1.getClass());
            C0253t1 c0253t1 = c0200b1.f2985g;
            if (c0253t1 == null) {
                c0253t1 = new C0253t1(c0200b1);
            }
            f1A.d(abstractC0221i1, c0253t1);
            if (iE - c0200b1.f2988j == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(k.d0.b("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }
}
