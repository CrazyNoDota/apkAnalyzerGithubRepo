package E1;

import R1.AbstractActivityC0099d;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f235c;

    public b(int i3, String str, ArrayList arrayList) {
        this.f233a = i3;
        this.f234b = str;
        this.f235c = arrayList;
    }

    public c a() {
        if (!"".isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(""));
        }
        return new c(((Long) this.f235c).longValue(), (String) this.f234b, this.f233a);
    }

    public int b() {
        if (Build.VERSION.SDK_INT < 35) {
            return 2;
        }
        AbstractActivityC0099d abstractActivityC0099d = (AbstractActivityC0099d) this.f234b;
        int i3 = this.f233a;
        View viewFindViewById = abstractActivityC0099d.findViewById(i3);
        if (viewFindViewById != null) {
            return viewFindViewById.getContentSensitivity();
        }
        throw new IllegalArgumentException("FlutterView with ID " + i3 + "not found");
    }

    public void c(int i3) {
        if (Build.VERSION.SDK_INT < 35) {
            throw new IllegalStateException("isSupported() should be called before attempting to set content sensitivity as it is not supported on this device.");
        }
        AbstractActivityC0099d abstractActivityC0099d = (AbstractActivityC0099d) this.f234b;
        int i4 = this.f233a;
        View viewFindViewById = abstractActivityC0099d.findViewById(i4);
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
