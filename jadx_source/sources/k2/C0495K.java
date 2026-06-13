package k2;

import I2.AbstractC0066w;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p2.C0638h;
import q2.AbstractC0645d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: k2.K, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0495K implements X1.a, InterfaceC0506g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f4575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0507h f4576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y1.d f4577h = new y1.d(16);

    public static final Object r(C0495K c0495k, String str, String str2, t2.f fVar) {
        c0495k.getClass();
        N.e eVar = new N.e(str);
        Context context = c0495k.f4575f;
        if (context != null) {
            Object objO = AbstractC0496L.a(context).o(new N.g(new C0511l(eVar, str2, null), null), fVar);
            return objO == EnumC0678a.f5389f ? objO : C0638h.f5170a;
        }
        A2.i.g("context");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00c4 -> B:36:0x00c7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object s(k2.C0495K r11, java.util.List r12, t2.b r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C0495K.s(k2.K, java.util.List, t2.b):java.lang.Object");
    }

    @Override // k2.InterfaceC0506g
    public final void a(String str, String str2, C0508i c0508i) throws Throwable {
        AbstractC0066w.j(new C0494J(this, str, str2, null));
    }

    @Override // k2.InterfaceC0506g
    public final C0499O b(String str, C0508i c0508i) throws Throwable {
        String strH = h(str, c0508i);
        if (strH == null) {
            return null;
        }
        if (strH.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
            return new C0499O(strH, EnumC0497M.f4581h);
        }
        return strH.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") ? new C0499O(null, EnumC0497M.f4580g) : new C0499O(null, EnumC0497M.f4582i);
    }

    @Override // k2.InterfaceC0506g
    public final void c(String str, long j3, C0508i c0508i) throws Throwable {
        AbstractC0066w.j(new C0493I(str, this, j3, null));
    }

    @Override // X1.a
    public final void d(I1.C c3) {
        A2.i.e(c3, "binding");
        b2.g gVar = (b2.g) c3.f513g;
        A2.i.d(gVar, "binding.binaryMessenger");
        InterfaceC0506g.f4597d.getClass();
        C0505f.b(gVar, null, "data_store");
        C0507h c0507h = this.f4576g;
        if (c0507h != null) {
            C0505f.b((b2.g) c0507h.f4599g, null, "shared_preferences");
        }
        this.f4576g = null;
    }

    @Override // k2.InterfaceC0506g
    public final void e(String str, List list, C0508i c0508i) throws Throwable {
        AbstractC0066w.j(new C0488D(this, str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(this.f4577h.c(list)), null));
    }

    @Override // k2.InterfaceC0506g
    public final List f(List list, C0508i c0508i) {
        return AbstractC0645d.S(((Map) AbstractC0066w.j(new v(this, list, null))).keySet());
    }

    @Override // X1.a
    public final void g(I1.C c3) {
        A2.i.e(c3, "binding");
        b2.g gVar = (b2.g) c3.f513g;
        A2.i.d(gVar, "binding.binaryMessenger");
        Context context = (Context) c3.f512f;
        A2.i.d(context, "binding.applicationContext");
        this.f4575f = context;
        try {
            InterfaceC0506g.f4597d.getClass();
            C0505f.b(gVar, this, "data_store");
            this.f4576g = new C0507h(gVar, context, this.f4577h);
        } catch (Exception e) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e);
        }
        new C0500a().g(c3);
    }

    @Override // k2.InterfaceC0506g
    public final String h(String str, C0508i c0508i) throws Throwable {
        A2.q qVar = new A2.q();
        AbstractC0066w.j(new y(str, this, qVar, null));
        return (String) qVar.f22f;
    }

    @Override // k2.InterfaceC0506g
    public final Boolean i(String str, C0508i c0508i) throws Throwable {
        A2.q qVar = new A2.q();
        AbstractC0066w.j(new C0516q(str, this, qVar, null));
        return (Boolean) qVar.f22f;
    }

    @Override // k2.InterfaceC0506g
    public final Map j(List list, C0508i c0508i) {
        return (Map) AbstractC0066w.j(new C0512m(this, list, null));
    }

    @Override // k2.InterfaceC0506g
    public final Double k(String str, C0508i c0508i) throws Throwable {
        A2.q qVar = new A2.q();
        AbstractC0066w.j(new C0518s(str, this, qVar, null));
        return (Double) qVar.f22f;
    }

    @Override // k2.InterfaceC0506g
    public final Long l(String str, C0508i c0508i) throws Throwable {
        A2.q qVar = new A2.q();
        AbstractC0066w.j(new u(str, this, qVar, null));
        return (Long) qVar.f22f;
    }

    @Override // k2.InterfaceC0506g
    public final ArrayList m(String str, C0508i c0508i) throws Throwable {
        List list;
        String strH = h(str, c0508i);
        ArrayList arrayList = null;
        if (strH != null && !strH.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") && strH.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") && (list = (List) AbstractC0496L.c(strH, this.f4577h)) != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // k2.InterfaceC0506g
    public final void n(String str, boolean z3, C0508i c0508i) throws Throwable {
        AbstractC0066w.j(new C0487C(str, this, z3, null));
    }

    @Override // k2.InterfaceC0506g
    public final void o(String str, double d3, C0508i c0508i) throws Throwable {
        AbstractC0066w.j(new C0490F(str, this, d3, null));
    }

    @Override // k2.InterfaceC0506g
    public final void p(String str, String str2, C0508i c0508i) throws Throwable {
        AbstractC0066w.j(new C0491G(this, str, str2, null));
    }

    @Override // k2.InterfaceC0506g
    public final void q(List list, C0508i c0508i) throws Throwable {
        AbstractC0066w.j(new C0510k(this, list, null));
    }
}
