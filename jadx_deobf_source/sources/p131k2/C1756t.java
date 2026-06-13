package p131k2;

import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: k2.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1756t extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f4852i;

    /* JADX INFO: renamed from: j */
    public int f4853j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1751o f4854k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1756t(C1751o c1751o, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f4854k = c1751o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f4852i = obj;
        this.f4853j |= Integer.MIN_VALUE;
        return this.f4854k.mo903b(null, this);
    }
}
