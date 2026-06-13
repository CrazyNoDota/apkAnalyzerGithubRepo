package p128k;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: k.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C1648Q implements TextWatcher {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SearchView f4531f;

    public C1648Q(SearchView searchView) {
        this.f4531f = searchView;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        SearchView searchView = this.f4531f;
        Editable text = searchView.f2357u.getText();
        searchView.f2349d0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        searchView.m1752t(!zIsEmpty);
        int i6 = 8;
        if (searchView.f2348c0 && !searchView.f2341S && zIsEmpty) {
            searchView.f2362z.setVisibility(8);
            i6 = 0;
        }
        searchView.f2324B.setVisibility(i6);
        searchView.m1748p();
        searchView.m1751s();
        charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
    }
}
