package p087Y0;

import com.google.crypto.tink.shaded.protobuf.AbstractC1259a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p056P.AbstractC0602b;
import p084X0.AbstractC0830n;
import p084X0.C0821e;
import p084X0.InterfaceC0817a;
import p105d1.C1321b;
import p108e1.AbstractC1328d;
import p126j1.C1583b0;

/* JADX INFO: renamed from: Y0.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0861y implements InterfaceC0817a {

    /* JADX INFO: renamed from: c */
    public static final byte[] f2123c = new byte[0];

    /* JADX INFO: renamed from: a */
    public final C1583b0 f2124a;

    /* JADX INFO: renamed from: b */
    public final C1321b f2125b;

    public C0861y(C1583b0 c1583b0, C1321b c1321b) {
        this.f2124a = c1583b0;
        this.f2125b = c1321b;
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: a */
    public final byte[] mo1514a(byte[] bArr, byte[] bArr2) {
        AbstractC1259a abstractC1259aMo1147b;
        C1583b0 c1583b0 = this.f2124a;
        AtomicReference atomicReference = AbstractC0830n.f2043a;
        synchronized (AbstractC0830n.class) {
            try {
                AbstractC1328d abstractC1328d = ((C0821e) AbstractC0830n.f2043a.get()).m1519a(c1583b0.m3404D()).f2023a;
                Class cls = (Class) abstractC1328d.f3485b;
                if (!((Map) abstractC1328d.f3486c).keySet().contains(cls) && !Void.class.equals(cls)) {
                    throw new IllegalArgumentException("Given internalKeyMananger " + abstractC1328d.toString() + " does not support primitive class " + cls.getName());
                }
                if (!((Boolean) AbstractC0830n.f2045c.get(c1583b0.m3404D())).booleanValue()) {
                    throw new GeneralSecurityException("newKey-operation not permitted for key type " + c1583b0.m3404D());
                }
                AbstractC1275i abstractC1275iM3405E = c1583b0.m3405E();
                try {
                    AbstractC0602b abstractC0602bMo1550n = abstractC1328d.mo1550n();
                    AbstractC1259a abstractC1259aMo1155k = abstractC0602bMo1550n.mo1155k(abstractC1275iM3405E);
                    abstractC0602bMo1550n.mo1156l(abstractC1259aMo1155k);
                    abstractC1259aMo1147b = abstractC0602bMo1550n.mo1147b(abstractC1259aMo1155k);
                } catch (C1236C e) {
                    throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) abstractC1328d.mo1550n().f1397a).getName()), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        byte[] bArrM2738e = abstractC1259aMo1147b.m2738e();
        byte[] bArrMo1514a = this.f2125b.mo1514a(bArrM2738e, f2123c);
        byte[] bArrMo1514a2 = ((InterfaceC0817a) AbstractC0830n.m1536d(this.f2124a.m3404D(), bArrM2738e)).mo1514a(bArr, bArr2);
        return ByteBuffer.allocate(bArrMo1514a.length + 4 + bArrMo1514a2.length).putInt(bArrMo1514a.length).put(bArrMo1514a).put(bArrMo1514a2).array();
    }

    @Override // p084X0.InterfaceC0817a
    /* JADX INFO: renamed from: b */
    public final byte[] mo1515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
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
            return ((InterfaceC0817a) AbstractC0830n.m1536d(this.f2124a.m3404D(), this.f2125b.mo1515b(bArr3, f2123c))).mo1515b(bArr4, bArr2);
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
