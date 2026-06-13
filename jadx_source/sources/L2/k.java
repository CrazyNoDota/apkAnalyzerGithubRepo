package L2;

import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class k extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f1095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f1096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ l f1098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1099m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f1098l = lVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1097k = obj;
        this.f1099m |= Integer.MIN_VALUE;
        return this.f1098l.b(null, this);
    }
}
