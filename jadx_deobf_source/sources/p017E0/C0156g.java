package p017E0;

import p013D0.C0132c;

/* JADX INFO: renamed from: E0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0156g extends UnsupportedOperationException {

    /* JADX INFO: renamed from: f */
    public final C0132c f244f;

    public C0156g(C0132c c0132c) {
        this.f244f = c0132c;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f244f));
    }
}
