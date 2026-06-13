package p011C2;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Random;
import javax.crypto.Cipher;
import p130k1.C1715j;

/* JADX INFO: renamed from: C2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0125b extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f190a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f190a) {
            case 0:
                return new Random();
            case 1:
                try {
                    return (Cipher) C1715j.f4746b.f4748a.mo2202c("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e) {
                    throw new IllegalStateException(e);
                }
            case 2:
                try {
                    return (Cipher) C1715j.f4746b.f4748a.mo2202c("AES/GCM-SIV/NoPadding");
                } catch (GeneralSecurityException e3) {
                    throw new IllegalStateException(e3);
                }
            case 3:
                try {
                    return (Cipher) C1715j.f4746b.f4748a.mo2202c("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e4) {
                    throw new IllegalStateException(e4);
                }
            case 4:
                try {
                    return (Cipher) C1715j.f4746b.f4748a.mo2202c("AES/ECB/NOPADDING");
                } catch (GeneralSecurityException e5) {
                    throw new IllegalStateException(e5);
                }
            case 5:
                try {
                    return (Cipher) C1715j.f4746b.f4748a.mo2202c("AES/CTR/NOPADDING");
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
