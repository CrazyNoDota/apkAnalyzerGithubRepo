package p044L2;

import p131k2.C1751o;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;
import p183z1.C2186g;

/* JADX INFO: renamed from: L2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0492m extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f1152i;

    /* JADX INFO: renamed from: j */
    public int f1153j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2186g f1154k;

    /* JADX INFO: renamed from: l */
    public C1751o f1155l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0492m(C2186g c2186g, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f1154k = c2186g;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f1152i = obj;
        this.f1153j |= Integer.MIN_VALUE;
        return this.f1154k.mo384g(null, this);
    }
}
