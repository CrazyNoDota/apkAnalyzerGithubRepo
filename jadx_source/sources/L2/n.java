package L2;

import k2.C0514o;
import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class n extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0514o f1108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f1109j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1110k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0514o f1111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f1112m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(C0514o c0514o, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f1111l = c0514o;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1109j = obj;
        this.f1110k |= Integer.MIN_VALUE;
        return this.f1111l.b(null, this);
    }
}
