package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class N implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0157v f2421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f2422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0151o f2423c;

    public N(d0 d0Var, C0151o c0151o, AbstractC0157v abstractC0157v) {
        this.f2422b = d0Var;
        c0151o.getClass();
        this.f2423c = c0151o;
        this.f2421a = abstractC0157v;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final boolean a(Object obj) {
        this.f2423c.getClass();
        A2.h.o(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void b(Object obj, Object obj2) {
        W.A(this.f2422b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final AbstractC0157v c() {
        AbstractC0157v abstractC0157v = this.f2421a;
        return abstractC0157v != null ? abstractC0157v.k() : ((AbstractC0155t) abstractC0157v.e(5)).b();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void d(Object obj) {
        this.f2422b.getClass();
        d0.b(obj);
        this.f2423c.getClass();
        A2.h.o(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void e(Object obj, C0146j c0146j, C0150n c0150n) {
        this.f2422b.getClass();
        d0.a(obj);
        this.f2423c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void f(Object obj, E e) {
        this.f2423c.getClass();
        A2.h.o(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final int g(AbstractC0157v abstractC0157v) {
        this.f2422b.getClass();
        return abstractC0157v.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final int h(AbstractC0157v abstractC0157v) {
        this.f2422b.getClass();
        c0 c0Var = abstractC0157v.unknownFields;
        int i3 = c0Var.f2460d;
        if (i3 != -1) {
            return i3;
        }
        int iQ0 = 0;
        for (int i4 = 0; i4 < c0Var.f2457a; i4++) {
            int i5 = c0Var.f2458b[i4] >>> 3;
            iQ0 += C0148l.Q0(3, (C0143g) c0Var.f2459c[i4]) + C0148l.g1(2, i5) + (C0148l.f1(1) * 2);
        }
        c0Var.f2460d = iQ0;
        return iQ0;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final boolean i(AbstractC0157v abstractC0157v, Object obj) {
        this.f2422b.getClass();
        return abstractC0157v.unknownFields.equals(((AbstractC0157v) obj).unknownFields);
    }
}
