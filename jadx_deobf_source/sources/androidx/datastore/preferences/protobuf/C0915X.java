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

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.X */
/* JADX INFO: loaded from: classes.dex */
public final class C0915X extends AbstractMap {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f2558k = 0;

    /* JADX INFO: renamed from: f */
    public List f2559f;

    /* JADX INFO: renamed from: g */
    public Map f2560g;

    /* JADX INFO: renamed from: h */
    public boolean f2561h;

    /* JADX INFO: renamed from: i */
    public volatile C0919a0 f2562i;

    /* JADX INFO: renamed from: j */
    public Map f2563j;

    /* JADX INFO: renamed from: f */
    public static C0915X m1920f() {
        C0915X c0915x = new C0915X();
        c0915x.f2559f = Collections.emptyList();
        c0915x.f2560g = Collections.emptyMap();
        c0915x.f2563j = Collections.emptyMap();
        return c0915x;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m1921a(java.lang.Comparable r5) {
        /*
            r4 = this;
            java.util.List r0 = r4.f2559f
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L21
            java.util.List r2 = r4.f2559f
            java.lang.Object r2 = r2.get(r1)
            androidx.datastore.preferences.protobuf.Y r2 = (androidx.datastore.preferences.protobuf.C0916Y) r2
            java.lang.Comparable r2 = r2.f2564f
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
            java.util.List r3 = r4.f2559f
            java.lang.Object r3 = r3.get(r2)
            androidx.datastore.preferences.protobuf.Y r3 = (androidx.datastore.preferences.protobuf.C0916Y) r3
            java.lang.Comparable r3 = r3.f2564f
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0915X.m1921a(java.lang.Comparable):int");
    }

    /* JADX INFO: renamed from: b */
    public final void m1922b() {
        if (this.f2561h) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry m1923c(int i3) {
        return (Map.Entry) this.f2559f.get(i3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m1922b();
        if (!this.f2559f.isEmpty()) {
            this.f2559f.clear();
        }
        if (this.f2560g.isEmpty()) {
            return;
        }
        this.f2560g.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m1921a(comparable) >= 0 || this.f2560g.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Set m1924d() {
        return this.f2560g.isEmpty() ? Collections.emptySet() : this.f2560g.entrySet();
    }

    /* JADX INFO: renamed from: e */
    public final SortedMap m1925e() {
        m1922b();
        if (this.f2560g.isEmpty() && !(this.f2560g instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f2560g = treeMap;
            this.f2563j = treeMap.descendingMap();
        }
        return (SortedMap) this.f2560g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f2562i == null) {
            this.f2562i = new C0919a0(this);
        }
        return this.f2562i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0915X)) {
            return super.equals(obj);
        }
        C0915X c0915x = (C0915X) obj;
        int size = size();
        if (size != c0915x.size()) {
            return false;
        }
        int size2 = this.f2559f.size();
        if (size2 != c0915x.f2559f.size()) {
            return ((AbstractSet) entrySet()).equals(c0915x.entrySet());
        }
        for (int i3 = 0; i3 < size2; i3++) {
            if (!m1923c(i3).equals(c0915x.m1923c(i3))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.f2560g.equals(c0915x.f2560g);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m1922b();
        int iM1921a = m1921a(comparable);
        if (iM1921a >= 0) {
            return ((C0916Y) this.f2559f.get(iM1921a)).setValue(obj);
        }
        m1922b();
        if (this.f2559f.isEmpty() && !(this.f2559f instanceof ArrayList)) {
            this.f2559f = new ArrayList(16);
        }
        int i3 = -(iM1921a + 1);
        if (i3 >= 16) {
            return m1925e().put(comparable, obj);
        }
        if (this.f2559f.size() == 16) {
            C0916Y c0916y = (C0916Y) this.f2559f.remove(15);
            m1925e().put(c0916y.f2564f, c0916y.f2565g);
        }
        this.f2559f.add(i3, new C0916Y(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM1921a = m1921a(comparable);
        return iM1921a >= 0 ? ((C0916Y) this.f2559f.get(iM1921a)).f2565g : this.f2560g.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public final Object m1927h(int i3) {
        m1922b();
        Object obj = ((C0916Y) this.f2559f.remove(i3)).f2565g;
        if (!this.f2560g.isEmpty()) {
            Iterator it = m1925e().entrySet().iterator();
            List list = this.f2559f;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C0916Y(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f2559f.size();
        int iHashCode = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iHashCode += ((C0916Y) this.f2559f.get(i3)).hashCode();
        }
        return this.f2560g.size() > 0 ? iHashCode + this.f2560g.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m1922b();
        Comparable comparable = (Comparable) obj;
        int iM1921a = m1921a(comparable);
        if (iM1921a >= 0) {
            return m1927h(iM1921a);
        }
        if (this.f2560g.isEmpty()) {
            return null;
        }
        return this.f2560g.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f2560g.size() + this.f2559f.size();
    }
}
