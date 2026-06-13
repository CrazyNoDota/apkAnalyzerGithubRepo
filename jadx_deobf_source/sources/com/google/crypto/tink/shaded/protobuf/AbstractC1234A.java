package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p090Z0.AbstractC0870d;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1234A {

    /* JADX INFO: renamed from: a */
    public static final Charset f3270a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f3271b;

    static {
        Charset.forName("US-ASCII");
        f3270a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f3271b = bArr;
        ByteBuffer.wrap(bArr);
        AbstractC0870d.m1575h(bArr, 0, 0, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m2630a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m2631b(long j3) {
        return (int) (j3 ^ (j3 >>> 32));
    }
}
