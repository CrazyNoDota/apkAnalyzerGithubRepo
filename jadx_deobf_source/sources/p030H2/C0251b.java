package p030H2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p007B2.InterfaceC0076a;
import p019E2.C0164c;

/* JADX INFO: renamed from: H2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0251b implements Iterator, InterfaceC0076a {

    /* JADX INFO: renamed from: f */
    public int f495f = -1;

    /* JADX INFO: renamed from: g */
    public int f496g;

    /* JADX INFO: renamed from: h */
    public int f497h;

    /* JADX INFO: renamed from: i */
    public C0164c f498i;

    /* JADX INFO: renamed from: j */
    public int f499j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0252c f500k;

    public C0251b(C0252c c0252c) {
        this.f500k = c0252c;
        int i3 = c0252c.f502b;
        int length = c0252c.f501a.length();
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC0010h.m14i(length, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
        }
        if (i3 < 0) {
            i3 = 0;
        } else if (i3 > length) {
            i3 = length;
        }
        this.f496g = i3;
        this.f497h = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m663a() {
        /*
            r8 = this;
            int r0 = r8.f497h
            r1 = 0
            if (r0 >= 0) goto Lc
            r8.f495f = r1
            r0 = 0
            r8.f498i = r0
            goto L81
        Lc:
            H2.c r2 = r8.f500k
            int r3 = r2.f503c
            r4 = 1
            java.lang.String r5 = r2.f501a
            r6 = -1
            if (r3 <= 0) goto L1d
            int r7 = r8.f499j
            int r7 = r7 + r4
            r8.f499j = r7
            if (r7 >= r3) goto L23
        L1d:
            int r3 = r5.length()
            if (r0 <= r3) goto L33
        L23:
            E2.c r0 = new E2.c
            int r1 = r8.f496g
            int r2 = p030H2.AbstractC0261l.m665d0(r5)
            r0.<init>(r1, r2, r4)
            r8.f498i = r0
            r8.f497h = r6
            goto L7f
        L33:
            H2.j r0 = r2.f504d
            int r2 = r8.f497h
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.mo664i(r5, r2)
            p2.c r0 = (p150p2.C1944c) r0
            if (r0 != 0) goto L53
            E2.c r0 = new E2.c
            int r1 = r8.f496g
            int r2 = p030H2.AbstractC0261l.m665d0(r5)
            r0.<init>(r1, r2, r4)
            r8.f498i = r0
            r8.f497h = r6
            goto L7f
        L53:
            java.lang.Object r2 = r0.f5403f
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f5404g
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r8.f496g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 > r5) goto L6c
            E2.c r3 = p019E2.C0164c.f273i
            goto L74
        L6c:
            E2.c r5 = new E2.c
            int r6 = r2 + (-1)
            r5.<init>(r3, r6, r4)
            r3 = r5
        L74:
            r8.f498i = r3
            int r2 = r2 + r0
            r8.f496g = r2
            if (r0 != 0) goto L7c
            r1 = r4
        L7c:
            int r2 = r2 + r1
            r8.f497h = r2
        L7f:
            r8.f495f = r4
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p030H2.C0251b.m663a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f495f == -1) {
            m663a();
        }
        return this.f495f == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f495f == -1) {
            m663a();
        }
        if (this.f495f == 0) {
            throw new NoSuchElementException();
        }
        C0164c c0164c = this.f498i;
        AbstractC0011i.m24c(c0164c, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f498i = null;
        this.f495f = -1;
        return c0164c;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
