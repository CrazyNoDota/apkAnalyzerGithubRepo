package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.I */
/* JADX INFO: loaded from: classes.dex */
public final class C0901I {
    /* JADX INFO: renamed from: a */
    public static int m1821a(Object obj, int i3, Object obj2) {
        C0900H c0900h = (C0900H) obj;
        C0899G c0899g = (C0899G) obj2;
        int iM2062h1 = 0;
        if (!c0900h.isEmpty()) {
            for (Map.Entry entry : c0900h.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                c0899g.getClass();
                int iM2060f1 = C0940l.m2060f1(i3);
                int iM1818a = C0899G.m1818a(c0899g.f2519a, key, value);
                iM2062h1 += C0940l.m2062h1(iM1818a) + iM1818a + iM2060f1;
            }
        }
        return iM2062h1;
    }

    /* JADX INFO: renamed from: b */
    public static C0900H m1822b(Object obj, Object obj2) {
        C0900H c0900hM1820b = (C0900H) obj;
        C0900H c0900h = (C0900H) obj2;
        if (!c0900h.isEmpty()) {
            if (!c0900hM1820b.f2521f) {
                c0900hM1820b = c0900hM1820b.m1820b();
            }
            c0900hM1820b.m1819a();
            if (!c0900h.isEmpty()) {
                c0900hM1820b.putAll(c0900h);
            }
        }
        return c0900hM1820b;
    }

    /* JADX INFO: renamed from: c */
    public static void m1823c(Object obj) {
        ((C0900H) obj).f2521f = false;
    }
}
