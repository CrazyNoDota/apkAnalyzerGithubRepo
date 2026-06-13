package p147p;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: p.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1917d extends AbstractC0872a {

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceFieldUpdater f5330a;

    /* JADX INFO: renamed from: b */
    public final AtomicReferenceFieldUpdater f5331b;

    /* JADX INFO: renamed from: c */
    public final AtomicReferenceFieldUpdater f5332c;

    /* JADX INFO: renamed from: d */
    public final AtomicReferenceFieldUpdater f5333d;

    /* JADX INFO: renamed from: e */
    public final AtomicReferenceFieldUpdater f5334e;

    public C1917d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f5330a = atomicReferenceFieldUpdater;
        this.f5331b = atomicReferenceFieldUpdater2;
        this.f5332c = atomicReferenceFieldUpdater3;
        this.f5333d = atomicReferenceFieldUpdater4;
        this.f5334e = atomicReferenceFieldUpdater5;
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: b */
    public final boolean mo1691b(AbstractFutureC1920g abstractFutureC1920g, C1916c c1916c) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C1916c c1916c2 = C1916c.f5328b;
        do {
            atomicReferenceFieldUpdater = this.f5333d;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC1920g, c1916c, c1916c2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC1920g) == c1916c);
        return false;
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: c */
    public final boolean mo1692c(AbstractFutureC1920g abstractFutureC1920g, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5334e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC1920g, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC1920g) == obj);
        return false;
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: d */
    public final boolean mo1693d(AbstractFutureC1920g abstractFutureC1920g, C1919f c1919f, C1919f c1919f2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5332c;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC1920g, c1919f, c1919f2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC1920g) == c1919f);
        return false;
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: n0 */
    public final void mo1694n0(C1919f c1919f, C1919f c1919f2) {
        this.f5331b.lazySet(c1919f, c1919f2);
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: o0 */
    public final void mo1695o0(C1919f c1919f, Thread thread) {
        this.f5330a.lazySet(c1919f, thread);
    }
}
