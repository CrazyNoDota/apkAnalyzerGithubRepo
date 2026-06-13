package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.G */
/* JADX INFO: loaded from: classes.dex */
public final class C1073G extends AbstractC1176l implements Serializable {

    /* JADX INFO: renamed from: g */
    public static final C1073G f3017g;

    /* JADX INFO: renamed from: h */
    public static final C1073G f3018h;

    /* JADX INFO: renamed from: f */
    public final transient C1111T f3019f;

    static {
        C1055A c1055a = AbstractC1064D.f3000g;
        f3017g = new C1073G(C1111T.f3066j);
        Object[] objArr = {C1103Q.f3062h};
        for (int i3 = 0; i3 < 1; i3++) {
            if (objArr[i3] == null) {
                throw new NullPointerException(AbstractC0010h.m15j("at index ", i3));
            }
        }
        f3018h = new C1073G(AbstractC1064D.m2283o(1, objArr));
    }

    public C1073G(C1111T c1111t) {
        this.f3019f = c1111t;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1176l
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ AbstractC1079I mo2305a() {
        C1111T c1111t = this.f3019f;
        return c1111t.isEmpty() ? C1129Z.f3104n : new C1133a0(c1111t, C1100P.f3061f);
    }
}
