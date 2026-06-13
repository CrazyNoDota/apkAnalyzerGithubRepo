package R1;

/* JADX INFO: loaded from: classes.dex */
public final class D implements io.flutter.embedding.engine.renderer.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f1467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F f1468b;

    public D(F f2, Runnable runnable) {
        this.f1468b = f2;
        this.f1467a = runnable;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        this.f1467a.run();
        io.flutter.embedding.engine.renderer.j jVar = this.f1468b.f1470b;
        if (jVar != null) {
            jVar.g(this);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
    }
}
