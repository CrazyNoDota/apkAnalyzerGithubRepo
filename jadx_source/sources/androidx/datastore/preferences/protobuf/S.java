package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final S f2426c = new S();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f2428b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f2427a = new E();

    public final V a(Class cls) {
        C0151o c0151o;
        V vX;
        N n3;
        Class cls2;
        AbstractC0159x.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f2428b;
        V v3 = (V) concurrentHashMap.get(cls);
        if (v3 != null) {
            return v3;
        }
        E e = this.f2427a;
        e.getClass();
        Class cls3 = W.f2436a;
        if (!AbstractC0157v.class.isAssignableFrom(cls) && (cls2 = W.f2436a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        U uB = ((D) e.f2397a).b(cls);
        if ((uB.f2435d & 2) == 2) {
            boolean zIsAssignableFrom = AbstractC0157v.class.isAssignableFrom(cls);
            AbstractC0157v abstractC0157v = uB.f2432a;
            if (zIsAssignableFrom) {
                n3 = new N(W.f2438c, AbstractC0152p.f2508a, abstractC0157v);
            } else {
                d0 d0Var = W.f2437b;
                C0151o c0151o2 = AbstractC0152p.f2509b;
                if (c0151o2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                n3 = new N(d0Var, c0151o2, abstractC0157v);
            }
            vX = n3;
        } else if (AbstractC0157v.class.isAssignableFrom(cls)) {
            O o3 = P.f2425b;
            B b3 = C.f2394b;
            d0 d0Var2 = W.f2438c;
            C0151o c0151o3 = M.j.b(uB.d()) != 1 ? AbstractC0152p.f2508a : null;
            I i3 = J.f2405b;
            int[] iArr = M.f2407n;
            if (!(uB instanceof U)) {
                uB.getClass();
                throw new ClassCastException();
            }
            vX = M.x(uB, o3, b3, d0Var2, c0151o3, i3);
        } else {
            O o4 = P.f2424a;
            B b4 = C.f2393a;
            d0 d0Var3 = W.f2437b;
            if (M.j.b(uB.d()) != 1) {
                c0151o = AbstractC0152p.f2509b;
                if (c0151o == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
            } else {
                c0151o = null;
            }
            I i4 = J.f2404a;
            int[] iArr2 = M.f2407n;
            if (!(uB instanceof U)) {
                uB.getClass();
                throw new ClassCastException();
            }
            vX = M.x(uB, o4, b4, d0Var3, c0151o, i4);
        }
        V v4 = (V) concurrentHashMap.putIfAbsent(cls, vX);
        return v4 != null ? v4 : vX;
    }
}
