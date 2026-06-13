package p035J;

import p157r2.InterfaceC2042d;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: J.B */
/* JADX INFO: loaded from: classes.dex */
public final class C0379B extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public C0392O f785i;

    /* JADX INFO: renamed from: j */
    public AbstractC0402Z f786j;

    /* JADX INFO: renamed from: k */
    public boolean f787k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f788l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0392O f789m;

    /* JADX INFO: renamed from: n */
    public int f790n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0379B(C0392O c0392o, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f789m = c0392o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f788l = obj;
        this.f790n |= Integer.MIN_VALUE;
        return C0392O.m889d(this.f789m, false, this);
    }
}
