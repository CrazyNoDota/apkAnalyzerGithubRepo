package androidx.datastore.preferences.protobuf;

import java.util.Collections;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0944n {

    /* JADX INFO: renamed from: a */
    public static volatile C0944n f2631a;

    /* JADX INFO: renamed from: b */
    public static final C0944n f2632b;

    static {
        C0944n c0944n = new C0944n();
        Collections.emptyMap();
        f2632b = c0944n;
    }

    /* JADX INFO: renamed from: a */
    public static C0944n m2091a() {
        C0910S c0910s = C0910S.f2545c;
        C0944n c0944n = f2631a;
        if (c0944n == null) {
            synchronized (C0944n.class) {
                try {
                    c0944n = f2631a;
                    if (c0944n == null) {
                        Class cls = AbstractC0942m.f2630a;
                        C0944n c0944n2 = null;
                        if (cls != null) {
                            try {
                                c0944n2 = (C0944n) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c0944n2 == null) {
                            c0944n2 = f2632b;
                        }
                        f2631a = c0944n2;
                        c0944n = c0944n2;
                    }
                } finally {
                }
            }
        }
        return c0944n;
    }
}
