package p130k1;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import p003A2.AbstractC0010h;
import p011C2.C0125b;
import p084X0.InterfaceC0817a;
import p090Z0.C0868b;
import p090Z0.C0871e;

/* JADX INFO: renamed from: k1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1708c implements InterfaceC0817a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4731a;

    /* JADX INFO: renamed from: b */
    public final Object f4732b;

    public C1708c(byte[] bArr, int i3) throws GeneralSecurityException {
        this.f4731a = i3;
        switch (i3) {
            case 1:
                this.f4732b = new C0871e(bArr, 0);
                return;
            case 2:
                this.f4732b = new C0871e(bArr, 1);
                return;
            default:
                if (!AbstractC0010h.m10e(2)) {
                    throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
                }
                this.f4732b = new C0868b(bArr);
                return;
        }
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: a */
    public final byte[] mo1514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        switch (this.f4731a) {
            case 0:
                byte[] bArrM3626a = AbstractC1720o.m3626a(12);
                C0868b c0868b = (C0868b) this.f4732b;
                c0868b.getClass();
                if (bArrM3626a.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                if (bArr.length > 2147483619) {
                    throw new GeneralSecurityException("plaintext too long");
                }
                boolean z3 = c0868b.f2140b;
                byte[] bArr3 = new byte[z3 ? bArr.length + 28 : bArr.length + 16];
                if (z3) {
                    System.arraycopy(bArrM3626a, 0, bArr3, 0, 12);
                }
                AlgorithmParameterSpec algorithmParameterSpecM1570a = C0868b.m1570a(bArrM3626a);
                C0125b c0125b = C0868b.f2138c;
                ((Cipher) c0125b.get()).init(1, c0868b.f2139a, algorithmParameterSpecM1570a);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) c0125b.get()).updateAAD(bArr2);
                }
                int iDoFinal = ((Cipher) c0125b.get()).doFinal(bArr, 0, bArr.length, bArr3, z3 ? 12 : 0);
                if (iDoFinal == bArr.length + 16) {
                    return bArr3;
                }
                throw new GeneralSecurityException(AbstractC0010h.m14i(iDoFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
            case 1:
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] bArrM3626a2 = AbstractC1720o.m3626a(12);
                byteBufferAllocate.put(bArrM3626a2);
                ((C0871e) this.f4732b).m1606b(byteBufferAllocate, bArrM3626a2, bArr, bArr2);
                return byteBufferAllocate.array();
            default:
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] bArrM3626a3 = AbstractC1720o.m3626a(24);
                byteBufferAllocate2.put(bArrM3626a3);
                ((C0871e) this.f4732b).m1606b(byteBufferAllocate2, bArrM3626a3, bArr, bArr2);
                return byteBufferAllocate2.array();
        }
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: b */
    public final byte[] mo1515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        switch (this.f4731a) {
            case 0:
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
                C0868b c0868b = (C0868b) this.f4732b;
                c0868b.getClass();
                if (bArrCopyOf.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                boolean z3 = c0868b.f2140b;
                if (bArr.length < (z3 ? 28 : 16)) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                if (z3 && !ByteBuffer.wrap(bArrCopyOf).equals(ByteBuffer.wrap(bArr, 0, 12))) {
                    throw new GeneralSecurityException("iv does not match prepended iv");
                }
                AlgorithmParameterSpec algorithmParameterSpecM1570a = C0868b.m1570a(bArrCopyOf);
                C0125b c0125b = C0868b.f2138c;
                ((Cipher) c0125b.get()).init(2, c0868b.f2139a, algorithmParameterSpecM1570a);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) c0125b.get()).updateAAD(bArr2);
                }
                int i3 = z3 ? 12 : 0;
                int length = bArr.length;
                if (z3) {
                    length -= 12;
                }
                return ((Cipher) c0125b.get()).doFinal(bArr, i3, length);
            case 1:
                if (bArr.length < 28) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                return ((C0871e) this.f4732b).m1605a(ByteBuffer.wrap(bArr, 12, bArr.length - 12), Arrays.copyOf(bArr, 12), bArr2);
            default:
                if (bArr.length < 40) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                return ((C0871e) this.f4732b).m1605a(ByteBuffer.wrap(bArr, 24, bArr.length - 24), Arrays.copyOf(bArr, 24), bArr2);
        }
    }
}
