package k;

import android.os.Handler;
import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public final class G implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f4285a;

    public G(I i3) {
        this.f4285a = i3;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i3) {
        if (i3 == 1) {
            I i4 = this.f4285a;
            if (i4.f4289A.getInputMethodMode() == 2 || i4.f4289A.getContentView() == null) {
                return;
            }
            Handler handler = i4.w;
            F f2 = i4.f4303s;
            handler.removeCallbacks(f2);
            f2.run();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i3, int i4, int i5) {
    }
}
