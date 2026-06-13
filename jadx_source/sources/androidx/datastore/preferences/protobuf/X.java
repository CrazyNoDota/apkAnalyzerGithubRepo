package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class X extends AbstractMap {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f2439k = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f2440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map f2441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile a0 f2443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f2444j;

    public static X f() {
        X x2 = new X();
        x2.f2440f = Collections.emptyList();
        x2.f2441g = Collections.emptyMap();
        x2.f2444j = Collections.emptyMap();
        return x2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.lang.Comparable r5) {
        /*
            r4 = this;
            java.util.List r0 = r4.f2440f
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L21
            java.util.List r2 = r4.f2440f
            java.lang.Object r2 = r2.get(r1)
            androidx.datastore.preferences.protobuf.Y r2 = (androidx.datastore.preferences.protobuf.Y) r2
            java.lang.Comparable r2 = r2.f2445f
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L1e
            int r0 = r0 + 1
        L1c:
            int r5 = -r0
            return r5
        L1e:
            if (r2 != 0) goto L21
            return r1
        L21:
            r0 = 0
        L22:
            if (r0 > r1) goto L43
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List r3 = r4.f2440f
            java.lang.Object r3 = r3.get(r2)
            androidx.datastore.preferences.protobuf.Y r3 = (androidx.datastore.preferences.protobuf.Y) r3
            java.lang.Comparable r3 = r3.f2445f
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L3c
            int r2 = r2 + (-1)
            r1 = r2
            goto L22
        L3c:
            if (r3 <= 0) goto L42
            int r2 = r2 + 1
            r0 = r2
            goto L22
        L42:
            return r2
        L43:
            int r0 = r0 + 1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.X.a(java.lang.Comparable):int");
    }

    public final void b() {
        if (this.f2442h) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i3) {
        return (Map.Entry) this.f2440f.get(i3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f2440f.isEmpty()) {
            this.f2440f.clear();
        }
        if (this.f2441g.isEmpty()) {
            return;
        }
        this.f2441g.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f2441g.containsKey(comparable);
    }

    public final Set d() {
        return this.f2441g.isEmpty() ? Collections.emptySet() : this.f2441g.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f2441g.isEmpty() && !(this.f2441g instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f2441g = treeMap;
            this.f2444j = treeMap.descendingMap();
        }
        return (SortedMap) this.f2441g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f2443i == null) {
            this.f2443i = new a0(this);
        }
        return this.f2443i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return super.equals(obj);
        }
        X x2 = (X) obj;
        int size = size();
        if (size != x2.size()) {
            return false;
        }
        int size2 = this.f2440f.size();
        if (size2 != x2.f2440f.size()) {
            return ((AbstractSet) entrySet()).equals(x2.entrySet());
        }
        for (int i3 = 0; i3 < size2; i3++) {
            if (!c(i3).equals(x2.c(i3))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.f2441g.equals(x2.f2441g);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((Y) this.f2440f.get(iA)).setValue(obj);
        }
        b();
        if (this.f2440f.isEmpty() && !(this.f2440f instanceof ArrayList)) {
            this.f2440f = new ArrayList(16);
        }
        int i3 = -(iA + 1);
        if (i3 >= 16) {
            return e().put(comparable, obj);
        }
        if (this.f2440f.size() == 16) {
            Y y2 = (Y) this.f2440f.remove(15);
            e().put(y2.f2445f, y2.f2446g);
        }
        this.f2440f.add(i3, new Y(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((Y) this.f2440f.get(iA)).f2446g : this.f2441g.get(comparable);
    }

    public final Object h(int i3) {
        b();
        Object obj = ((Y) this.f2440f.remove(i3)).f2446g;
        if (!this.f2441g.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f2440f;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new Y(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f2440f.size();
        int iHashCode = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iHashCode += ((Y) this.f2440f.get(i3)).hashCode();
        }
        return this.f2441g.size() > 0 ? iHashCode + this.f2441g.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return h(iA);
        }
        if (this.f2441g.isEmpty()) {
            return null;
        }
        return this.f2441g.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f2441g.size() + this.f2440f.size();
    }
}
