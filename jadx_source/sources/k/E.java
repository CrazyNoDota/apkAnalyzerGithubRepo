package k;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class E implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4282g;

    public /* synthetic */ E(int i3, Object obj) {
        this.f4281f = i3;
        this.f4282g = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i3, long j3) {
        K k3;
        switch (this.f4281f) {
            case 0:
                if (i3 != -1 && (k3 = ((I) this.f4282g).f4292h) != null) {
                    k3.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) this.f4282g).m(i3);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i3 = this.f4281f;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }
}
