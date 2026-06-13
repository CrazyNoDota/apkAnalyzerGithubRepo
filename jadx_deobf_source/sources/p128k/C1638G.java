package p128k;

import android.os.Handler;
import android.widget.AbsListView;

/* JADX INFO: renamed from: k.G */
/* JADX INFO: loaded from: classes.dex */
public final class C1638G implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1640I f4483a;

    public C1638G(AbstractC1640I abstractC1640I) {
        this.f4483a = abstractC1640I;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i3) {
        if (i3 == 1) {
            AbstractC1640I abstractC1640I = this.f4483a;
            if (abstractC1640I.f4487A.getInputMethodMode() == 2 || abstractC1640I.f4487A.getContentView() == null) {
                return;
            }
            Handler handler = abstractC1640I.f4505w;
            RunnableC1637F runnableC1637F = abstractC1640I.f4501s;
            handler.removeCallbacks(runnableC1637F);
            runnableC1637F.run();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i3, int i4, int i5) {
    }
}
