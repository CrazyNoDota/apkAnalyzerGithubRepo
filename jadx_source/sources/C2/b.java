package C2;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Random;
import javax.crypto.Cipher;
import k1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f178a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f178a) {
            case 0:
                return new Random();
            case 1:
                try {
                    return (Cipher) j.f4532b.f4534a.c("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e) {
                    throw new IllegalStateException(e);
                }
            case 2:
                try {
                    return (Cipher) j.f4532b.f4534a.c("AES/GCM-SIV/NoPadding");
                } catch (GeneralSecurityException e3) {
                    throw new IllegalStateException(e3);
                }
            case 3:
                try {
                    return (Cipher) j.f4532b.f4534a.c("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e4) {
                    throw new IllegalStateException(e4);
                }
            case 4:
                try {
                    return (Cipher) j.f4532b.f4534a.c("AES/ECB/NOPADDING");
                } catch (GeneralSecurityException e5) {
                    throw new IllegalStateException(e5);
                }
            case 5:
                try {
                    return (Cipher) j.f4532b.f4534a.c("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e6) {
                    throw new IllegalStateException(e6);
                }
            default:
                SecureRandom secureRandom = new SecureRandom();
                secureRandom.nextLong();
                return secureRandom;
        }
    }
}
