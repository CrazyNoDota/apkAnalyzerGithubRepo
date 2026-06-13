package j0;

import androidx.window.sidecar.SidecarDisplayFeature;
import z2.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends A2.j implements l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f4205g = new b(1);

    @Override // z2.l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean j(SidecarDisplayFeature sidecarDisplayFeature) {
        A2.i.e(sidecarDisplayFeature, "$this$require");
        boolean z3 = true;
        if (sidecarDisplayFeature.getType() != 1 && sidecarDisplayFeature.getType() != 2) {
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }
}
