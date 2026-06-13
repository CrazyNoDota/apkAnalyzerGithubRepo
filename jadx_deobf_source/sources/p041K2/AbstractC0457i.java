package p041K2;

/* JADX INFO: renamed from: K2.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0457i {

    /* JADX INFO: renamed from: a */
    public static final C0456h f1054a = new C0456h();

    /* JADX INFO: renamed from: a */
    public static C0450b m957a(int i3, int i4, int i5) {
        C0450b c0461m;
        if ((i5 & 2) != 0) {
            i4 = 1;
        }
        if (i3 != -2) {
            if (i3 == -1) {
                if (i4 == 1) {
                    return new C0461m(1, 2, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            if (i3 != 0) {
                return i3 != Integer.MAX_VALUE ? i4 == 1 ? new C0450b(i3, null) : new C0461m(i3, i4, null) : new C0450b(Integer.MAX_VALUE, null);
            }
            c0461m = i4 == 1 ? new C0450b(0, null) : new C0461m(1, i4, null);
        } else if (i4 == 1) {
            InterfaceC0454f.f1052b.getClass();
            c0461m = new C0450b(C0453e.f1051b, null);
        } else {
            c0461m = new C0461m(1, i4, null);
        }
        return c0461m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [M.b, z2.a] */
    /* JADX WARN: Type inference failed for: r5v1, types: [z2.a] */
    /* JADX WARN: Type inference failed for: r5v3, types: [z2.a] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m958b(p041K2.InterfaceC0464p r4, p045M.C0501b r5, p164t2.AbstractC2081b r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof p041K2.C0462n
            if (r0 == 0) goto L13
            r0 = r6
            K2.n r0 = (p041K2.C0462n) r0
            int r1 = r0.f1061k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1061k = r1
            goto L18
        L13:
            K2.n r0 = new K2.n
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f1060j
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f1061k
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            z2.a r5 = r0.f1059i
            p074T2.AbstractC0776a.m1422R(r6)     // Catch: java.lang.Throwable -> L29
            goto L65
        L29:
            r4 = move-exception
            goto L6b
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p074T2.AbstractC0776a.m1422R(r6)
            r2.i r6 = r0.f5662g
            p003A2.AbstractC0011i.m23b(r6)
            I2.t r2 = p034I2.C0371t.f767g
            r2.g r6 = r6.mo832n(r2)
            if (r6 != r4) goto L6f
            r0.f1059i = r5     // Catch: java.lang.Throwable -> L29
            r0.f1061k = r3     // Catch: java.lang.Throwable -> L29
            I2.f r6 = new I2.f     // Catch: java.lang.Throwable -> L29
            r2.d r0 = p046M0.AbstractC0511a.m1036u(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L29
            r6.m859v()     // Catch: java.lang.Throwable -> L29
            H2.k r0 = new H2.k     // Catch: java.lang.Throwable -> L29
            r2 = 2
            r0.<init>(r2, r6)     // Catch: java.lang.Throwable -> L29
            K2.o r4 = (p041K2.C0463o) r4     // Catch: java.lang.Throwable -> L29
            r4.m967X(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.m858u()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L65
            return r1
        L65:
            r5.mo901a()
            p2.h r4 = p150p2.C1949h.f5410a
            return r4
        L6b:
            r5.mo901a()
            throw r4
        L6f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p041K2.AbstractC0457i.m958b(K2.p, M.b, t2.b):java.lang.Object");
    }
}
