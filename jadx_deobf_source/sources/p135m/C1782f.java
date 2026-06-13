package p135m;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: m.f */
/* JADX INFO: loaded from: classes.dex */
public class C1782f implements Iterable {

    /* JADX INFO: renamed from: f */
    public C1779c f4912f;

    /* JADX INFO: renamed from: g */
    public C1779c f4913g;

    /* JADX INFO: renamed from: h */
    public final WeakHashMap f4914h = new WeakHashMap();

    /* JADX INFO: renamed from: i */
    public int f4915i = 0;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((p135m.C1778b) r7).hasNext() != false) goto L28;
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
            boolean r1 = r7 instanceof p135m.C1782f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            m.f r7 = (p135m.C1782f) r7
            int r1 = r6.f4915i
            int r3 = r7.f4915i
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            m.b r3 = (p135m.C1778b) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            m.b r4 = (p135m.C1778b) r4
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
            m.b r7 = (p135m.C1778b) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = r2
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p135m.C1782f.equals(java.lang.Object):boolean");
    }

    /* JADX INFO: renamed from: g */
    public C1779c mo3669g(Object obj) {
        C1779c c1779c = this.f4912f;
        while (c1779c != null && !c1779c.f4905f.equals(obj)) {
            c1779c = c1779c.f4907h;
        }
        return c1779c;
    }

    /* JADX INFO: renamed from: h */
    public Object mo3670h(Object obj) {
        C1779c c1779cMo3669g = mo3669g(obj);
        if (c1779cMo3669g == null) {
            return null;
        }
        this.f4915i--;
        WeakHashMap weakHashMap = this.f4914h;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC1781e) it.next()).mo3671a(c1779cMo3669g);
            }
        }
        C1779c c1779c = c1779cMo3669g.f4908i;
        if (c1779c != null) {
            c1779c.f4907h = c1779cMo3669g.f4907h;
        } else {
            this.f4912f = c1779cMo3669g.f4907h;
        }
        C1779c c1779c2 = c1779cMo3669g.f4907h;
        if (c1779c2 != null) {
            c1779c2.f4908i = c1779c;
        } else {
            this.f4913g = c1779c;
        }
        c1779cMo3669g.f4907h = null;
        c1779cMo3669g.f4908i = null;
        return c1779cMo3669g.f4906g;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            C1778b c1778b = (C1778b) it;
            if (!c1778b.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) c1778b.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C1778b c1778b = new C1778b(this.f4912f, this.f4913g, 0);
        this.f4914h.put(c1778b, Boolean.FALSE);
        return c1778b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C1778b c1778b = (C1778b) it;
            if (!c1778b.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c1778b.next()).toString());
            if (c1778b.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
