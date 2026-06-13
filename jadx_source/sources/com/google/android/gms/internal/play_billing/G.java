package com.google.android.gms.internal.play_billing;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class G extends AbstractC0228l implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G f2879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G f2880h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient T f2881f;

    static {
        A a3 = D.f2862g;
        f2879g = new G(T.f2926j);
        Object[] objArr = {Q.f2922h};
        for (int i3 = 0; i3 < 1; i3++) {
            if (objArr[i3] == null) {
                throw new NullPointerException(A2.h.j("at index ", i3));
            }
        }
        f2880h = new G(D.o(1, objArr));
    }

    public G(T t3) {
        this.f2881f = t3;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0228l
    public final /* bridge */ /* synthetic */ I a() {
        T t3 = this.f2881f;
        return t3.isEmpty() ? Z.f2963n : new C0196a0(t3, P.f2921f);
    }
}
