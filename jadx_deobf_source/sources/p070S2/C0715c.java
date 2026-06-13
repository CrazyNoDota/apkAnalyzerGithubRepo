package p070S2;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import p003A2.AbstractC0011i;
import p013D0.C0136g;
import p024G0.C0214f;
import p049N.C0541d;
import p067R2.AbstractC0685f;
import p067R2.C0680a;
import p067R2.C0681b;
import p067R2.C0684e;
import p067R2.C0691l;
import p150p2.C1944c;
import p150p2.C1947f;

/* JADX INFO: renamed from: S2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0715c extends AbstractC0685f {

    /* JADX INFO: renamed from: c */
    public static final C0691l f1741c;

    /* JADX INFO: renamed from: b */
    public final C1947f f1742b;

    static {
        String str = C0691l.f1661g;
        f1741c = C0214f.m613k("/", false);
    }

    public C0715c(ClassLoader classLoader) {
        this.f1742b = new C1947f(new C0541d(1, classLoader));
    }

    @Override // p067R2.AbstractC0685f
    /* JADX INFO: renamed from: b */
    public final C0684e mo1292b(C0691l c0691l) throws EOFException {
        C0691l c0691lM1341d;
        AbstractC0011i.m26e(c0691l, "path");
        if (!C0136g.m488d(c0691l)) {
            return null;
        }
        C0691l c0691l2 = f1741c;
        c0691l2.getClass();
        AbstractC0011i.m26e(c0691l, "child");
        C0691l c0691lM1339b = AbstractC0714b.m1339b(c0691l2, c0691l, true);
        int iM1338a = AbstractC0714b.m1338a(c0691lM1339b);
        C0681b c0681b = c0691lM1339b.f1662f;
        C0691l c0691l3 = iM1338a == -1 ? null : new C0691l(c0681b.mo1287l(0, iM1338a));
        int iM1338a2 = AbstractC0714b.m1338a(c0691l2);
        C0681b c0681b2 = c0691l2.f1662f;
        if (!AbstractC0011i.m22a(c0691l3, iM1338a2 == -1 ? null : new C0691l(c0681b2.mo1287l(0, iM1338a2)))) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + c0691lM1339b + " and " + c0691l2).toString());
        }
        ArrayList arrayListM1302a = c0691lM1339b.m1302a();
        ArrayList arrayListM1302a2 = c0691l2.m1302a();
        int iMin = Math.min(arrayListM1302a.size(), arrayListM1302a2.size());
        int i3 = 0;
        while (i3 < iMin && AbstractC0011i.m22a(arrayListM1302a.get(i3), arrayListM1302a2.get(i3))) {
            i3++;
        }
        if (i3 == iMin && c0681b.mo1279b() == c0681b2.mo1279b()) {
            String str = C0691l.f1661g;
            c0691lM1341d = C0214f.m613k(".", false);
        } else {
            if (arrayListM1302a2.subList(i3, arrayListM1302a2.size()).indexOf(AbstractC0714b.f1740e) != -1) {
                throw new IllegalArgumentException(("Impossible relative path to resolve: " + c0691lM1339b + " and " + c0691l2).toString());
            }
            C0680a c0680a = new C0680a();
            C0681b c0681bM1340c = AbstractC0714b.m1340c(c0691l2);
            if (c0681bM1340c == null && (c0681bM1340c = AbstractC0714b.m1340c(c0691lM1339b)) == null) {
                c0681bM1340c = AbstractC0714b.m1343f(C0691l.f1661g);
            }
            int size = arrayListM1302a2.size();
            for (int i4 = i3; i4 < size; i4++) {
                c0680a.m1271m(AbstractC0714b.f1740e);
                c0680a.m1271m(c0681bM1340c);
            }
            int size2 = arrayListM1302a.size();
            while (i3 < size2) {
                c0680a.m1271m((C0681b) arrayListM1302a.get(i3));
                c0680a.m1271m(c0681bM1340c);
                i3++;
            }
            c0691lM1341d = AbstractC0714b.m1341d(c0680a, false);
        }
        String strM1288n = c0691lM1341d.f1662f.m1288n();
        for (C1944c c1944c : (List) this.f1742b.m3808a()) {
            C0684e c0684eMo1292b = ((AbstractC0685f) c1944c.f5403f).mo1292b(((C0691l) c1944c.f5404g).m1305d(strM1288n));
            if (c0684eMo1292b != null) {
                return c0684eMo1292b;
            }
        }
        return null;
    }
}
