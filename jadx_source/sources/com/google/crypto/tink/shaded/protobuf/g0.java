package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0146j;
import androidx.datastore.preferences.protobuf.C0160y;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {
    public static f0 a(Object obj) {
        AbstractC0293w abstractC0293w = (AbstractC0293w) obj;
        f0 f0Var = abstractC0293w.unknownFields;
        if (f0Var != f0.f3195f) {
            return f0Var;
        }
        f0 f0VarC = f0.c();
        abstractC0293w.unknownFields = f0VarC;
        return f0VarC;
    }

    public static void b(Object obj) {
        ((AbstractC0293w) obj).unknownFields.e = false;
    }

    public static boolean c(Object obj, C0146j c0146j) throws C0160y, C {
        int i3 = c0146j.f2494b;
        int i4 = i3 >>> 3;
        int i5 = i3 & 7;
        Z0.d dVar = (Z0.d) c0146j.e;
        if (i5 == 0) {
            c0146j.P(0);
            ((f0) obj).d(i4 << 3, Long.valueOf(dVar.v()));
            return true;
        }
        if (i5 == 1) {
            c0146j.P(1);
            ((f0) obj).d((i4 << 3) | 1, Long.valueOf(dVar.s()));
            return true;
        }
        if (i5 == 2) {
            ((f0) obj).d((i4 << 3) | 2, c0146j.i());
            return true;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                return false;
            }
            if (i5 != 5) {
                throw C.c();
            }
            c0146j.P(5);
            ((f0) obj).d((i4 << 3) | 5, Integer.valueOf(dVar.r()));
            return true;
        }
        f0 f0VarC = f0.c();
        int i6 = i4 << 3;
        int i7 = i6 | 4;
        while (c0146j.a() != Integer.MAX_VALUE && c(f0VarC, c0146j)) {
        }
        if (i7 != c0146j.f2494b) {
            throw new C("Protocol message end-group tag did not match expected tag.");
        }
        f0VarC.e = false;
        ((f0) obj).d(i6 | 3, f0VarC);
        return true;
    }
}
