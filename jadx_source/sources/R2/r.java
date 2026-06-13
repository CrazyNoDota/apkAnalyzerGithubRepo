package R2;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f1609a = new q(new byte[0], 0, 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f1610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f1611c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f1610b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i3 = 0; i3 < iHighestOneBit; i3++) {
            atomicReferenceArr[i3] = new AtomicReference();
        }
        f1611c = atomicReferenceArr;
    }

    public static final void a(q qVar) {
        A2.i.e(qVar, "segment");
        if (qVar.f1607f != null || qVar.f1608g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (qVar.f1606d) {
            return;
        }
        AtomicReference atomicReference = f1611c[(int) (Thread.currentThread().getId() & (((long) f1610b) - 1))];
        q qVar2 = f1609a;
        q qVar3 = (q) atomicReference.getAndSet(qVar2);
        if (qVar3 == qVar2) {
            return;
        }
        int i3 = qVar3 != null ? qVar3.f1605c : 0;
        if (i3 >= 65536) {
            atomicReference.set(qVar3);
            return;
        }
        qVar.f1607f = qVar3;
        qVar.f1604b = 0;
        qVar.f1605c = i3 + 8192;
        atomicReference.set(qVar);
    }

    public static final q b() {
        AtomicReference atomicReference = f1611c[(int) (Thread.currentThread().getId() & (((long) f1610b) - 1))];
        q qVar = f1609a;
        q qVar2 = (q) atomicReference.getAndSet(qVar);
        if (qVar2 == qVar) {
            return new q();
        }
        if (qVar2 == null) {
            atomicReference.set(null);
            return new q();
        }
        atomicReference.set(qVar2.f1607f);
        qVar2.f1607f = null;
        qVar2.f1605c = 0;
        return qVar2;
    }
}
