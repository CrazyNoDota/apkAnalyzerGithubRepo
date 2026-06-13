package p131k2;

import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: k2.x */
/* JADX INFO: loaded from: classes.dex */
public final class C1760x extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f4871i;

    /* JADX INFO: renamed from: j */
    public int f4872j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1751o f4873k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1760x(C1751o c1751o, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f4873k = c1751o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f4871i = obj;
        this.f4872j |= Integer.MIN_VALUE;
        return this.f4873k.mo903b(null, this);
    }
}
