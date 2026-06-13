package f1;

import e1.C0316e;
import h1.C0343a;
import j1.r0;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class o implements X0.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0.d f3428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y1.d f3429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y1.d f3430c;

    public o(C0.d dVar) {
        this.f3428a = dVar;
        boolean zIsEmpty = ((C0343a) dVar.f117i).f3507a.isEmpty();
        y1.d dVar2 = e1.o.f3358a;
        if (zIsEmpty) {
            this.f3429b = dVar2;
            this.f3430c = dVar2;
            return;
        }
        C0316e c0316e = (C0316e) e1.f.f3338b.f3340a.get();
        c0316e = c0316e == null ? e1.f.f3339c : c0316e;
        e1.o.a(dVar);
        c0316e.getClass();
        this.f3429b = dVar2;
        this.f3430c = dVar2;
    }

    @Override // X0.j
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        y1.d dVar = this.f3430c;
        if (length <= 5) {
            dVar.getClass();
            throw new GeneralSecurityException("tag too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
        C0.d dVar2 = this.f3428a;
        for (X0.k kVar : dVar2.A(bArrCopyOf)) {
            byte[] bArrH = kVar.e.equals(r0.f4250i) ? T2.a.h(bArr2, p.f3432b) : bArr2;
            try {
                ((X0.j) kVar.f1943b).a(bArrCopyOfRange, bArrH);
                int length2 = bArrH.length;
                dVar.getClass();
                return;
            } catch (GeneralSecurityException e) {
                p.f3431a.info("tag prefix matches a key, but cannot verify: " + e);
            }
        }
        Iterator it = dVar2.A(X0.b.f1931a).iterator();
        while (it.hasNext()) {
            try {
                ((X0.j) ((X0.k) it.next()).f1943b).a(bArr, bArr2);
                int length3 = bArr2.length;
                dVar.getClass();
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        dVar.getClass();
        throw new GeneralSecurityException("invalid MAC");
    }

    @Override // X0.j
    public final byte[] b(byte[] bArr) throws GeneralSecurityException {
        y1.d dVar = this.f3429b;
        C0.d dVar2 = this.f3428a;
        if (((X0.k) dVar2.f115g).e.equals(r0.f4250i)) {
            bArr = T2.a.h(bArr, p.f3432b);
        }
        try {
            byte[] bArr2 = ((X0.k) dVar2.f115g).f1944c;
            byte[] bArrH = T2.a.h(bArr2 == null ? null : Arrays.copyOf(bArr2, bArr2.length), ((X0.j) ((X0.k) dVar2.f115g).f1943b).b(bArr));
            int i3 = ((X0.k) dVar2.f115g).f1946f;
            int length = bArr.length;
            dVar.getClass();
            return bArrH;
        } catch (GeneralSecurityException e) {
            dVar.getClass();
            throw e;
        }
    }
}
