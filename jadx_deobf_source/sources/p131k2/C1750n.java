package p131k2;

import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: k2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1750n extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f4830i;

    /* JADX INFO: renamed from: j */
    public int f4831j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1751o f4832k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1750n(C1751o c1751o, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f4832k = c1751o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f4830i = obj;
        this.f4831j |= Integer.MIN_VALUE;
        return this.f4832k.mo903b(null, this);
    }
}
