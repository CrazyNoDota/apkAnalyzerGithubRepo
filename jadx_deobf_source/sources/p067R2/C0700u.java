package p067R2;

import java.io.IOException;
import java.util.LinkedHashMap;
import p003A2.AbstractC0011i;
import p003A2.C0019q;
import p024G0.C0214f;
import p046M0.AbstractC0511a;
import p070S2.AbstractC0713a;
import p070S2.AbstractC0714b;
import p070S2.C0716d;
import p070S2.C0719g;
import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: R2.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0700u extends AbstractC0685f {

    /* JADX INFO: renamed from: e */
    public static final C0691l f1683e;

    /* JADX INFO: renamed from: b */
    public final C0691l f1684b;

    /* JADX INFO: renamed from: c */
    public final C0688i f1685c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f1686d;

    static {
        String str = C0691l.f1661g;
        f1683e = C0214f.m613k("/", false);
    }

    public C0700u(C0691l c0691l, C0688i c0688i, LinkedHashMap linkedHashMap) {
        AbstractC0011i.m26e(c0688i, "fileSystem");
        this.f1684b = c0691l;
        this.f1685c = c0688i;
        this.f1686d = linkedHashMap;
    }

    @Override // p067R2.AbstractC0685f
    /* JADX INFO: renamed from: b */
    public final C0684e mo1292b(C0691l c0691l) throws Throwable {
        C0695p c0695pM1435c;
        AbstractC0011i.m26e(c0691l, "path");
        C0691l c0691l2 = f1683e;
        c0691l2.getClass();
        C0716d c0716d = (C0716d) this.f1686d.get(AbstractC0714b.m1339b(c0691l2, c0691l, true));
        Throwable th = null;
        if (c0716d == null) {
            return null;
        }
        boolean z3 = c0716d.f1744b;
        C0684e c0684e = new C0684e(!z3, z3, z3 ? null : Long.valueOf(c0716d.f1745c), null, c0716d.f1746d, null);
        long j3 = c0716d.f1747e;
        if (j3 == -1) {
            return c0684e;
        }
        C0687h c0687hM1299e = this.f1685c.m1299e(this.f1684b);
        try {
            c0695pM1435c = AbstractC0776a.m1435c(c0687hM1299e.m1296d(j3));
            try {
                c0687hM1299e.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                c0687hM1299e.close();
            } catch (Throwable th4) {
                AbstractC0511a.m1023a(th3, th4);
            }
            c0695pM1435c = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        AbstractC0011i.m23b(c0695pM1435c);
        C0019q c0019q = new C0019q();
        c0019q.f22f = c0684e.f1650e;
        C0019q c0019q2 = new C0019q();
        C0019q c0019q3 = new C0019q();
        int iM1310a = c0695pM1435c.m1310a();
        if (iM1310a != 67324752) {
            throw new IOException("bad zip: expected " + AbstractC0713a.m1334b(67324752) + " but was " + AbstractC0713a.m1334b(iM1310a));
        }
        c0695pM1435c.m1315g(2L);
        short sM1312c = c0695pM1435c.m1312c();
        int i3 = sM1312c & 65535;
        if ((sM1312c & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + AbstractC0713a.m1334b(i3));
        }
        c0695pM1435c.m1315g(18L);
        long jM1312c = ((long) c0695pM1435c.m1312c()) & 65535;
        int iM1312c = c0695pM1435c.m1312c() & 65535;
        c0695pM1435c.m1315g(jM1312c);
        AbstractC0713a.m1336d(c0695pM1435c, iM1312c, new C0719g(c0695pM1435c, c0019q, c0019q2, c0019q3));
        C0684e c0684e2 = new C0684e(c0684e.f1646a, c0684e.f1647b, c0684e.f1648c, (Long) c0019q3.f22f, (Long) c0019q.f22f, (Long) c0019q2.f22f);
        AbstractC0011i.m23b(c0684e2);
        return c0684e2;
    }
}
