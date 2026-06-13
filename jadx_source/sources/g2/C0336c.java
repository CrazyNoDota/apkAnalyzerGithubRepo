package g2;

import I1.C;
import I1.C0042q;
import android.content.Context;
import java.util.HashMap;

/* JADX INFO: renamed from: g2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0336c implements X1.a, i, h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f3474h = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f3475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3476g = false;

    public static k c(m1.h hVar) {
        String str = hVar.f4872a;
        String str2 = hVar.e;
        if (str2 == null) {
            str2 = null;
        }
        String str3 = hVar.f4877g;
        if (str3 == null) {
            str3 = null;
        }
        k kVar = new k();
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
        }
        kVar.f3488a = str;
        String str4 = hVar.f4873b;
        if (str4 == null) {
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        kVar.f3489b = str4;
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
        }
        kVar.f3490c = str2;
        if (str3 == null) {
            throw new IllegalStateException("Nonnull field \"projectId\" is null.");
        }
        kVar.f3491d = str3;
        kVar.e = null;
        kVar.f3492f = hVar.f4874c;
        kVar.f3493g = hVar.f4876f;
        kVar.f3494h = null;
        kVar.f3495i = hVar.f4875d;
        kVar.f3496j = null;
        kVar.f3497k = null;
        kVar.f3498l = null;
        kVar.f3499m = null;
        kVar.f3500n = null;
        return kVar;
    }

    public static void e(W0.i iVar, C0340g c0340g) {
        iVar.f1900a.g(new C0042q(8, c0340g));
    }

    @Override // X1.a
    public final void d(C c3) {
        this.f3475f = null;
        i.b((b2.g) c3.f513g, null);
        h.a((b2.g) c3.f513g, null);
    }

    @Override // X1.a
    public final void g(C c3) {
        i.b((b2.g) c3.f513g, this);
        h.a((b2.g) c3.f513g, this);
        this.f3475f = (Context) c3.f512f;
    }
}
