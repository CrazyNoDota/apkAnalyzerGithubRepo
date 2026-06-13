package C0;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public class o extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public o(Status status) {
        int i3 = status.f2825a;
        String str = status.f2826b;
        super(i3 + ": " + (str == null ? "" : str));
    }
}
