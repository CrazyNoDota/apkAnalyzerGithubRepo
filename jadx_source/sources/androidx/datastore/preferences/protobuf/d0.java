package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    public static c0 a(Object obj) {
        AbstractC0157v abstractC0157v = (AbstractC0157v) obj;
        c0 c0Var = abstractC0157v.unknownFields;
        if (c0Var != c0.f2456f) {
            return c0Var;
        }
        c0 c0Var2 = new c0(0, new int[8], new Object[8], true);
        abstractC0157v.unknownFields = c0Var2;
        return c0Var2;
    }

    public static void b(Object obj) {
        c0 c0Var = ((AbstractC0157v) obj).unknownFields;
        if (c0Var.e) {
            c0Var.e = false;
        }
    }

    public static boolean c(int i3, C0146j c0146j, Object obj) throws C0161z, com.google.crypto.tink.shaded.protobuf.B {
        int i4 = c0146j.f2494b;
        int i5 = i4 >>> 3;
        int i6 = i4 & 7;
        Z0.d dVar = (Z0.d) c0146j.e;
        if (i6 == 0) {
            c0146j.P(0);
            ((c0) obj).c(i5 << 3, Long.valueOf(dVar.v()));
            return true;
        }
        if (i6 == 1) {
            c0146j.P(1);
            ((c0) obj).c((i5 << 3) | 1, Long.valueOf(dVar.s()));
            return true;
        }
        if (i6 == 2) {
            ((c0) obj).c((i5 << 3) | 2, c0146j.h());
            return true;
        }
        if (i6 != 3) {
            if (i6 == 4) {
                return false;
            }
            if (i6 != 5) {
                throw C0161z.b();
            }
            c0146j.P(5);
            ((c0) obj).c(5 | (i5 << 3), Integer.valueOf(dVar.r()));
            return true;
        }
        c0 c0Var = new c0(0, new int[8], new Object[8], true);
        int i7 = i5 << 3;
        int i8 = i7 | 4;
        int i9 = i3 + 1;
        if (i9 >= 100) {
            throw new C0161z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0146j.a() != Integer.MAX_VALUE && c(i9, c0146j, c0Var)) {
        }
        if (i8 != c0146j.f2494b) {
            throw new C0161z("Protocol message end-group tag did not match expected tag.");
        }
        if (c0Var.e) {
            c0Var.e = false;
        }
        ((c0) obj).c(i7 | 3, c0Var);
        return true;
    }
}
