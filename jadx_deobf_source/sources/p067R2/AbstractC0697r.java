package p067R2;

import java.util.concurrent.atomic.AtomicReference;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: R2.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0697r {

    /* JADX INFO: renamed from: a */
    public static final C0696q f1678a = new C0696q(new byte[0], 0, 0, false);

    /* JADX INFO: renamed from: b */
    public static final int f1679b;

    /* JADX INFO: renamed from: c */
    public static final AtomicReference[] f1680c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f1679b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i3 = 0; i3 < iHighestOneBit; i3++) {
            atomicReferenceArr[i3] = new AtomicReference();
        }
        f1680c = atomicReferenceArr;
    }

    /* JADX INFO: renamed from: a */
    public static final void m1320a(C0696q c0696q) {
        AbstractC0011i.m26e(c0696q, "segment");
        if (c0696q.f1676f != null || c0696q.f1677g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c0696q.f1674d) {
            return;
        }
        AtomicReference atomicReference = f1680c[(int) (Thread.currentThread().getId() & (((long) f1679b) - 1))];
        C0696q c0696q2 = f1678a;
        C0696q c0696q3 = (C0696q) atomicReference.getAndSet(c0696q2);
        if (c0696q3 == c0696q2) {
            return;
        }
        int i3 = c0696q3 != null ? c0696q3.f1673c : 0;
        if (i3 >= 65536) {
            atomicReference.set(c0696q3);
            return;
        }
        c0696q.f1676f = c0696q3;
        c0696q.f1672b = 0;
        c0696q.f1673c = i3 + 8192;
        atomicReference.set(c0696q);
    }

    /* JADX INFO: renamed from: b */
    public static final C0696q m1321b() {
        AtomicReference atomicReference = f1680c[(int) (Thread.currentThread().getId() & (((long) f1679b) - 1))];
        C0696q c0696q = f1678a;
        C0696q c0696q2 = (C0696q) atomicReference.getAndSet(c0696q);
        if (c0696q2 == c0696q) {
            return new C0696q();
        }
        if (c0696q2 == null) {
            atomicReference.set(null);
            return new C0696q();
        }
        atomicReference.set(c0696q2.f1676f);
        c0696q2.f1676f = null;
        c0696q2.f1673c = 0;
        return c0696q2;
    }
}
