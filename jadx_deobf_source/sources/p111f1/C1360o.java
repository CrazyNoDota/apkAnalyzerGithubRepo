package p111f1;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import p009C0.C0098d;
import p074T2.AbstractC0776a;
import p084X0.AbstractC0818b;
import p084X0.C0827k;
import p084X0.InterfaceC0826j;
import p108e1.AbstractC1339o;
import p108e1.C1329e;
import p108e1.C1330f;
import p118h1.C1391a;
import p126j1.EnumC1615r0;
import p180y1.C2169d;

/* JADX INFO: renamed from: f1.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1360o implements InterfaceC0826j {

    /* JADX INFO: renamed from: a */
    public final C0098d f3582a;

    /* JADX INFO: renamed from: b */
    public final C2169d f3583b;

    /* JADX INFO: renamed from: c */
    public final C2169d f3584c;

    public C1360o(C0098d c0098d) {
        this.f3582a = c0098d;
        boolean zIsEmpty = ((C1391a) c0098d.f126i).f3662a.isEmpty();
        C2169d c2169d = AbstractC1339o.f3508a;
        if (zIsEmpty) {
            this.f3583b = c2169d;
            this.f3584c = c2169d;
            return;
        }
        C1329e c1329e = (C1329e) C1330f.f3487b.f3489a.get();
        c1329e = c1329e == null ? C1330f.f3488c : c1329e;
        AbstractC1339o.m3025a(c0098d);
        c1329e.getClass();
        this.f3583b = c2169d;
        this.f3584c = c2169d;
    }

    @Override // p084X0.InterfaceC0826j
    /* JADX INFO: renamed from: a */
    public final void mo1528a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        C2169d c2169d = this.f3584c;
        if (length <= 5) {
            c2169d.getClass();
            throw new GeneralSecurityException("tag too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
        C0098d c0098d = this.f3582a;
        for (C0827k c0827k : c0098d.m411A(bArrCopyOf)) {
            byte[] bArrM1441h = c0827k.f2038e.equals(EnumC1615r0.f4448i) ? AbstractC0776a.m1441h(bArr2, C1361p.f3586b) : bArr2;
            try {
                ((InterfaceC0826j) c0827k.f2035b).mo1528a(bArrCopyOfRange, bArrM1441h);
                int length2 = bArrM1441h.length;
                c2169d.getClass();
                return;
            } catch (GeneralSecurityException e) {
                C1361p.f3585a.info("tag prefix matches a key, but cannot verify: " + e);
            }
        }
        Iterator it = c0098d.m411A(AbstractC0818b.f2022a).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0826j) ((C0827k) it.next()).f2035b).mo1528a(bArr, bArr2);
                int length3 = bArr2.length;
                c2169d.getClass();
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        c2169d.getClass();
        throw new GeneralSecurityException("invalid MAC");
    }

    @Override // p084X0.InterfaceC0826j
    /* JADX INFO: renamed from: b */
    public final byte[] mo1529b(byte[] bArr) throws GeneralSecurityException {
        C2169d c2169d = this.f3583b;
        C0098d c0098d = this.f3582a;
        if (((C0827k) c0098d.f124g).f2038e.equals(EnumC1615r0.f4448i)) {
            bArr = AbstractC0776a.m1441h(bArr, C1361p.f3586b);
        }
        try {
            byte[] bArr2 = ((C0827k) c0098d.f124g).f2036c;
            byte[] bArrM1441h = AbstractC0776a.m1441h(bArr2 == null ? null : Arrays.copyOf(bArr2, bArr2.length), ((InterfaceC0826j) ((C0827k) c0098d.f124g).f2035b).mo1529b(bArr));
            int i3 = ((C0827k) c0098d.f124g).f2039f;
            int length = bArr.length;
            c2169d.getClass();
            return bArrM1441h;
        } catch (GeneralSecurityException e) {
            c2169d.getClass();
            throw e;
        }
    }
}
