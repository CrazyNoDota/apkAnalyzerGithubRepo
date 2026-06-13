package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class B {
    public static void a(long j3, Object obj) {
        AbstractC0138b abstractC0138b = (AbstractC0138b) ((InterfaceC0158w) i0.f2489c.h(j3, obj));
        if (abstractC0138b.f2453f) {
            abstractC0138b.f2453f = false;
        }
    }

    public static InterfaceC0158w b(long j3, Object obj) {
        InterfaceC0158w interfaceC0158w = (InterfaceC0158w) i0.f2489c.h(j3, obj);
        if (((AbstractC0138b) interfaceC0158w).f2453f) {
            return interfaceC0158w;
        }
        T t3 = (T) interfaceC0158w;
        int i3 = t3.f2431h;
        T tI = t3.i(i3 == 0 ? 10 : i3 * 2);
        i0.o(j3, obj, tI);
        return tI;
    }
}
