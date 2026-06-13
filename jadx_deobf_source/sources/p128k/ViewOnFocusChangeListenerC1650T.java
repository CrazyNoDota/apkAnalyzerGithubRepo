package p128k;

import android.view.View;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: k.T */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnFocusChangeListenerC1650T implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SearchView f4534a;

    public ViewOnFocusChangeListenerC1650T(SearchView searchView) {
        this.f4534a = searchView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z3) {
        SearchView searchView = this.f4534a;
        View.OnFocusChangeListener onFocusChangeListener = searchView.f2338P;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, z3);
        }
    }
}
