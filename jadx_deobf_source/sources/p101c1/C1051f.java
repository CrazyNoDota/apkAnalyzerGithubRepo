package p101c1;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import p009C0.C0098d;
import p074T2.AbstractC0776a;
import p084X0.AbstractC0818b;
import p084X0.C0827k;
import p084X0.InterfaceC0819c;
import p108e1.AbstractC1339o;
import p108e1.C1329e;
import p108e1.C1330f;
import p118h1.C1391a;
import p180y1.C2169d;

/* JADX INFO: renamed from: c1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1051f implements InterfaceC0819c {

    /* JADX INFO: renamed from: a */
    public final C0098d f2933a;

    /* JADX INFO: renamed from: b */
    public final C2169d f2934b;

    /* JADX INFO: renamed from: c */
    public final C2169d f2935c;

    public C1051f(C0098d c0098d) {
        this.f2933a = c0098d;
        boolean zIsEmpty = ((C1391a) c0098d.f126i).f3662a.isEmpty();
        C2169d c2169d = AbstractC1339o.f3508a;
        if (zIsEmpty) {
            this.f2934b = c2169d;
            this.f2935c = c2169d;
            return;
        }
        C1329e c1329e = (C1329e) C1330f.f3487b.f3489a.get();
        c1329e = c1329e == null ? C1330f.f3488c : c1329e;
        AbstractC1339o.m3025a(c0098d);
        c1329e.getClass();
        this.f2934b = c2169d;
        this.f2935c = c2169d;
    }

    @Override // p084X0.InterfaceC0819c
    /* JADX INFO: renamed from: a */
    public final byte[] mo1517a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        C2169d c2169d = this.f2934b;
        C0098d c0098d = this.f2933a;
        try {
            byte[] bArr3 = ((C0827k) c0098d.f124g).f2036c;
            byte[] bArrM1441h = AbstractC0776a.m1441h(bArr3 == null ? null : Arrays.copyOf(bArr3, bArr3.length), ((InterfaceC0819c) ((C0827k) c0098d.f124g).f2035b).mo1517a(bArr, bArr2));
            int i3 = ((C0827k) c0098d.f124g).f2039f;
            c2169d.getClass();
            return bArrM1441h;
        } catch (GeneralSecurityException e) {
            c2169d.getClass();
            throw e;
        }
    }

    @Override // p084X0.InterfaceC0819c
    /* JADX INFO: renamed from: b */
    public final byte[] mo1518b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        C0098d c0098d = this.f2933a;
        C2169d c2169d = this.f2935c;
        if (length > 5) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            Iterator it = c0098d.m411A(bArrCopyOf).iterator();
            while (it.hasNext()) {
                try {
                    byte[] bArrMo1518b = ((InterfaceC0819c) ((C0827k) it.next()).f2035b).mo1518b(bArrCopyOfRange, bArr2);
                    c2169d.getClass();
                    return bArrMo1518b;
                } catch (GeneralSecurityException e) {
                    C1052g.f2936a.info("ciphertext prefix matches a key, but cannot decrypt: " + e);
                }
            }
        }
        Iterator it2 = c0098d.m411A(AbstractC0818b.f2022a).iterator();
        while (it2.hasNext()) {
            try {
                byte[] bArrMo1518b2 = ((InterfaceC0819c) ((C0827k) it2.next()).f2035b).mo1518b(bArr, bArr2);
                c2169d.getClass();
                return bArrMo1518b2;
            } catch (GeneralSecurityException unused) {
            }
        }
        c2169d.getClass();
        throw new GeneralSecurityException("decryption failed");
    }
}
