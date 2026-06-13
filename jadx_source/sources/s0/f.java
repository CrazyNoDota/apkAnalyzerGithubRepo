package s0;

import android.content.Context;
import b2.C0184a;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0184a f5386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f5387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5388c;

    public f(Context context, d dVar) {
        C0184a c0184a = new C0184a(context, 15);
        this.f5388c = new HashMap();
        this.f5386a = c0184a;
        this.f5387b = dVar;
    }

    public final synchronized g a(String str) {
        if (this.f5388c.containsKey(str)) {
            return (g) this.f5388c.get(str);
        }
        CctBackendFactory cctBackendFactoryU = this.f5386a.u(str);
        if (cctBackendFactoryU == null) {
            return null;
        }
        d dVar = this.f5387b;
        g gVarCreate = cctBackendFactoryU.create(new b(dVar.f5381a, dVar.f5382b, dVar.f5383c, str));
        this.f5388c.put(str, gVarCreate);
        return gVarCreate;
    }
}
