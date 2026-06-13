package L2;

import I2.Q;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class p extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q f1117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f1118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s f1119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Q f1120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f1121m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f1122n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ q f1123o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1124p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f1123o = qVar;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f1122n = obj;
        this.f1124p |= Integer.MIN_VALUE;
        this.f1123o.g(null, this);
        return EnumC0678a.f5389f;
    }
}
