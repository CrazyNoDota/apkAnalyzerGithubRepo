package t2;

import r2.InterfaceC0670d;
import r2.InterfaceC0675i;

/* JADX INFO: renamed from: t2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0694a implements InterfaceC0670d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0694a f5407f = new C0694a();

    @Override // r2.InterfaceC0670d
    public final InterfaceC0675i h() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // r2.InterfaceC0670d
    public final void m(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
