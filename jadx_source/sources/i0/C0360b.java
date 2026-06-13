package i0;

import A2.g;
import A2.i;
import androidx.window.extensions.layout.WindowLayoutInfo;
import p2.C0638h;
import z2.l;

/* JADX INFO: renamed from: i0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0360b extends g implements l {
    public C0360b(f fVar) {
        super(1, fVar, f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0);
    }

    @Override // z2.l
    public final Object j(Object obj) {
        WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) obj;
        i.e(windowLayoutInfo, "p0");
        ((f) this.f4g).accept(windowLayoutInfo);
        return C0638h.f5170a;
    }
}
