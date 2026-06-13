package p044L2;

import p008C.C0087k;
import p048M2.C0531n;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: L2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0480a extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public C0531n f1111i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f1112j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0087k f1113k;

    /* JADX INFO: renamed from: l */
    public int f1114l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0480a(C0087k c0087k, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f1113k = c0087k;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f1112j = obj;
        this.f1114l |= Integer.MIN_VALUE;
        return this.f1113k.mo384g(null, this);
    }
}
