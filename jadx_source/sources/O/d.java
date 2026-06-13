package O;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class d implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f1292f;

    public d(f fVar) {
        this.f1292f = fVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f1292f.getClass();
    }
}
