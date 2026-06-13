package p128k;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: k.V */
/* JADX INFO: loaded from: classes.dex */
public final class C1652V implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SearchView f4536a;

    public C1652V(SearchView searchView) {
        this.f4536a = searchView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
        this.f4536a.m1747o();
        return true;
    }
}
