package p044L2;

import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: L2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0487h extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f1130i;

    /* JADX INFO: renamed from: j */
    public int f1131j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0488i f1132k;

    /* JADX INFO: renamed from: l */
    public Object f1133l;

    /* JADX INFO: renamed from: m */
    public InterfaceC0484e f1134m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0487h(C0488i c0488i, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f1132k = c0488i;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f1130i = obj;
        this.f1131j |= Integer.MIN_VALUE;
        return this.f1132k.mo384g(null, this);
    }
}
