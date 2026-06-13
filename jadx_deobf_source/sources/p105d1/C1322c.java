package p105d1;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import p130k1.AbstractC1720o;
import p130k1.AbstractC1721p;

/* JADX INFO: renamed from: d1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1322c {

    /* JADX INFO: renamed from: b */
    public static final Object f3474b = new Object();

    /* JADX INFO: renamed from: a */
    public KeyStore f3475a;

    public C1322c() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            this.f3475a = keyStore;
        } catch (IOException | GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2983a(String str) {
        C1322c c1322c = new C1322c();
        synchronized (f3474b) {
            try {
                if (c1322c.m2986d(str)) {
                    return false;
                }
                m2984b(str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2984b(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String strM3628b = AbstractC1721p.m3628b(str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(strM3628b, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C1321b m2985c(String str) {
        C1321b c1321b;
        c1321b = new C1321b(AbstractC1721p.m3628b(str), this.f3475a);
        byte[] bArrM3626a = AbstractC1720o.m3626a(10);
        byte[] bArr = new byte[0];
        if (!Arrays.equals(bArrM3626a, c1321b.mo1515b(c1321b.mo1514a(bArrM3626a, bArr), bArr))) {
            throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
        }
        return c1321b;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m2986d(String str) {
        String strM3628b;
        strM3628b = AbstractC1721p.m3628b(str);
        try {
        } catch (NullPointerException unused) {
            Log.w("c", "Keystore is temporarily unavailable, wait, reinitialize Keystore and try again.");
            try {
                try {
                    Thread.sleep((int) (Math.random() * 40.0d));
                } catch (InterruptedException unused2) {
                }
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f3475a = keyStore;
                keyStore.load(null);
                return this.f3475a.containsAlias(strM3628b);
            } catch (IOException e) {
                throw new GeneralSecurityException(e);
            }
        }
        return this.f3475a.containsAlias(strM3628b);
    }
}
