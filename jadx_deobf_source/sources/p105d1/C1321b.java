package p105d1;

import android.util.Log;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import p003A2.AbstractC0010h;
import p084X0.InterfaceC0817a;

/* JADX INFO: renamed from: d1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1321b implements InterfaceC0817a {

    /* JADX INFO: renamed from: a */
    public final SecretKey f3473a;

    public C1321b(String str, KeyStore keyStore) throws InvalidKeyException {
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.f3473a = secretKey;
        if (secretKey == null) {
            throw new InvalidKeyException(AbstractC0010h.m17l("Keystore cannot load the key with ID: ", str));
        }
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: a */
    public final byte[] mo1514a(byte[] bArr, byte[] bArr2) {
        try {
            return m2982d(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e) {
            Log.w("b", "encountered a potentially transient KeyStore error, will wait and retry", e);
            try {
                Thread.sleep((int) (Math.random() * 100.0d));
            } catch (InterruptedException unused) {
            }
            return m2982d(bArr, bArr2);
        }
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: b */
    public final byte[] mo1515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        try {
            return m2981c(bArr, bArr2);
        } catch (ProviderException e) {
            e = e;
            Log.w("b", "encountered a potentially transient KeyStore error, will wait and retry", e);
            try {
                Thread.sleep((int) (Math.random() * 100.0d));
            } catch (InterruptedException unused) {
            }
            return m2981c(bArr, bArr2);
        } catch (AEADBadTagException e3) {
            throw e3;
        } catch (GeneralSecurityException e4) {
            e = e4;
            Log.w("b", "encountered a potentially transient KeyStore error, will wait and retry", e);
            Thread.sleep((int) (Math.random() * 100.0d));
            return m2981c(bArr, bArr2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m2981c(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, this.f3473a, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m2982d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.f3473a);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }
}
