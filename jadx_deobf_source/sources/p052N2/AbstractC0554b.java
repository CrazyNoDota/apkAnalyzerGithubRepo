package p052N2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: N2.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0554b extends AbstractC0569q {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater f1289a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0554b.class, Object.class, "_consensus");
    private volatile Object _consensus = AbstractC0553a.f1283a;

    @Override // p052N2.AbstractC0569q
    /* JADX INFO: renamed from: a */
    public final Object mo1093a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1289a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        C0575w c0575w = AbstractC0553a.f1283a;
        if (obj2 == c0575w) {
            C0575w c0575wMo803c = mo803c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == c0575w) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, c0575w, c0575wMo803c)) {
                        obj2 = c0575wMo803c;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != c0575w) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        break;
                    }
                }
            }
        }
        mo802b(obj, obj2);
        return obj2;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo802b(Object obj, Object obj2);

    /* JADX INFO: renamed from: c */
    public abstract C0575w mo803c(Object obj);
}
