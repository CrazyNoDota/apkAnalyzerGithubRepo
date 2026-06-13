package p042L;

import java.util.concurrent.atomic.AtomicBoolean;
import p003A2.AbstractC0011i;
import p035J.C0401Y;
import p035J.InterfaceC0403a;
import p040K1.C0448c;
import p063Q2.AbstractC0627e;
import p063Q2.C0626d;
import p067R2.C0688i;
import p067R2.C0691l;

/* JADX INFO: renamed from: L.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0475h implements InterfaceC0403a {

    /* JADX INFO: renamed from: a */
    public final C0688i f1094a;

    /* JADX INFO: renamed from: b */
    public final C0691l f1095b;

    /* JADX INFO: renamed from: c */
    public final C0401Y f1096c;

    /* JADX INFO: renamed from: d */
    public final C0471d f1097d;

    /* JADX INFO: renamed from: e */
    public final C0448c f1098e;

    /* JADX INFO: renamed from: f */
    public final C0626d f1099f;

    public C0475h(C0688i c0688i, C0691l c0691l, C0401Y c0401y, C0471d c0471d) {
        AbstractC0011i.m26e(c0688i, "fileSystem");
        AbstractC0011i.m26e(c0691l, "path");
        AbstractC0011i.m26e(c0401y, "coordinator");
        this.f1094a = c0688i;
        this.f1095b = c0691l;
        this.f1096c = c0401y;
        this.f1097d = c0471d;
        this.f1098e = new C0448c(7);
        this.f1099f = AbstractC0627e.m1180a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e A[Catch: all -> 0x007f, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x007f, blocks: (B:33:0x007e, B:43:0x0091, B:42:0x008e, B:39:0x0089), top: B:62:0x0020, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10, types: [L.h] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [L.f, t2.b] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [L.h] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [L.h] */
    /* JADX WARN: Type inference failed for: r9v0, types: [J.q] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m969a(p035J.C0422q r9, p164t2.AbstractC2081b r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof p042L.C0473f
            if (r0 == 0) goto L13
            r0 = r10
            L.f r0 = (p042L.C0473f) r0
            int r1 = r0.f1086n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1086n = r1
            goto L18
        L13:
            L.f r0 = new L.f
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f1084l
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f1086n
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            boolean r9 = r0.f1083k
            L.b r1 = r0.f1082j
            L.h r0 = r0.f1081i
            p074T2.AbstractC0776a.m1422R(r10)     // Catch: java.lang.Throwable -> L2e
            goto L6e
        L2e:
            r10 = move-exception
            goto L89
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            p074T2.AbstractC0776a.m1422R(r10)
            K1.c r10 = r8.f1098e
            java.lang.Object r10 = r10.f1015g
            java.util.concurrent.atomic.AtomicBoolean r10 = (java.util.concurrent.atomic.AtomicBoolean) r10
            boolean r10 = r10.get()
            if (r10 != 0) goto La1
            Q2.d r10 = r8.f1099f
            boolean r10 = r10.m1178d(r3)
            L.b r2 = new L.b     // Catch: java.lang.Throwable -> L97
            R2.i r5 = r8.f1094a     // Catch: java.lang.Throwable -> L97
            R2.l r6 = r8.f1095b     // Catch: java.lang.Throwable -> L97
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L97
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L87
            r0.f1081i = r8     // Catch: java.lang.Throwable -> L87
            r0.f1082j = r2     // Catch: java.lang.Throwable -> L87
            r0.f1083k = r10     // Catch: java.lang.Throwable -> L87
            r0.f1086n = r4     // Catch: java.lang.Throwable -> L87
            java.lang.Object r9 = r9.m902p(r2, r5, r0)     // Catch: java.lang.Throwable -> L87
            if (r9 != r1) goto L69
            return r1
        L69:
            r0 = r8
            r1 = r2
            r7 = r10
            r10 = r9
            r9 = r7
        L6e:
            r1.close()     // Catch: java.lang.Throwable -> L73
            r1 = r3
            goto L74
        L73:
            r1 = move-exception
        L74:
            if (r1 != 0) goto L7e
            if (r9 == 0) goto L7d
            Q2.d r9 = r0.f1099f
            r9.m1179e(r3)
        L7d:
            return r10
        L7e:
            throw r1     // Catch: java.lang.Throwable -> L7f
        L7f:
            r10 = move-exception
            goto L99
        L81:
            r0 = r8
            r1 = r2
            r7 = r10
            r10 = r9
            r9 = r7
            goto L89
        L87:
            r9 = move-exception
            goto L81
        L89:
            r1.close()     // Catch: java.lang.Throwable -> L8d
            goto L91
        L8d:
            r1 = move-exception
            p046M0.AbstractC0511a.m1023a(r10, r1)     // Catch: java.lang.Throwable -> L7f
        L91:
            throw r10     // Catch: java.lang.Throwable -> L7f
        L92:
            r0 = r8
            r7 = r10
            r10 = r9
            r9 = r7
            goto L99
        L97:
            r9 = move-exception
            goto L92
        L99:
            if (r9 == 0) goto La0
            Q2.d r9 = r0.f1099f
            r9.m1179e(r3)
        La0:
            throw r10
        La1:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "StorageConnection has already been disposed."
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p042L.C0475h.m969a(J.q, t2.b):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011c A[Catch: all -> 0x012c, IOException -> 0x012f, TRY_ENTER, TryCatch #9 {IOException -> 0x012f, all -> 0x012c, blocks: (B:57:0x011c, B:59:0x0124, B:67:0x013c, B:74:0x014b, B:73:0x0148), top: B:97:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013c A[Catch: all -> 0x012c, IOException -> 0x012f, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x012f, all -> 0x012c, blocks: (B:57:0x011c, B:59:0x0124, B:67:0x013c, B:74:0x014b, B:73:0x0148), top: B:97:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m970b(p035J.C0391N r10, p164t2.AbstractC2081b r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p042L.C0475h.m970b(J.N, t2.b):java.lang.Object");
    }

    @Override // p035J.InterfaceC0403a
    public final void close() {
        ((AtomicBoolean) this.f1098e.f1015g).set(true);
        this.f1097d.mo901a();
    }
}
