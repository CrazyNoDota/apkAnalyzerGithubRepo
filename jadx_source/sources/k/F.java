package k;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class F implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ I f4284g;

    public /* synthetic */ F(I i3, int i4) {
        this.f4283f = i4;
        this.f4284g = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I i3 = this.f4284g;
        switch (this.f4283f) {
            case 0:
                K k3 = i3.f4292h;
                if (k3 != null) {
                    k3.setListSelectionHidden(true);
                    k3.requestLayout();
                }
                break;
            default:
                K k4 = i3.f4292h;
                if (k4 != null) {
                    Field field = B.B.f28a;
                    if (k4.isAttachedToWindow() && i3.f4292h.getCount() > i3.f4292h.getChildCount() && i3.f4292h.getChildCount() <= Integer.MAX_VALUE) {
                        i3.f4289A.setInputMethodMode(2);
                        i3.c();
                        break;
                    }
                }
                break;
        }
    }
}
