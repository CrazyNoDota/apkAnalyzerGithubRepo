package p131k2;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p003A2.AbstractC0011i;
import p003A2.C0019q;
import p033I1.C0271C;
import p034I2.AbstractC0374w;
import p049N.C0542e;
import p049N.C0544g;
import p085X1.InterfaceC0833a;
import p098b2.InterfaceC1030g;
import p150p2.C1949h;
import p154q2.AbstractC1988d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p180y1.C2169d;

/* JADX INFO: renamed from: k2.K */
/* JADX INFO: loaded from: classes.dex */
public final class C1732K implements InterfaceC0833a, InterfaceC1743g {

    /* JADX INFO: renamed from: f */
    public Context f4789f;

    /* JADX INFO: renamed from: g */
    public C1744h f4790g;

    /* JADX INFO: renamed from: h */
    public final C2169d f4791h = new C2169d(16);

    /* JADX INFO: renamed from: r */
    public static final Object m3630r(C1732K c1732k, String str, String str2, AbstractC2085f abstractC2085f) {
        c1732k.getClass();
        C0542e c0542e = new C0542e(str);
        Context context = c1732k.f4789f;
        if (context != null) {
            Object objMo895o = AbstractC1733L.m3647a(context).mo895o(new C0544g(new C1748l(c0542e, str2, null), null), abstractC2085f);
            return objMo895o == EnumC2064a.f5641f ? objMo895o : C1949h.f5410a;
        }
        AbstractC0011i.m28g("context");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00c4 -> B:36:0x00c7). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m3631s(p131k2.C1732K r11, java.util.List r12, p164t2.AbstractC2081b r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p131k2.C1732K.m3631s(k2.K, java.util.List, t2.b):java.lang.Object");
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: a */
    public final void mo3632a(String str, String str2, C1745i c1745i) throws Throwable {
        AbstractC0374w.m878j(new C1731J(this, str, str2, null));
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: b */
    public final C1736O mo3633b(String str, C1745i c1745i) throws Throwable {
        String strMo3637h = mo3637h(str, c1745i);
        if (strMo3637h == null) {
            return null;
        }
        if (strMo3637h.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
            return new C1736O(strMo3637h, EnumC1734M.f4795h);
        }
        return strMo3637h.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") ? new C1736O(null, EnumC1734M.f4794g) : new C1736O(null, EnumC1734M.f4796i);
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: c */
    public final void mo3634c(String str, long j3, C1745i c1745i) throws Throwable {
        AbstractC0374w.m878j(new C1730I(str, this, j3, null));
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        AbstractC0011i.m26e(c0271c, "binding");
        InterfaceC1030g interfaceC1030g = (InterfaceC1030g) c0271c.f547g;
        AbstractC0011i.m25d(interfaceC1030g, "binding.binaryMessenger");
        InterfaceC1743g.f4812d.getClass();
        C1742f.m3655b(interfaceC1030g, null, "data_store");
        C1744h c1744h = this.f4790g;
        if (c1744h != null) {
            C1742f.m3655b((InterfaceC1030g) c1744h.f4814g, null, "shared_preferences");
        }
        this.f4790g = null;
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: e */
    public final void mo3635e(String str, List list, C1745i c1745i) throws Throwable {
        AbstractC0374w.m878j(new C1725D(this, str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(this.f4791h.m4002c(list)), null));
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: f */
    public final List mo3636f(List list, C1745i c1745i) {
        return AbstractC1988d.m3820S(((Map) AbstractC0374w.m878j(new C1758v(this, list, null))).keySet());
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        AbstractC0011i.m26e(c0271c, "binding");
        InterfaceC1030g interfaceC1030g = (InterfaceC1030g) c0271c.f547g;
        AbstractC0011i.m25d(interfaceC1030g, "binding.binaryMessenger");
        Context context = (Context) c0271c.f546f;
        AbstractC0011i.m25d(context, "binding.applicationContext");
        this.f4789f = context;
        try {
            InterfaceC1743g.f4812d.getClass();
            C1742f.m3655b(interfaceC1030g, this, "data_store");
            this.f4790g = new C1744h(interfaceC1030g, context, this.f4791h);
        } catch (Exception e) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e);
        }
        new C1737a().mo1065g(c0271c);
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: h */
    public final String mo3637h(String str, C1745i c1745i) throws Throwable {
        C0019q c0019q = new C0019q();
        AbstractC0374w.m878j(new C1761y(str, this, c0019q, null));
        return (String) c0019q.f22f;
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: i */
    public final Boolean mo3638i(String str, C1745i c1745i) throws Throwable {
        C0019q c0019q = new C0019q();
        AbstractC0374w.m878j(new C1753q(str, this, c0019q, null));
        return (Boolean) c0019q.f22f;
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: j */
    public final Map mo3639j(List list, C1745i c1745i) {
        return (Map) AbstractC0374w.m878j(new C1749m(this, list, null));
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: k */
    public final Double mo3640k(String str, C1745i c1745i) throws Throwable {
        C0019q c0019q = new C0019q();
        AbstractC0374w.m878j(new C1755s(str, this, c0019q, null));
        return (Double) c0019q.f22f;
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: l */
    public final Long mo3641l(String str, C1745i c1745i) throws Throwable {
        C0019q c0019q = new C0019q();
        AbstractC0374w.m878j(new C1757u(str, this, c0019q, null));
        return (Long) c0019q.f22f;
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: m */
    public final ArrayList mo3642m(String str, C1745i c1745i) throws Throwable {
        List list;
        String strMo3637h = mo3637h(str, c1745i);
        ArrayList arrayList = null;
        if (strMo3637h != null && !strMo3637h.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") && strMo3637h.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") && (list = (List) AbstractC1733L.m3649c(strMo3637h, this.f4791h)) != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: n */
    public final void mo3643n(String str, boolean z3, C1745i c1745i) throws Throwable {
        AbstractC0374w.m878j(new C1724C(str, this, z3, null));
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: o */
    public final void mo3644o(String str, double d3, C1745i c1745i) throws Throwable {
        AbstractC0374w.m878j(new C1727F(str, this, d3, null));
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: p */
    public final void mo3645p(String str, String str2, C1745i c1745i) throws Throwable {
        AbstractC0374w.m878j(new C1728G(this, str, str2, null));
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: q */
    public final void mo3646q(List list, C1745i c1745i) throws Throwable {
        AbstractC0374w.m878j(new C1747k(this, list, null));
    }
}
