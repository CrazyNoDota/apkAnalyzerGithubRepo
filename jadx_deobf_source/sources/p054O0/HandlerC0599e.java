package p054O0;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: O0.e */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC0599e extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0599e(Looper looper, int i3) {
        super(looper);
        switch (i3) {
            case 2:
                super(looper);
                Looper.getMainLooper();
                break;
            default:
                Looper.getMainLooper();
                break;
        }
    }
}
