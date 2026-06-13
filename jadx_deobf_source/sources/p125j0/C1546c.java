package p125j0;

import androidx.window.sidecar.SidecarDisplayFeature;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: j0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1546c extends AbstractC0012j implements InterfaceC2199l {

    /* JADX INFO: renamed from: g */
    public static final C1546c f4403g = new C1546c(1);

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean mo32j(SidecarDisplayFeature sidecarDisplayFeature) {
        AbstractC0011i.m26e(sidecarDisplayFeature, "$this$require");
        return Boolean.valueOf((sidecarDisplayFeature.getRect().width() == 0 && sidecarDisplayFeature.getRect().height() == 0) ? false : true);
    }
}
