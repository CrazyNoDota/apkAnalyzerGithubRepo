package p124j;

import android.widget.PopupWindow;

/* JADX INFO: renamed from: j.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1536m implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1537n f4369f;

    public C1536m(C1537n c1537n) {
        this.f4369f = c1537n;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f4369f.mo3296c();
    }
}
