package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1186n1 {

    /* JADX INFO: renamed from: a */
    public static final Charset f3184a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f3185b;

    static {
        Charset.forName("US-ASCII");
        f3184a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f3185b = bArr;
        ByteBuffer.wrap(bArr);
    }
}
