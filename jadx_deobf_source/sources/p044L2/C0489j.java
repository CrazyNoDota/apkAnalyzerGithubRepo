package p044L2;

import p048M2.C0531n;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;
import p183z1.C2186g;

/* JADX INFO: renamed from: L2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0489j extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f1137i;

    /* JADX INFO: renamed from: j */
    public int f1138j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2186g f1139k;

    /* JADX INFO: renamed from: l */
    public C2186g f1140l;

    /* JADX INFO: renamed from: m */
    public InterfaceC0484e f1141m;

    /* JADX INFO: renamed from: n */
    public C0531n f1142n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0489j(C2186g c2186g, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f1139k = c2186g;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f1137i = obj;
        this.f1138j |= Integer.MIN_VALUE;
        return this.f1139k.mo384g(null, this);
    }
}
