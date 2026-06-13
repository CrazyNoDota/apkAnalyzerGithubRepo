package p094a2;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashSet;
import p091a.AbstractC0872a;
import p149p1.C1925a;
import p149p1.C1932h;
import p149p1.C1940p;
import p149p1.InterfaceC1927c;

/* JADX INFO: renamed from: a2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0878d {

    /* JADX INFO: renamed from: a */
    public int f2157a;

    /* JADX INFO: renamed from: b */
    public int f2158b;

    /* JADX INFO: renamed from: c */
    public Object f2159c;

    /* JADX INFO: renamed from: d */
    public final Serializable f2160d;

    /* JADX INFO: renamed from: e */
    public final Serializable f2161e;

    /* JADX INFO: renamed from: f */
    public Object f2162f;

    /* JADX INFO: renamed from: g */
    public final Serializable f2163g;

    public C0878d(Class cls, Class[] clsArr) {
        this.f2159c = null;
        HashSet hashSet = new HashSet();
        this.f2160d = hashSet;
        this.f2161e = new HashSet();
        this.f2157a = 0;
        this.f2158b = 0;
        this.f2163g = new HashSet();
        hashSet.add(C1940p.m3806a(cls));
        for (Class cls2 : clsArr) {
            AbstractC0872a.m1646e(cls2, "Null interface");
            ((HashSet) this.f2160d).add(C1940p.m3806a(cls2));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1705a(C1932h c1932h) {
        if (((HashSet) this.f2160d).contains(c1932h.f5382a)) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        ((HashSet) this.f2161e).add(c1932h);
    }

    /* JADX INFO: renamed from: b */
    public C1925a m1706b() {
        if (((InterfaceC1927c) this.f2162f) != null) {
            return new C1925a((String) this.f2159c, new HashSet((HashSet) this.f2160d), new HashSet((HashSet) this.f2161e), this.f2157a, this.f2158b, (InterfaceC1927c) this.f2162f, (HashSet) this.f2163g);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public C0878d(C1940p c1940p, C1940p[] c1940pArr) {
        this.f2159c = null;
        HashSet hashSet = new HashSet();
        this.f2160d = hashSet;
        this.f2161e = new HashSet();
        this.f2157a = 0;
        this.f2158b = 0;
        this.f2163g = new HashSet();
        hashSet.add(c1940p);
        for (C1940p c1940p2 : c1940pArr) {
            AbstractC0872a.m1646e(c1940p2, "Null interface");
        }
        Collections.addAll((HashSet) this.f2160d, c1940pArr);
    }

    public C0878d(Integer num, int i3, Boolean bool, Integer num2, int i4, Integer num3, Boolean bool2) {
        this.f2159c = num;
        this.f2157a = i3;
        this.f2162f = bool;
        this.f2160d = num2;
        this.f2158b = i4;
        this.f2161e = num3;
        this.f2163g = bool2;
    }
}
