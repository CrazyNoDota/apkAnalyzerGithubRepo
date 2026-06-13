package p027H;

import android.database.DataSetObserver;
import p128k.AbstractC1640I;
import p128k.ViewOnClickListenerC1668f0;

/* JADX INFO: renamed from: H.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0244b extends DataSetObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f478a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f479b;

    public /* synthetic */ C0244b(int i3, Object obj) {
        this.f478a = i3;
        this.f479b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f478a) {
            case 0:
                ViewOnClickListenerC1668f0 viewOnClickListenerC1668f0 = (ViewOnClickListenerC1668f0) this.f479b;
                viewOnClickListenerC1668f0.f480f = true;
                viewOnClickListenerC1668f0.notifyDataSetChanged();
                break;
            default:
                AbstractC1640I abstractC1640I = (AbstractC1640I) this.f479b;
                if (abstractC1640I.f4487A.isShowing()) {
                    abstractC1640I.mo3245c();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f478a) {
            case 0:
                ViewOnClickListenerC1668f0 viewOnClickListenerC1668f0 = (ViewOnClickListenerC1668f0) this.f479b;
                viewOnClickListenerC1668f0.f480f = false;
                viewOnClickListenerC1668f0.notifyDataSetInvalidated();
                break;
            default:
                ((AbstractC1640I) this.f479b).dismiss();
                break;
        }
    }
}
