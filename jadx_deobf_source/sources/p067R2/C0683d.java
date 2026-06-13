package p067R2;

import java.util.concurrent.locks.ReentrantLock;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: R2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0683d implements InterfaceC0699t {

    /* JADX INFO: renamed from: f */
    public final C0687h f1643f;

    /* JADX INFO: renamed from: g */
    public long f1644g;

    /* JADX INFO: renamed from: h */
    public boolean f1645h;

    public C0683d(C0687h c0687h, long j3) {
        AbstractC0011i.m26e(c0687h, "fileHandle");
        this.f1643f = c0687h;
        this.f1644g = j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f1645h) {
            return;
        }
        this.f1645h = true;
        C0687h c0687h = this.f1643f;
        ReentrantLock reentrantLock = c0687h.f1658i;
        reentrantLock.lock();
        try {
            int i3 = c0687h.f1657h - 1;
            c0687h.f1657h = i3;
            if (i3 == 0) {
                if (c0687h.f1656g) {
                    synchronized (c0687h) {
                        c0687h.f1659j.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p067R2.InterfaceC0699t
    /* JADX INFO: renamed from: f */
    public final long mo1264f(C0680a c0680a, long j3) {
        long j4;
        long j5;
        int i3;
        int i4;
        AbstractC0011i.m26e(c0680a, "sink");
        if (this.f1645h) {
            throw new IllegalStateException("closed");
        }
        C0687h c0687h = this.f1643f;
        long j6 = this.f1644g;
        c0687h.getClass();
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        long j7 = j3 + j6;
        long j8 = j6;
        while (true) {
            if (j8 >= j7) {
                break;
            }
            C0696q c0696qM1269k = c0680a.m1269k(1);
            byte[] bArr = c0696qM1269k.f1671a;
            int i5 = c0696qM1269k.f1673c;
            int iMin = (int) Math.min(j7 - j8, 8192 - i5);
            synchronized (c0687h) {
                AbstractC0011i.m26e(bArr, "array");
                c0687h.f1659j.seek(j8);
                i3 = 0;
                while (true) {
                    if (i3 >= iMin) {
                        break;
                    }
                    int i6 = c0687h.f1659j.read(bArr, i5, iMin - i3);
                    if (i6 != -1) {
                        i3 += i6;
                    } else if (i3 == 0) {
                        i4 = -1;
                        i3 = -1;
                    }
                }
                i4 = -1;
            }
            if (i3 == i4) {
                if (c0696qM1269k.f1672b == c0696qM1269k.f1673c) {
                    c0680a.f1634f = c0696qM1269k.m1316a();
                    AbstractC0697r.m1320a(c0696qM1269k);
                }
                if (j6 == j8) {
                    j5 = -1;
                    j4 = -1;
                }
            } else {
                c0696qM1269k.f1673c += i3;
                long j9 = i3;
                j8 += j9;
                c0680a.f1635g += j9;
            }
        }
        j4 = j8 - j6;
        j5 = -1;
        if (j4 != j5) {
            this.f1644g += j4;
        }
        return j4;
    }
}
