package p130k1;

import java.security.SecureRandom;
import p011C2.C0125b;

/* JADX INFO: renamed from: k1.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1720o {

    /* JADX INFO: renamed from: a */
    public static final C0125b f4752a = new C0125b(6);

    /* JADX INFO: renamed from: a */
    public static byte[] m3626a(int i3) {
        byte[] bArr = new byte[i3];
        ((SecureRandom) f4752a.get()).nextBytes(bArr);
        return bArr;
    }
}
