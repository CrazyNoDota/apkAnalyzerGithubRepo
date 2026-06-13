package p067R2;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: R2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0687h implements Closeable {

    /* JADX INFO: renamed from: f */
    public final boolean f1655f;

    /* JADX INFO: renamed from: g */
    public boolean f1656g;

    /* JADX INFO: renamed from: h */
    public int f1657h;

    /* JADX INFO: renamed from: i */
    public final ReentrantLock f1658i = new ReentrantLock();

    /* JADX INFO: renamed from: j */
    public final RandomAccessFile f1659j;

    public C0687h(boolean z3, RandomAccessFile randomAccessFile) {
        this.f1655f = z3;
        this.f1659j = randomAccessFile;
    }

    /* JADX INFO: renamed from: b */
    public static C0682c m1293b(C0687h c0687h) {
        if (!c0687h.f1655f) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = c0687h.f1658i;
        reentrantLock.lock();
        try {
            if (c0687h.f1656g) {
                throw new IllegalStateException("closed");
            }
            c0687h.f1657h++;
            reentrantLock.unlock();
            return new C0682c(c0687h, 0L);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1294a() {
        if (!this.f1655f) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f1658i;
        reentrantLock.lock();
        try {
            if (this.f1656g) {
                throw new IllegalStateException("closed");
            }
            synchronized (this) {
                this.f1659j.getFD().sync();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: c */
    public final long m1295c() {
        long length;
        ReentrantLock reentrantLock = this.f1658i;
        reentrantLock.lock();
        try {
            if (this.f1656g) {
                throw new IllegalStateException("closed");
            }
            synchronized (this) {
                length = this.f1659j.length();
            }
            return length;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f1658i;
        reentrantLock.lock();
        try {
            if (this.f1656g) {
                return;
            }
            this.f1656g = true;
            if (this.f1657h != 0) {
                return;
            }
            synchronized (this) {
                this.f1659j.close();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: d */
    public final C0683d m1296d(long j3) {
        ReentrantLock reentrantLock = this.f1658i;
        reentrantLock.lock();
        try {
            if (this.f1656g) {
                throw new IllegalStateException("closed");
            }
            this.f1657h++;
            reentrantLock.unlock();
            return new C0683d(this, j3);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
