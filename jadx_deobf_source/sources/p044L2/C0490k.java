package p044L2;

import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: L2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0490k extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public C0491l f1143i;

    /* JADX INFO: renamed from: j */
    public Object f1144j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f1145k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0491l f1146l;

    /* JADX INFO: renamed from: m */
    public int f1147m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0490k(C0491l c0491l, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f1146l = c0491l;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f1145k = obj;
        this.f1147m |= Integer.MIN_VALUE;
        return this.f1146l.mo903b(null, this);
    }
}
