package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1259a implements InterfaceC1250Q {
    protected int memoizedHashCode;

    /* JADX INFO: renamed from: b */
    public abstract int mo2735b(InterfaceC1264c0 interfaceC1264c0);

    /* JADX INFO: renamed from: c */
    public final String m2736c(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC1297u mo2737d();

    /* JADX INFO: renamed from: e */
    public final byte[] m2738e() {
        try {
            int iMo2735b = ((AbstractC1299w) this).mo2735b(null);
            byte[] bArr = new byte[iMo2735b];
            C1281l c1281l = new C1281l(bArr, iMo2735b);
            mo2739f(c1281l);
            if (iMo2735b - c1281l.f3373i == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(m2736c("byte array"), e);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo2739f(C1281l c1281l);
}
