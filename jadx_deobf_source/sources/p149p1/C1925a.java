package p149p1;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p091a.AbstractC0872a;
import p094a2.C0878d;
import p138m2.C1832F;

/* JADX INFO: renamed from: p1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1925a {

    /* JADX INFO: renamed from: a */
    public final String f5361a;

    /* JADX INFO: renamed from: b */
    public final Set f5362b;

    /* JADX INFO: renamed from: c */
    public final Set f5363c;

    /* JADX INFO: renamed from: d */
    public final int f5364d;

    /* JADX INFO: renamed from: e */
    public final int f5365e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1927c f5366f;

    /* JADX INFO: renamed from: g */
    public final Set f5367g;

    public C1925a(String str, Set set, Set set2, int i3, int i4, InterfaceC1927c interfaceC1927c, Set set3) {
        this.f5361a = str;
        this.f5362b = Collections.unmodifiableSet(set);
        this.f5363c = Collections.unmodifiableSet(set2);
        this.f5364d = i3;
        this.f5365e = i4;
        this.f5366f = interfaceC1927c;
        this.f5367g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: renamed from: a */
    public static C0878d m3795a(Class cls) {
        return new C0878d(cls, new Class[0]);
    }

    /* JADX INFO: renamed from: b */
    public static C0878d m3796b(C1940p c1940p) {
        return new C0878d(c1940p, new C1940p[0]);
    }

    /* JADX INFO: renamed from: c */
    public static C1925a m3797c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(C1940p.m3806a(cls));
        for (Class cls2 : clsArr) {
            AbstractC0872a.m1646e(cls2, "Null interface");
            hashSet.add(C1940p.m3806a(cls2));
        }
        return new C1925a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new C1832F(22, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f5362b.toArray()) + ">{" + this.f5364d + ", type=" + this.f5365e + ", deps=" + Arrays.toString(this.f5363c.toArray()) + "}";
    }
}
