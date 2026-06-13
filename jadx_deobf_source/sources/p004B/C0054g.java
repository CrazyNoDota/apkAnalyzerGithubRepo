package p004B;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: B.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0054g {

    /* JADX INFO: renamed from: a */
    public final DisplayCutout f76a;

    public C0054g(DisplayCutout displayCutout) {
        this.f76a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0054g.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f76a, ((C0054g) obj).f76a);
    }

    public final int hashCode() {
        return this.f76a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f76a + "}";
    }
}
