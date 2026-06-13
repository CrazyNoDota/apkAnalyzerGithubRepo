package p035J;

import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: J.A */
/* JADX INFO: loaded from: classes.dex */
public final class C0378A extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public C0392O f780i;

    /* JADX INFO: renamed from: j */
    public int f781j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f782k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0392O f783l;

    /* JADX INFO: renamed from: m */
    public int f784m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0378A(C0392O c0392o, AbstractC2081b abstractC2081b) {
        super(abstractC2081b);
        this.f783l = c0392o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f782k = obj;
        this.f784m |= Integer.MIN_VALUE;
        return this.f783l.m892g(this);
    }
}
