package p131k2;

import p035J.C0424s;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: k2.A */
/* JADX INFO: loaded from: classes.dex */
public final class C1722A extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f4753i;

    /* JADX INFO: renamed from: j */
    public int f4754j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0424s f4755k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1722A(C0424s c0424s, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f4755k = c0424s;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f4753i = obj;
        this.f4754j |= Integer.MIN_VALUE;
        return this.f4755k.mo903b(null, this);
    }
}
