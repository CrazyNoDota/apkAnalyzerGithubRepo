package androidx.datastore.preferences.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC1234A;
import com.google.crypto.tink.shaded.protobuf.AbstractC1243J;
import com.google.crypto.tink.shaded.protobuf.AbstractC1267e;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1283m;
import com.google.crypto.tink.shaded.protobuf.AbstractC1295s;
import com.google.crypto.tink.shaded.protobuf.AbstractC1300x;
import com.google.crypto.tink.shaded.protobuf.C1235B;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1239F;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0;
import java.nio.charset.Charset;
import java.util.List;
import p045M.C0510k;
import p090Z0.AbstractC0870d;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0936j {

    /* JADX INFO: renamed from: b */
    public int f2617b;

    /* JADX INFO: renamed from: c */
    public int f2618c;

    /* JADX INFO: renamed from: e */
    public final Object f2620e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2616a = 0;

    /* JADX INFO: renamed from: d */
    public int f2619d = 0;

    public C0936j(AbstractC0870d abstractC0870d) {
        Charset charset = AbstractC0959x.f2663a;
        this.f2620e = abstractC0870d;
        abstractC0870d.f2143b = this;
    }

    /* JADX INFO: renamed from: R */
    public static void m1999R(int i3) throws C1236C {
        if ((i3 & 3) != 0) {
            throw C1236C.m2637f();
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m2000S(int i3) throws C1236C {
        if ((i3 & 7) != 0) {
            throw C1236C.m2637f();
        }
    }

    /* JADX INFO: renamed from: A */
    public void m2001A(InterfaceC0958w interfaceC0958w) throws C0961z {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 2) {
            int iMo1579D = abstractC0870d.mo1579D();
            if ((iMo1579D & 3) != 0) {
                throw new C0961z("Failed to parse the message.");
            }
            int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
            do {
                ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1600w()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            return;
        }
        if (i3 != 5) {
            throw C0961z.m2111b();
        }
        do {
            ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1600w()));
            if (abstractC0870d.mo1586g()) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == this.f2617b);
        this.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: B */
    public void m2002B(List list) throws C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1300x;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 2) {
                int iMo1579D = abstractC0870d.mo1579D();
                m1999R(iMo1579D);
                int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
                do {
                    list.add(Integer.valueOf(abstractC0870d.mo1600w()));
                } while (abstractC0870d.mo1585f() < iMo1585f);
                return;
            }
            if (i3 != 5) {
                throw C1236C.m2634c();
            }
            do {
                list.add(Integer.valueOf(abstractC0870d.mo1600w()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        AbstractC1300x abstractC1300x = (AbstractC1300x) list;
        int i4 = this.f2617b & 7;
        if (i4 == 2) {
            int iMo1579D2 = abstractC0870d.mo1579D();
            m1999R(iMo1579D2);
            int iMo1585f2 = abstractC0870d.mo1585f() + iMo1579D2;
            do {
                abstractC1300x.m2938i(abstractC0870d.mo1600w());
            } while (abstractC0870d.mo1585f() < iMo1585f2);
            return;
        }
        if (i4 != 5) {
            throw C1236C.m2634c();
        }
        do {
            abstractC1300x.m2938i(abstractC0870d.mo1600w());
            if (abstractC0870d.mo1586g()) {
                return;
            } else {
                iMo1578C2 = abstractC0870d.mo1578C();
            }
        } while (iMo1578C2 == this.f2617b);
        this.f2619d = iMo1578C2;
    }

    /* JADX INFO: renamed from: C */
    public void m2003C(InterfaceC0958w interfaceC0958w) throws C0961z {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 1) {
            do {
                ((C0911T) interfaceC0958w).add(Long.valueOf(abstractC0870d.mo1601x()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1579D = abstractC0870d.mo1579D();
        if ((iMo1579D & 7) != 0) {
            throw new C0961z("Failed to parse the message.");
        }
        int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
        do {
            ((C0911T) interfaceC0958w).add(Long.valueOf(abstractC0870d.mo1601x()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
    }

    /* JADX INFO: renamed from: D */
    public void m2004D(List list) throws C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1243J;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(abstractC0870d.mo1601x()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1579D = abstractC0870d.mo1579D();
            m2000S(iMo1579D);
            int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
            do {
                list.add(Long.valueOf(abstractC0870d.mo1601x()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            return;
        }
        AbstractC1243J abstractC1243J = (AbstractC1243J) list;
        int i4 = this.f2617b & 7;
        if (i4 == 1) {
            do {
                abstractC1243J.m2648i(abstractC0870d.mo1601x());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1579D2 = abstractC0870d.mo1579D();
        m2000S(iMo1579D2);
        int iMo1585f2 = abstractC0870d.mo1585f() + iMo1579D2;
        do {
            abstractC1243J.m2648i(abstractC0870d.mo1601x());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
    }

    /* JADX INFO: renamed from: E */
    public void m2005E(InterfaceC0958w interfaceC0958w) throws C0961z, C1236C {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 0) {
            do {
                ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1602y()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1602y()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
        m2015O(iMo1585f);
    }

    /* JADX INFO: renamed from: F */
    public void m2006F(List list) throws C0961z, C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1300x;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC0870d.mo1602y()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
            do {
                list.add(Integer.valueOf(abstractC0870d.mo1602y()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            m2015O(iMo1585f);
            return;
        }
        AbstractC1300x abstractC1300x = (AbstractC1300x) list;
        int i4 = this.f2617b & 7;
        if (i4 == 0) {
            do {
                abstractC1300x.m2938i(abstractC0870d.mo1602y());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1585f2 = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            abstractC1300x.m2938i(abstractC0870d.mo1602y());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
        m2015O(iMo1585f2);
    }

    /* JADX INFO: renamed from: G */
    public void m2007G(InterfaceC0958w interfaceC0958w) throws C0961z, C1236C {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 0) {
            do {
                ((C0911T) interfaceC0958w).add(Long.valueOf(abstractC0870d.mo1603z()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            ((C0911T) interfaceC0958w).add(Long.valueOf(abstractC0870d.mo1603z()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
        m2015O(iMo1585f);
    }

    /* JADX INFO: renamed from: H */
    public void m2008H(List list) throws C0961z, C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1243J;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(abstractC0870d.mo1603z()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
            do {
                list.add(Long.valueOf(abstractC0870d.mo1603z()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            m2015O(iMo1585f);
            return;
        }
        AbstractC1243J abstractC1243J = (AbstractC1243J) list;
        int i4 = this.f2617b & 7;
        if (i4 == 0) {
            do {
                abstractC1243J.m2648i(abstractC0870d.mo1603z());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1585f2 = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            abstractC1243J.m2648i(abstractC0870d.mo1603z());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
        m2015O(iMo1585f2);
    }

    /* JADX INFO: renamed from: I */
    public void m2009I(InterfaceC0958w interfaceC0958w, boolean z3) throws C0960y, C1235B {
        String strMo1576A;
        int iMo1578C;
        if ((this.f2617b & 7) != 2) {
            throw C0961z.m2111b();
        }
        do {
            AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
            if (z3) {
                m2016P(2);
                strMo1576A = abstractC0870d.mo1577B();
            } else {
                m2016P(2);
                strMo1576A = abstractC0870d.mo1576A();
            }
            ((C0911T) interfaceC0958w).add(strMo1576A);
            if (abstractC0870d.mo1586g()) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == this.f2617b);
        this.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: J */
    public void m2010J(List list, boolean z3) throws C0960y, C1235B {
        String strMo1576A;
        int iMo1578C;
        int iMo1578C2;
        if ((this.f2617b & 7) != 2) {
            throw C1236C.m2634c();
        }
        boolean z4 = list instanceof InterfaceC1239F;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (z4 && !z3) {
            InterfaceC1239F interfaceC1239F = (InterfaceC1239F) list;
            do {
                interfaceC1239F.mo2643f(m2026i());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        do {
            if (z3) {
                m2016P(2);
                strMo1576A = abstractC0870d.mo1577B();
            } else {
                m2016P(2);
                strMo1576A = abstractC0870d.mo1576A();
            }
            list.add(strMo1576A);
            if (abstractC0870d.mo1586g()) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == this.f2617b);
        this.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: K */
    public void m2011K(InterfaceC0958w interfaceC0958w) throws C0961z, C1236C {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 0) {
            do {
                ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1579D()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1579D()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
        m2015O(iMo1585f);
    }

    /* JADX INFO: renamed from: L */
    public void m2012L(List list) throws C0961z, C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1300x;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC0870d.mo1579D()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
            do {
                list.add(Integer.valueOf(abstractC0870d.mo1579D()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            m2015O(iMo1585f);
            return;
        }
        AbstractC1300x abstractC1300x = (AbstractC1300x) list;
        int i4 = this.f2617b & 7;
        if (i4 == 0) {
            do {
                abstractC1300x.m2938i(abstractC0870d.mo1579D());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1585f2 = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            abstractC1300x.m2938i(abstractC0870d.mo1579D());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
        m2015O(iMo1585f2);
    }

    /* JADX INFO: renamed from: M */
    public void m2013M(InterfaceC0958w interfaceC0958w) throws C0961z, C1236C {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 0) {
            do {
                ((C0911T) interfaceC0958w).add(Long.valueOf(abstractC0870d.mo1580E()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            ((C0911T) interfaceC0958w).add(Long.valueOf(abstractC0870d.mo1580E()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
        m2015O(iMo1585f);
    }

    /* JADX INFO: renamed from: N */
    public void m2014N(List list) throws C0961z, C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1243J;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(abstractC0870d.mo1580E()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
            do {
                list.add(Long.valueOf(abstractC0870d.mo1580E()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            m2015O(iMo1585f);
            return;
        }
        AbstractC1243J abstractC1243J = (AbstractC1243J) list;
        int i4 = this.f2617b & 7;
        if (i4 == 0) {
            do {
                abstractC1243J.m2648i(abstractC0870d.mo1580E());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1585f2 = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            abstractC1243J.m2648i(abstractC0870d.mo1580E());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
        m2015O(iMo1585f2);
    }

    /* JADX INFO: renamed from: O */
    public final void m2015O(int i3) throws C0961z, C1236C {
        switch (this.f2616a) {
            case 0:
                if (((AbstractC0870d) this.f2620e).mo1585f() != i3) {
                    throw C0961z.m2114e();
                }
                return;
            default:
                if (((AbstractC0870d) this.f2620e).mo1585f() != i3) {
                    throw C1236C.m2638g();
                }
                return;
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m2016P(int i3) throws C0960y, C1235B {
        switch (this.f2616a) {
            case 0:
                if ((this.f2617b & 7) != i3) {
                    throw C0961z.m2111b();
                }
                return;
            default:
                if ((this.f2617b & 7) != i3) {
                    throw C1236C.m2634c();
                }
                return;
        }
    }

    /* JADX INFO: renamed from: Q */
    public boolean m2017Q() {
        int i3;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (abstractC0870d.mo1586g() || (i3 = this.f2617b) == this.f2618c) {
            return false;
        }
        return abstractC0870d.mo1581F(i3);
    }

    /* JADX INFO: renamed from: a */
    public final int m2018a() {
        switch (this.f2616a) {
            case 0:
                int i3 = this.f2619d;
                if (i3 != 0) {
                    this.f2617b = i3;
                    this.f2619d = 0;
                } else {
                    this.f2617b = ((AbstractC0870d) this.f2620e).mo1578C();
                }
                int i4 = this.f2617b;
                if (i4 == 0 || i4 == this.f2618c) {
                    return Integer.MAX_VALUE;
                }
                return i4 >>> 3;
            default:
                int i5 = this.f2619d;
                if (i5 != 0) {
                    this.f2617b = i5;
                    this.f2619d = 0;
                } else {
                    this.f2617b = ((AbstractC0870d) this.f2620e).mo1578C();
                }
                int i6 = this.f2617b;
                if (i6 == 0 || i6 == this.f2618c) {
                    return Integer.MAX_VALUE;
                }
                return i6 >>> 3;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m2019b(Object obj, InterfaceC0913V interfaceC0913V, C0944n c0944n) {
        int i3 = this.f2618c;
        this.f2618c = ((this.f2617b >>> 3) << 3) | 4;
        try {
            interfaceC0913V.mo1849e(obj, this, c0944n);
            if (this.f2617b == this.f2618c) {
            } else {
                throw new C0961z("Failed to parse the message.");
            }
        } finally {
            this.f2618c = i3;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m2020c(Object obj, InterfaceC1264c0 interfaceC1264c0, C1287o c1287o) {
        int i3 = this.f2618c;
        this.f2618c = ((this.f2617b >>> 3) << 3) | 4;
        try {
            interfaceC1264c0.mo2720j(obj, this, c1287o);
            if (this.f2617b == this.f2618c) {
            } else {
                throw C1236C.m2637f();
            }
        } finally {
            this.f2618c = i3;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m2021d(Object obj, InterfaceC0913V interfaceC0913V, C0944n c0944n) throws C0961z {
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        int iMo1579D = abstractC0870d.mo1579D();
        if (abstractC0870d.f2142a >= 100) {
            throw new C0961z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo1589l = abstractC0870d.mo1589l(iMo1579D);
        abstractC0870d.f2142a++;
        interfaceC0913V.mo1849e(obj, this, c0944n);
        abstractC0870d.mo1584b(0);
        abstractC0870d.f2142a--;
        abstractC0870d.mo1587j(iMo1589l);
    }

    /* JADX INFO: renamed from: e */
    public void m2022e(Object obj, InterfaceC1264c0 interfaceC1264c0, C1287o c1287o) throws C1236C {
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        int iMo1579D = abstractC0870d.mo1579D();
        if (abstractC0870d.f2142a >= 100) {
            throw new C1236C("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iMo1589l = abstractC0870d.mo1589l(iMo1579D);
        abstractC0870d.f2142a++;
        interfaceC1264c0.mo2720j(obj, this, c1287o);
        abstractC0870d.mo1584b(0);
        abstractC0870d.f2142a--;
        abstractC0870d.mo1587j(iMo1589l);
    }

    /* JADX INFO: renamed from: f */
    public void m2023f(InterfaceC0958w interfaceC0958w) throws C0961z, C1236C {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 0) {
            do {
                ((C0911T) interfaceC0958w).add(Boolean.valueOf(abstractC0870d.mo1590m()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            ((C0911T) interfaceC0958w).add(Boolean.valueOf(abstractC0870d.mo1590m()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
        m2015O(iMo1585f);
    }

    /* JADX INFO: renamed from: g */
    public void m2024g(List list) throws C0961z, C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1267e;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC0870d.mo1590m()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
            do {
                list.add(Boolean.valueOf(abstractC0870d.mo1590m()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            m2015O(iMo1585f);
            return;
        }
        AbstractC1267e abstractC1267e = (AbstractC1267e) list;
        int i4 = this.f2617b & 7;
        if (i4 == 0) {
            do {
                abstractC1267e.m2795i(abstractC0870d.mo1590m());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1585f2 = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            abstractC1267e.m2795i(abstractC0870d.mo1590m());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
        m2015O(iMo1585f2);
    }

    /* JADX INFO: renamed from: h */
    public C0930g m2025h() throws C0960y, C1235B {
        m2016P(2);
        return ((AbstractC0870d) this.f2620e).mo1591n();
    }

    /* JADX INFO: renamed from: i */
    public AbstractC1275i m2026i() throws C0960y, C1235B {
        m2016P(2);
        return ((AbstractC0870d) this.f2620e).mo1592o();
    }

    /* JADX INFO: renamed from: j */
    public void m2027j(InterfaceC0958w interfaceC0958w) throws C0960y {
        int iMo1578C;
        if ((this.f2617b & 7) != 2) {
            throw C0961z.m2111b();
        }
        do {
            ((C0911T) interfaceC0958w).add(m2025h());
            AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
            if (abstractC0870d.mo1586g()) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == this.f2617b);
        this.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: k */
    public void m2028k(List list) throws C1235B {
        int iMo1578C;
        if ((this.f2617b & 7) != 2) {
            throw C1236C.m2634c();
        }
        do {
            list.add(m2026i());
            AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
            if (abstractC0870d.mo1586g()) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == this.f2617b);
        this.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: l */
    public void m2029l(InterfaceC0958w interfaceC0958w) throws C0961z {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 1) {
            do {
                ((C0911T) interfaceC0958w).add(Double.valueOf(abstractC0870d.mo1593p()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1579D = abstractC0870d.mo1579D();
        if ((iMo1579D & 7) != 0) {
            throw new C0961z("Failed to parse the message.");
        }
        int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
        do {
            ((C0911T) interfaceC0958w).add(Double.valueOf(abstractC0870d.mo1593p()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
    }

    /* JADX INFO: renamed from: m */
    public void m2030m(List list) throws C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1283m;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 1) {
                do {
                    list.add(Double.valueOf(abstractC0870d.mo1593p()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1579D = abstractC0870d.mo1579D();
            m2000S(iMo1579D);
            int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
            do {
                list.add(Double.valueOf(abstractC0870d.mo1593p()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            return;
        }
        AbstractC1283m abstractC1283m = (AbstractC1283m) list;
        int i4 = this.f2617b & 7;
        if (i4 == 1) {
            do {
                abstractC1283m.m2873i(abstractC0870d.mo1593p());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1579D2 = abstractC0870d.mo1579D();
        m2000S(iMo1579D2);
        int iMo1585f2 = abstractC0870d.mo1585f() + iMo1579D2;
        do {
            abstractC1283m.m2873i(abstractC0870d.mo1593p());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
    }

    /* JADX INFO: renamed from: n */
    public void m2031n(InterfaceC0958w interfaceC0958w) throws C0961z, C1236C {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 0) {
            do {
                ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1594q()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1594q()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
        m2015O(iMo1585f);
    }

    /* JADX INFO: renamed from: o */
    public void m2032o(List list) throws C0961z, C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1300x;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC0870d.mo1594q()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
            do {
                list.add(Integer.valueOf(abstractC0870d.mo1594q()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            m2015O(iMo1585f);
            return;
        }
        AbstractC1300x abstractC1300x = (AbstractC1300x) list;
        int i4 = this.f2617b & 7;
        if (i4 == 0) {
            do {
                abstractC1300x.m2938i(abstractC0870d.mo1594q());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1585f2 = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            abstractC1300x.m2938i(abstractC0870d.mo1594q());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
        m2015O(iMo1585f2);
    }

    /* JADX INFO: renamed from: p */
    public Object m2033p(EnumC0951q0 enumC0951q0, Class cls, C0944n c0944n) throws C0961z, C1235B {
        int iOrdinal = enumC0951q0.ordinal();
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        switch (iOrdinal) {
            case 0:
                m2016P(1);
                return Double.valueOf(abstractC0870d.mo1593p());
            case 1:
                m2016P(5);
                return Float.valueOf(abstractC0870d.mo1597t());
            case 2:
                m2016P(0);
                return Long.valueOf(abstractC0870d.mo1599v());
            case 3:
                m2016P(0);
                return Long.valueOf(abstractC0870d.mo1580E());
            case 4:
                m2016P(0);
                return Integer.valueOf(abstractC0870d.mo1598u());
            case 5:
                m2016P(1);
                return Long.valueOf(abstractC0870d.mo1596s());
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                m2016P(5);
                return Integer.valueOf(abstractC0870d.mo1595r());
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                m2016P(0);
                return Boolean.valueOf(abstractC0870d.mo1590m());
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                m2016P(2);
                return abstractC0870d.mo1577B();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                m2016P(2);
                InterfaceC0913V interfaceC0913VM1867a = C0910S.f2545c.m1867a(cls);
                AbstractC0957v abstractC0957vMo1847c = interfaceC0913VM1867a.mo1847c();
                m2021d(abstractC0957vMo1847c, interfaceC0913VM1867a, c0944n);
                interfaceC0913VM1867a.mo1848d(abstractC0957vMo1847c);
                return abstractC0957vMo1847c;
            case 11:
                return m2025h();
            case 12:
                m2016P(0);
                return Integer.valueOf(abstractC0870d.mo1579D());
            case 13:
                m2016P(0);
                return Integer.valueOf(abstractC0870d.mo1594q());
            case 14:
                m2016P(5);
                return Integer.valueOf(abstractC0870d.mo1600w());
            case 15:
                m2016P(1);
                return Long.valueOf(abstractC0870d.mo1601x());
            case 16:
                m2016P(0);
                return Integer.valueOf(abstractC0870d.mo1602y());
            case 17:
                m2016P(0);
                return Long.valueOf(abstractC0870d.mo1603z());
        }
    }

    /* JADX INFO: renamed from: q */
    public void m2034q(InterfaceC0958w interfaceC0958w) throws C0961z {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 2) {
            int iMo1579D = abstractC0870d.mo1579D();
            if ((iMo1579D & 3) != 0) {
                throw new C0961z("Failed to parse the message.");
            }
            int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
            do {
                ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1595r()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            return;
        }
        if (i3 != 5) {
            throw C0961z.m2111b();
        }
        do {
            ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1595r()));
            if (abstractC0870d.mo1586g()) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == this.f2617b);
        this.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: r */
    public void m2035r(List list) throws C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1300x;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 2) {
                int iMo1579D = abstractC0870d.mo1579D();
                m1999R(iMo1579D);
                int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
                do {
                    list.add(Integer.valueOf(abstractC0870d.mo1595r()));
                } while (abstractC0870d.mo1585f() < iMo1585f);
                return;
            }
            if (i3 != 5) {
                throw C1236C.m2634c();
            }
            do {
                list.add(Integer.valueOf(abstractC0870d.mo1595r()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        AbstractC1300x abstractC1300x = (AbstractC1300x) list;
        int i4 = this.f2617b & 7;
        if (i4 == 2) {
            int iMo1579D2 = abstractC0870d.mo1579D();
            m1999R(iMo1579D2);
            int iMo1585f2 = abstractC0870d.mo1585f() + iMo1579D2;
            do {
                abstractC1300x.m2938i(abstractC0870d.mo1595r());
            } while (abstractC0870d.mo1585f() < iMo1585f2);
            return;
        }
        if (i4 != 5) {
            throw C1236C.m2634c();
        }
        do {
            abstractC1300x.m2938i(abstractC0870d.mo1595r());
            if (abstractC0870d.mo1586g()) {
                return;
            } else {
                iMo1578C2 = abstractC0870d.mo1578C();
            }
        } while (iMo1578C2 == this.f2617b);
        this.f2619d = iMo1578C2;
    }

    /* JADX INFO: renamed from: s */
    public void m2036s(InterfaceC0958w interfaceC0958w) throws C0961z {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 1) {
            do {
                ((C0911T) interfaceC0958w).add(Long.valueOf(abstractC0870d.mo1596s()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1579D = abstractC0870d.mo1579D();
        if ((iMo1579D & 7) != 0) {
            throw new C0961z("Failed to parse the message.");
        }
        int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
        do {
            ((C0911T) interfaceC0958w).add(Long.valueOf(abstractC0870d.mo1596s()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
    }

    /* JADX INFO: renamed from: t */
    public void m2037t(List list) throws C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1243J;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(abstractC0870d.mo1596s()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1579D = abstractC0870d.mo1579D();
            m2000S(iMo1579D);
            int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
            do {
                list.add(Long.valueOf(abstractC0870d.mo1596s()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            return;
        }
        AbstractC1243J abstractC1243J = (AbstractC1243J) list;
        int i4 = this.f2617b & 7;
        if (i4 == 1) {
            do {
                abstractC1243J.m2648i(abstractC0870d.mo1596s());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1579D2 = abstractC0870d.mo1579D();
        m2000S(iMo1579D2);
        int iMo1585f2 = abstractC0870d.mo1585f() + iMo1579D2;
        do {
            abstractC1243J.m2648i(abstractC0870d.mo1596s());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
    }

    /* JADX INFO: renamed from: u */
    public void m2038u(InterfaceC0958w interfaceC0958w) throws C0961z {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 2) {
            int iMo1579D = abstractC0870d.mo1579D();
            if ((iMo1579D & 3) != 0) {
                throw new C0961z("Failed to parse the message.");
            }
            int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
            do {
                ((C0911T) interfaceC0958w).add(Float.valueOf(abstractC0870d.mo1597t()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            return;
        }
        if (i3 != 5) {
            throw C0961z.m2111b();
        }
        do {
            ((C0911T) interfaceC0958w).add(Float.valueOf(abstractC0870d.mo1597t()));
            if (abstractC0870d.mo1586g()) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == this.f2617b);
        this.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: v */
    public void m2039v(List list) throws C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1295s;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 2) {
                int iMo1579D = abstractC0870d.mo1579D();
                m1999R(iMo1579D);
                int iMo1585f = abstractC0870d.mo1585f() + iMo1579D;
                do {
                    list.add(Float.valueOf(abstractC0870d.mo1597t()));
                } while (abstractC0870d.mo1585f() < iMo1585f);
                return;
            }
            if (i3 != 5) {
                throw C1236C.m2634c();
            }
            do {
                list.add(Float.valueOf(abstractC0870d.mo1597t()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        AbstractC1295s abstractC1295s = (AbstractC1295s) list;
        int i4 = this.f2617b & 7;
        if (i4 == 2) {
            int iMo1579D2 = abstractC0870d.mo1579D();
            m1999R(iMo1579D2);
            int iMo1585f2 = abstractC0870d.mo1585f() + iMo1579D2;
            do {
                abstractC1295s.m2914i(abstractC0870d.mo1597t());
            } while (abstractC0870d.mo1585f() < iMo1585f2);
            return;
        }
        if (i4 != 5) {
            throw C1236C.m2634c();
        }
        do {
            abstractC1295s.m2914i(abstractC0870d.mo1597t());
            if (abstractC0870d.mo1586g()) {
                return;
            } else {
                iMo1578C2 = abstractC0870d.mo1578C();
            }
        } while (iMo1578C2 == this.f2617b);
        this.f2619d = iMo1578C2;
    }

    /* JADX INFO: renamed from: w */
    public void m2040w(InterfaceC0958w interfaceC0958w) throws C0961z, C1236C {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 0) {
            do {
                ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1598u()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            ((C0911T) interfaceC0958w).add(Integer.valueOf(abstractC0870d.mo1598u()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
        m2015O(iMo1585f);
    }

    /* JADX INFO: renamed from: x */
    public void m2041x(List list) throws C0961z, C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1300x;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC0870d.mo1598u()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
            do {
                list.add(Integer.valueOf(abstractC0870d.mo1598u()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            m2015O(iMo1585f);
            return;
        }
        AbstractC1300x abstractC1300x = (AbstractC1300x) list;
        int i4 = this.f2617b & 7;
        if (i4 == 0) {
            do {
                abstractC1300x.m2938i(abstractC0870d.mo1598u());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1585f2 = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            abstractC1300x.m2938i(abstractC0870d.mo1598u());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
        m2015O(iMo1585f2);
    }

    /* JADX INFO: renamed from: y */
    public void m2042y(InterfaceC0958w interfaceC0958w) throws C0961z, C1236C {
        int iMo1578C;
        int i3 = this.f2617b & 7;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (i3 == 0) {
            do {
                ((C0911T) interfaceC0958w).add(Long.valueOf(abstractC0870d.mo1599v()));
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C = abstractC0870d.mo1578C();
                }
            } while (iMo1578C == this.f2617b);
            this.f2619d = iMo1578C;
            return;
        }
        if (i3 != 2) {
            throw C0961z.m2111b();
        }
        int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            ((C0911T) interfaceC0958w).add(Long.valueOf(abstractC0870d.mo1599v()));
        } while (abstractC0870d.mo1585f() < iMo1585f);
        m2015O(iMo1585f);
    }

    /* JADX INFO: renamed from: z */
    public void m2043z(List list) throws C0961z, C1236C {
        int iMo1578C;
        int iMo1578C2;
        boolean z3 = list instanceof AbstractC1243J;
        AbstractC0870d abstractC0870d = (AbstractC0870d) this.f2620e;
        if (!z3) {
            int i3 = this.f2617b & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(abstractC0870d.mo1599v()));
                    if (abstractC0870d.mo1586g()) {
                        return;
                    } else {
                        iMo1578C = abstractC0870d.mo1578C();
                    }
                } while (iMo1578C == this.f2617b);
                this.f2619d = iMo1578C;
                return;
            }
            if (i3 != 2) {
                throw C1236C.m2634c();
            }
            int iMo1585f = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
            do {
                list.add(Long.valueOf(abstractC0870d.mo1599v()));
            } while (abstractC0870d.mo1585f() < iMo1585f);
            m2015O(iMo1585f);
            return;
        }
        AbstractC1243J abstractC1243J = (AbstractC1243J) list;
        int i4 = this.f2617b & 7;
        if (i4 == 0) {
            do {
                abstractC1243J.m2648i(abstractC0870d.mo1599v());
                if (abstractC0870d.mo1586g()) {
                    return;
                } else {
                    iMo1578C2 = abstractC0870d.mo1578C();
                }
            } while (iMo1578C2 == this.f2617b);
            this.f2619d = iMo1578C2;
            return;
        }
        if (i4 != 2) {
            throw C1236C.m2634c();
        }
        int iMo1585f2 = abstractC0870d.mo1585f() + abstractC0870d.mo1579D();
        do {
            abstractC1243J.m2648i(abstractC0870d.mo1599v());
        } while (abstractC0870d.mo1585f() < iMo1585f2);
        m2015O(iMo1585f2);
    }

    public C0936j(AbstractC0870d abstractC0870d, byte b3) {
        AbstractC1234A.m2630a(abstractC0870d, "input");
        this.f2620e = abstractC0870d;
        abstractC0870d.f2143b = this;
    }
}
