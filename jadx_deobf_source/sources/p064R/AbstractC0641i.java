package p064R;

import android.view.Choreographer;

/* JADX INFO: renamed from: R.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0641i {
    /* JADX INFO: renamed from: a */
    public static void m1206a(final Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: R.h
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j3) {
                runnable.run();
            }
        });
    }
}
