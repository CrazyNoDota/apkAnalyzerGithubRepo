package R1;

/* JADX INFO: loaded from: classes.dex */
public final class n implements io.flutter.embedding.engine.renderer.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.flutter.embedding.engine.renderer.j f1519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I1.D f1520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f1521c;

    public n(o oVar, io.flutter.embedding.engine.renderer.j jVar, I1.D d3) {
        this.f1521c = oVar;
        this.f1519a = jVar;
        this.f1520b = d3;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        h hVar;
        this.f1519a.g(this);
        this.f1520b.run();
        o oVar = this.f1521c;
        if ((oVar.f1528i instanceof h) || (hVar = oVar.f1527h) == null) {
            return;
        }
        hVar.c();
        h hVar2 = oVar.f1527h;
        if (hVar2 != null) {
            hVar2.f1501f.close();
            oVar.removeView(oVar.f1527h);
            oVar.f1527h = null;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
    }
}
