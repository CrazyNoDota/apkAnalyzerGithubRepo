package k;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class S implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SearchView f4332g;

    public /* synthetic */ S(SearchView searchView, int i3) {
        this.f4331f = i3;
        this.f4332g = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4331f) {
            case 0:
                this.f4332g.q();
                break;
            default:
                H.c cVar = this.f4332g.f2233T;
                if (cVar instanceof f0) {
                    cVar.b(null);
                }
                break;
        }
    }
}
