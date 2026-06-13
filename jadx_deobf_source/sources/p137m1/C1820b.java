package p137m1;

import java.util.concurrent.Executor;
import p003A2.AbstractC0011i;
import p034I2.C0324K;
import p108e1.C1338n;
import p145o1.InterfaceC1909a;
import p145o1.InterfaceC1910b;
import p145o1.InterfaceC1911c;
import p145o1.InterfaceC1912d;
import p149p1.C1940p;
import p149p1.InterfaceC1927c;

/* JADX INFO: renamed from: m1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1820b implements InterfaceC1927c {

    /* JADX INFO: renamed from: g */
    public static final C1820b f5078g = new C1820b(1);

    /* JADX INFO: renamed from: h */
    public static final C1820b f5079h = new C1820b(2);

    /* JADX INFO: renamed from: i */
    public static final C1820b f5080i = new C1820b(3);

    /* JADX INFO: renamed from: j */
    public static final C1820b f5081j = new C1820b(4);

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5082f;

    public /* synthetic */ C1820b(int i3) {
        this.f5082f = i3;
    }

    @Override // p149p1.InterfaceC1927c
    /* JADX INFO: renamed from: d */
    public Object mo154d(C1338n c1338n) {
        switch (this.f5082f) {
            case 1:
                Object objMo3014e = c1338n.mo3014e(new C1940p(InterfaceC1909a.class, Executor.class));
                AbstractC0011i.m25d(objMo3014e, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new C0324K((Executor) objMo3014e);
            case 2:
                Object objMo3014e2 = c1338n.mo3014e(new C1940p(InterfaceC1911c.class, Executor.class));
                AbstractC0011i.m25d(objMo3014e2, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new C0324K((Executor) objMo3014e2);
            case 3:
                Object objMo3014e3 = c1338n.mo3014e(new C1940p(InterfaceC1910b.class, Executor.class));
                AbstractC0011i.m25d(objMo3014e3, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new C0324K((Executor) objMo3014e3);
            default:
                Object objMo3014e4 = c1338n.mo3014e(new C1940p(InterfaceC1912d.class, Executor.class));
                AbstractC0011i.m25d(objMo3014e4, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new C0324K((Executor) objMo3014e4);
        }
    }
}
