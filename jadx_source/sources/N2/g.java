package N2;

import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class g extends RuntimeException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient InterfaceC0675i f1244f;

    public g(InterfaceC0675i interfaceC0675i) {
        this.f1244f = interfaceC0675i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f1244f.toString();
    }
}
