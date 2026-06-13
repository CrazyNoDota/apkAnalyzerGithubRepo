package p059P2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: P2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0618m {

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater f1439b = AtomicReferenceFieldUpdater.newUpdater(C0618m.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c */
    public static final AtomicIntegerFieldUpdater f1440c = AtomicIntegerFieldUpdater.newUpdater(C0618m.class, "producerIndex");

    /* JADX INFO: renamed from: d */
    public static final AtomicIntegerFieldUpdater f1441d = AtomicIntegerFieldUpdater.newUpdater(C0618m.class, "consumerIndex");

    /* JADX INFO: renamed from: e */
    public static final AtomicIntegerFieldUpdater f1442e = AtomicIntegerFieldUpdater.newUpdater(C0618m.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceArray f1443a = new AtomicReferenceArray(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC0613h m1172a(AbstractRunnableC0613h abstractRunnableC0613h) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1440c;
        if (atomicIntegerFieldUpdater.get(this) - f1441d.get(this) == 127) {
            return abstractRunnableC0613h;
        }
        if (abstractRunnableC0613h.f1427g.f1428a == 1) {
            f1442e.incrementAndGet(this);
        }
        int i3 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f1443a;
            if (atomicReferenceArray.get(i3) == null) {
                atomicReferenceArray.lazySet(i3, abstractRunnableC0613h);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractRunnableC0613h m1173b() {
        AbstractRunnableC0613h abstractRunnableC0613h;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1441d;
            int i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 - f1440c.get(this) == 0) {
                return null;
            }
            int i4 = i3 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i3, i3 + 1) && (abstractRunnableC0613h = (AbstractRunnableC0613h) this.f1443a.getAndSet(i4, null)) != null) {
                if (abstractRunnableC0613h.f1427g.f1428a == 1) {
                    f1442e.decrementAndGet(this);
                }
                return abstractRunnableC0613h;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractRunnableC0613h m1174c(int i3, boolean z3) {
        int i4 = i3 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f1443a;
        AbstractRunnableC0613h abstractRunnableC0613h = (AbstractRunnableC0613h) atomicReferenceArray.get(i4);
        if (abstractRunnableC0613h != null) {
            if ((abstractRunnableC0613h.f1427g.f1428a == 1) == z3) {
                while (!atomicReferenceArray.compareAndSet(i4, abstractRunnableC0613h, null)) {
                    if (atomicReferenceArray.get(i4) != abstractRunnableC0613h) {
                    }
                }
                if (z3) {
                    f1442e.decrementAndGet(this);
                }
                return abstractRunnableC0613h;
            }
        }
        return null;
    }
}
