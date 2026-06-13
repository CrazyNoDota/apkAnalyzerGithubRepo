package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C1258Z {

    /* JADX INFO: renamed from: c */
    public static final C1258Z f3317c = new C1258Z();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f3319b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C1245L f3318a = new C1245L();

    /* JADX INFO: renamed from: a */
    public final InterfaceC1264c0 m2734a(Class cls) {
        InterfaceC1264c0 interfaceC1264c0M2682C;
        C1253U c1253u;
        Class cls2;
        AbstractC1234A.m2630a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f3319b;
        InterfaceC1264c0 interfaceC1264c0 = (InterfaceC1264c0) concurrentHashMap.get(cls);
        if (interfaceC1264c0 != null) {
            return interfaceC1264c0;
        }
        C1245L c1245l = this.f3318a;
        c1245l.getClass();
        Class cls3 = AbstractC1266d0.f3333a;
        if (!AbstractC1299w.class.isAssignableFrom(cls) && (cls2 = AbstractC1266d0.f3333a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        C1262b0 c1262b0Mo2651b = ((C1244K) c1245l.f3290a).mo2651b(cls);
        if ((c1262b0Mo2651b.f3327d & 2) == 2) {
            boolean zIsAssignableFrom = AbstractC1299w.class.isAssignableFrom(cls);
            AbstractC1259a abstractC1259a = c1262b0Mo2651b.f3324a;
            if (zIsAssignableFrom) {
                c1253u = new C1253U(AbstractC1266d0.f3336d, AbstractC1291q.f3387a, abstractC1259a);
            } else {
                C1272g0 c1272g0 = AbstractC1266d0.f3334b;
                C1289p c1289p = AbstractC1291q.f3388b;
                if (c1289p == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                c1253u = new C1253U(c1272g0, c1289p, abstractC1259a);
            }
            interfaceC1264c0M2682C = c1253u;
        } else if (AbstractC1299w.class.isAssignableFrom(cls)) {
            interfaceC1264c0M2682C = c1262b0Mo2651b.m2746d() == 1 ? C1252T.m2682C(c1262b0Mo2651b, AbstractC1255W.f3316b, AbstractC1242I.f3287b, AbstractC1266d0.f3336d, AbstractC1291q.f3387a, AbstractC1248O.f3294b) : C1252T.m2682C(c1262b0Mo2651b, AbstractC1255W.f3316b, AbstractC1242I.f3287b, AbstractC1266d0.f3336d, null, AbstractC1248O.f3294b);
        } else if (c1262b0Mo2651b.m2746d() == 1) {
            C1254V c1254v = AbstractC1255W.f3315a;
            C1240G c1240g = AbstractC1242I.f3286a;
            C1272g0 c1272g02 = AbstractC1266d0.f3334b;
            C1289p c1289p2 = AbstractC1291q.f3388b;
            if (c1289p2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            interfaceC1264c0M2682C = C1252T.m2682C(c1262b0Mo2651b, c1254v, c1240g, c1272g02, c1289p2, AbstractC1248O.f3293a);
        } else {
            interfaceC1264c0M2682C = C1252T.m2682C(c1262b0Mo2651b, AbstractC1255W.f3315a, AbstractC1242I.f3286a, AbstractC1266d0.f3335c, null, AbstractC1248O.f3293a);
        }
        InterfaceC1264c0 interfaceC1264c02 = (InterfaceC1264c0) concurrentHashMap.putIfAbsent(cls, interfaceC1264c0M2682C);
        return interfaceC1264c02 != null ? interfaceC1264c02 : interfaceC1264c0M2682C;
    }
}
