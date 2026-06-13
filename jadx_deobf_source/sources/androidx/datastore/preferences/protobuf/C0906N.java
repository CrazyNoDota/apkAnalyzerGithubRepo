package androidx.datastore.preferences.protobuf;

import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.N */
/* JADX INFO: loaded from: classes.dex */
public final class C0906N implements InterfaceC0913V {

    /* JADX INFO: renamed from: a */
    public final AbstractC0957v f2540a;

    /* JADX INFO: renamed from: b */
    public final C0925d0 f2541b;

    /* JADX INFO: renamed from: c */
    public final C0946o f2542c;

    public C0906N(C0925d0 c0925d0, C0946o c0946o, AbstractC0957v abstractC0957v) {
        this.f2541b = c0925d0;
        c0946o.getClass();
        this.f2542c = c0946o;
        this.f2540a = abstractC0957v;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: a */
    public final boolean mo1845a(Object obj) {
        this.f2542c.getClass();
        AbstractC0010h.m20o(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: b */
    public final void mo1846b(Object obj, Object obj2) {
        AbstractC0914W.m1874A(this.f2541b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: c */
    public final AbstractC0957v mo1847c() {
        AbstractC0957v abstractC0957v = this.f2540a;
        return abstractC0957v != null ? abstractC0957v.m2106k() : ((AbstractC0955t) abstractC0957v.mo982e(5)).m2096b();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: d */
    public final void mo1848d(Object obj) {
        this.f2541b.getClass();
        C0925d0.m1938b(obj);
        this.f2542c.getClass();
        AbstractC0010h.m20o(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: e */
    public final void mo1849e(Object obj, C0936j c0936j, C0944n c0944n) {
        this.f2541b.getClass();
        C0925d0.m1937a(obj);
        this.f2542c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: f */
    public final void mo1850f(Object obj, C0897E c0897e) {
        this.f2542c.getClass();
        AbstractC0010h.m20o(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: g */
    public final int mo1851g(AbstractC0957v abstractC0957v) {
        this.f2541b.getClass();
        return abstractC0957v.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: h */
    public final int mo1852h(AbstractC0957v abstractC0957v) {
        this.f2541b.getClass();
        C0923c0 c0923c0 = abstractC0957v.unknownFields;
        int i3 = c0923c0.f2579d;
        if (i3 != -1) {
            return i3;
        }
        int iM2045Q0 = 0;
        for (int i4 = 0; i4 < c0923c0.f2576a; i4++) {
            int i5 = c0923c0.f2577b[i4] >>> 3;
            iM2045Q0 += C0940l.m2045Q0(3, (C0930g) c0923c0.f2578c[i4]) + C0940l.m2061g1(2, i5) + (C0940l.m2060f1(1) * 2);
        }
        c0923c0.f2579d = iM2045Q0;
        return iM2045Q0;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: i */
    public final boolean mo1853i(AbstractC0957v abstractC0957v, Object obj) {
        this.f2541b.getClass();
        return abstractC0957v.unknownFields.equals(((AbstractC0957v) obj).unknownFields);
    }
}
