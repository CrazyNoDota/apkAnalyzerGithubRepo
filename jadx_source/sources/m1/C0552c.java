package m1;

import android.content.Context;
import e1.n;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p1.C0630a;
import p1.p;

/* JADX INFO: renamed from: m1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0552c implements B1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4856c;

    public /* synthetic */ C0552c(Context context, String str) {
        this.f4854a = 2;
        this.f4856c = context;
        this.f4855b = str;
    }

    @Override // B1.a
    public final Object get() {
        switch (this.f4854a) {
            case 0:
                g gVar = (g) this.f4855b;
                return new G1.a((Context) this.f4856c, gVar.f(), (x1.b) gVar.f4866d.a(x1.b.class));
            case 1:
                p1.e eVar = (p1.e) this.f4855b;
                eVar.getClass();
                C0630a c0630a = (C0630a) this.f4856c;
                p1.c cVar = c0630a.f5127f;
                n nVar = new n();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                for (p1.h hVar : c0630a.f5125c) {
                    int i3 = hVar.f5144c;
                    boolean z3 = i3 == 0;
                    int i4 = hVar.f5143b;
                    p pVar = hVar.f5142a;
                    if (z3) {
                        if (i4 == 2) {
                            hashSet4.add(pVar);
                        } else {
                            hashSet.add(pVar);
                        }
                    } else if (i3 == 2) {
                        hashSet3.add(pVar);
                    } else if (i4 == 2) {
                        hashSet5.add(pVar);
                    } else {
                        hashSet2.add(pVar);
                    }
                }
                Set set = c0630a.f5128g;
                if (!set.isEmpty()) {
                    hashSet.add(p.a(x1.b.class));
                }
                nVar.f3353a = Collections.unmodifiableSet(hashSet);
                nVar.f3354b = Collections.unmodifiableSet(hashSet2);
                Collections.unmodifiableSet(hashSet3);
                nVar.f3355c = Collections.unmodifiableSet(hashSet4);
                nVar.f3356d = Collections.unmodifiableSet(hashSet5);
                nVar.e = set;
                nVar.f3357f = eVar;
                return cVar.d(nVar);
            default:
                return new y1.h((Context) this.f4856c, (String) this.f4855b);
        }
    }

    public /* synthetic */ C0552c(Object obj, int i3, Object obj2) {
        this.f4854a = i3;
        this.f4855b = obj;
        this.f4856c = obj2;
    }
}
