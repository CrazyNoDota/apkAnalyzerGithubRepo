package p131k2;

import p044L2.C0491l;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: k2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1754r extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f4844i;

    /* JADX INFO: renamed from: j */
    public int f4845j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0491l f4846k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1754r(C0491l c0491l, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f4846k = c0491l;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f4844i = obj;
        this.f4845j |= Integer.MIN_VALUE;
        return this.f4846k.mo903b(null, this);
    }
}
