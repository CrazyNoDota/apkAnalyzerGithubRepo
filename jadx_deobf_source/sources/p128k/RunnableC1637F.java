package p128k;

import java.lang.reflect.Field;
import p004B.AbstractC0024B;

/* JADX INFO: renamed from: k.F */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1637F implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4481f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC1640I f4482g;

    public /* synthetic */ RunnableC1637F(AbstractC1640I abstractC1640I, int i3) {
        this.f4481f = i3;
        this.f4482g = abstractC1640I;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC1640I abstractC1640I = this.f4482g;
        switch (this.f4481f) {
            case 0:
                C1642K c1642k = abstractC1640I.f4490h;
                if (c1642k != null) {
                    c1642k.setListSelectionHidden(true);
                    c1642k.requestLayout();
                }
                break;
            default:
                C1642K c1642k2 = abstractC1640I.f4490h;
                if (c1642k2 != null) {
                    Field field = AbstractC0024B.f28a;
                    if (c1642k2.isAttachedToWindow() && abstractC1640I.f4490h.getCount() > abstractC1640I.f4490h.getChildCount() && abstractC1640I.f4490h.getChildCount() <= Integer.MAX_VALUE) {
                        abstractC1640I.f4487A.setInputMethodMode(2);
                        abstractC1640I.mo3245c();
                        break;
                    }
                }
                break;
        }
    }
}
