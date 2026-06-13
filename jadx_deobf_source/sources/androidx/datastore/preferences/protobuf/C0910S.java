package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import p045M.AbstractC0509j;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.S */
/* JADX INFO: loaded from: classes.dex */
public final class C0910S {

    /* JADX INFO: renamed from: c */
    public static final C0910S f2545c = new C0910S();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f2547b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C0897E f2546a = new C0897E();

    /* JADX INFO: renamed from: a */
    public final InterfaceC0913V m1867a(Class cls) {
        C0946o c0946o;
        InterfaceC0913V interfaceC0913VM1831x;
        C0906N c0906n;
        Class cls2;
        AbstractC0959x.m2108a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f2547b;
        InterfaceC0913V interfaceC0913V = (InterfaceC0913V) concurrentHashMap.get(cls);
        if (interfaceC0913V != null) {
            return interfaceC0913V;
        }
        C0897E c0897e = this.f2546a;
        c0897e.getClass();
        Class cls3 = AbstractC0914W.f2555a;
        if (!AbstractC0957v.class.isAssignableFrom(cls) && (cls2 = AbstractC0914W.f2555a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        C0912U c0912uMo1800b = ((C0896D) c0897e.f2515a).mo1800b(cls);
        if ((c0912uMo1800b.f2554d & 2) == 2) {
            boolean zIsAssignableFrom = AbstractC0957v.class.isAssignableFrom(cls);
            AbstractC0957v abstractC0957v = c0912uMo1800b.f2551a;
            if (zIsAssignableFrom) {
                c0906n = new C0906N(AbstractC0914W.f2557c, AbstractC0948p.f2633a, abstractC0957v);
            } else {
                C0925d0 c0925d0 = AbstractC0914W.f2556b;
                C0946o c0946o2 = AbstractC0948p.f2634b;
                if (c0946o2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                c0906n = new C0906N(c0925d0, c0946o2, abstractC0957v);
            }
            interfaceC0913VM1831x = c0906n;
        } else if (AbstractC0957v.class.isAssignableFrom(cls)) {
            C0907O c0907o = AbstractC0908P.f2544b;
            C0894B c0894b = AbstractC0895C.f2512b;
            C0925d0 c0925d02 = AbstractC0914W.f2557c;
            C0946o c0946o3 = AbstractC0509j.m989b(c0912uMo1800b.m1873d()) != 1 ? AbstractC0948p.f2633a : null;
            C0901I c0901i = AbstractC0902J.f2523b;
            int[] iArr = C0905M.f2525n;
            if (!(c0912uMo1800b instanceof C0912U)) {
                c0912uMo1800b.getClass();
                throw new ClassCastException();
            }
            interfaceC0913VM1831x = C0905M.m1831x(c0912uMo1800b, c0907o, c0894b, c0925d02, c0946o3, c0901i);
        } else {
            C0907O c0907o2 = AbstractC0908P.f2543a;
            C0894B c0894b2 = AbstractC0895C.f2511a;
            C0925d0 c0925d03 = AbstractC0914W.f2556b;
            if (AbstractC0509j.m989b(c0912uMo1800b.m1873d()) != 1) {
                c0946o = AbstractC0948p.f2634b;
                if (c0946o == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
            } else {
                c0946o = null;
            }
            C0901I c0901i2 = AbstractC0902J.f2522a;
            int[] iArr2 = C0905M.f2525n;
            if (!(c0912uMo1800b instanceof C0912U)) {
                c0912uMo1800b.getClass();
                throw new ClassCastException();
            }
            interfaceC0913VM1831x = C0905M.m1831x(c0912uMo1800b, c0907o2, c0894b2, c0925d03, c0946o, c0901i2);
        }
        InterfaceC0913V interfaceC0913V2 = (InterfaceC0913V) concurrentHashMap.putIfAbsent(cls, interfaceC0913VM1831x);
        return interfaceC0913V2 != null ? interfaceC0913V2 : interfaceC0913VM1831x;
    }
}
