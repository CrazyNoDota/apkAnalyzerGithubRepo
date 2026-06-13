package M;

import R1.m;
import android.content.Context;
import g0.C0321b;
import h0.InterfaceC0342a;
import java.io.File;
import p2.C0638h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends A2.j implements z2.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f1134i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, int i3, Object obj2) {
        super(0);
        this.f1132g = i3;
        this.f1133h = obj;
        this.f1134i = obj2;
    }

    @Override // z2.a
    public final Object a() {
        switch (this.f1132g) {
            case 0:
                Context context = (Context) this.f1133h;
                ((c) this.f1134i).getClass();
                String strConcat = "FlutterSharedPreferences".concat(".preferences_pb");
                A2.i.e(strConcat, "fileName");
                return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(strConcat));
            default:
                ((InterfaceC0342a) ((C0321b) this.f1133h).f3444g).a((m) this.f1134i);
                return C0638h.f5170a;
        }
    }
}
