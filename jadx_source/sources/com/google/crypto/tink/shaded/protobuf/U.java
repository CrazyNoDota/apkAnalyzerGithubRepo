package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0146j;

/* JADX INFO: loaded from: classes.dex */
public final class U implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0272a f3169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f3170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0287p f3171c;

    public U(g0 g0Var, C0287p c0287p, AbstractC0272a abstractC0272a) {
        this.f3170b = g0Var;
        c0287p.getClass();
        this.f3171c = c0287p;
        this.f3169a = abstractC0272a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final boolean a(Object obj) {
        this.f3171c.getClass();
        A2.h.o(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final void b(Object obj, Object obj2) {
        d0.B(this.f3170b, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final Object c() {
        AbstractC0272a abstractC0272a = this.f3169a;
        return abstractC0272a instanceof AbstractC0293w ? ((AbstractC0293w) abstractC0272a).s() : abstractC0272a.d().c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final void d(Object obj) {
        this.f3170b.getClass();
        g0.b(obj);
        this.f3171c.getClass();
        A2.h.o(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final int e(AbstractC0293w abstractC0293w) {
        this.f3170b.getClass();
        f0 f0Var = abstractC0293w.unknownFields;
        int i3 = f0Var.f3199d;
        if (i3 != -1) {
            return i3;
        }
        int iO = 0;
        for (int i4 = 0; i4 < f0Var.f3196a; i4++) {
            int i5 = f0Var.f3197b[i4] >>> 3;
            iO += C0283l.O(3, (AbstractC0280i) f0Var.f3198c[i4]) + C0283l.g0(2, i5) + (C0283l.f0(1) * 2);
        }
        f0Var.f3199d = iO;
        return iO;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final boolean f(AbstractC0293w abstractC0293w, Object obj) {
        this.f3170b.getClass();
        return abstractC0293w.unknownFields.equals(((AbstractC0293w) obj).unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final void g(Object obj, byte[] bArr, int i3, int i4, C0275d c0275d) {
        AbstractC0293w abstractC0293w = (AbstractC0293w) obj;
        if (abstractC0293w.unknownFields == f0.f3195f) {
            abstractC0293w.unknownFields = f0.c();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final void h(Object obj, L l3) {
        this.f3171c.getClass();
        A2.h.o(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final int i(AbstractC0293w abstractC0293w) {
        this.f3170b.getClass();
        return abstractC0293w.unknownFields.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final void j(Object obj, C0146j c0146j, C0286o c0286o) {
        this.f3170b.getClass();
        g0.a(obj);
        this.f3171c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
