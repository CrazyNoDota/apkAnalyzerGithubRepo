package p027H;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.C1512g;
import p066R1.C0668o;
import p128k.ViewOnClickListenerC1668f0;

/* JADX INFO: renamed from: H.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0243a extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f476a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f477b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0243a(Object obj, Handler handler, int i3) {
        super(handler);
        this.f476a = i3;
        this.f477b = obj;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f476a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z3, Uri uri) {
        switch (this.f476a) {
            case 2:
                C1512g c1512g = (C1512g) this.f477b;
                if (!c1512g.f4238u) {
                    if (Settings.Global.getFloat(c1512g.f4223f, "transition_animation_scale", 1.0f) == 0.0f) {
                        c1512g.f4229l |= 4;
                    } else {
                        c1512g.f4229l &= -5;
                    }
                    ((FlutterJNI) c1512g.f4219b.f124g).setAccessibilityFeatures(c1512g.f4229l);
                    break;
                }
                break;
            default:
                super.onChange(z3, uri);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0243a(ViewOnClickListenerC1668f0 viewOnClickListenerC1668f0) {
        super(new Handler());
        this.f476a = 0;
        this.f477b = viewOnClickListenerC1668f0;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3) {
        Cursor cursor;
        switch (this.f476a) {
            case 0:
                ViewOnClickListenerC1668f0 viewOnClickListenerC1668f0 = (ViewOnClickListenerC1668f0) this.f477b;
                if (viewOnClickListenerC1668f0.f481g && (cursor = viewOnClickListenerC1668f0.f482h) != null && !cursor.isClosed()) {
                    viewOnClickListenerC1668f0.f480f = viewOnClickListenerC1668f0.f482h.requery();
                    break;
                }
                break;
            case 1:
                super.onChange(z3);
                C0668o c0668o = (C0668o) this.f477b;
                if (c0668o.f1597m != null) {
                    c0668o.m1249d();
                    break;
                }
                break;
            default:
                onChange(z3, null);
                break;
        }
    }
}
