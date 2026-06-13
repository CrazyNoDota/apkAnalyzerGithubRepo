package p053O;

import p009C0.C0098d;

/* JADX INFO: renamed from: O.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0581c implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1342f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0584f f1343g;

    public /* synthetic */ RunnableC0581c(DialogInterfaceOnCancelListenerC0584f dialogInterfaceOnCancelListenerC0584f, int i3) {
        this.f1342f = i3;
        this.f1343g = dialogInterfaceOnCancelListenerC0584f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1342f) {
            case 0:
                this.f1343g.f1357p.onDismiss(null);
                break;
            default:
                DialogInterfaceOnCancelListenerC0584f dialogInterfaceOnCancelListenerC0584f = this.f1343g;
                if (dialogInterfaceOnCancelListenerC0584f.f1351j != null) {
                    if (dialogInterfaceOnCancelListenerC0584f.f1351j == null) {
                        C0098d c0098d = new C0098d(5, false);
                        Object obj = DialogInterfaceOnCancelListenerC0584f.f1346u;
                        c0098d.f125h = obj;
                        c0098d.f124g = obj;
                        c0098d.f126i = obj;
                        dialogInterfaceOnCancelListenerC0584f.f1351j = c0098d;
                    }
                    dialogInterfaceOnCancelListenerC0584f.f1351j.getClass();
                }
                break;
        }
    }
}
