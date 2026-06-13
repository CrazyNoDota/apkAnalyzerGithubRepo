package p125j0;

import androidx.window.sidecar.SidecarDisplayFeature;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: j0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1547d extends AbstractC0012j implements InterfaceC2199l {

    /* JADX INFO: renamed from: g */
    public static final C1547d f4404g = new C1547d(1);

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean mo32j(SidecarDisplayFeature sidecarDisplayFeature) {
        AbstractC0011i.m26e(sidecarDisplayFeature, "$this$require");
        boolean z3 = true;
        if (sidecarDisplayFeature.getType() == 1 && sidecarDisplayFeature.getRect().width() != 0 && sidecarDisplayFeature.getRect().height() != 0) {
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }
}
