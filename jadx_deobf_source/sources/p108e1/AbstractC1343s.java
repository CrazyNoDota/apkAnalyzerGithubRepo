package p108e1;

import java.nio.charset.Charset;
import java.security.SecureRandom;
import p028H0.C0248b;
import p133l1.C1767a;

/* JADX INFO: renamed from: e1.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1343s {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3517a = 0;

    static {
        Charset.forName("UTF-8");
    }

    /* JADX INFO: renamed from: a */
    public static int m3026a() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i3 = 0;
        while (i3 == 0) {
            secureRandom.nextBytes(bArr);
            i3 = ((bArr[0] & 127) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static final C1767a m3027b(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new C0248b("Not a printable ASCII character: " + cCharAt);
            }
            bArr[i3] = (byte) cCharAt;
        }
        return C1767a.m3668a(bArr);
    }
}
