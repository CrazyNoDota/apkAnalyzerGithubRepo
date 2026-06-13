package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class C1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1 f2859c = new C1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f2861b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0253t1 f2860a = new C0253t1();

    public final F1 a(Class cls) {
        Charset charset = AbstractC0236n1.f3043a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f2861b;
        F1 f1U = (F1) concurrentHashMap.get(cls);
        if (f1U == null) {
            C0253t1 c0253t1 = this.f2860a;
            c0253t1.getClass();
            C0215g1 c0215g1 = G1.f2883a;
            AbstractC0221i1.class.isAssignableFrom(cls);
            E1 e1A = ((C0253t1) c0253t1.f3080a).a(cls);
            if ((e1A.f2876d & 2) == 2) {
                C0215g1 c0215g12 = G1.f2883a;
                C0215g1 c0215g13 = AbstractC0206d1.f2991a;
                f1U = new C0271z1(c0215g12, e1A.f2873a);
            } else {
                int i3 = A1.f2854a;
                int i4 = AbstractC0250s1.f3072a;
                C0215g1 c0215g14 = G1.f2883a;
                C0215g1 c0215g15 = e1A.b() + (-1) != 1 ? AbstractC0206d1.f2991a : null;
                int i5 = AbstractC0259v1.f3102a;
                f1U = C0268y1.u(e1A, c0215g14, c0215g15);
            }
            F1 f12 = (F1) concurrentHashMap.putIfAbsent(cls, f1U);
            if (f12 != null) {
                return f12;
            }
        }
        return f1U;
    }
}
