package p035J;

import p063Q2.C0626d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: J.V */
/* JADX INFO: loaded from: classes.dex */
public final class C0398V extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public Object f869i;

    /* JADX INFO: renamed from: j */
    public C0626d f870j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f871k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0401Y f872l;

    /* JADX INFO: renamed from: m */
    public int f873m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0398V(C0401Y c0401y, AbstractC2081b abstractC2081b) {
        super(abstractC2081b);
        this.f872l = c0401y;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f871k = obj;
        this.f873m |= Integer.MIN_VALUE;
        return this.f872l.m897b(null, this);
    }
}
