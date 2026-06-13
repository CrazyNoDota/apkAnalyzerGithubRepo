package p035J;

import p003A2.C0017o;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: J.M */
/* JADX INFO: loaded from: classes.dex */
public final class C0390M extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public C0017o f832i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f833j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0392O f834k;

    /* JADX INFO: renamed from: l */
    public int f835l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0390M(C0392O c0392o, AbstractC2081b abstractC2081b) {
        super(abstractC2081b);
        this.f834k = c0392o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f833j = obj;
        this.f835l |= Integer.MIN_VALUE;
        return this.f834k.m894i(null, false, this);
    }
}
