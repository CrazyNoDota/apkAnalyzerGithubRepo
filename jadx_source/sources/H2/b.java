package H2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, B2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f463f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public E2.c f466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f468k;

    public b(c cVar) {
        this.f468k = cVar;
        int i3 = cVar.f470b;
        int length = cVar.f469a.length();
        if (length < 0) {
            throw new IllegalArgumentException(A2.h.i(length, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
        }
        if (i3 < 0) {
            i3 = 0;
        } else if (i3 > length) {
            i3 = length;
        }
        this.f464g = i3;
        this.f465h = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r8 = this;
            int r0 = r8.f465h
            r1 = 0
            if (r0 >= 0) goto Lc
            r8.f463f = r1
            r0 = 0
            r8.f466i = r0
            goto L81
        Lc:
            H2.c r2 = r8.f468k
            int r3 = r2.f471c
            r4 = 1
            java.lang.String r5 = r2.f469a
            r6 = -1
            if (r3 <= 0) goto L1d
            int r7 = r8.f467j
            int r7 = r7 + r4
            r8.f467j = r7
            if (r7 >= r3) goto L23
        L1d:
            int r3 = r5.length()
            if (r0 <= r3) goto L33
        L23:
            E2.c r0 = new E2.c
            int r1 = r8.f464g
            int r2 = H2.l.d0(r5)
            r0.<init>(r1, r2, r4)
            r8.f466i = r0
            r8.f465h = r6
            goto L7f
        L33:
            H2.j r0 = r2.f472d
            int r2 = r8.f465h
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.i(r5, r2)
            p2.c r0 = (p2.C0633c) r0
            if (r0 != 0) goto L53
            E2.c r0 = new E2.c
            int r1 = r8.f464g
            int r2 = H2.l.d0(r5)
            r0.<init>(r1, r2, r4)
            r8.f466i = r0
            r8.f465h = r6
            goto L7f
        L53:
            java.lang.Object r2 = r0.f5163f
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f5164g
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r8.f464g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 > r5) goto L6c
            E2.c r3 = E2.c.f254i
            goto L74
        L6c:
            E2.c r5 = new E2.c
            int r6 = r2 + (-1)
            r5.<init>(r3, r6, r4)
            r3 = r5
        L74:
            r8.f466i = r3
            int r2 = r2 + r0
            r8.f464g = r2
            if (r0 != 0) goto L7c
            r1 = r4
        L7c:
            int r2 = r2 + r1
            r8.f465h = r2
        L7f:
            r8.f463f = r4
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H2.b.a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f463f == -1) {
            a();
        }
        return this.f463f == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f463f == -1) {
            a();
        }
        if (this.f463f == 0) {
            throw new NoSuchElementException();
        }
        E2.c cVar = this.f466i;
        A2.i.c(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f466i = null;
        this.f463f = -1;
        return cVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
