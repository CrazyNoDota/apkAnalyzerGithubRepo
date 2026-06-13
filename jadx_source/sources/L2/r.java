package L2;

import N2.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f1127a = new w("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f1128b = new w("PENDING");

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(L2.t r4, J.C0086q r5, java.lang.Throwable r6, t2.b r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof L2.g
            if (r0 == 0) goto L13
            r0 = r7
            L2.g r0 = (L2.g) r0
            int r1 = r0.f1081k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1081k = r1
            goto L18
        L13:
            L2.g r0 = new L2.g
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f1080j
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f1081k
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Throwable r6 = r0.f1079i
            T2.a.R(r7)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r4 = move-exception
            goto L44
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            T2.a.R(r7)
            r0.f1079i = r6     // Catch: java.lang.Throwable -> L29
            r0.f1081k = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r5.p(r4, r6, r0)     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L41
            goto L43
        L41:
            p2.h r1 = p2.C0638h.f5170a
        L43:
            return r1
        L44:
            if (r6 == 0) goto L4b
            if (r6 == r4) goto L4b
            M0.a.a(r4, r6)
        L4b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.r.a(L2.t, J.q, java.lang.Throwable, t2.b):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:25:0x005e, B:29:0x0072, B:31:0x007a, B:33:0x0080, B:35:0x0086, B:38:0x0097, B:39:0x009f, B:40:0x00a0, B:41:0x00a7, B:20:0x0049, B:24:0x0054), top: B:60:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0094 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(L2.e r8, K2.o r9, boolean r10, t2.b r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.r.b(L2.e, K2.o, boolean, t2.b):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(L2.d r5, t2.b r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof L2.o
            if (r0 == 0) goto L13
            r0 = r6
            L2.o r0 = (L2.o) r0
            int r1 = r0.f1116l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1116l = r1
            goto L18
        L13:
            L2.o r0 = new L2.o
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f1115k
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f1116l
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            J.y r5 = r0.f1114j
            A2.q r0 = r0.f1113i
            T2.a.R(r6)     // Catch: M2.a -> L2b
            goto L5a
        L2b:
            r6 = move-exception
            goto L56
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            T2.a.R(r6)
            A2.q r6 = new A2.q
            r6.<init>()
            J.y r2 = new J.y
            r4 = 1
            r2.<init>(r4, r6)
            r0.f1113i = r6     // Catch: M2.a -> L52
            r0.f1114j = r2     // Catch: M2.a -> L52
            r0.f1116l = r3     // Catch: M2.a -> L52
            java.lang.Object r5 = r5.g(r2, r0)     // Catch: M2.a -> L52
            if (r5 != r1) goto L50
            goto L5c
        L50:
            r0 = r6
            goto L5a
        L52:
            r5 = move-exception
            r0 = r6
            r6 = r5
            r5 = r2
        L56:
            L2.e r1 = r6.f1171f
            if (r1 != r5) goto L5d
        L5a:
            java.lang.Object r1 = r0.f22f
        L5c:
            return r1
        L5d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.r.c(L2.d, t2.b):java.lang.Object");
    }
}
