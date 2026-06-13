package m;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: m.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0537f implements Iterable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0534c f4695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0534c f4696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final WeakHashMap f4697h = new WeakHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4698i = 0;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((m.C0533b) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof m.C0537f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            m.f r7 = (m.C0537f) r7
            int r1 = r6.f4698i
            int r3 = r7.f4698i
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            m.b r3 = (m.C0533b) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            m.b r4 = (m.C0533b) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            m.b r7 = (m.C0533b) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = r2
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m.C0537f.equals(java.lang.Object):boolean");
    }

    public C0534c g(Object obj) {
        C0534c c0534c = this.f4695f;
        while (c0534c != null && !c0534c.f4688f.equals(obj)) {
            c0534c = c0534c.f4690h;
        }
        return c0534c;
    }

    public Object h(Object obj) {
        C0534c c0534cG = g(obj);
        if (c0534cG == null) {
            return null;
        }
        this.f4698i--;
        WeakHashMap weakHashMap = this.f4697h;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC0536e) it.next()).a(c0534cG);
            }
        }
        C0534c c0534c = c0534cG.f4691i;
        if (c0534c != null) {
            c0534c.f4690h = c0534cG.f4690h;
        } else {
            this.f4695f = c0534cG.f4690h;
        }
        C0534c c0534c2 = c0534cG.f4690h;
        if (c0534c2 != null) {
            c0534c2.f4691i = c0534c;
        } else {
            this.f4696g = c0534c;
        }
        c0534cG.f4690h = null;
        c0534cG.f4691i = null;
        return c0534cG.f4689g;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            C0533b c0533b = (C0533b) it;
            if (!c0533b.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) c0533b.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C0533b c0533b = new C0533b(this.f4695f, this.f4696g, 0);
        this.f4697h.put(c0533b, Boolean.FALSE);
        return c0533b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C0533b c0533b = (C0533b) it;
            if (!c0533b.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c0533b.next()).toString());
            if (c0533b.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
