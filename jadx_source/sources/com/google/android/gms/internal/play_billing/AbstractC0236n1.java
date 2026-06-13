package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0236n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f3043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f3044b;

    static {
        Charset.forName("US-ASCII");
        f3043a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f3044b = bArr;
        ByteBuffer.wrap(bArr);
    }
}
