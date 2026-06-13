package p128k;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import kz.oigroup.sapar.R;

/* JADX INFO: renamed from: k.U */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC1651U implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SearchView f4535a;

    public ViewOnLayoutChangeListenerC1651U(SearchView searchView) {
        this.f4535a = searchView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        SearchView searchView = this.f4535a;
        View view2 = searchView.f2325C;
        if (view2.getWidth() > 1) {
            Resources resources = searchView.getContext().getResources();
            int paddingLeft = searchView.f2359w.getPaddingLeft();
            Rect rect = new Rect();
            boolean zM3608a = AbstractC1700v0.m3608a(searchView);
            int dimensionPixelSize = searchView.f2340R ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f2357u;
            searchAutoComplete.getDropDownBackground().getPadding(rect);
            searchAutoComplete.setDropDownHorizontalOffset(zM3608a ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }
}
