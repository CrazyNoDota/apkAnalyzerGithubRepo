package c1;

import X0.k;
import e1.C0316e;
import e1.o;
import h1.C0343a;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: c1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0192f implements X0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0.d f2797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y1.d f2798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y1.d f2799c;

    public C0192f(C0.d dVar) {
        this.f2797a = dVar;
        boolean zIsEmpty = ((C0343a) dVar.f117i).f3507a.isEmpty();
        y1.d dVar2 = o.f3358a;
        if (zIsEmpty) {
            this.f2798b = dVar2;
            this.f2799c = dVar2;
            return;
        }
        C0316e c0316e = (C0316e) e1.f.f3338b.f3340a.get();
        c0316e = c0316e == null ? e1.f.f3339c : c0316e;
        o.a(dVar);
        c0316e.getClass();
        this.f2798b = dVar2;
        this.f2799c = dVar2;
    }

    @Override // X0.c
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        y1.d dVar = this.f2798b;
        C0.d dVar2 = this.f2797a;
        try {
            byte[] bArr3 = ((k) dVar2.f115g).f1944c;
            byte[] bArrH = T2.a.h(bArr3 == null ? null : Arrays.copyOf(bArr3, bArr3.length), ((X0.c) ((k) dVar2.f115g).f1943b).a(bArr, bArr2));
            int i3 = ((k) dVar2.f115g).f1946f;
            dVar.getClass();
            return bArrH;
        } catch (GeneralSecurityException e) {
            dVar.getClass();
            throw e;
        }
    }

    @Override // X0.c
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        C0.d dVar = this.f2797a;
        y1.d dVar2 = this.f2799c;
        if (length > 5) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            Iterator it = dVar.A(bArrCopyOf).iterator();
            while (it.hasNext()) {
                try {
                    byte[] bArrB = ((X0.c) ((k) it.next()).f1943b).b(bArrCopyOfRange, bArr2);
                    dVar2.getClass();
                    return bArrB;
                } catch (GeneralSecurityException e) {
                    C0193g.f2800a.info("ciphertext prefix matches a key, but cannot decrypt: " + e);
                }
            }
        }
        Iterator it2 = dVar.A(X0.b.f1931a).iterator();
        while (it2.hasNext()) {
            try {
                byte[] bArrB2 = ((X0.c) ((k) it2.next()).f1943b).b(bArr, bArr2);
                dVar2.getClass();
                return bArrB2;
            } catch (GeneralSecurityException unused) {
            }
        }
        dVar2.getClass();
        throw new GeneralSecurityException("decryption failed");
    }
}
