package p128k;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: k.W */
/* JADX INFO: loaded from: classes.dex */
public final class C1653W implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SearchView f4537f;

    public C1653W(SearchView searchView) {
        this.f4537f = searchView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
        this.f4537f.m1744l(i3);
    }
}
