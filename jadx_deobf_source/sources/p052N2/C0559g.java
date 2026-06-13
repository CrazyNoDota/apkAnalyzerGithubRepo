package p052N2;

import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: N2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0559g extends RuntimeException {

    /* JADX INFO: renamed from: f */
    public final transient InterfaceC2047i f1295f;

    public C0559g(InterfaceC2047i interfaceC2047i) {
        this.f1295f = interfaceC2047i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f1295f.toString();
    }
}
