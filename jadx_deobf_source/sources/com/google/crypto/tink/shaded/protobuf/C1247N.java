package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.N */
/* JADX INFO: loaded from: classes.dex */
public final class C1247N {
    /* JADX INFO: renamed from: a */
    public static void m2672a(Object obj) {
        AbstractC0010h.m20o(obj);
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static void m2673b(Object obj, Object obj2) {
        C1246M c1246m = (C1246M) obj;
        if (obj2 != null) {
            throw new ClassCastException();
        }
        if (c1246m.isEmpty()) {
            return;
        }
        Iterator it = c1246m.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2674c(Object obj) {
        return !((C1246M) obj).f3292f;
    }

    /* JADX INFO: renamed from: d */
    public static C1246M m2675d(Object obj, Object obj2) {
        C1246M c1246mM2671c = (C1246M) obj;
        C1246M c1246m = (C1246M) obj2;
        if (!c1246m.isEmpty()) {
            if (!c1246mM2671c.f3292f) {
                c1246mM2671c = c1246mM2671c.m2671c();
            }
            c1246mM2671c.m2670b();
            if (!c1246m.isEmpty()) {
                c1246mM2671c.putAll(c1246m);
            }
        }
        return c1246mM2671c;
    }

    /* JADX INFO: renamed from: e */
    public static C1246M m2676e() {
        return C1246M.f3291g.m2671c();
    }

    /* JADX INFO: renamed from: f */
    public static void m2677f(Object obj) {
        ((C1246M) obj).f3292f = false;
    }
}
