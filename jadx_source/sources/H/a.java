package H;

import R1.o;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.g;
import k.f0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f445b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, Handler handler, int i3) {
        super(handler);
        this.f444a = i3;
        this.f445b = obj;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f444a) {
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
        switch (this.f444a) {
            case 2:
                g gVar = (g) this.f445b;
                if (!gVar.f4052u) {
                    if (Settings.Global.getFloat(gVar.f4037f, "transition_animation_scale", 1.0f) == 0.0f) {
                        gVar.f4043l |= 4;
                    } else {
                        gVar.f4043l &= -5;
                    }
                    ((FlutterJNI) gVar.f4034b.f115g).setAccessibilityFeatures(gVar.f4043l);
                    break;
                }
                break;
            default:
                super.onChange(z3, uri);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f0 f0Var) {
        super(new Handler());
        this.f444a = 0;
        this.f445b = f0Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3) {
        Cursor cursor;
        switch (this.f444a) {
            case 0:
                f0 f0Var = (f0) this.f445b;
                if (f0Var.f449g && (cursor = f0Var.f450h) != null && !cursor.isClosed()) {
                    f0Var.f448f = f0Var.f450h.requery();
                    break;
                }
                break;
            case 1:
                super.onChange(z3);
                o oVar = (o) this.f445b;
                if (oVar.f1532m != null) {
                    oVar.d();
                    break;
                }
                break;
            default:
                onChange(z3, null);
                break;
        }
    }
}
