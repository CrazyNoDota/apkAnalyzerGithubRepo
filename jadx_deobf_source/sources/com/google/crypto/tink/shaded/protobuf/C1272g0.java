package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0936j;
import androidx.datastore.preferences.protobuf.C0960y;
import p090Z0.AbstractC0870d;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1272g0 {
    /* JADX INFO: renamed from: a */
    public static C1270f0 m2805a(Object obj) {
        AbstractC1299w abstractC1299w = (AbstractC1299w) obj;
        C1270f0 c1270f0 = abstractC1299w.unknownFields;
        if (c1270f0 != C1270f0.f3338f) {
            return c1270f0;
        }
        C1270f0 c1270f0M2796c = C1270f0.m2796c();
        abstractC1299w.unknownFields = c1270f0M2796c;
        return c1270f0M2796c;
    }

    /* JADX INFO: renamed from: b */
    public static void m2806b(Object obj) {
        ((AbstractC1299w) obj).unknownFields.f3343e = false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2807c(Object obj, C0936j c0936j) throws C0960y, C1236C {
        int i3 = c0936j.f2617b;
        int i4 = i3 >>> 3;
        int i5 = i3 & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) c0936j.f2620e;
        if (i5 == 0) {
            c0936j.m2016P(0);
            ((C1270f0) obj).m2799d(i4 << 3, Long.valueOf(abstractC0870d.mo1599v()));
            return true;
        }
        if (i5 == 1) {
            c0936j.m2016P(1);
            ((C1270f0) obj).m2799d((i4 << 3) | 1, Long.valueOf(abstractC0870d.mo1596s()));
            return true;
        }
        if (i5 == 2) {
            ((C1270f0) obj).m2799d((i4 << 3) | 2, c0936j.m2026i());
            return true;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                return false;
            }
            if (i5 != 5) {
                throw C1236C.m2634c();
            }
            c0936j.m2016P(5);
            ((C1270f0) obj).m2799d((i4 << 3) | 5, Integer.valueOf(abstractC0870d.mo1595r()));
            return true;
        }
        C1270f0 c1270f0M2796c = C1270f0.m2796c();
        int i6 = i4 << 3;
        int i7 = i6 | 4;
        while (c0936j.m2018a() != Integer.MAX_VALUE && m2807c(c1270f0M2796c, c0936j)) {
        }
        if (i7 != c0936j.f2617b) {
            throw new C1236C("Protocol message end-group tag did not match expected tag.");
        }
        c1270f0M2796c.f3343e = false;
        ((C1270f0) obj).m2799d(i6 | 3, c1270f0M2796c);
        return true;
    }
}
