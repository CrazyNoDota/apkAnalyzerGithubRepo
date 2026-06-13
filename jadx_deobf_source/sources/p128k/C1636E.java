package p128k;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: k.E */
/* JADX INFO: loaded from: classes.dex */
public final class C1636E implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4479f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f4480g;

    public /* synthetic */ C1636E(int i3, Object obj) {
        this.f4479f = i3;
        this.f4480g = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i3, long j3) {
        C1642K c1642k;
        switch (this.f4479f) {
            case 0:
                if (i3 != -1 && (c1642k = ((AbstractC1640I) this.f4480g).f4490h) != null) {
                    c1642k.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) this.f4480g).m1745m(i3);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i3 = this.f4479f;
    }

    /* JADX INFO: renamed from: a */
    private final void m3540a(AdapterView adapterView) {
    }

    /* JADX INFO: renamed from: b */
    private final void m3541b(AdapterView adapterView) {
    }
}
