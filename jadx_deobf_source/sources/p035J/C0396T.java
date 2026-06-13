package p035J;

import p033I1.C0271C;
import p063Q2.InterfaceC0623a;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: J.T */
/* JADX INFO: loaded from: classes.dex */
public final class C0396T extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public C0271C f861i;

    /* JADX INFO: renamed from: j */
    public InterfaceC0623a f862j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f863k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0271C f864l;

    /* JADX INFO: renamed from: m */
    public int f865m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0396T(C0271C c0271c, AbstractC2081b abstractC2081b) {
        super(abstractC2081b);
        this.f864l = c0271c;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f863k = obj;
        this.f865m |= Integer.MIN_VALUE;
        return this.f864l.m698n(this);
    }
}
