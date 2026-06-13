package m;

import java.util.HashMap;

/* JADX INFO: renamed from: m.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0532a extends C0537f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f4684j = new HashMap();

    @Override // m.C0537f
    public final C0534c g(Object obj) {
        return (C0534c) this.f4684j.get(obj);
    }

    @Override // m.C0537f
    public final Object h(Object obj) {
        Object objH = super.h(obj);
        this.f4684j.remove(obj);
        return objH;
    }
}
