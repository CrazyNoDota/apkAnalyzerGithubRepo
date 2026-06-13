package p052N2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: N2.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0556d {

    /* JADX INFO: renamed from: f */
    public static final AtomicReferenceFieldUpdater f1291f = AtomicReferenceFieldUpdater.newUpdater(AbstractC0556d.class, Object.class, "_next");

    /* JADX INFO: renamed from: g */
    public static final AtomicReferenceFieldUpdater f1292g = AtomicReferenceFieldUpdater.newUpdater(AbstractC0556d.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public AbstractC0556d(AbstractC0573u abstractC0573u) {
        this._prev = abstractC0573u;
    }

    /* JADX INFO: renamed from: a */
    public final void m1094a() {
        f1292g.lazySet(this, null);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC0556d m1095b() {
        Object obj = f1291f.get(this);
        if (obj == AbstractC0553a.f1284b) {
            return null;
        }
        return (AbstractC0556d) obj;
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1096c();

    /* JADX INFO: renamed from: d */
    public final void m1097d() {
        AbstractC0556d abstractC0556dM1095b;
        if (m1095b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1292g;
            AbstractC0556d abstractC0556d = (AbstractC0556d) atomicReferenceFieldUpdater.get(this);
            while (abstractC0556d != null && abstractC0556d.mo1096c()) {
                abstractC0556d = (AbstractC0556d) atomicReferenceFieldUpdater.get(abstractC0556d);
            }
            AbstractC0556d abstractC0556dM1095b2 = m1095b();
            AbstractC0011i.m23b(abstractC0556dM1095b2);
            while (abstractC0556dM1095b2.mo1096c() && (abstractC0556dM1095b = abstractC0556dM1095b2.m1095b()) != null) {
                abstractC0556dM1095b2 = abstractC0556dM1095b;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(abstractC0556dM1095b2);
                AbstractC0556d abstractC0556d2 = ((AbstractC0556d) obj) == null ? null : abstractC0556d;
                while (!atomicReferenceFieldUpdater.compareAndSet(abstractC0556dM1095b2, obj, abstractC0556d2)) {
                    if (atomicReferenceFieldUpdater.get(abstractC0556dM1095b2) != obj) {
                        break;
                    }
                }
            }
            if (abstractC0556d != null) {
                f1291f.set(abstractC0556d, abstractC0556dM1095b2);
            }
            if (!abstractC0556dM1095b2.mo1096c() || abstractC0556dM1095b2.m1095b() == null) {
                if (abstractC0556d == null || !abstractC0556d.mo1096c()) {
                    return;
                }
            }
        }
    }
}
