package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: androidx.appcompat.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC0890a implements View.OnClickListener {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SearchView f2448f;

    public ViewOnClickListenerC0890a(SearchView searchView) {
        this.f2448f = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SearchView searchView = this.f2448f;
        ImageView imageView = searchView.f2361y;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f2357u;
        if (view == imageView) {
            searchView.m1753u(false);
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
            View.OnClickListener onClickListener = searchView.f2339Q;
            if (onClickListener != null) {
                onClickListener.onClick(searchView);
                return;
            }
            return;
        }
        if (view == searchView.f2323A) {
            searchView.m1743k();
            return;
        }
        if (view == searchView.f2362z) {
            searchView.m1747o();
            return;
        }
        if (view != searchView.f2324B) {
            if (view == searchAutoComplete) {
                searchView.m1742j();
                return;
            }
            return;
        }
        SearchableInfo searchableInfo = searchView.f2352g0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    searchView.getContext().startActivity(searchView.m1741i(searchView.f2336N, searchableInfo));
                }
            } else {
                Intent intent = new Intent(searchView.f2335M);
                ComponentName searchActivity = searchableInfo.getSearchActivity();
                intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                searchView.getContext().startActivity(intent);
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }
}
