package p067R2;

import java.io.Closeable;
import java.io.Flushable;
import java.util.concurrent.locks.ReentrantLock;
import p003A2.AbstractC0011i;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: R2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0682c implements Closeable, Flushable {

    /* JADX INFO: renamed from: f */
    public final C0687h f1640f;

    /* JADX INFO: renamed from: g */
    public long f1641g;

    /* JADX INFO: renamed from: h */
    public boolean f1642h;

    public C0682c(C0687h c0687h, long j3) {
        AbstractC0011i.m26e(c0687h, "fileHandle");
        this.f1640f = c0687h;
        this.f1641g = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m1290a(C0680a c0680a, long j3) {
        if (this.f1642h) {
            throw new IllegalStateException("closed");
        }
        C0687h c0687h = this.f1640f;
        long j4 = this.f1641g;
        c0687h.getClass();
        AbstractC0872a.m1648f(c0680a.f1635g, 0L, j3);
        long j5 = j4 + j3;
        while (j4 < j5) {
            C0696q c0696q = c0680a.f1634f;
            AbstractC0011i.m23b(c0696q);
            int iMin = (int) Math.min(j5 - j4, c0696q.f1673c - c0696q.f1672b);
            byte[] bArr = c0696q.f1671a;
            int i3 = c0696q.f1672b;
            synchronized (c0687h) {
                AbstractC0011i.m26e(bArr, "array");
                c0687h.f1659j.seek(j4);
                c0687h.f1659j.write(bArr, i3, iMin);
            }
            int i4 = c0696q.f1672b + iMin;
            c0696q.f1672b = i4;
            long j6 = iMin;
            j4 += j6;
            c0680a.f1635g -= j6;
            if (i4 == c0696q.f1673c) {
                c0680a.f1634f = c0696q.m1316a();
                AbstractC0697r.m1320a(c0696q);
            }
        }
        this.f1641g += j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f1642h) {
            return;
        }
        this.f1642h = true;
        C0687h c0687h = this.f1640f;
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

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f1642h) {
            throw new IllegalStateException("closed");
        }
        C0687h c0687h = this.f1640f;
        synchronized (c0687h) {
            c0687h.f1659j.getFD().sync();
        }
    }
}
