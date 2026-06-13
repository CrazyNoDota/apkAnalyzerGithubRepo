package O;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f1291g;

    public /* synthetic */ c(f fVar, int i3) {
        this.f1290f = i3;
        this.f1291g = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1290f) {
            case 0:
                this.f1291g.f1305p.onDismiss(null);
                break;
            default:
                f fVar = this.f1291g;
                if (fVar.f1299j != null) {
                    if (fVar.f1299j == null) {
                        C0.d dVar = new C0.d(5, false);
                        Object obj = f.f1294u;
                        dVar.f116h = obj;
                        dVar.f115g = obj;
                        dVar.f117i = obj;
                        fVar.f1299j = dVar;
                    }
                    fVar.f1299j.getClass();
                }
                break;
        }
    }
}
