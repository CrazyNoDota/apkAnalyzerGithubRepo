package p135m;

import java.util.HashMap;

/* JADX INFO: renamed from: m.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1777a extends C1782f {

    /* JADX INFO: renamed from: j */
    public final HashMap f4901j = new HashMap();

    @Override // p135m.C1782f
    /* JADX INFO: renamed from: g */
    public final C1779c mo3669g(Object obj) {
        return (C1779c) this.f4901j.get(obj);
    }

    @Override // p135m.C1782f
    /* JADX INFO: renamed from: h */
    public final Object mo3670h(Object obj) {
        Object objMo3670h = super.mo3670h(obj);
        this.f4901j.remove(obj);
        return objMo3670h;
    }
}
