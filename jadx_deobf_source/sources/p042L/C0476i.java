package p042L;

import p067R2.C0687h;
import p067R2.C0693n;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: L.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0476i extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public C0687h f1100i;

    /* JADX INFO: renamed from: j */
    public C0687h f1101j;

    /* JADX INFO: renamed from: k */
    public C0693n f1102k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f1103l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0477j f1104m;

    /* JADX INFO: renamed from: n */
    public int f1105n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0476i(C0477j c0477j, AbstractC2081b abstractC2081b) {
        super(abstractC2081b);
        this.f1104m = c0477j;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f1103l = obj;
        this.f1105n |= Integer.MIN_VALUE;
        return this.f1104m.m971b(null, this);
    }
}
