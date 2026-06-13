package E0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends UnsupportedOperationException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D0.c f228f;

    public g(D0.c cVar) {
        this.f228f = cVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f228f));
    }
}
