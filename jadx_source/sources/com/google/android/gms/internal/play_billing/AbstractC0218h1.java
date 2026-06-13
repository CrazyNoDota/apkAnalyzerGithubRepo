package com.google.android.gms.internal.play_billing;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0218h1 implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0221i1 f3020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC0221i1 f3021g;

    public AbstractC0218h1(AbstractC0221i1 abstractC0221i1) {
        this.f3020f = abstractC0221i1;
        if (abstractC0221i1.c()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f3021g = (AbstractC0221i1) abstractC0221i1.d(4);
    }

    public static void a(int i3, List list) {
        String strI = A2.h.i(list.size() - i3, "Element at index ", " is null.");
        int size = list.size();
        while (true) {
            size--;
            if (size < i3) {
                throw new NullPointerException(strI);
            }
            list.remove(size);
        }
    }

    public final AbstractC0221i1 b() {
        AbstractC0221i1 abstractC0221i1C = c();
        if (AbstractC0221i1.m(abstractC0221i1C, true)) {
            return abstractC0221i1C;
        }
        throw new I1();
    }

    public final AbstractC0221i1 c() {
        if (!this.f3021g.c()) {
            return this.f3021g;
        }
        AbstractC0221i1 abstractC0221i1 = this.f3021g;
        abstractC0221i1.getClass();
        C1.f2859c.a(abstractC0221i1.getClass()).b(abstractC0221i1);
        abstractC0221i1.j();
        return this.f3021g;
    }

    public final Object clone() {
        AbstractC0218h1 abstractC0218h1 = (AbstractC0218h1) this.f3020f.d(5);
        abstractC0218h1.f3021g = c();
        return abstractC0218h1;
    }

    public final void d() {
        if (this.f3021g.c()) {
            return;
        }
        AbstractC0221i1 abstractC0221i1 = (AbstractC0221i1) this.f3020f.d(4);
        C1.f2859c.a(abstractC0221i1.getClass()).f(abstractC0221i1, this.f3021g);
        this.f3021g = abstractC0221i1;
    }
}
