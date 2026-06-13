package O;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class e implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f1293f;

    public e(f fVar) {
        this.f1293f = fVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f1293f.getClass();
    }
}
