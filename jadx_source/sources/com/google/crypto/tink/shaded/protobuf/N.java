package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class N {
    public static void a(Object obj) {
        A2.h.o(obj);
        throw null;
    }

    public static void b(Object obj, Object obj2) {
        M m3 = (M) obj;
        if (obj2 != null) {
            throw new ClassCastException();
        }
        if (m3.isEmpty()) {
            return;
        }
        Iterator it = m3.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    public static boolean c(Object obj) {
        return !((M) obj).f3150f;
    }

    public static M d(Object obj, Object obj2) {
        M mC = (M) obj;
        M m3 = (M) obj2;
        if (!m3.isEmpty()) {
            if (!mC.f3150f) {
                mC = mC.c();
            }
            mC.b();
            if (!m3.isEmpty()) {
                mC.putAll(m3);
            }
        }
        return mC;
    }

    public static M e() {
        return M.f3149g.c();
    }

    public static void f(Object obj) {
        ((M) obj).f3150f = false;
    }
}
