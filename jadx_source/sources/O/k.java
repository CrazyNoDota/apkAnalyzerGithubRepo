package O;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import r.C0657f;
import r.x;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1314a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z1.g f1315b = new z1.g(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f1316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f1317d;
    public final AtomicInteger e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f1318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D0.g f1320h;

    public k() {
        new ArrayList();
        this.f1317d = null;
        new h(this);
        this.e = new AtomicInteger();
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        this.f1318f = new ArrayList();
        new y1.d(this);
        new CopyOnWriteArrayList();
        final int i3 = 0;
        new A.a(this) { // from class: O.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f1311b;

            {
                this.f1311b = this;
            }

            @Override // A.a
            public final void accept(Object obj) {
                switch (i3) {
                    case 0:
                        k kVar = this.f1311b;
                        kVar.getClass();
                        kVar.a(false);
                        break;
                    case 1:
                        k kVar2 = this.f1311b;
                        kVar2.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            kVar2.c(false);
                        }
                        break;
                    case 2:
                        k kVar3 = this.f1311b;
                        kVar3.getClass();
                        kVar3.d(((C0657f) obj).f5290a, false);
                        break;
                    default:
                        k kVar4 = this.f1311b;
                        kVar4.getClass();
                        kVar4.g(((x) obj).f5321a, false);
                        break;
                }
            }
        };
        final int i4 = 1;
        new A.a(this) { // from class: O.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f1311b;

            {
                this.f1311b = this;
            }

            @Override // A.a
            public final void accept(Object obj) {
                switch (i4) {
                    case 0:
                        k kVar = this.f1311b;
                        kVar.getClass();
                        kVar.a(false);
                        break;
                    case 1:
                        k kVar2 = this.f1311b;
                        kVar2.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            kVar2.c(false);
                        }
                        break;
                    case 2:
                        k kVar3 = this.f1311b;
                        kVar3.getClass();
                        kVar3.d(((C0657f) obj).f5290a, false);
                        break;
                    default:
                        k kVar4 = this.f1311b;
                        kVar4.getClass();
                        kVar4.g(((x) obj).f5321a, false);
                        break;
                }
            }
        };
        final int i5 = 2;
        new A.a(this) { // from class: O.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f1311b;

            {
                this.f1311b = this;
            }

            @Override // A.a
            public final void accept(Object obj) {
                switch (i5) {
                    case 0:
                        k kVar = this.f1311b;
                        kVar.getClass();
                        kVar.a(false);
                        break;
                    case 1:
                        k kVar2 = this.f1311b;
                        kVar2.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            kVar2.c(false);
                        }
                        break;
                    case 2:
                        k kVar3 = this.f1311b;
                        kVar3.getClass();
                        kVar3.d(((C0657f) obj).f5290a, false);
                        break;
                    default:
                        k kVar4 = this.f1311b;
                        kVar4.getClass();
                        kVar4.g(((x) obj).f5321a, false);
                        break;
                }
            }
        };
        final int i6 = 3;
        new A.a(this) { // from class: O.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f1311b;

            {
                this.f1311b = this;
            }

            @Override // A.a
            public final void accept(Object obj) {
                switch (i6) {
                    case 0:
                        k kVar = this.f1311b;
                        kVar.getClass();
                        kVar.a(false);
                        break;
                    case 1:
                        k kVar2 = this.f1311b;
                        kVar2.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            kVar2.c(false);
                        }
                        break;
                    case 2:
                        k kVar3 = this.f1311b;
                        kVar3.getClass();
                        kVar3.d(((C0657f) obj).f5290a, false);
                        break;
                    default:
                        k kVar4 = this.f1311b;
                        kVar4.getClass();
                        kVar4.g(((x) obj).f5321a, false);
                        break;
                }
            }
        };
        this.f1319g = -1;
        this.f1320h = new D0.g(4);
        new ArrayDeque();
        new C0.c(5, this);
    }

    public static boolean j(f fVar) {
        if (fVar == null) {
            return true;
        }
        return fVar.f1298i;
    }

    public final void a(boolean z3) {
        for (f fVar : this.f1315b.s()) {
            if (fVar != null && z3) {
                fVar.f1297h.a(true);
            }
        }
    }

    public final boolean b() {
        if (this.f1319g < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z3 = false;
        for (f fVar : this.f1315b.s()) {
            if (fVar != null && j(fVar) && fVar.f1297h.b()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fVar);
                z3 = true;
            }
        }
        if (this.f1316c != null) {
            for (int i3 = 0; i3 < this.f1316c.size(); i3++) {
                f fVar2 = (f) this.f1316c.get(i3);
                if (arrayList == null || !arrayList.contains(fVar2)) {
                    fVar2.getClass();
                }
            }
        }
        this.f1316c = arrayList;
        return z3;
    }

    public final void c(boolean z3) {
        for (f fVar : this.f1315b.s()) {
            if (fVar != null && z3) {
                fVar.f1297h.c(true);
            }
        }
    }

    public final void d(boolean z3, boolean z4) {
        for (f fVar : this.f1315b.s()) {
            if (fVar != null && z4) {
                fVar.f1297h.d(z3, true);
            }
        }
    }

    public final boolean e() {
        if (this.f1319g < 1) {
            return false;
        }
        for (f fVar : this.f1315b.s()) {
            if (fVar != null && fVar.f1297h.e()) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (this.f1319g < 1) {
            return;
        }
        for (f fVar : this.f1315b.s()) {
            if (fVar != null) {
                fVar.f1297h.f();
            }
        }
    }

    public final void g(boolean z3, boolean z4) {
        for (f fVar : this.f1315b.s()) {
            if (fVar != null && z4) {
                fVar.f1297h.g(z3, true);
            }
        }
    }

    public final boolean h() {
        boolean z3 = false;
        if (this.f1319g < 1) {
            return false;
        }
        for (f fVar : this.f1315b.s()) {
            if (fVar != null && j(fVar) && fVar.f1297h.h()) {
                z3 = true;
            }
        }
        return z3;
    }

    public final void i() {
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        sb.append("null");
        sb.append("}}");
        return sb.toString();
    }
}
