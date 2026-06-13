package R2;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class d implements t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f1576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1578h;

    public d(h hVar, long j3) {
        A2.i.e(hVar, "fileHandle");
        this.f1576f = hVar;
        this.f1577g = j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f1578h) {
            return;
        }
        this.f1578h = true;
        h hVar = this.f1576f;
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

    @Override // R2.t
    public final long f(a aVar, long j3) {
        long j4;
        long j5;
        int i3;
        int i4;
        A2.i.e(aVar, "sink");
        if (this.f1578h) {
            throw new IllegalStateException("closed");
        }
        h hVar = this.f1576f;
        long j6 = this.f1577g;
        hVar.getClass();
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        long j7 = j3 + j6;
        long j8 = j6;
        while (true) {
            if (j8 >= j7) {
                break;
            }
            q qVarK = aVar.k(1);
            byte[] bArr = qVarK.f1603a;
            int i5 = qVarK.f1605c;
            int iMin = (int) Math.min(j7 - j8, 8192 - i5);
            synchronized (hVar) {
                A2.i.e(bArr, "array");
                hVar.f1591j.seek(j8);
                i3 = 0;
                while (true) {
                    if (i3 >= iMin) {
                        break;
                    }
                    int i6 = hVar.f1591j.read(bArr, i5, iMin - i3);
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
                if (qVarK.f1604b == qVarK.f1605c) {
                    aVar.f1567f = qVarK.a();
                    r.a(qVarK);
                }
                if (j6 == j8) {
                    j5 = -1;
                    j4 = -1;
                }
            } else {
                qVarK.f1605c += i3;
                long j9 = i3;
                j8 += j9;
                aVar.f1568g += j9;
            }
        }
        j4 = j8 - j6;
        j5 = -1;
        if (j4 != j5) {
            this.f1577g += j4;
        }
        return j4;
    }
}
