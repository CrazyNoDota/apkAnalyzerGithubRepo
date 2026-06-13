package K2;

import I2.m0;
import N2.AbstractC0095a;
import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class m extends b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1012q;

    public m(int i3, int i4, z2.l lVar) {
        super(i3, lVar);
        this.f1012q = i4;
        if (i4 != 1) {
            if (i3 < 1) {
                throw new IllegalArgumentException(A2.h.i(i3, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + A2.r.a(b.class).b() + " instead").toString());
        }
    }

    public final Object D(Object obj, boolean z3) {
        j jVar;
        z2.l lVar;
        H0.b bVarA;
        C0638h c0638h = C0638h.f5170a;
        if (this.f1012q == 3) {
            Object objI = super.i(obj);
            if (!(objI instanceof h) || (objI instanceof g)) {
                return objI;
            }
            if (!z3 || (lVar = this.f984g) == null || (bVarA = AbstractC0095a.a(lVar, obj, null)) == null) {
                return c0638h;
            }
            throw bVarA;
        }
        Object obj2 = d.f989d;
        j jVar2 = (j) b.f978l.get(this);
        while (true) {
            long andIncrement = b.f974h.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zR = r(andIncrement, false);
            int i3 = d.f987b;
            long j4 = i3;
            long j5 = j3 / j4;
            int i4 = (int) (j3 % j4);
            if (jVar2.f1273h != j5) {
                j jVarB = b.b(this, j5, jVar2);
                if (jVarB != null) {
                    jVar = jVarB;
                } else if (zR) {
                    return new g(o());
                }
            } else {
                jVar = jVar2;
            }
            int iD = b.d(this, jVar, i4, obj, j3, obj2, zR);
            if (iD == 0) {
                jVar.a();
                return c0638h;
            }
            if (iD == 1) {
                return c0638h;
            }
            if (iD == 2) {
                if (zR) {
                    jVar.h();
                    return new g(o());
                }
                m0 m0Var = obj2 instanceof m0 ? (m0) obj2 : null;
                if (m0Var != null) {
                    m0Var.a(jVar, i4 + i3);
                }
                h((jVar.f1273h * j4) + ((long) i4));
                return c0638h;
            }
            if (iD == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iD == 4) {
                if (j3 < b.f975i.get(this)) {
                    jVar.a();
                }
                return new g(o());
            }
            if (iD == 5) {
                jVar.a();
            }
            jVar2 = jVar;
        }
    }

    @Override // K2.b, K2.r
    public final Object i(Object obj) {
        return D(obj, false);
    }

    @Override // K2.b, K2.r
    public final Object l(Object obj, InterfaceC0670d interfaceC0670d) throws Throwable {
        H0.b bVarA;
        if (!(D(obj, true) instanceof g)) {
            return C0638h.f5170a;
        }
        z2.l lVar = this.f984g;
        if (lVar == null || (bVarA = AbstractC0095a.a(lVar, obj, null)) == null) {
            throw o();
        }
        M0.a.a(bVarA, o());
        throw bVarA;
    }

    @Override // K2.b
    public final boolean t() {
        return this.f1012q == 2;
    }
}
