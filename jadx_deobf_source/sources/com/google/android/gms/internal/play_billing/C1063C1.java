package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.C1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1063C1 {

    /* JADX INFO: renamed from: c */
    public static final C1063C1 f2997c = new C1063C1();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f2999b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C1210t1 f2998a = new C1210t1();

    /* JADX INFO: renamed from: a */
    public final InterfaceC1072F1 m2282a(Class cls) {
        Charset charset = AbstractC1186n1.f3184a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f2999b;
        InterfaceC1072F1 interfaceC1072F1M2609u = (InterfaceC1072F1) concurrentHashMap.get(cls);
        if (interfaceC1072F1M2609u == null) {
            C1210t1 c1210t1 = this.f2998a;
            c1210t1.getClass();
            C1158g1 c1158g1 = AbstractC1075G1.f3021a;
            AbstractC1166i1.class.isAssignableFrom(cls);
            C1069E1 c1069e1Mo2508a = ((C1210t1) c1210t1.f3221a).mo2508a(cls);
            if ((c1069e1Mo2508a.f3014d & 2) == 2) {
                C1158g1 c1158g12 = AbstractC1075G1.f3021a;
                C1158g1 c1158g13 = AbstractC1146d1.f3132a;
                interfaceC1072F1M2609u = new C1233z1(c1158g12, c1069e1Mo2508a.f3011a);
            } else {
                int i3 = AbstractC1057A1.f2992a;
                int i4 = AbstractC1206s1.f3213a;
                C1158g1 c1158g14 = AbstractC1075G1.f3021a;
                C1158g1 c1158g15 = c1069e1Mo2508a.m2292b() + (-1) != 1 ? AbstractC1146d1.f3132a : null;
                int i5 = AbstractC1218v1.f3243a;
                interfaceC1072F1M2609u = C1230y1.m2609u(c1069e1Mo2508a, c1158g14, c1158g15);
            }
            InterfaceC1072F1 interfaceC1072F1 = (InterfaceC1072F1) concurrentHashMap.putIfAbsent(cls, interfaceC1072F1M2609u);
            if (interfaceC1072F1 != null) {
                return interfaceC1072F1;
            }
        }
        return interfaceC1072F1M2609u;
    }
}
