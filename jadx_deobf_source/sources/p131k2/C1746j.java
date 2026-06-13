package p131k2;

import java.util.List;
import p003A2.AbstractC0011i;
import p049N.C0539b;
import p049N.C0542e;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: k2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1746j extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f4819j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List f4820k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1746j(List list, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f4820k = list;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C1746j c1746j = new C1746j(this.f4820k, interfaceC2042d);
        c1746j.f4819j = obj;
        return c1746j;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) throws Throwable {
        C1746j c1746j = (C1746j) mo885c((C0539b) obj, (InterfaceC2042d) obj2);
        C1949h c1949h = C1949h.f5410a;
        c1746j.mo884l(c1949h);
        return c1949h;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        C1949h c1949h;
        AbstractC0776a.m1422R(obj);
        C0539b c0539b = (C0539b) this.f4819j;
        C1949h c1949h2 = C1949h.f5410a;
        List<String> list = this.f4820k;
        if (list != null) {
            for (String str : list) {
                AbstractC0011i.m26e(str, "name");
                C0542e c0542e = new C0542e(str);
                c0539b.m1071b();
                c0539b.f1259a.remove(c0542e);
            }
            c1949h = c1949h2;
        } else {
            c1949h = null;
        }
        if (c1949h == null) {
            c0539b.m1071b();
            c0539b.f1259a.clear();
        }
        return c1949h2;
    }
}
