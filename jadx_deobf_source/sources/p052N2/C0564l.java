package p052N2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: N2.l */
/* JADX INFO: loaded from: classes.dex */
public class C0564l {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater f1309a = AtomicReferenceFieldUpdater.newUpdater(C0564l.class, Object.class, "_cur");
    private volatile Object _cur = new C0566n(8, false);

    /* JADX INFO: renamed from: a */
    public final boolean m1103a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1309a;
            C0566n c0566n = (C0566n) atomicReferenceFieldUpdater.get(this);
            int iM1107a = c0566n.m1107a(runnable);
            if (iM1107a == 0) {
                return true;
            }
            if (iM1107a == 1) {
                C0566n c0566nM1109c = c0566n.m1109c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c0566n, c0566nM1109c) && atomicReferenceFieldUpdater.get(this) == c0566n) {
                }
            } else if (iM1107a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1104b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1309a;
            C0566n c0566n = (C0566n) atomicReferenceFieldUpdater.get(this);
            if (c0566n.m1108b()) {
                return;
            }
            C0566n c0566nM1109c = c0566n.m1109c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c0566n, c0566nM1109c) && atomicReferenceFieldUpdater.get(this) == c0566n) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m1105c() {
        C0566n c0566n = (C0566n) f1309a.get(this);
        c0566n.getClass();
        long j3 = C0566n.f1312f.get(c0566n);
        return (((int) ((j3 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j3))) & 1073741823;
    }

    /* JADX INFO: renamed from: d */
    public final Object m1106d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1309a;
            C0566n c0566n = (C0566n) atomicReferenceFieldUpdater.get(this);
            Object objM1110d = c0566n.m1110d();
            if (objM1110d != C0566n.f1313g) {
                return objM1110d;
            }
            C0566n c0566nM1109c = c0566n.m1109c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c0566n, c0566nM1109c) && atomicReferenceFieldUpdater.get(this) == c0566n) {
            }
        }
    }
}
