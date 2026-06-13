package p094a2;

import p024G0.C0214f;
import p033I1.C0271C;
import p073T1.C0765b;
import p098b2.C1043t;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;

/* JADX INFO: renamed from: a2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0876b {

    /* JADX INFO: renamed from: a */
    public int f2151a;

    /* JADX INFO: renamed from: b */
    public int f2152b;

    /* JADX INFO: renamed from: c */
    public boolean f2153c;

    /* JADX INFO: renamed from: d */
    public final C0271C f2154d;

    public C0876b(C0765b c0765b) {
        C0271C c0271c = new C0271C((InterfaceC1030g) c0765b, "flutter/lifecycle", (InterfaceC1035l) C1043t.f2918b, (C0214f) null);
        this.f2151a = 0;
        this.f2152b = 0;
        this.f2153c = true;
        this.f2154d = c0271c;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0029  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1703a(int r5, boolean r6) {
        /*
            r4 = this;
            int r0 = r4.f2151a
            if (r0 != r5) goto L9
            boolean r1 = r4.f2153c
            if (r6 != r1) goto L9
            return
        L9:
            if (r5 != 0) goto L10
            if (r0 != 0) goto L10
            r4.f2153c = r6
            return
        L10:
            int r0 = p045M.AbstractC0509j.m989b(r5)
            if (r0 == 0) goto L29
            r1 = 1
            r2 = 3
            r3 = 2
            if (r0 == r1) goto L24
            if (r0 == r3) goto L29
            if (r0 == r2) goto L29
            r1 = 4
            if (r0 == r1) goto L29
            r0 = 0
            goto L2a
        L24:
            if (r6 == 0) goto L27
            r2 = r3
        L27:
            r0 = r2
            goto L2a
        L29:
            r0 = r5
        L2a:
            r4.f2151a = r5
            r4.f2153c = r6
            int r5 = r4.f2152b
            if (r0 != r5) goto L33
            return
        L33:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "AppLifecycleState."
            r5.<init>(r6)
            r6 = 1
            if (r0 == r6) goto L57
            r6 = 2
            if (r0 == r6) goto L54
            r6 = 3
            if (r0 == r6) goto L51
            r6 = 4
            if (r0 == r6) goto L4e
            r6 = 5
            if (r0 != r6) goto L4c
            java.lang.String r6 = "PAUSED"
            goto L59
        L4c:
            r5 = 0
            throw r5
        L4e:
            java.lang.String r6 = "HIDDEN"
            goto L59
        L51:
            java.lang.String r6 = "INACTIVE"
            goto L59
        L54:
            java.lang.String r6 = "RESUMED"
            goto L59
        L57:
            java.lang.String r6 = "DETACHED"
        L59:
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toLowerCase(r1)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            I1.C r6 = r4.f2154d
            r1 = 0
            r6.m699o(r5, r1)
            r4.f2152b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p094a2.C0876b.m1703a(int, boolean):void");
    }
}
