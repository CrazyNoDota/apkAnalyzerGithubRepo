package R2;

import a.AbstractC0119a;
import java.io.Closeable;
import java.io.Flushable;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Closeable, Flushable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f1573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1575h;

    public c(h hVar, long j3) {
        A2.i.e(hVar, "fileHandle");
        this.f1573f = hVar;
        this.f1574g = j3;
    }

    public final void a(a aVar, long j3) {
        if (this.f1575h) {
            throw new IllegalStateException("closed");
        }
        h hVar = this.f1573f;
        long j4 = this.f1574g;
        hVar.getClass();
        AbstractC0119a.f(aVar.f1568g, 0L, j3);
        long j5 = j4 + j3;
        while (j4 < j5) {
            q qVar = aVar.f1567f;
            A2.i.b(qVar);
            int iMin = (int) Math.min(j5 - j4, qVar.f1605c - qVar.f1604b);
            byte[] bArr = qVar.f1603a;
            int i3 = qVar.f1604b;
            synchronized (hVar) {
                A2.i.e(bArr, "array");
                hVar.f1591j.seek(j4);
                hVar.f1591j.write(bArr, i3, iMin);
            }
            int i4 = qVar.f1604b + iMin;
            qVar.f1604b = i4;
            long j6 = iMin;
            j4 += j6;
            aVar.f1568g -= j6;
            if (i4 == qVar.f1605c) {
                aVar.f1567f = qVar.a();
                r.a(qVar);
            }
        }
        this.f1574g += j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f1575h) {
            return;
        }
        this.f1575h = true;
        h hVar = this.f1573f;
        ReentrantLock reentrantLock = hVar.f1590i;
        reentrantLock.lock();
        try {
            int i3 = hVar.f1589h - 1;
            hVar.f1589h = i3;
            if (i3 == 0) {
                if (hVar.f1588g) {
                    synchronized (hVar) {
                        hVar.f1591j.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f1575h) {
            throw new IllegalStateException("closed");
        }
        h hVar = this.f1573f;
        synchronized (hVar) {
            hVar.f1591j.getFD().sync();
        }
    }
}
