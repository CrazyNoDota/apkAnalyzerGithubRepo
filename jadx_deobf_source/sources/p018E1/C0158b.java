package p018E1;

import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import p066R1.AbstractActivityC0657d;

/* JADX INFO: renamed from: E1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0158b {

    /* JADX INFO: renamed from: a */
    public int f250a;

    /* JADX INFO: renamed from: b */
    public Object f251b;

    /* JADX INFO: renamed from: c */
    public Object f252c;

    public C0158b(int i3, String str, ArrayList arrayList) {
        this.f250a = i3;
        this.f251b = str;
        this.f252c = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public C0159c m518a() {
        if (!"".isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(""));
        }
        return new C0159c(((Long) this.f252c).longValue(), (String) this.f251b, this.f250a);
    }

    /* JADX INFO: renamed from: b */
    public int m519b() {
        if (Build.VERSION.SDK_INT < 35) {
            return 2;
        }
        AbstractActivityC0657d abstractActivityC0657d = (AbstractActivityC0657d) this.f251b;
        int i3 = this.f250a;
        View viewFindViewById = abstractActivityC0657d.findViewById(i3);
        if (viewFindViewById != null) {
            return viewFindViewById.getContentSensitivity();
        }
        throw new IllegalArgumentException("FlutterView with ID " + i3 + "not found");
    }

    /* JADX INFO: renamed from: c */
    public void m520c(int i3) {
        if (Build.VERSION.SDK_INT < 35) {
            throw new IllegalStateException("isSupported() should be called before attempting to set content sensitivity as it is not supported on this device.");
        }
        AbstractActivityC0657d abstractActivityC0657d = (AbstractActivityC0657d) this.f251b;
        int i4 = this.f250a;
        View viewFindViewById = abstractActivityC0657d.findViewById(i4);
        if (viewFindViewById == null) {
            throw new IllegalArgumentException("FlutterView with ID " + i4 + "not found");
        }
        if (viewFindViewById.getContentSensitivity() == i3) {
            return;
        }
        viewFindViewById.setContentSensitivity(i3);
        viewFindViewById.invalidate();
    }
}
