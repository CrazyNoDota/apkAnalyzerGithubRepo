package k1;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2.b f4538a = new C2.b(6);

    public static byte[] a(int i3) {
        byte[] bArr = new byte[i3];
        ((SecureRandom) f4538a.get()).nextBytes(bArr);
        return bArr;
    }
}
