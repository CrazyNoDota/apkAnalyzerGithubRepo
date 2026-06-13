package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Z f3174c = new Z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f3176b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L f3175a = new L();

    public final c0 a(Class cls) {
        c0 c0VarC;
        U u3;
        Class cls2;
        A.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f3176b;
        c0 c0Var = (c0) concurrentHashMap.get(cls);
        if (c0Var != null) {
            return c0Var;
        }
        L l3 = this.f3175a;
        l3.getClass();
        Class cls3 = d0.f3190a;
        if (!AbstractC0293w.class.isAssignableFrom(cls) && (cls2 = d0.f3190a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        b0 b0VarB = ((K) l3.f3148a).b(cls);
        if ((b0VarB.f3184d & 2) == 2) {
            boolean zIsAssignableFrom = AbstractC0293w.class.isAssignableFrom(cls);
            AbstractC0272a abstractC0272a = b0VarB.f3181a;
            if (zIsAssignableFrom) {
                u3 = new U(d0.f3193d, AbstractC0288q.f3240a, abstractC0272a);
            } else {
                g0 g0Var = d0.f3191b;
                C0287p c0287p = AbstractC0288q.f3241b;
                if (c0287p == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                u3 = new U(g0Var, c0287p, abstractC0272a);
            }
            c0VarC = u3;
        } else if (AbstractC0293w.class.isAssignableFrom(cls)) {
            c0VarC = b0VarB.d() == 1 ? T.C(b0VarB, W.f3173b, I.f3145b, d0.f3193d, AbstractC0288q.f3240a, O.f3152b) : T.C(b0VarB, W.f3173b, I.f3145b, d0.f3193d, null, O.f3152b);
        } else if (b0VarB.d() == 1) {
            V v3 = W.f3172a;
            G g3 = I.f3144a;
            g0 g0Var2 = d0.f3191b;
            C0287p c0287p2 = AbstractC0288q.f3241b;
            if (c0287p2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            c0VarC = T.C(b0VarB, v3, g3, g0Var2, c0287p2, O.f3151a);
        } else {
            c0VarC = T.C(b0VarB, W.f3172a, I.f3144a, d0.f3192c, null, O.f3151a);
        }
        c0 c0Var2 = (c0) concurrentHashMap.putIfAbsent(cls, c0VarC);
        return c0Var2 != null ? c0Var2 : c0VarC;
    }
}
