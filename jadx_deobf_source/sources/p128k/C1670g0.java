package p128k;

import android.util.Property;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: renamed from: k.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1670g0 extends Property {
    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((SwitchCompat) obj).f2371C);
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
    }
}
