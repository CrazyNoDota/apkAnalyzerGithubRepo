package p070S2;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p046M0.AbstractC0511a;
import p067R2.C0680a;
import p067R2.C0681b;
import p067R2.C0691l;

/* JADX INFO: renamed from: S2.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0714b {

    /* JADX INFO: renamed from: a */
    public static final C0681b f1736a;

    /* JADX INFO: renamed from: b */
    public static final C0681b f1737b;

    /* JADX INFO: renamed from: c */
    public static final C0681b f1738c;

    /* JADX INFO: renamed from: d */
    public static final C0681b f1739d;

    /* JADX INFO: renamed from: e */
    public static final C0681b f1740e;

    static {
        C0681b c0681b = C0681b.f1636i;
        f1736a = AbstractC0511a.m1030n("/");
        f1737b = AbstractC0511a.m1030n("\\");
        f1738c = AbstractC0511a.m1030n("/\\");
        f1739d = AbstractC0511a.m1030n(".");
        f1740e = AbstractC0511a.m1030n("..");
    }

    /* JADX INFO: renamed from: a */
    public static final int m1338a(C0691l c0691l) {
        if (c0691l.f1662f.mo1279b() == 0) {
            return -1;
        }
        C0681b c0681b = c0691l.f1662f;
        if (c0681b.mo1283g(0) != 47) {
            if (c0681b.mo1283g(0) != 92) {
                if (c0681b.mo1279b() <= 2 || c0681b.mo1283g(1) != 58 || c0681b.mo1283g(2) != 92) {
                    return -1;
                }
                char cMo1283g = (char) c0681b.mo1283g(0);
                return (('a' > cMo1283g || cMo1283g >= '{') && ('A' > cMo1283g || cMo1283g >= '[')) ? -1 : 3;
            }
            if (c0681b.mo1279b() > 2 && c0681b.mo1283g(1) == 92) {
                C0681b c0681b2 = f1737b;
                AbstractC0011i.m26e(c0681b2, "other");
                int iMo1281d = c0681b.mo1281d(c0681b2.f1637f, 2);
                return iMo1281d == -1 ? c0681b.mo1279b() : iMo1281d;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public static final C0691l m1339b(C0691l c0691l, C0691l c0691l2, boolean z3) {
        AbstractC0011i.m26e(c0691l, "<this>");
        AbstractC0011i.m26e(c0691l2, "child");
        if (m1338a(c0691l2) != -1 || c0691l2.m1308g() != null) {
            return c0691l2;
        }
        C0681b c0681bM1340c = m1340c(c0691l);
        if (c0681bM1340c == null && (c0681bM1340c = m1340c(c0691l2)) == null) {
            c0681bM1340c = m1343f(C0691l.f1661g);
        }
        C0680a c0680a = new C0680a();
        c0680a.m1271m(c0691l.f1662f);
        if (c0680a.f1635g > 0) {
            c0680a.m1271m(c0681bM1340c);
        }
        c0680a.m1271m(c0691l2.f1662f);
        return m1341d(c0680a, z3);
    }

    /* JADX INFO: renamed from: c */
    public static final C0681b m1340c(C0691l c0691l) {
        C0681b c0681b = c0691l.f1662f;
        C0681b c0681b2 = f1736a;
        if (C0681b.m1275e(c0681b, c0681b2) != -1) {
            return c0681b2;
        }
        C0681b c0681b3 = f1737b;
        if (C0681b.m1275e(c0691l.f1662f, c0681b3) != -1) {
            return c0681b3;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final C0691l m1341d(C0680a c0680a, boolean z3) throws EOFException {
        C0681b c0681b;
        C0681b c0681b2;
        char cM1259a;
        C0681b c0681bM1265g;
        C0680a c0680a2 = new C0680a();
        C0681b c0681bM1342e = null;
        int i3 = 0;
        while (true) {
            if (!c0680a.m1261c(f1736a)) {
                c0681b = f1737b;
                if (!c0680a.m1261c(c0681b)) {
                    break;
                }
            }
            byte bM1262d = c0680a.m1262d();
            if (c0681bM1342e == null) {
                c0681bM1342e = m1342e(bM1262d);
            }
            i3++;
        }
        boolean z4 = i3 >= 2 && AbstractC0011i.m22a(c0681bM1342e, c0681b);
        C0681b c0681b3 = f1738c;
        if (z4) {
            AbstractC0011i.m23b(c0681bM1342e);
            c0680a2.m1271m(c0681bM1342e);
            c0680a2.m1271m(c0681bM1342e);
        } else if (i3 > 0) {
            AbstractC0011i.m23b(c0681bM1342e);
            c0680a2.m1271m(c0681bM1342e);
        } else {
            long jM1260b = c0680a.m1260b(c0681b3);
            if (c0681bM1342e == null) {
                c0681bM1342e = jM1260b == -1 ? m1343f(C0691l.f1661g) : m1342e(c0680a.m1259a(jM1260b));
            }
            if (AbstractC0011i.m22a(c0681bM1342e, c0681b)) {
                c0681b2 = c0681bM1342e;
                if (c0680a.f1635g >= 2 && c0680a.m1259a(1L) == 58 && (('a' <= (cM1259a = (char) c0680a.m1259a(0L)) && cM1259a < '{') || ('A' <= cM1259a && cM1259a < '['))) {
                    if (jM1260b == 2) {
                        c0680a2.m1270l(c0680a, 3L);
                    } else {
                        c0680a2.m1270l(c0680a, 2L);
                    }
                }
            } else {
                c0681b2 = c0681bM1342e;
            }
            c0681bM1342e = c0681b2;
        }
        boolean z5 = c0680a2.f1635g > 0;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean z6 = c0680a.f1635g == 0;
            C0681b c0681b4 = f1739d;
            if (z6) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (i4 > 0) {
                        c0680a2.m1271m(c0681bM1342e);
                    }
                    c0680a2.m1271m((C0681b) arrayList.get(i4));
                }
                if (c0680a2.f1635g == 0) {
                    c0680a2.m1271m(c0681b4);
                }
                return new C0691l(c0680a2.m1265g(c0680a2.f1635g));
            }
            long jM1260b2 = c0680a.m1260b(c0681b3);
            if (jM1260b2 == -1) {
                c0681bM1265g = c0680a.m1265g(c0680a.f1635g);
            } else {
                c0681bM1265g = c0680a.m1265g(jM1260b2);
                c0680a.m1262d();
            }
            C0681b c0681b5 = f1740e;
            if (AbstractC0011i.m22a(c0681bM1265g, c0681b5)) {
                if (!z5 || !arrayList.isEmpty()) {
                    if (z3) {
                        if (!z5) {
                            if (!arrayList.isEmpty()) {
                                if (arrayList.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                if (AbstractC0011i.m22a(arrayList.get(arrayList.size() - 1), c0681b5)) {
                                }
                            }
                            arrayList.add(c0681bM1265g);
                        }
                        if ((!z4 || arrayList.size() != 1) && !arrayList.isEmpty()) {
                            arrayList.remove(arrayList.size() - 1);
                        }
                    } else {
                        arrayList.add(c0681bM1265g);
                    }
                }
            } else if (!AbstractC0011i.m22a(c0681bM1265g, c0681b4) && !AbstractC0011i.m22a(c0681bM1265g, C0681b.f1636i)) {
                arrayList.add(c0681bM1265g);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final C0681b m1342e(byte b3) {
        if (b3 == 47) {
            return f1736a;
        }
        if (b3 == 92) {
            return f1737b;
        }
        throw new IllegalArgumentException(AbstractC0010h.m15j("not a directory separator: ", b3));
    }

    /* JADX INFO: renamed from: f */
    public static final C0681b m1343f(String str) {
        if (AbstractC0011i.m22a(str, "/")) {
            return f1736a;
        }
        if (AbstractC0011i.m22a(str, "\\")) {
            return f1737b;
        }
        throw new IllegalArgumentException(AbstractC0010h.m17l("not a directory separator: ", str));
    }
}
