package p048M2;

import java.util.concurrent.CancellationException;
import p044L2.InterfaceC0484e;

/* JADX INFO: renamed from: M2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0518a extends CancellationException {

    /* JADX INFO: renamed from: f */
    public final transient InterfaceC0484e f1221f;

    public C0518a(InterfaceC0484e interfaceC0484e) {
        super("Flow was aborted, no more elements needed");
        this.f1221f = interfaceC0484e;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
