package androidx.appcompat.widget;

import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: androidx.appcompat.widget.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0892c implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SearchView.SearchAutoComplete f2450f;

    public RunnableC0892c(SearchView.SearchAutoComplete searchAutoComplete) {
        this.f2450f = searchAutoComplete;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchView.SearchAutoComplete searchAutoComplete = this.f2450f;
        if (searchAutoComplete.f2365k) {
            ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
            searchAutoComplete.f2365k = false;
        }
    }
}
