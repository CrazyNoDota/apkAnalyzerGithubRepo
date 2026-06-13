package p049N;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p003A2.AbstractC0011i;
import p008C.C0087k;
import p150p2.C1944c;
import p154q2.AbstractC1988d;
import p154q2.AbstractC1999o;

/* JADX INFO: renamed from: N.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0539b {

    /* JADX INFO: renamed from: a */
    public final Map f1259a;

    /* JADX INFO: renamed from: b */
    public final C0087k f1260b;

    public C0539b(Map map, boolean z3) {
        AbstractC0011i.m26e(map, "preferencesMap");
        this.f1259a = map;
        this.f1260b = new C0087k(z3);
    }

    /* JADX INFO: renamed from: a */
    public final Map m1070a() {
        C1944c c1944c;
        Set<Map.Entry> setEntrySet = this.f1259a.entrySet();
        AbstractC0011i.m26e(setEntrySet, "<this>");
        int iM3825d0 = AbstractC1999o.m3825d0(setEntrySet.size());
        if (iM3825d0 < 16) {
            iM3825d0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM3825d0);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                AbstractC0011i.m25d(bArrCopyOf, "copyOf(this, size)");
                c1944c = new C1944c(key, bArrCopyOf);
            } else {
                c1944c = new C1944c(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c1944c.f5403f, c1944c.f5404g);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC0011i.m25d(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: b */
    public final void m1071b() {
        if (((AtomicBoolean) this.f1260b.f107g).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m1072c(C0542e c0542e) {
        AbstractC0011i.m26e(c0542e, "key");
        Object obj = this.f1259a.get(c0542e);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC0011i.m25d(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: d */
    public final void m1073d(C0542e c0542e, Object obj) {
        m1071b();
        Map map = this.f1259a;
        if (obj == null) {
            m1071b();
            map.remove(c0542e);
            return;
        }
        if (obj instanceof Set) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(AbstractC1988d.m3822U((Set) obj));
            AbstractC0011i.m25d(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
            map.put(c0542e, setUnmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                map.put(c0542e, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            AbstractC0011i.m25d(bArrCopyOf, "copyOf(this, size)");
            map.put(c0542e, bArrCopyOf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p049N.C0539b
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            N.b r7 = (p049N.C0539b) r7
            java.util.Map r0 = r7.f1259a
            java.util.Map r2 = r6.f1259a
            r3 = 1
            if (r0 != r2) goto L10
            return r3
        L10:
            int r0 = r0.size()
            int r4 = r2.size()
            if (r0 == r4) goto L1b
            return r1
        L1b:
            java.util.Map r7 = r7.f1259a
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L25
        L23:
            r1 = r3
            goto L63
        L25:
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L2d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r4 = r0.getKey()
            java.lang.Object r4 = r2.get(r4)
            if (r4 == 0) goto L60
            java.lang.Object r0 = r0.getValue()
            boolean r5 = r0 instanceof byte[]
            if (r5 == 0) goto L5b
            boolean r5 = r4 instanceof byte[]
            if (r5 == 0) goto L60
            byte[] r0 = (byte[]) r0
            byte[] r4 = (byte[]) r4
            boolean r0 = java.util.Arrays.equals(r0, r4)
            if (r0 == 0) goto L60
            r0 = r3
            goto L61
        L5b:
            boolean r0 = p003A2.AbstractC0011i.m22a(r0, r4)
            goto L61
        L60:
            r0 = r1
        L61:
            if (r0 != 0) goto L2d
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p049N.C0539b.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = this.f1259a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return AbstractC1988d.m3818Q(this.f1259a.entrySet(), ",\n", "{\n", "\n}", C0538a.f1258g, 24);
    }

    public /* synthetic */ C0539b(boolean z3) {
        this(new LinkedHashMap(), z3);
    }
}
