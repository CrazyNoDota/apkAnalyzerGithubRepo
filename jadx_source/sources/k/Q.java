package k;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements TextWatcher {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SearchView f4330f;

    public Q(SearchView searchView) {
        this.f4330f = searchView;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        SearchView searchView = this.f4330f;
        Editable text = searchView.f2247u.getText();
        searchView.f2240d0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        searchView.t(!zIsEmpty);
        int i6 = 8;
        if (searchView.f2239c0 && !searchView.f2232S && zIsEmpty) {
            searchView.f2251z.setVisibility(8);
            i6 = 0;
        }
        searchView.f2216B.setVisibility(i6);
        searchView.p();
        searchView.s();
        charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
    }
}
