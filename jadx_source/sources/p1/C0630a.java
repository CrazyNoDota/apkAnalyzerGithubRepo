package p1;

import a.AbstractC0119a;
import a2.C0125d;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import m2.C0560F;

/* JADX INFO: renamed from: p1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0630a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f5124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f5125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5126d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f5127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f5128g;

    public C0630a(String str, Set set, Set set2, int i3, int i4, c cVar, Set set3) {
        this.f5123a = str;
        this.f5124b = Collections.unmodifiableSet(set);
        this.f5125c = Collections.unmodifiableSet(set2);
        this.f5126d = i3;
        this.e = i4;
        this.f5127f = cVar;
        this.f5128g = Collections.unmodifiableSet(set3);
    }

    public static C0125d a(Class cls) {
        return new C0125d(cls, new Class[0]);
    }

    public static C0125d b(p pVar) {
        return new C0125d(pVar, new p[0]);
    }

    public static C0630a c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(p.a(cls));
        for (Class cls2 : clsArr) {
            AbstractC0119a.e(cls2, "Null interface");
            hashSet.add(p.a(cls2));
        }
        return new C0630a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new C0560F(22, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f5124b.toArray()) + ">{" + this.f5126d + ", type=" + this.e + ", deps=" + Arrays.toString(this.f5125c.toArray()) + "}";
    }
}
