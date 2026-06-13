package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1287o {

    /* JADX INFO: renamed from: a */
    public static volatile C1287o f3377a;

    /* JADX INFO: renamed from: b */
    public static final C1287o f3378b;

    static {
        C1287o c1287o = new C1287o();
        Collections.emptyMap();
        f3378b = c1287o;
    }

    /* JADX INFO: renamed from: a */
    public static C1287o m2884a() {
        C1287o c1287o = f3377a;
        if (c1287o == null) {
            synchronized (C1287o.class) {
                try {
                    c1287o = f3377a;
                    if (c1287o == null) {
                        Class cls = AbstractC1285n.f3375a;
                        C1287o c1287o2 = null;
                        if (cls != null) {
                            try {
                                c1287o2 = (C1287o) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c1287o2 == null) {
                            c1287o2 = f3378b;
                        }
                        f3377a = c1287o2;
                        c1287o = c1287o2;
                    }
                } finally {
                }
            }
        }
        return c1287o;
    }
}
