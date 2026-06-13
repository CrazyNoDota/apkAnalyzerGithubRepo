package N2;

import I2.InterfaceC0064u;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC0064u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0675i f1242f;

    public e(InterfaceC0675i interfaceC0675i) {
        this.f1242f = interfaceC0675i;
    }

    @Override // I2.InterfaceC0064u
    public final InterfaceC0675i j() {
        return this.f1242f;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f1242f + ')';
    }
}
