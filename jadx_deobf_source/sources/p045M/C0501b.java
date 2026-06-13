package p045M;

import android.content.Context;
import java.io.File;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p066R1.C0666m;
import p113g0.C1364b;
import p117h0.InterfaceC1390a;
import p150p2.C1949h;
import p184z2.InterfaceC2188a;

/* JADX INFO: renamed from: M.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0501b extends AbstractC0012j implements InterfaceC2188a {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f1180g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f1181h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object f1182i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0501b(Object obj, int i3, Object obj2) {
        super(0);
        this.f1180g = i3;
        this.f1181h = obj;
        this.f1182i = obj2;
    }

    @Override // p184z2.InterfaceC2188a
    /* JADX INFO: renamed from: a */
    public final Object mo901a() {
        switch (this.f1180g) {
            case 0:
                Context context = (Context) this.f1181h;
                ((C0502c) this.f1182i).getClass();
                String strConcat = "FlutterSharedPreferences".concat(".preferences_pb");
                AbstractC0011i.m26e(strConcat, "fileName");
                return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(strConcat));
            default:
                ((InterfaceC1390a) ((C1364b) this.f1181h).f3598g).mo3054a((C0666m) this.f1182i);
                return C1949h.f5410a;
        }
    }
}
