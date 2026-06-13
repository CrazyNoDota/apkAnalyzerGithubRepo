package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.U0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1115U0 {
    protected int zza;

    /* JADX INFO: renamed from: a */
    public abstract int mo2392a(InterfaceC1072F1 interfaceC1072F1);

    /* JADX INFO: renamed from: b */
    public final byte[] m2393b() {
        try {
            AbstractC1166i1 abstractC1166i1 = (AbstractC1166i1) this;
            int iM2521e = abstractC1166i1.m2521e();
            byte[] bArr = new byte[iM2521e];
            C1138b1 c1138b1 = new C1138b1(bArr, iM2521e);
            InterfaceC1072F1 interfaceC1072F1M2282a = C1063C1.f2997c.m2282a(abstractC1166i1.getClass());
            C1210t1 c1210t1 = c1138b1.f3126g;
            if (c1210t1 == null) {
                c1210t1 = new C1210t1(c1138b1);
            }
            interfaceC1072F1M2282a.mo2299d(abstractC1166i1, c1210t1);
            if (iM2521e - c1138b1.f3129j == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(AbstractC1664d0.m3552b("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }
}
