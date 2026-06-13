package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0291u implements Q, Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0293w f3250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC0293w f3251g;

    public AbstractC0291u(AbstractC0293w abstractC0293w) {
        this.f3250f = abstractC0293w;
        if (abstractC0293w.p()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f3251g = abstractC0293w.s();
    }

    public static void f(Object obj, Object obj2) {
        Z z3 = Z.f3174c;
        z3.getClass();
        z3.a(obj.getClass()).b(obj, obj2);
    }

    public final AbstractC0293w b() {
        AbstractC0293w abstractC0293wC = c();
        abstractC0293wC.getClass();
        if (AbstractC0293w.o(abstractC0293wC, true)) {
            return abstractC0293wC;
        }
        throw new e0();
    }

    public final AbstractC0293w c() {
        if (!this.f3251g.p()) {
            return this.f3251g;
        }
        AbstractC0293w abstractC0293w = this.f3251g;
        abstractC0293w.getClass();
        Z z3 = Z.f3174c;
        z3.getClass();
        z3.a(abstractC0293w.getClass()).d(abstractC0293w);
        abstractC0293w.q();
        return this.f3251g;
    }

    public final AbstractC0291u d() {
        AbstractC0291u abstractC0291uD = this.f3250f.d();
        abstractC0291uD.f3251g = c();
        return abstractC0291uD;
    }

    public final void e() {
        if (this.f3251g.p()) {
            return;
        }
        AbstractC0293w abstractC0293wS = this.f3250f.s();
        f(abstractC0293wS, this.f3251g);
        this.f3251g = abstractC0293wS;
    }
}
