package B;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f57a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            int i3 = T.f54q;
        } else {
            int i4 = U.f55b;
        }
    }

    public W(WindowInsets windowInsets) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            this.f57a = new T(this, windowInsets);
            return;
        }
        if (i3 >= 29) {
            this.f57a = new Q(this, windowInsets);
        } else if (i3 >= 28) {
            this.f57a = new P(this, windowInsets);
        } else {
            this.f57a = new O(this, windowInsets);
        }
    }

    public static W a(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        W w = new W(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = B.f28a;
            W wA = AbstractC0018t.a(view);
            U u3 = w.f57a;
            u3.o(wA);
            u3.d(view.getRootView());
        }
        return w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return false;
        }
        return Objects.equals(this.f57a, ((W) obj).f57a);
    }

    public final int hashCode() {
        U u3 = this.f57a;
        if (u3 == null) {
            return 0;
        }
        return u3.hashCode();
    }

    public W() {
        this.f57a = new U(this);
    }
}
