package p137m1;

import android.content.Context;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p006B1.InterfaceC0075a;
import p025G1.C0235a;
import p108e1.C1338n;
import p149p1.C1925a;
import p149p1.C1929e;
import p149p1.C1932h;
import p149p1.C1940p;
import p149p1.InterfaceC1927c;
import p177x1.InterfaceC2145b;
import p180y1.C2173h;

/* JADX INFO: renamed from: m1.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1821c implements InterfaceC0075a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5083a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5084b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5085c;

    public /* synthetic */ C1821c(Context context, String str) {
        this.f5083a = 2;
        this.f5085c = context;
        this.f5084b = str;
    }

    @Override // p006B1.InterfaceC0075a
    public final Object get() {
        switch (this.f5083a) {
            case 0:
                C1825g c1825g = (C1825g) this.f5084b;
                return new C0235a((Context) this.f5085c, c1825g.m3744f(), (InterfaceC2145b) c1825g.f5095d.mo3010a(InterfaceC2145b.class));
            case 1:
                C1929e c1929e = (C1929e) this.f5084b;
                c1929e.getClass();
                C1925a c1925a = (C1925a) this.f5085c;
                InterfaceC1927c interfaceC1927c = c1925a.f5366f;
                C1338n c1338n = new C1338n();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                for (C1932h c1932h : c1925a.f5363c) {
                    int i3 = c1932h.f5384c;
                    boolean z3 = i3 == 0;
                    int i4 = c1932h.f5383b;
                    C1940p c1940p = c1932h.f5382a;
                    if (z3) {
                        if (i4 == 2) {
                            hashSet4.add(c1940p);
                        } else {
                            hashSet.add(c1940p);
                        }
                    } else if (i3 == 2) {
                        hashSet3.add(c1940p);
                    } else if (i4 == 2) {
                        hashSet5.add(c1940p);
                    } else {
                        hashSet2.add(c1940p);
                    }
                }
                Set set = c1925a.f5367g;
                if (!set.isEmpty()) {
                    hashSet.add(C1940p.m3806a(InterfaceC2145b.class));
                }
                c1338n.f3502a = Collections.unmodifiableSet(hashSet);
                c1338n.f3503b = Collections.unmodifiableSet(hashSet2);
                Collections.unmodifiableSet(hashSet3);
                c1338n.f3504c = Collections.unmodifiableSet(hashSet4);
                c1338n.f3505d = Collections.unmodifiableSet(hashSet5);
                c1338n.f3506e = set;
                c1338n.f3507f = c1929e;
                return interfaceC1927c.mo154d(c1338n);
            default:
                return new C2173h((Context) this.f5085c, (String) this.f5084b);
        }
    }

    public /* synthetic */ C1821c(Object obj, int i3, Object obj2) {
        this.f5083a = i3;
        this.f5084b = obj;
        this.f5085c = obj2;
    }
}
