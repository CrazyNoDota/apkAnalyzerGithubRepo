package androidx.datastore.preferences.protobuf;

import com.google.crypto.tink.shaded.protobuf.C1235B;
import p090Z0.AbstractC0870d;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0925d0 {
    /* JADX INFO: renamed from: a */
    public static C0923c0 m1937a(Object obj) {
        AbstractC0957v abstractC0957v = (AbstractC0957v) obj;
        C0923c0 c0923c0 = abstractC0957v.unknownFields;
        if (c0923c0 != C0923c0.f2575f) {
            return c0923c0;
        }
        C0923c0 c0923c02 = new C0923c0(0, new int[8], new Object[8], true);
        abstractC0957v.unknownFields = c0923c02;
        return c0923c02;
    }

    /* JADX INFO: renamed from: b */
    public static void m1938b(Object obj) {
        C0923c0 c0923c0 = ((AbstractC0957v) obj).unknownFields;
        if (c0923c0.f2580e) {
            c0923c0.f2580e = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1939c(int i3, C0936j c0936j, Object obj) throws C0961z, C1235B {
        int i4 = c0936j.f2617b;
        int i5 = i4 >>> 3;
        int i6 = i4 & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) c0936j.f2620e;
        if (i6 == 0) {
            c0936j.m2016P(0);
            ((C0923c0) obj).m1935c(i5 << 3, Long.valueOf(abstractC0870d.mo1599v()));
            return true;
        }
        if (i6 == 1) {
            c0936j.m2016P(1);
            ((C0923c0) obj).m1935c((i5 << 3) | 1, Long.valueOf(abstractC0870d.mo1596s()));
            return true;
        }
        if (i6 == 2) {
            ((C0923c0) obj).m1935c((i5 << 3) | 2, c0936j.m2025h());
            return true;
        }
        if (i6 != 3) {
            if (i6 == 4) {
                return false;
            }
            if (i6 != 5) {
                throw C0961z.m2111b();
            }
            c0936j.m2016P(5);
            ((C0923c0) obj).m1935c(5 | (i5 << 3), Integer.valueOf(abstractC0870d.mo1595r()));
            return true;
        }
        C0923c0 c0923c0 = new C0923c0(0, new int[8], new Object[8], true);
        int i7 = i5 << 3;
        int i8 = i7 | 4;
        int i9 = i3 + 1;
        if (i9 >= 100) {
            throw new C0961z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0936j.m2018a() != Integer.MAX_VALUE && m1939c(i9, c0936j, c0923c0)) {
        }
        if (i8 != c0936j.f2617b) {
            throw new C0961z("Protocol message end-group tag did not match expected tag.");
        }
        if (c0923c0.f2580e) {
            c0923c0.f2580e = false;
        }
        ((C0923c0) obj).m1935c(i7 | 3, c0923c0);
        return true;
    }
}
