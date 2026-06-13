package p035J;

import p033I1.C0271C;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: J.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0414i extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public C0271C f903i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f904j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0271C f905k;

    /* JADX INFO: renamed from: l */
    public int f906l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0414i(C0271C c0271c, AbstractC2081b abstractC2081b) {
        super(abstractC2081b);
        this.f905k = c0271c;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f904j = obj;
        this.f906l |= Integer.MIN_VALUE;
        return this.f905k.m689d(this);
    }
}
