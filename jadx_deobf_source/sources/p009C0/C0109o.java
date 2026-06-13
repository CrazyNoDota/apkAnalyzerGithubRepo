package p009C0;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: C0.o */
/* JADX INFO: loaded from: classes.dex */
public class C0109o extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public C0109o(Status status) {
        int i3 = status.f2961a;
        String str = status.f2962b;
        super(i3 + ": " + (str == null ? "" : str));
    }
}
