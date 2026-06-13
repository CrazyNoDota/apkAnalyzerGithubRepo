package T;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: T.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0111j implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ThreadLocal f1766j = new ThreadLocal();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final S2.e f1767k = new S2.e(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f1768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f1771i;

    public final void a(RecyclerView recyclerView, int i3, int i4) {
        if (recyclerView.f2671r && this.f1769g == 0) {
            this.f1769g = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C0109h c0109h = recyclerView.f2650b0;
        c0109h.f1759a = i3;
        c0109h.f1760b = i4;
    }

    public final void b(long j3) {
        C0110i c0110i;
        RecyclerView recyclerView;
        ArrayList arrayList = this.f1768f;
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = (RecyclerView) arrayList.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                C0109h c0109h = recyclerView2.f2650b0;
                c0109h.f1761c = 0;
                i3 += c0109h.f1761c;
            }
        }
        ArrayList arrayList2 = this.f1771i;
        arrayList2.ensureCapacity(i3);
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i5);
            if (recyclerView3.getWindowVisibility() == 0) {
                C0109h c0109h2 = recyclerView3.f2650b0;
                Math.abs(c0109h2.f1759a);
                Math.abs(c0109h2.f1760b);
                if (c0109h2.f1761c * 2 > 0) {
                    if (arrayList2.size() <= 0) {
                        arrayList2.add(new C0110i());
                    }
                    throw null;
                }
            }
        }
        Collections.sort(arrayList2, f1767k);
        if (arrayList2.size() <= 0 || (recyclerView = (c0110i = (C0110i) arrayList2.get(0)).f1765d) == null) {
            return;
        }
        int i6 = c0110i.e;
        if (recyclerView.f2659i.C() > 0) {
            RecyclerView.j(recyclerView.f2659i.B(0));
            throw null;
        }
        z zVar = recyclerView.f2654f;
        try {
            recyclerView.f2628B++;
            zVar.a(i6);
            throw null;
        } catch (Throwable th) {
            int i7 = recyclerView.f2628B - 1;
            recyclerView.f2628B = i7;
            if (i7 < 1) {
                recyclerView.f2628B = 0;
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i3 = x.d.f5500a;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f1768f;
            if (arrayList.isEmpty()) {
                this.f1769g = 0L;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i4);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f1769g = 0L;
                Trace.endSection();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f1770h);
                this.f1769g = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.f1769g = 0L;
            int i5 = x.d.f5500a;
            Trace.endSection();
            throw th;
        }
    }
}
