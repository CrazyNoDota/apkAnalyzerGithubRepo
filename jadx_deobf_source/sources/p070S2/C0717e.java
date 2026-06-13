package p070S2;

import java.util.Comparator;

/* JADX INFO: renamed from: S2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0717e implements Comparator {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1749f;

    public /* synthetic */ C0717e(int i3) {
        this.f1749f = i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001c, code lost:
    
        if (r0 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0028, code lost:
    
        if (r0 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return -1;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compare(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            int r0 = r6.f1749f
            switch(r0) {
                case 0: goto L3d;
                default: goto L5;
            }
        L5:
            T.i r7 = (p071T.C0743i) r7
            T.i r8 = (p071T.C0743i) r8
            androidx.recyclerview.widget.RecyclerView r0 = r7.f1848d
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L11
            r3 = r2
            goto L12
        L11:
            r3 = r1
        L12:
            androidx.recyclerview.widget.RecyclerView r4 = r8.f1848d
            if (r4 != 0) goto L18
            r4 = r2
            goto L19
        L18:
            r4 = r1
        L19:
            r5 = -1
            if (r3 == r4) goto L22
            if (r0 != 0) goto L20
        L1e:
            r1 = r2
            goto L3c
        L20:
            r1 = r5
            goto L3c
        L22:
            boolean r0 = r7.f1845a
            boolean r3 = r8.f1845a
            if (r0 == r3) goto L2b
            if (r0 == 0) goto L1e
            goto L20
        L2b:
            int r0 = r8.f1846b
            int r2 = r7.f1846b
            int r0 = r0 - r2
            if (r0 == 0) goto L34
            r1 = r0
            goto L3c
        L34:
            int r7 = r7.f1847c
            int r8 = r8.f1847c
            int r7 = r7 - r8
            if (r7 == 0) goto L3c
            r1 = r7
        L3c:
            return r1
        L3d:
            S2.d r7 = (p070S2.C0716d) r7
            R2.l r7 = r7.f1743a
            S2.d r8 = (p070S2.C0716d) r8
            R2.l r8 = r8.f1743a
            if (r7 != r8) goto L49
            r7 = 0
            goto L55
        L49:
            if (r7 != 0) goto L4d
            r7 = -1
            goto L55
        L4d:
            if (r8 != 0) goto L51
            r7 = 1
            goto L55
        L51:
            int r7 = r7.compareTo(r8)
        L55:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p070S2.C0717e.compare(java.lang.Object, java.lang.Object):int");
    }
}
