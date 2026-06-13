package K2;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f1008a = new h();

    public static b a(int i3, int i4, int i5) {
        b mVar;
        if ((i5 & 2) != 0) {
            i4 = 1;
        }
        if (i3 != -2) {
            if (i3 == -1) {
                if (i4 == 1) {
                    return new m(1, 2, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            if (i3 != 0) {
                return i3 != Integer.MAX_VALUE ? i4 == 1 ? new b(i3, null) : new m(i3, i4, null) : new b(Integer.MAX_VALUE, null);
            }
            mVar = i4 == 1 ? new b(0, null) : new m(1, i4, null);
        } else if (i4 == 1) {
            f.f1006b.getClass();
            mVar = new b(e.f1005b, null);
        } else {
            mVar = new m(1, i4, null);
        }
        return mVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [M.b, z2.a] */
    /* JADX WARN: Type inference failed for: r5v1, types: [z2.a] */
    /* JADX WARN: Type inference failed for: r5v3, types: [z2.a] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(K2.p r4, M.b r5, t2.b r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof K2.n
            if (r0 == 0) goto L13
            r0 = r6
            K2.n r0 = (K2.n) r0
            int r1 = r0.f1015k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1015k = r1
            goto L18
        L13:
            K2.n r0 = new K2.n
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f1014j
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f1015k
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            z2.a r5 = r0.f1013i
            T2.a.R(r6)     // Catch: java.lang.Throwable -> L29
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
            T2.a.R(r6)
            r2.i r6 = r0.f5409g
            A2.i.b(r6)
            I2.t r2 = I2.C0063t.f725g
            r2.g r6 = r6.n(r2)
            if (r6 != r4) goto L6f
            r0.f1013i = r5     // Catch: java.lang.Throwable -> L29
            r0.f1015k = r3     // Catch: java.lang.Throwable -> L29
            I2.f r6 = new I2.f     // Catch: java.lang.Throwable -> L29
            r2.d r0 = M0.a.u(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L29
            r6.v()     // Catch: java.lang.Throwable -> L29
            H2.k r0 = new H2.k     // Catch: java.lang.Throwable -> L29
            r2 = 2
            r0.<init>(r2, r6)     // Catch: java.lang.Throwable -> L29
            K2.o r4 = (K2.o) r4     // Catch: java.lang.Throwable -> L29
            r4.X(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.u()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L65
            return r1
        L65:
            r5.a()
            p2.h r4 = p2.C0638h.f5170a
            return r4
        L6b:
            r5.a()
            throw r4
        L6f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.i.b(K2.p, M.b, t2.b):java.lang.Object");
    }
}
