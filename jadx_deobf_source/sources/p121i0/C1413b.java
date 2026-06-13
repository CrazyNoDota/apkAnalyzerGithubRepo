package p121i0;

import androidx.window.extensions.layout.WindowLayoutInfo;
import p003A2.AbstractC0009g;
import p003A2.AbstractC0011i;
import p150p2.C1949h;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: i0.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1413b extends AbstractC0009g implements InterfaceC2199l {
    public C1413b(C1417f c1417f) {
        super(1, c1417f, C1417f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0);
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) obj;
        AbstractC0011i.m26e(windowLayoutInfo, "p0");
        ((C1417f) this.f4g).accept(windowLayoutInfo);
        return C1949h.f5410a;
    }
}
