package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class I {
    public static int a(Object obj, int i3, Object obj2) {
        H h3 = (H) obj;
        G g3 = (G) obj2;
        int iH1 = 0;
        if (!h3.isEmpty()) {
            for (Map.Entry entry : h3.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                g3.getClass();
                int iF1 = C0148l.f1(i3);
                int iA = G.a(g3.f2401a, key, value);
                iH1 += C0148l.h1(iA) + iA + iF1;
            }
        }
        return iH1;
    }

    public static H b(Object obj, Object obj2) {
        H hB = (H) obj;
        H h3 = (H) obj2;
        if (!h3.isEmpty()) {
            if (!hB.f2403f) {
                hB = hB.b();
            }
            hB.a();
            if (!h3.isEmpty()) {
                hB.putAll(h3);
            }
        }
        return hB;
    }

    public static void c(Object obj) {
        ((H) obj).f2403f = false;
    }
}
