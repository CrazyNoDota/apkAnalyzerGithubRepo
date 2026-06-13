package a2;

import a.AbstractC0119a;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashSet;
import p1.C0630a;
import p1.p;

/* JADX INFO: renamed from: a2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0125d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f2061d;
    public final Serializable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Serializable f2063g;

    public C0125d(Class cls, Class[] clsArr) {
        this.f2060c = null;
        HashSet hashSet = new HashSet();
        this.f2061d = hashSet;
        this.e = new HashSet();
        this.f2058a = 0;
        this.f2059b = 0;
        this.f2063g = new HashSet();
        hashSet.add(p.a(cls));
        for (Class cls2 : clsArr) {
            AbstractC0119a.e(cls2, "Null interface");
            ((HashSet) this.f2061d).add(p.a(cls2));
        }
    }

    public void a(p1.h hVar) {
        if (((HashSet) this.f2061d).contains(hVar.f5142a)) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        ((HashSet) this.e).add(hVar);
    }

    public C0630a b() {
        if (((p1.c) this.f2062f) != null) {
            return new C0630a((String) this.f2060c, new HashSet((HashSet) this.f2061d), new HashSet((HashSet) this.e), this.f2058a, this.f2059b, (p1.c) this.f2062f, (HashSet) this.f2063g);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public C0125d(p pVar, p[] pVarArr) {
        this.f2060c = null;
        HashSet hashSet = new HashSet();
        this.f2061d = hashSet;
        this.e = new HashSet();
        this.f2058a = 0;
        this.f2059b = 0;
        this.f2063g = new HashSet();
        hashSet.add(pVar);
        for (p pVar2 : pVarArr) {
            AbstractC0119a.e(pVar2, "Null interface");
        }
        Collections.addAll((HashSet) this.f2061d, pVarArr);
    }

    public C0125d(Integer num, int i3, Boolean bool, Integer num2, int i4, Integer num3, Boolean bool2) {
        this.f2060c = num;
        this.f2058a = i3;
        this.f2062f = bool;
        this.f2061d = num2;
        this.f2059b = i4;
        this.e = num3;
        this.f2063g = bool2;
    }
}
