package p053O;

import android.content.DialogInterface;

/* JADX INFO: renamed from: O.e */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnDismissListenerC0583e implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0584f f1345f;

    public DialogInterfaceOnDismissListenerC0583e(DialogInterfaceOnCancelListenerC0584f dialogInterfaceOnCancelListenerC0584f) {
        this.f1345f = dialogInterfaceOnCancelListenerC0584f;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f1345f.getClass();
    }
}
