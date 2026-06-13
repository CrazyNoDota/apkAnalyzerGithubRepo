package p113g0;

import android.content.Context;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0020r;
import p104d0.C1319i;
import p117h0.InterfaceC1390a;
import p125j0.AbstractC1551h;
import p125j0.C1552i;
import p125j0.C1554k;
import p150p2.C1947f;

/* JADX INFO: renamed from: g0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1369g {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C1369g f3608a = new C1369g();

    /* JADX INFO: renamed from: b */
    public static final C1947f f3609b;

    /* JADX INFO: renamed from: c */
    public static final C1363a f3610c;

    static {
        AbstractC0020r.m34a(InterfaceC1370h.class).m4b();
        f3609b = new C1947f(C1368f.f3607g);
        f3610c = C1363a.f3589a;
    }

    /* JADX INFO: renamed from: a */
    public static C1364b m3044a(Context context) {
        AbstractC0011i.m26e(context, "context");
        InterfaceC1390a interfaceC1390a = (InterfaceC1390a) f3609b.m3808a();
        if (interfaceC1390a == null) {
            C1554k c1554k = C1554k.f4417c;
            if (C1554k.f4417c == null) {
                ReentrantLock reentrantLock = C1554k.f4418d;
                reentrantLock.lock();
                try {
                    if (C1554k.f4417c == null) {
                        C1552i c1552i = null;
                        try {
                            C1319i c1319iM3315c = AbstractC1551h.m3315c();
                            if (c1319iM3315c != null) {
                                C1319i c1319i = C1319i.f3465k;
                                AbstractC0011i.m26e(c1319i, "other");
                                Object objM3808a = c1319iM3315c.f3470j.m3808a();
                                AbstractC0011i.m25d(objM3808a, "<get-bigInteger>(...)");
                                Object objM3808a2 = c1319i.f3470j.m3808a();
                                AbstractC0011i.m25d(objM3808a2, "<get-bigInteger>(...)");
                                if (((BigInteger) objM3808a).compareTo((BigInteger) objM3808a2) >= 0) {
                                    C1552i c1552i2 = new C1552i(context);
                                    if (c1552i2.m3324i()) {
                                        c1552i = c1552i2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        C1554k.f4417c = new C1554k(c1552i);
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            interfaceC1390a = C1554k.f4417c;
            AbstractC0011i.m23b(interfaceC1390a);
        }
        int i3 = C1375m.f3620b;
        C1364b c1364b = new C1364b(interfaceC1390a);
        f3610c.getClass();
        return c1364b;
    }
}
