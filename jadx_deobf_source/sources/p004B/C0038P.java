package p004B;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: renamed from: B.P */
/* JADX INFO: loaded from: classes.dex */
public class C0038P extends C0037O {
    public C0038P(C0044W c0044w, WindowInsets windowInsets) {
        super(c0044w, windowInsets);
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: a */
    public C0044W mo106a() {
        return C0044W.m142a(this.f47c.consumeDisplayCutout(), null);
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: e */
    public C0054g mo107e() {
        DisplayCutout displayCutout = this.f47c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0054g(displayCutout);
    }

    @Override // p004B.AbstractC0036N, p004B.C0042U
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0038P)) {
            return false;
        }
        C0038P c0038p = (C0038P) obj;
        return Objects.equals(this.f47c, c0038p.f47c) && Objects.equals(this.f51g, c0038p.f51g);
    }

    @Override // p004B.C0042U
    public int hashCode() {
        return this.f47c.hashCode();
    }
}
