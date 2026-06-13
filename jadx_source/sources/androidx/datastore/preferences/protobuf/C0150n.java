package androidx.datastore.preferences.protobuf;

import java.util.Collections;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0150n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C0150n f2506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0150n f2507b;

    static {
        C0150n c0150n = new C0150n();
        Collections.emptyMap();
        f2507b = c0150n;
    }

    public static C0150n a() {
        S s3 = S.f2426c;
        C0150n c0150n = f2506a;
        if (c0150n == null) {
            synchronized (C0150n.class) {
                try {
                    c0150n = f2506a;
                    if (c0150n == null) {
                        Class cls = AbstractC0149m.f2505a;
                        C0150n c0150n2 = null;
                        if (cls != null) {
                            try {
                                c0150n2 = (C0150n) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c0150n2 == null) {
                            c0150n2 = f2507b;
                        }
                        f2506a = c0150n2;
                        c0150n = c0150n2;
                    }
                } finally {
                }
            }
        }
        return c0150n;
    }
}
