package j0;

import androidx.window.sidecar.SidecarDisplayFeature;
import z2.l;

/* JADX INFO: loaded from: classes.dex */
public final class c extends A2.j implements l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f4206g = new c(1);

    @Override // z2.l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean j(SidecarDisplayFeature sidecarDisplayFeature) {
        A2.i.e(sidecarDisplayFeature, "$this$require");
        return Boolean.valueOf((sidecarDisplayFeature.getRect().width() == 0 && sidecarDisplayFeature.getRect().height() == 0) ? false : true);
    }
}
