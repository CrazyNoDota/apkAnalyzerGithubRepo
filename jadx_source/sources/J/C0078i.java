package J;

/* JADX INFO: renamed from: J.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0078i extends t2.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public I1.C f860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ I1.C f862k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f863l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0078i(I1.C c3, t2.b bVar) {
        super(bVar);
        this.f862k = c3;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        this.f861j = obj;
        this.f863l |= Integer.MIN_VALUE;
        return this.f862k.d(this);
    }
}
