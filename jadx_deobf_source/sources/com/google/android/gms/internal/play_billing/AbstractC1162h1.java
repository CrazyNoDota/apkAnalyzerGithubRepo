package com.google.android.gms.internal.play_billing;

import java.util.List;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1162h1 implements Cloneable {

    /* JADX INFO: renamed from: f */
    public final AbstractC1166i1 f3161f;

    /* JADX INFO: renamed from: g */
    public AbstractC1166i1 f3162g;

    public AbstractC1162h1(AbstractC1166i1 abstractC1166i1) {
        this.f3161f = abstractC1166i1;
        if (abstractC1166i1.m2520c()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f3162g = (AbstractC1166i1) abstractC1166i1.mo2354d(4);
    }

    /* JADX INFO: renamed from: a */
    public static void m2512a(int i3, List list) {
        String strM14i = AbstractC0010h.m14i(list.size() - i3, "Element at index ", " is null.");
        int size = list.size();
        while (true) {
            size--;
            if (size < i3) {
                throw new NullPointerException(strM14i);
            }
            list.remove(size);
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1166i1 m2513b() {
        AbstractC1166i1 abstractC1166i1M2514c = m2514c();
        if (AbstractC1166i1.m2519m(abstractC1166i1M2514c, true)) {
            return abstractC1166i1M2514c;
        }
        throw new C1081I1();
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1166i1 m2514c() {
        if (!this.f3162g.m2520c()) {
            return this.f3162g;
        }
        AbstractC1166i1 abstractC1166i1 = this.f3162g;
        abstractC1166i1.getClass();
        C1063C1.f2997c.m2282a(abstractC1166i1.getClass()).mo2297b(abstractC1166i1);
        abstractC1166i1.m2524j();
        return this.f3162g;
    }

    public final Object clone() {
        AbstractC1162h1 abstractC1162h1 = (AbstractC1162h1) this.f3161f.mo2354d(5);
        abstractC1162h1.f3162g = m2514c();
        return abstractC1162h1;
    }

    /* JADX INFO: renamed from: d */
    public final void m2515d() {
        if (this.f3162g.m2520c()) {
            return;
        }
        AbstractC1166i1 abstractC1166i1 = (AbstractC1166i1) this.f3161f.mo2354d(4);
        C1063C1.f2997c.m2282a(abstractC1166i1.getClass()).mo2301f(abstractC1166i1, this.f3162g);
        this.f3162g = abstractC1166i1;
    }
}
