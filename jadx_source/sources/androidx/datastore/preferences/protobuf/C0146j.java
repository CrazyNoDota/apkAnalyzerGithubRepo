package androidx.datastore.preferences.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC0276e;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0284m;
import com.google.crypto.tink.shaded.protobuf.AbstractC0289s;
import com.google.crypto.tink.shaded.protobuf.AbstractC0294x;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0146j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2495c;
    public final Object e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2493a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2496d = 0;

    public C0146j(Z0.d dVar) {
        Charset charset = AbstractC0159x.f2538a;
        this.e = dVar;
        dVar.f2044b = this;
    }

    public static void R(int i3) throws com.google.crypto.tink.shaded.protobuf.C {
        if ((i3 & 3) != 0) {
            throw com.google.crypto.tink.shaded.protobuf.C.f();
        }
    }

    public static void S(int i3) throws com.google.crypto.tink.shaded.protobuf.C {
        if ((i3 & 7) != 0) {
            throw com.google.crypto.tink.shaded.protobuf.C.f();
        }
    }

    public void A(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 2) {
            int iD = dVar.D();
            if ((iD & 3) != 0) {
                throw new C0161z("Failed to parse the message.");
            }
            int iF = dVar.f() + iD;
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(dVar.w()));
            } while (dVar.f() < iF);
            return;
        }
        if (i3 != 5) {
            throw C0161z.b();
        }
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(dVar.w()));
            if (dVar.g()) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == this.f2494b);
        this.f2496d = iC;
    }

    public void B(List list) throws com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof AbstractC0294x;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 2) {
                int iD = dVar.D();
                R(iD);
                int iF = dVar.f() + iD;
                do {
                    list.add(Integer.valueOf(dVar.w()));
                } while (dVar.f() < iF);
                return;
            }
            if (i3 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            do {
                list.add(Integer.valueOf(dVar.w()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        AbstractC0294x abstractC0294x = (AbstractC0294x) list;
        int i4 = this.f2494b & 7;
        if (i4 == 2) {
            int iD2 = dVar.D();
            R(iD2);
            int iF2 = dVar.f() + iD2;
            do {
                abstractC0294x.i(dVar.w());
            } while (dVar.f() < iF2);
            return;
        }
        if (i4 != 5) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        do {
            abstractC0294x.i(dVar.w());
            if (dVar.g()) {
                return;
            } else {
                iC2 = dVar.C();
            }
        } while (iC2 == this.f2494b);
        this.f2496d = iC2;
    }

    public void C(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 1) {
            do {
                ((T) interfaceC0158w).add(Long.valueOf(dVar.x()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iD = dVar.D();
        if ((iD & 7) != 0) {
            throw new C0161z("Failed to parse the message.");
        }
        int iF = dVar.f() + iD;
        do {
            ((T) interfaceC0158w).add(Long.valueOf(dVar.x()));
        } while (dVar.f() < iF);
    }

    public void D(List list) throws com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof com.google.crypto.tink.shaded.protobuf.J;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(dVar.x()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iD = dVar.D();
            S(iD);
            int iF = dVar.f() + iD;
            do {
                list.add(Long.valueOf(dVar.x()));
            } while (dVar.f() < iF);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.J j3 = (com.google.crypto.tink.shaded.protobuf.J) list;
        int i4 = this.f2494b & 7;
        if (i4 == 1) {
            do {
                j3.i(dVar.x());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iD2 = dVar.D();
        S(iD2);
        int iF2 = dVar.f() + iD2;
        do {
            j3.i(dVar.x());
        } while (dVar.f() < iF2);
    }

    public void E(InterfaceC0158w interfaceC0158w) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 0) {
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(dVar.y()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iF = dVar.f() + dVar.D();
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(dVar.y()));
        } while (dVar.f() < iF);
        O(iF);
    }

    public void F(List list) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof AbstractC0294x;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(dVar.y()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iF = dVar.f() + dVar.D();
            do {
                list.add(Integer.valueOf(dVar.y()));
            } while (dVar.f() < iF);
            O(iF);
            return;
        }
        AbstractC0294x abstractC0294x = (AbstractC0294x) list;
        int i4 = this.f2494b & 7;
        if (i4 == 0) {
            do {
                abstractC0294x.i(dVar.y());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iF2 = dVar.f() + dVar.D();
        do {
            abstractC0294x.i(dVar.y());
        } while (dVar.f() < iF2);
        O(iF2);
    }

    public void G(InterfaceC0158w interfaceC0158w) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 0) {
            do {
                ((T) interfaceC0158w).add(Long.valueOf(dVar.z()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iF = dVar.f() + dVar.D();
        do {
            ((T) interfaceC0158w).add(Long.valueOf(dVar.z()));
        } while (dVar.f() < iF);
        O(iF);
    }

    public void H(List list) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof com.google.crypto.tink.shaded.protobuf.J;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(dVar.z()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iF = dVar.f() + dVar.D();
            do {
                list.add(Long.valueOf(dVar.z()));
            } while (dVar.f() < iF);
            O(iF);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.J j3 = (com.google.crypto.tink.shaded.protobuf.J) list;
        int i4 = this.f2494b & 7;
        if (i4 == 0) {
            do {
                j3.i(dVar.z());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iF2 = dVar.f() + dVar.D();
        do {
            j3.i(dVar.z());
        } while (dVar.f() < iF2);
        O(iF2);
    }

    public void I(InterfaceC0158w interfaceC0158w, boolean z3) throws C0160y, com.google.crypto.tink.shaded.protobuf.B {
        String strA;
        int iC;
        if ((this.f2494b & 7) != 2) {
            throw C0161z.b();
        }
        do {
            Z0.d dVar = (Z0.d) this.e;
            if (z3) {
                P(2);
                strA = dVar.B();
            } else {
                P(2);
                strA = dVar.A();
            }
            ((T) interfaceC0158w).add(strA);
            if (dVar.g()) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == this.f2494b);
        this.f2496d = iC;
    }

    public void J(List list, boolean z3) throws C0160y, com.google.crypto.tink.shaded.protobuf.B {
        String strA;
        int iC;
        int iC2;
        if ((this.f2494b & 7) != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        boolean z4 = list instanceof com.google.crypto.tink.shaded.protobuf.F;
        Z0.d dVar = (Z0.d) this.e;
        if (z4 && !z3) {
            com.google.crypto.tink.shaded.protobuf.F f2 = (com.google.crypto.tink.shaded.protobuf.F) list;
            do {
                f2.f(i());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        do {
            if (z3) {
                P(2);
                strA = dVar.B();
            } else {
                P(2);
                strA = dVar.A();
            }
            list.add(strA);
            if (dVar.g()) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == this.f2494b);
        this.f2496d = iC;
    }

    public void K(InterfaceC0158w interfaceC0158w) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 0) {
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(dVar.D()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iF = dVar.f() + dVar.D();
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(dVar.D()));
        } while (dVar.f() < iF);
        O(iF);
    }

    public void L(List list) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof AbstractC0294x;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(dVar.D()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iF = dVar.f() + dVar.D();
            do {
                list.add(Integer.valueOf(dVar.D()));
            } while (dVar.f() < iF);
            O(iF);
            return;
        }
        AbstractC0294x abstractC0294x = (AbstractC0294x) list;
        int i4 = this.f2494b & 7;
        if (i4 == 0) {
            do {
                abstractC0294x.i(dVar.D());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iF2 = dVar.f() + dVar.D();
        do {
            abstractC0294x.i(dVar.D());
        } while (dVar.f() < iF2);
        O(iF2);
    }

    public void M(InterfaceC0158w interfaceC0158w) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 0) {
            do {
                ((T) interfaceC0158w).add(Long.valueOf(dVar.E()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iF = dVar.f() + dVar.D();
        do {
            ((T) interfaceC0158w).add(Long.valueOf(dVar.E()));
        } while (dVar.f() < iF);
        O(iF);
    }

    public void N(List list) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof com.google.crypto.tink.shaded.protobuf.J;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(dVar.E()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iF = dVar.f() + dVar.D();
            do {
                list.add(Long.valueOf(dVar.E()));
            } while (dVar.f() < iF);
            O(iF);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.J j3 = (com.google.crypto.tink.shaded.protobuf.J) list;
        int i4 = this.f2494b & 7;
        if (i4 == 0) {
            do {
                j3.i(dVar.E());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iF2 = dVar.f() + dVar.D();
        do {
            j3.i(dVar.E());
        } while (dVar.f() < iF2);
        O(iF2);
    }

    public final void O(int i3) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        switch (this.f2493a) {
            case 0:
                if (((Z0.d) this.e).f() != i3) {
                    throw C0161z.e();
                }
                return;
            default:
                if (((Z0.d) this.e).f() != i3) {
                    throw com.google.crypto.tink.shaded.protobuf.C.g();
                }
                return;
        }
    }

    public final void P(int i3) throws C0160y, com.google.crypto.tink.shaded.protobuf.B {
        switch (this.f2493a) {
            case 0:
                if ((this.f2494b & 7) != i3) {
                    throw C0161z.b();
                }
                return;
            default:
                if ((this.f2494b & 7) != i3) {
                    throw com.google.crypto.tink.shaded.protobuf.C.c();
                }
                return;
        }
    }

    public boolean Q() {
        int i3;
        Z0.d dVar = (Z0.d) this.e;
        if (dVar.g() || (i3 = this.f2494b) == this.f2495c) {
            return false;
        }
        return dVar.F(i3);
    }

    public final int a() {
        switch (this.f2493a) {
            case 0:
                int i3 = this.f2496d;
                if (i3 != 0) {
                    this.f2494b = i3;
                    this.f2496d = 0;
                } else {
                    this.f2494b = ((Z0.d) this.e).C();
                }
                int i4 = this.f2494b;
                if (i4 == 0 || i4 == this.f2495c) {
                    return Integer.MAX_VALUE;
                }
                return i4 >>> 3;
            default:
                int i5 = this.f2496d;
                if (i5 != 0) {
                    this.f2494b = i5;
                    this.f2496d = 0;
                } else {
                    this.f2494b = ((Z0.d) this.e).C();
                }
                int i6 = this.f2494b;
                if (i6 == 0 || i6 == this.f2495c) {
                    return Integer.MAX_VALUE;
                }
                return i6 >>> 3;
        }
    }

    public void b(Object obj, V v3, C0150n c0150n) {
        int i3 = this.f2495c;
        this.f2495c = ((this.f2494b >>> 3) << 3) | 4;
        try {
            v3.e(obj, this, c0150n);
            if (this.f2494b == this.f2495c) {
            } else {
                throw new C0161z("Failed to parse the message.");
            }
        } finally {
            this.f2495c = i3;
        }
    }

    public void c(Object obj, com.google.crypto.tink.shaded.protobuf.c0 c0Var, C0286o c0286o) {
        int i3 = this.f2495c;
        this.f2495c = ((this.f2494b >>> 3) << 3) | 4;
        try {
            c0Var.j(obj, this, c0286o);
            if (this.f2494b == this.f2495c) {
            } else {
                throw com.google.crypto.tink.shaded.protobuf.C.f();
            }
        } finally {
            this.f2495c = i3;
        }
    }

    public void d(Object obj, V v3, C0150n c0150n) throws C0161z {
        Z0.d dVar = (Z0.d) this.e;
        int iD = dVar.D();
        if (dVar.f2043a >= 100) {
            throw new C0161z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iL = dVar.l(iD);
        dVar.f2043a++;
        v3.e(obj, this, c0150n);
        dVar.b(0);
        dVar.f2043a--;
        dVar.j(iL);
    }

    public void e(Object obj, com.google.crypto.tink.shaded.protobuf.c0 c0Var, C0286o c0286o) throws com.google.crypto.tink.shaded.protobuf.C {
        Z0.d dVar = (Z0.d) this.e;
        int iD = dVar.D();
        if (dVar.f2043a >= 100) {
            throw new com.google.crypto.tink.shaded.protobuf.C("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iL = dVar.l(iD);
        dVar.f2043a++;
        c0Var.j(obj, this, c0286o);
        dVar.b(0);
        dVar.f2043a--;
        dVar.j(iL);
    }

    public void f(InterfaceC0158w interfaceC0158w) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 0) {
            do {
                ((T) interfaceC0158w).add(Boolean.valueOf(dVar.m()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iF = dVar.f() + dVar.D();
        do {
            ((T) interfaceC0158w).add(Boolean.valueOf(dVar.m()));
        } while (dVar.f() < iF);
        O(iF);
    }

    public void g(List list) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof AbstractC0276e;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 0) {
                do {
                    list.add(Boolean.valueOf(dVar.m()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iF = dVar.f() + dVar.D();
            do {
                list.add(Boolean.valueOf(dVar.m()));
            } while (dVar.f() < iF);
            O(iF);
            return;
        }
        AbstractC0276e abstractC0276e = (AbstractC0276e) list;
        int i4 = this.f2494b & 7;
        if (i4 == 0) {
            do {
                abstractC0276e.i(dVar.m());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iF2 = dVar.f() + dVar.D();
        do {
            abstractC0276e.i(dVar.m());
        } while (dVar.f() < iF2);
        O(iF2);
    }

    public C0143g h() throws C0160y, com.google.crypto.tink.shaded.protobuf.B {
        P(2);
        return ((Z0.d) this.e).n();
    }

    public AbstractC0280i i() throws C0160y, com.google.crypto.tink.shaded.protobuf.B {
        P(2);
        return ((Z0.d) this.e).o();
    }

    public void j(InterfaceC0158w interfaceC0158w) throws C0160y {
        int iC;
        if ((this.f2494b & 7) != 2) {
            throw C0161z.b();
        }
        do {
            ((T) interfaceC0158w).add(h());
            Z0.d dVar = (Z0.d) this.e;
            if (dVar.g()) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == this.f2494b);
        this.f2496d = iC;
    }

    public void k(List list) throws com.google.crypto.tink.shaded.protobuf.B {
        int iC;
        if ((this.f2494b & 7) != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        do {
            list.add(i());
            Z0.d dVar = (Z0.d) this.e;
            if (dVar.g()) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == this.f2494b);
        this.f2496d = iC;
    }

    public void l(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 1) {
            do {
                ((T) interfaceC0158w).add(Double.valueOf(dVar.p()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iD = dVar.D();
        if ((iD & 7) != 0) {
            throw new C0161z("Failed to parse the message.");
        }
        int iF = dVar.f() + iD;
        do {
            ((T) interfaceC0158w).add(Double.valueOf(dVar.p()));
        } while (dVar.f() < iF);
    }

    public void m(List list) throws com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof AbstractC0284m;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 1) {
                do {
                    list.add(Double.valueOf(dVar.p()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iD = dVar.D();
            S(iD);
            int iF = dVar.f() + iD;
            do {
                list.add(Double.valueOf(dVar.p()));
            } while (dVar.f() < iF);
            return;
        }
        AbstractC0284m abstractC0284m = (AbstractC0284m) list;
        int i4 = this.f2494b & 7;
        if (i4 == 1) {
            do {
                abstractC0284m.i(dVar.p());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iD2 = dVar.D();
        S(iD2);
        int iF2 = dVar.f() + iD2;
        do {
            abstractC0284m.i(dVar.p());
        } while (dVar.f() < iF2);
    }

    public void n(InterfaceC0158w interfaceC0158w) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 0) {
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(dVar.q()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iF = dVar.f() + dVar.D();
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(dVar.q()));
        } while (dVar.f() < iF);
        O(iF);
    }

    public void o(List list) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof AbstractC0294x;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(dVar.q()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iF = dVar.f() + dVar.D();
            do {
                list.add(Integer.valueOf(dVar.q()));
            } while (dVar.f() < iF);
            O(iF);
            return;
        }
        AbstractC0294x abstractC0294x = (AbstractC0294x) list;
        int i4 = this.f2494b & 7;
        if (i4 == 0) {
            do {
                abstractC0294x.i(dVar.q());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iF2 = dVar.f() + dVar.D();
        do {
            abstractC0294x.i(dVar.q());
        } while (dVar.f() < iF2);
        O(iF2);
    }

    public Object p(q0 q0Var, Class cls, C0150n c0150n) throws C0161z, com.google.crypto.tink.shaded.protobuf.B {
        int iOrdinal = q0Var.ordinal();
        Z0.d dVar = (Z0.d) this.e;
        switch (iOrdinal) {
            case 0:
                P(1);
                return Double.valueOf(dVar.p());
            case 1:
                P(5);
                return Float.valueOf(dVar.t());
            case 2:
                P(0);
                return Long.valueOf(dVar.v());
            case 3:
                P(0);
                return Long.valueOf(dVar.E());
            case 4:
                P(0);
                return Integer.valueOf(dVar.u());
            case 5:
                P(1);
                return Long.valueOf(dVar.s());
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                P(5);
                return Integer.valueOf(dVar.r());
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                P(0);
                return Boolean.valueOf(dVar.m());
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                P(2);
                return dVar.B();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                P(2);
                V vA = S.f2426c.a(cls);
                AbstractC0157v abstractC0157vC = vA.c();
                d(abstractC0157vC, vA, c0150n);
                vA.d(abstractC0157vC);
                return abstractC0157vC;
            case 11:
                return h();
            case 12:
                P(0);
                return Integer.valueOf(dVar.D());
            case 13:
                P(0);
                return Integer.valueOf(dVar.q());
            case 14:
                P(5);
                return Integer.valueOf(dVar.w());
            case 15:
                P(1);
                return Long.valueOf(dVar.x());
            case 16:
                P(0);
                return Integer.valueOf(dVar.y());
            case 17:
                P(0);
                return Long.valueOf(dVar.z());
        }
    }

    public void q(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 2) {
            int iD = dVar.D();
            if ((iD & 3) != 0) {
                throw new C0161z("Failed to parse the message.");
            }
            int iF = dVar.f() + iD;
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(dVar.r()));
            } while (dVar.f() < iF);
            return;
        }
        if (i3 != 5) {
            throw C0161z.b();
        }
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(dVar.r()));
            if (dVar.g()) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == this.f2494b);
        this.f2496d = iC;
    }

    public void r(List list) throws com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof AbstractC0294x;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 2) {
                int iD = dVar.D();
                R(iD);
                int iF = dVar.f() + iD;
                do {
                    list.add(Integer.valueOf(dVar.r()));
                } while (dVar.f() < iF);
                return;
            }
            if (i3 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            do {
                list.add(Integer.valueOf(dVar.r()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        AbstractC0294x abstractC0294x = (AbstractC0294x) list;
        int i4 = this.f2494b & 7;
        if (i4 == 2) {
            int iD2 = dVar.D();
            R(iD2);
            int iF2 = dVar.f() + iD2;
            do {
                abstractC0294x.i(dVar.r());
            } while (dVar.f() < iF2);
            return;
        }
        if (i4 != 5) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        do {
            abstractC0294x.i(dVar.r());
            if (dVar.g()) {
                return;
            } else {
                iC2 = dVar.C();
            }
        } while (iC2 == this.f2494b);
        this.f2496d = iC2;
    }

    public void s(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 1) {
            do {
                ((T) interfaceC0158w).add(Long.valueOf(dVar.s()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iD = dVar.D();
        if ((iD & 7) != 0) {
            throw new C0161z("Failed to parse the message.");
        }
        int iF = dVar.f() + iD;
        do {
            ((T) interfaceC0158w).add(Long.valueOf(dVar.s()));
        } while (dVar.f() < iF);
    }

    public void t(List list) throws com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof com.google.crypto.tink.shaded.protobuf.J;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(dVar.s()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iD = dVar.D();
            S(iD);
            int iF = dVar.f() + iD;
            do {
                list.add(Long.valueOf(dVar.s()));
            } while (dVar.f() < iF);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.J j3 = (com.google.crypto.tink.shaded.protobuf.J) list;
        int i4 = this.f2494b & 7;
        if (i4 == 1) {
            do {
                j3.i(dVar.s());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iD2 = dVar.D();
        S(iD2);
        int iF2 = dVar.f() + iD2;
        do {
            j3.i(dVar.s());
        } while (dVar.f() < iF2);
    }

    public void u(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 2) {
            int iD = dVar.D();
            if ((iD & 3) != 0) {
                throw new C0161z("Failed to parse the message.");
            }
            int iF = dVar.f() + iD;
            do {
                ((T) interfaceC0158w).add(Float.valueOf(dVar.t()));
            } while (dVar.f() < iF);
            return;
        }
        if (i3 != 5) {
            throw C0161z.b();
        }
        do {
            ((T) interfaceC0158w).add(Float.valueOf(dVar.t()));
            if (dVar.g()) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == this.f2494b);
        this.f2496d = iC;
    }

    public void v(List list) throws com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof AbstractC0289s;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 2) {
                int iD = dVar.D();
                R(iD);
                int iF = dVar.f() + iD;
                do {
                    list.add(Float.valueOf(dVar.t()));
                } while (dVar.f() < iF);
                return;
            }
            if (i3 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            do {
                list.add(Float.valueOf(dVar.t()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        AbstractC0289s abstractC0289s = (AbstractC0289s) list;
        int i4 = this.f2494b & 7;
        if (i4 == 2) {
            int iD2 = dVar.D();
            R(iD2);
            int iF2 = dVar.f() + iD2;
            do {
                abstractC0289s.i(dVar.t());
            } while (dVar.f() < iF2);
            return;
        }
        if (i4 != 5) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        do {
            abstractC0289s.i(dVar.t());
            if (dVar.g()) {
                return;
            } else {
                iC2 = dVar.C();
            }
        } while (iC2 == this.f2494b);
        this.f2496d = iC2;
    }

    public void w(InterfaceC0158w interfaceC0158w) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 0) {
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(dVar.u()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iF = dVar.f() + dVar.D();
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(dVar.u()));
        } while (dVar.f() < iF);
        O(iF);
    }

    public void x(List list) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof AbstractC0294x;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(dVar.u()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iF = dVar.f() + dVar.D();
            do {
                list.add(Integer.valueOf(dVar.u()));
            } while (dVar.f() < iF);
            O(iF);
            return;
        }
        AbstractC0294x abstractC0294x = (AbstractC0294x) list;
        int i4 = this.f2494b & 7;
        if (i4 == 0) {
            do {
                abstractC0294x.i(dVar.u());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iF2 = dVar.f() + dVar.D();
        do {
            abstractC0294x.i(dVar.u());
        } while (dVar.f() < iF2);
        O(iF2);
    }

    public void y(InterfaceC0158w interfaceC0158w) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int i3 = this.f2494b & 7;
        Z0.d dVar = (Z0.d) this.e;
        if (i3 == 0) {
            do {
                ((T) interfaceC0158w).add(Long.valueOf(dVar.v()));
                if (dVar.g()) {
                    return;
                } else {
                    iC = dVar.C();
                }
            } while (iC == this.f2494b);
            this.f2496d = iC;
            return;
        }
        if (i3 != 2) {
            throw C0161z.b();
        }
        int iF = dVar.f() + dVar.D();
        do {
            ((T) interfaceC0158w).add(Long.valueOf(dVar.v()));
        } while (dVar.f() < iF);
        O(iF);
    }

    public void z(List list) throws C0161z, com.google.crypto.tink.shaded.protobuf.C {
        int iC;
        int iC2;
        boolean z3 = list instanceof com.google.crypto.tink.shaded.protobuf.J;
        Z0.d dVar = (Z0.d) this.e;
        if (!z3) {
            int i3 = this.f2494b & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(dVar.v()));
                    if (dVar.g()) {
                        return;
                    } else {
                        iC = dVar.C();
                    }
                } while (iC == this.f2494b);
                this.f2496d = iC;
                return;
            }
            if (i3 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.C.c();
            }
            int iF = dVar.f() + dVar.D();
            do {
                list.add(Long.valueOf(dVar.v()));
            } while (dVar.f() < iF);
            O(iF);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.J j3 = (com.google.crypto.tink.shaded.protobuf.J) list;
        int i4 = this.f2494b & 7;
        if (i4 == 0) {
            do {
                j3.i(dVar.v());
                if (dVar.g()) {
                    return;
                } else {
                    iC2 = dVar.C();
                }
            } while (iC2 == this.f2494b);
            this.f2496d = iC2;
            return;
        }
        if (i4 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.C.c();
        }
        int iF2 = dVar.f() + dVar.D();
        do {
            j3.i(dVar.v());
        } while (dVar.f() < iF2);
        O(iF2);
    }

    public C0146j(Z0.d dVar, byte b3) {
        com.google.crypto.tink.shaded.protobuf.A.a(dVar, "input");
        this.e = dVar;
        dVar.f2044b = this;
    }
}
