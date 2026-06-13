package p067R2;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import p003A2.AbstractC0011i;
import p070S2.AbstractC0714b;

/* JADX INFO: renamed from: R2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0691l implements Comparable {

    /* JADX INFO: renamed from: g */
    public static final String f1661g;

    /* JADX INFO: renamed from: f */
    public final C0681b f1662f;

    static {
        String str = File.separator;
        AbstractC0011i.m25d(str, "separator");
        f1661g = str;
    }

    public C0691l(C0681b c0681b) {
        AbstractC0011i.m26e(c0681b, "bytes");
        this.f1662f = c0681b;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m1302a() {
        ArrayList arrayList = new ArrayList();
        int iM1338a = AbstractC0714b.m1338a(this);
        C0681b c0681b = this.f1662f;
        if (iM1338a == -1) {
            iM1338a = 0;
        } else if (iM1338a < c0681b.mo1279b() && c0681b.mo1283g(iM1338a) == 92) {
            iM1338a++;
        }
        int iMo1279b = c0681b.mo1279b();
        int i3 = iM1338a;
        while (iM1338a < iMo1279b) {
            if (c0681b.mo1283g(iM1338a) == 47 || c0681b.mo1283g(iM1338a) == 92) {
                arrayList.add(c0681b.mo1287l(i3, iM1338a));
                i3 = iM1338a + 1;
            }
            iM1338a++;
        }
        if (i3 < c0681b.mo1279b()) {
            arrayList.add(c0681b.mo1287l(i3, c0681b.mo1279b()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final String m1303b() {
        C0681b c0681b = AbstractC0714b.f1736a;
        C0681b c0681b2 = AbstractC0714b.f1736a;
        C0681b c0681bM1277m = this.f1662f;
        int iM1276i = C0681b.m1276i(c0681bM1277m, c0681b2);
        if (iM1276i == -1) {
            iM1276i = C0681b.m1276i(c0681bM1277m, AbstractC0714b.f1737b);
        }
        if (iM1276i != -1) {
            c0681bM1277m = C0681b.m1277m(c0681bM1277m, iM1276i + 1, 0, 2);
        } else if (m1308g() != null && c0681bM1277m.mo1279b() == 2) {
            c0681bM1277m = C0681b.f1636i;
        }
        return c0681bM1277m.m1288n();
    }

    /* JADX INFO: renamed from: c */
    public final C0691l m1304c() {
        C0681b c0681b = AbstractC0714b.f1739d;
        C0681b c0681b2 = this.f1662f;
        if (AbstractC0011i.m22a(c0681b2, c0681b)) {
            return null;
        }
        C0681b c0681b3 = AbstractC0714b.f1736a;
        if (AbstractC0011i.m22a(c0681b2, c0681b3)) {
            return null;
        }
        C0681b c0681b4 = AbstractC0714b.f1737b;
        if (AbstractC0011i.m22a(c0681b2, c0681b4)) {
            return null;
        }
        C0681b c0681b5 = AbstractC0714b.f1740e;
        c0681b2.getClass();
        AbstractC0011i.m26e(c0681b5, "suffix");
        int iMo1279b = c0681b2.mo1279b();
        byte[] bArr = c0681b5.f1637f;
        if (c0681b2.mo1285j(iMo1279b - bArr.length, c0681b5, bArr.length) && (c0681b2.mo1279b() == 2 || c0681b2.mo1285j(c0681b2.mo1279b() - 3, c0681b3, 1) || c0681b2.mo1285j(c0681b2.mo1279b() - 3, c0681b4, 1))) {
            return null;
        }
        int iM1276i = C0681b.m1276i(c0681b2, c0681b3);
        if (iM1276i == -1) {
            iM1276i = C0681b.m1276i(c0681b2, c0681b4);
        }
        if (iM1276i == 2 && m1308g() != null) {
            if (c0681b2.mo1279b() == 3) {
                return null;
            }
            return new C0691l(C0681b.m1277m(c0681b2, 0, 3, 1));
        }
        if (iM1276i == 1) {
            AbstractC0011i.m26e(c0681b4, "prefix");
            if (c0681b2.mo1285j(0, c0681b4, c0681b4.f1637f.length)) {
                return null;
            }
        }
        if (iM1276i != -1 || m1308g() == null) {
            return iM1276i == -1 ? new C0691l(c0681b) : iM1276i == 0 ? new C0691l(C0681b.m1277m(c0681b2, 0, 1, 1)) : new C0691l(C0681b.m1277m(c0681b2, 0, iM1276i, 1));
        }
        if (c0681b2.mo1279b() == 2) {
            return null;
        }
        return new C0691l(C0681b.m1277m(c0681b2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0691l c0691l = (C0691l) obj;
        AbstractC0011i.m26e(c0691l, "other");
        return this.f1662f.compareTo(c0691l.f1662f);
    }

    /* JADX INFO: renamed from: d */
    public final C0691l m1305d(String str) {
        AbstractC0011i.m26e(str, "child");
        C0680a c0680a = new C0680a();
        c0680a.m1274p(str);
        return AbstractC0714b.m1339b(this, AbstractC0714b.m1341d(c0680a, false), false);
    }

    /* JADX INFO: renamed from: e */
    public final File m1306e() {
        return new File(this.f1662f.m1288n());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0691l) && AbstractC0011i.m22a(((C0691l) obj).f1662f, this.f1662f);
    }

    /* JADX INFO: renamed from: f */
    public final Path m1307f() {
        Path path = Paths.get(this.f1662f.m1288n(), new String[0]);
        AbstractC0011i.m25d(path, "get(toString())");
        return path;
    }

    /* JADX INFO: renamed from: g */
    public final Character m1308g() {
        C0681b c0681b = AbstractC0714b.f1736a;
        C0681b c0681b2 = this.f1662f;
        if (C0681b.m1275e(c0681b2, c0681b) != -1 || c0681b2.mo1279b() < 2 || c0681b2.mo1283g(1) != 58) {
            return null;
        }
        char cMo1283g = (char) c0681b2.mo1283g(0);
        if (('a' > cMo1283g || cMo1283g >= '{') && ('A' > cMo1283g || cMo1283g >= '[')) {
            return null;
        }
        return Character.valueOf(cMo1283g);
    }

    public final int hashCode() {
        return this.f1662f.hashCode();
    }

    public final String toString() {
        return this.f1662f.m1288n();
    }
}
