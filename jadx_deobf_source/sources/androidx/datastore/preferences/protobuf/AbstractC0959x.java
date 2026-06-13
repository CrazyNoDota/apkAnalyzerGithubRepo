package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0959x {

    /* JADX INFO: renamed from: a */
    public static final Charset f2663a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f2664b;

    static {
        Charset.forName("US-ASCII");
        f2663a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f2664b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C0932h(bArr, 0, 0, false).mo1589l(0);
        } catch (C0961z e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2108a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m2109b(long j3) {
        return (int) (j3 ^ (j3 >>> 32));
    }
}
