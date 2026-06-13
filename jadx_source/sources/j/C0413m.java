package j;

import android.widget.PopupWindow;

/* JADX INFO: renamed from: j.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0413m implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0414n f4175f;

    public C0413m(C0414n c0414n) {
        this.f4175f = c0414n;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f4175f.c();
    }
}
