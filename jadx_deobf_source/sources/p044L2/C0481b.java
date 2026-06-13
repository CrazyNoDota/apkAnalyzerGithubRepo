package p044L2;

import p041K2.InterfaceC0464p;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: L2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0481b extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public InterfaceC0464p f1115i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f1116j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0482c f1117k;

    /* JADX INFO: renamed from: l */
    public int f1118l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0481b(C0482c c0482c, AbstractC2081b abstractC2081b) {
        super(abstractC2081b);
        this.f1117k = c0482c;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f1116j = obj;
        this.f1118l |= Integer.MIN_VALUE;
        return this.f1117k.mo972a(null, this);
    }
}
