package L;

import J.InterfaceC0070a;
import J.Y;
import R2.l;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class h implements InterfaceC0070a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R2.i f1047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f1048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y f1049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f1050d;
    public final K1.c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q2.d f1051f;

    public h(R2.i iVar, l lVar, Y y2, d dVar) {
        A2.i.e(iVar, "fileSystem");
        A2.i.e(lVar, "path");
        A2.i.e(y2, "coordinator");
        this.f1047a = iVar;
        this.f1048b = lVar;
        this.f1049c = y2;
        this.f1050d = dVar;
        this.e = new K1.c(7);
        this.f1051f = Q2.e.a();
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(J.C0086q r9, t2.b r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof L.f
            if (r0 == 0) goto L13
            r0 = r10
            L.f r0 = (L.f) r0
            int r1 = r0.f1039n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1039n = r1
            goto L18
        L13:
            L.f r0 = new L.f
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f1037l
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f1039n
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            boolean r9 = r0.f1036k
            L.b r1 = r0.f1035j
            L.h r0 = r0.f1034i
            T2.a.R(r10)     // Catch: java.lang.Throwable -> L2e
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
            T2.a.R(r10)
            K1.c r10 = r8.e
            java.lang.Object r10 = r10.f970g
            java.util.concurrent.atomic.AtomicBoolean r10 = (java.util.concurrent.atomic.AtomicBoolean) r10
            boolean r10 = r10.get()
            if (r10 != 0) goto La1
            Q2.d r10 = r8.f1051f
            boolean r10 = r10.d(r3)
            L.b r2 = new L.b     // Catch: java.lang.Throwable -> L97
            R2.i r5 = r8.f1047a     // Catch: java.lang.Throwable -> L97
            R2.l r6 = r8.f1048b     // Catch: java.lang.Throwable -> L97
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L97
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L87
            r0.f1034i = r8     // Catch: java.lang.Throwable -> L87
            r0.f1035j = r2     // Catch: java.lang.Throwable -> L87
            r0.f1036k = r10     // Catch: java.lang.Throwable -> L87
            r0.f1039n = r4     // Catch: java.lang.Throwable -> L87
            java.lang.Object r9 = r9.p(r2, r5, r0)     // Catch: java.lang.Throwable -> L87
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
            Q2.d r9 = r0.f1051f
            r9.e(r3)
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
            M0.a.a(r10, r1)     // Catch: java.lang.Throwable -> L7f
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
            Q2.d r9 = r0.f1051f
            r9.e(r3)
        La0:
            throw r10
        La1:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "StorageConnection has already been disposed."
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: L.h.a(J.q, t2.b):java.lang.Object");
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(J.N r10, t2.b r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L.h.b(J.N, t2.b):java.lang.Object");
    }

    @Override // J.InterfaceC0070a
    public final void close() {
        ((AtomicBoolean) this.e.f970g).set(true);
        this.f1050d.a();
    }
}
