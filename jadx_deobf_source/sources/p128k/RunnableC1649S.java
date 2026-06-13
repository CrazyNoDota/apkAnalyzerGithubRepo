package p128k;

import androidx.appcompat.widget.SearchView;
import p027H.AbstractC0245c;

/* JADX INFO: renamed from: k.S */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1649S implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4532f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ SearchView f4533g;

    public /* synthetic */ RunnableC1649S(SearchView searchView, int i3) {
        this.f4532f = i3;
        this.f4533g = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4532f) {
            case 0:
                this.f4533g.m1749q();
                break;
            default:
                AbstractC0245c abstractC0245c = this.f4533g.f2342T;
                if (abstractC0245c instanceof ViewOnClickListenerC1668f0) {
                    abstractC0245c.mo660b(null);
                }
                break;
        }
    }
}
