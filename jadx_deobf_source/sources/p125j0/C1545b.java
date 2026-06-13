package p125j0;

import androidx.window.sidecar.SidecarDisplayFeature;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: j0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1545b extends AbstractC0012j implements InterfaceC2199l {

    /* JADX INFO: renamed from: g */
    public static final C1545b f4402g = new C1545b(1);

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean mo32j(SidecarDisplayFeature sidecarDisplayFeature) {
        AbstractC0011i.m26e(sidecarDisplayFeature, "$this$require");
        boolean z3 = true;
        if (sidecarDisplayFeature.getType() != 1 && sidecarDisplayFeature.getType() != 2) {
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }
}
