package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0286o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C0286o f3231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0286o f3232b;

    static {
        C0286o c0286o = new C0286o();
        Collections.emptyMap();
        f3232b = c0286o;
    }

    public static C0286o a() {
        C0286o c0286o = f3231a;
        if (c0286o == null) {
            synchronized (C0286o.class) {
                try {
                    c0286o = f3231a;
                    if (c0286o == null) {
                        Class cls = AbstractC0285n.f3229a;
                        C0286o c0286o2 = null;
                        if (cls != null) {
                            try {
                                c0286o2 = (C0286o) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c0286o2 == null) {
                            c0286o2 = f3232b;
                        }
                        f3231a = c0286o2;
                        c0286o = c0286o2;
                    }
                } finally {
                }
            }
        }
        return c0286o;
    }
}
