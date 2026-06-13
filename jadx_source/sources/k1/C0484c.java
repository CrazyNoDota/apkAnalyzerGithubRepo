package k1;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;

/* JADX INFO: renamed from: k1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0484c implements X0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4519b;

    public C0484c(byte[] bArr, int i3) throws GeneralSecurityException {
        this.f4518a = i3;
        switch (i3) {
            case 1:
                this.f4519b = new Z0.e(bArr, 0);
                return;
            case 2:
                this.f4519b = new Z0.e(bArr, 1);
                return;
            default:
                if (!A2.h.e(2)) {
                    throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
                }
                this.f4519b = new Z0.b(bArr);
                return;
        }
    }

    @Override // X0.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        switch (this.f4518a) {
            case 0:
                byte[] bArrA = o.a(12);
                Z0.b bVar = (Z0.b) this.f4519b;
                bVar.getClass();
                if (bArrA.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                if (bArr.length > 2147483619) {
                    throw new GeneralSecurityException("plaintext too long");
                }
                boolean z3 = bVar.f2041b;
                byte[] bArr3 = new byte[z3 ? bArr.length + 28 : bArr.length + 16];
                if (z3) {
                    System.arraycopy(bArrA, 0, bArr3, 0, 12);
                }
                AlgorithmParameterSpec algorithmParameterSpecA = Z0.b.a(bArrA);
                C2.b bVar2 = Z0.b.f2039c;
                ((Cipher) bVar2.get()).init(1, bVar.f2040a, algorithmParameterSpecA);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) bVar2.get()).updateAAD(bArr2);
                }
                int iDoFinal = ((Cipher) bVar2.get()).doFinal(bArr, 0, bArr.length, bArr3, z3 ? 12 : 0);
                if (iDoFinal == bArr.length + 16) {
                    return bArr3;
                }
                throw new GeneralSecurityException(A2.h.i(iDoFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
            case 1:
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] bArrA2 = o.a(12);
                byteBufferAllocate.put(bArrA2);
                ((Z0.e) this.f4519b).b(byteBufferAllocate, bArrA2, bArr, bArr2);
                return byteBufferAllocate.array();
            default:
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] bArrA3 = o.a(24);
                byteBufferAllocate2.put(bArrA3);
                ((Z0.e) this.f4519b).b(byteBufferAllocate2, bArrA3, bArr, bArr2);
                return byteBufferAllocate2.array();
        }
    }

    @Override // X0.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        switch (this.f4518a) {
            case 0:
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
                Z0.b bVar = (Z0.b) this.f4519b;
                bVar.getClass();
                if (bArrCopyOf.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                boolean z3 = bVar.f2041b;
                if (bArr.length < (z3 ? 28 : 16)) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                if (z3 && !ByteBuffer.wrap(bArrCopyOf).equals(ByteBuffer.wrap(bArr, 0, 12))) {
                    throw new GeneralSecurityException("iv does not match prepended iv");
                }
                AlgorithmParameterSpec algorithmParameterSpecA = Z0.b.a(bArrCopyOf);
                C2.b bVar2 = Z0.b.f2039c;
                ((Cipher) bVar2.get()).init(2, bVar.f2040a, algorithmParameterSpecA);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) bVar2.get()).updateAAD(bArr2);
                }
                int i3 = z3 ? 12 : 0;
                int length = bArr.length;
                if (z3) {
                    length -= 12;
                }
                return ((Cipher) bVar2.get()).doFinal(bArr, i3, length);
            case 1:
                if (bArr.length < 28) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                return ((Z0.e) this.f4519b).a(ByteBuffer.wrap(bArr, 12, bArr.length - 12), Arrays.copyOf(bArr, 12), bArr2);
            default:
                if (bArr.length < 40) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                return ((Z0.e) this.f4519b).a(ByteBuffer.wrap(bArr, 24, bArr.length - 24), Arrays.copyOf(bArr, 24), bArr2);
        }
    }
}
