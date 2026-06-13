package p159s0;

import android.content.Context;
import p013D0.C0136g;
import p024G0.C0214f;
import p096b0.C1022o;
import p162t0.InterfaceC2072b;

/* JADX INFO: renamed from: s0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2061e implements InterfaceC2072b {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5636f;

    /* JADX INFO: renamed from: g */
    public final C1022o f5637g;

    public /* synthetic */ C2061e(C1022o c1022o, int i3) {
        this.f5636f = i3;
        this.f5637g = c1022o;
    }

    @Override // p146o2.InterfaceC1913a
    public final Object get() {
        switch (this.f5636f) {
            case 0:
                return new C2060d((Context) this.f5637g.f2897g, new C0214f(1), new C0136g(1));
            default:
                String packageName = ((Context) this.f5637g.f2897g).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }
}
