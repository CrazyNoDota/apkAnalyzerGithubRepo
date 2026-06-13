package Y0;

import com.google.crypto.tink.shaded.protobuf.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.C;
import d1.C0308b;
import e1.AbstractC0315d;
import j1.b0;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class y implements X0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f2025c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f2026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0308b f2027b;

    public y(b0 b0Var, C0308b c0308b) {
        this.f2026a = b0Var;
        this.f2027b = c0308b;
    }

    @Override // X0.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        AbstractC0272a abstractC0272aB;
        b0 b0Var = this.f2026a;
        AtomicReference atomicReference = X0.n.f1950a;
        synchronized (X0.n.class) {
            try {
                AbstractC0315d abstractC0315d = ((X0.e) X0.n.f1950a.get()).a(b0Var.D()).f1932a;
                Class cls = (Class) abstractC0315d.f3336b;
                if (!((Map) abstractC0315d.f3337c).keySet().contains(cls) && !Void.class.equals(cls)) {
                    throw new IllegalArgumentException("Given internalKeyMananger " + abstractC0315d.toString() + " does not support primitive class " + cls.getName());
                }
                if (!((Boolean) X0.n.f1952c.get(b0Var.D())).booleanValue()) {
                    throw new GeneralSecurityException("newKey-operation not permitted for key type " + b0Var.D());
                }
                AbstractC0280i abstractC0280iE = b0Var.E();
                try {
                    P.b bVarN = abstractC0315d.n();
                    AbstractC0272a abstractC0272aK = bVarN.k(abstractC0280iE);
                    bVarN.l(abstractC0272aK);
                    abstractC0272aB = bVarN.b(abstractC0272aK);
                } catch (C e) {
                    throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) abstractC0315d.n().f1343a).getName()), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        byte[] bArrE = abstractC0272aB.e();
        byte[] bArrA = this.f2027b.a(bArrE, f2025c);
        byte[] bArrA2 = ((X0.a) X0.n.d(this.f2026a.D(), bArrE)).a(bArr, bArr2);
        return ByteBuffer.allocate(bArrA.length + 4 + bArrA2.length).putInt(bArrA.length).put(bArrA).put(bArrA2).array();
    }

    @Override // X0.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i3 = byteBufferWrap.getInt();
            if (i3 <= 0 || i3 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i3];
            byteBufferWrap.get(bArr3, 0, i3);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((X0.a) X0.n.d(this.f2026a.D(), this.f2027b.b(bArr3, f2025c))).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e) {
            e = e;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e3) {
            e = e3;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e4) {
            e = e4;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
