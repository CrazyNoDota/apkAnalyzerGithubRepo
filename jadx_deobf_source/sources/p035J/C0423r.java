package p035J;

import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: J.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0423r extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f938i;

    /* JADX INFO: renamed from: j */
    public int f939j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0424s f940k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0423r(C0424s c0424s, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f940k = c0424s;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f938i = obj;
        this.f939j |= Integer.MIN_VALUE;
        return this.f940k.mo903b(null, this);
    }
}
