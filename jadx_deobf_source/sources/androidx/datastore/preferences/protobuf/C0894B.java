package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.B */
/* JADX INFO: loaded from: classes.dex */
public final class C0894B {
    /* JADX INFO: renamed from: a */
    public static void m1797a(long j3, Object obj) {
        AbstractC0920b abstractC0920b = (AbstractC0920b) ((InterfaceC0958w) AbstractC0935i0.f2611c.m1967h(j3, obj));
        if (abstractC0920b.f2572f) {
            abstractC0920b.f2572f = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC0958w m1798b(long j3, Object obj) {
        InterfaceC0958w interfaceC0958w = (InterfaceC0958w) AbstractC0935i0.f2611c.m1967h(j3, obj);
        if (((AbstractC0920b) interfaceC0958w).f2572f) {
            return interfaceC0958w;
        }
        C0911T c0911t = (C0911T) interfaceC0958w;
        int i3 = c0911t.f2550h;
        C0911T c0911tM1869i = c0911t.m1869i(i3 == 0 ? 10 : i3 * 2);
        AbstractC0935i0.m1998o(j3, obj, c0911tM1869i);
        return c0911tM1869i;
    }
}
