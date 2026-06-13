package L2;

import k2.C0514o;
import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class m extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ z1.g f1106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0514o f1107l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(z1.g gVar, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f1106k = gVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1104i = obj;
        this.f1105j |= Integer.MIN_VALUE;
        return this.f1106k.g(null, this);
    }
}
