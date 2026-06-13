package B;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class P extends O {
    public P(W w, WindowInsets windowInsets) {
        super(w, windowInsets);
    }

    @Override // B.U
    public W a() {
        return W.a(this.f46c.consumeDisplayCutout(), null);
    }

    @Override // B.U
    public C0006g e() {
        DisplayCutout displayCutout = this.f46c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0006g(displayCutout);
    }

    @Override // B.N, B.U
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p3 = (P) obj;
        return Objects.equals(this.f46c, p3.f46c) && Objects.equals(this.f49g, p3.f49g);
    }

    @Override // B.U
    public int hashCode() {
        return this.f46c.hashCode();
    }
}
