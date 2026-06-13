package p044L2;

import p131k2.C1751o;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: L2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0493n extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public C1751o f1156i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f1157j;

    /* JADX INFO: renamed from: k */
    public int f1158k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1751o f1159l;

    /* JADX INFO: renamed from: m */
    public Object f1160m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0493n(C1751o c1751o, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f1159l = c1751o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f1157j = obj;
        this.f1158k |= Integer.MIN_VALUE;
        return this.f1159l.mo903b(null, this);
    }
}
