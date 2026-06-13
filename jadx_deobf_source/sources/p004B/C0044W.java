package p004B;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: renamed from: B.W */
/* JADX INFO: loaded from: classes.dex */
public final class C0044W {

    /* JADX INFO: renamed from: a */
    public final C0042U f59a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            int i3 = C0041T.f56q;
        } else {
            int i4 = C0042U.f57b;
        }
    }

    public C0044W(WindowInsets windowInsets) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            this.f59a = new C0041T(this, windowInsets);
            return;
        }
        if (i3 >= 29) {
            this.f59a = new C0039Q(this, windowInsets);
        } else if (i3 >= 28) {
            this.f59a = new C0038P(this, windowInsets);
        } else {
            this.f59a = new C0037O(this, windowInsets);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0044W m142a(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        C0044W c0044w = new C0044W(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = AbstractC0024B.f28a;
            C0044W c0044wM252a = AbstractC0067t.m252a(view);
            C0042U c0042u = c0044w.f59a;
            c0042u.mo97o(c0044wM252a);
            c0042u.mo92d(view.getRootView());
        }
        return c0044w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0044W)) {
            return false;
        }
        return Objects.equals(this.f59a, ((C0044W) obj).f59a);
    }

    public final int hashCode() {
        C0042U c0042u = this.f59a;
        if (c0042u == null) {
            return 0;
        }
        return c0042u.hashCode();
    }

    public C0044W() {
        this.f59a = new C0042U(this);
    }
}
