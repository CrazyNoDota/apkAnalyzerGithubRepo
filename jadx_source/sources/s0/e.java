package s0;

import android.content.Context;
import b0.o;
import t0.InterfaceC0686b;

/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC0686b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f5385g;

    public /* synthetic */ e(o oVar, int i3) {
        this.f5384f = i3;
        this.f5385g = oVar;
    }

    @Override // o2.a
    public final Object get() {
        switch (this.f5384f) {
            case 0:
                return new d((Context) this.f5385g.f2762g, new G0.f(1), new D0.g(1));
            default:
                String packageName = ((Context) this.f5385g.f2762g).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }
}
