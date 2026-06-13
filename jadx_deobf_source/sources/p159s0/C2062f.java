package p159s0;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
import p098b2.C1024a;

/* JADX INFO: renamed from: s0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2062f {

    /* JADX INFO: renamed from: a */
    public final C1024a f5638a;

    /* JADX INFO: renamed from: b */
    public final C2060d f5639b;

    /* JADX INFO: renamed from: c */
    public final HashMap f5640c;

    public C2062f(Context context, C2060d c2060d) {
        C1024a c1024a = new C1024a(context, 15);
        this.f5640c = new HashMap();
        this.f5638a = c1024a;
        this.f5639b = c2060d;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC2063g m3912a(String str) {
        if (this.f5640c.containsKey(str)) {
            return (InterfaceC2063g) this.f5640c.get(str);
        }
        CctBackendFactory cctBackendFactoryM2231u = this.f5638a.m2231u(str);
        if (cctBackendFactoryM2231u == null) {
            return null;
        }
        C2060d c2060d = this.f5639b;
        InterfaceC2063g interfaceC2063gCreate = cctBackendFactoryM2231u.create(new C2058b(c2060d.f5633a, c2060d.f5634b, c2060d.f5635c, str));
        this.f5640c.put(str, interfaceC2063gCreate);
        return interfaceC2063gCreate;
    }
}
