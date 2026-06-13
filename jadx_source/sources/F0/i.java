package F0;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f280a;

    public i(d dVar) {
        this.f280a = dVar;
    }

    @Override // F0.b
    public final void a(boolean z3) {
        O0.e eVar = this.f280a.f278m;
        eVar.sendMessage(eVar.obtainMessage(1, Boolean.valueOf(z3)));
    }
}
