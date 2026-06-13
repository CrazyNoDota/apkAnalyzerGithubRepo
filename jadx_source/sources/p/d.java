package p;

import a.AbstractC0119a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC0119a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5098d;
    public final AtomicReferenceFieldUpdater e;

    public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f5095a = atomicReferenceFieldUpdater;
        this.f5096b = atomicReferenceFieldUpdater2;
        this.f5097c = atomicReferenceFieldUpdater3;
        this.f5098d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // a.AbstractC0119a
    public final boolean b(g gVar, C0628c c0628c) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0628c c0628c2 = C0628c.f5093b;
        do {
            atomicReferenceFieldUpdater = this.f5098d;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, c0628c, c0628c2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == c0628c);
        return false;
    }

    @Override // a.AbstractC0119a
    public final boolean c(g gVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == obj);
        return false;
    }

    @Override // a.AbstractC0119a
    public final boolean d(g gVar, f fVar, f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5097c;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == fVar);
        return false;
    }

    @Override // a.AbstractC0119a
    public final void n0(f fVar, f fVar2) {
        this.f5096b.lazySet(fVar, fVar2);
    }

    @Override // a.AbstractC0119a
    public final void o0(f fVar, Thread thread) {
        this.f5095a.lazySet(fVar, thread);
    }
}
