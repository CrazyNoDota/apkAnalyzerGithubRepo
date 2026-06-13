package b0;

import B.C0011l;
import F0.u;
import I1.C;
import I1.E;
import R1.y;
import a2.C0134m;
import a2.C0136o;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.PointerIcon;
import android.view.View;
import b2.C0184a;
import c2.C0194a;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.D;
import d.C0297a;
import d2.InterfaceC0310a;
import java.io.IOException;
import java.util.Locale;
import k.d0;
import k.s0;
import k2.C0507h;
import t0.C0685a;
import t0.InterfaceC0686b;
import y0.C0738j;

/* JADX INFO: loaded from: classes.dex */
public final class o implements d.b, InterfaceC0686b, W0.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2762g;

    public /* synthetic */ o() {
        this.f2761f = 12;
    }

    public static o c(byte[] bArr, X0.o oVar) {
        if (oVar == null) {
            throw new NullPointerException("SecretKeyAccess required");
        }
        return new o(8, l1.a.a(bArr));
    }

    public static boolean e(int i3) {
        return (48 <= i3 && i3 <= 57) || i3 == 35 || i3 == 42;
    }

    public void a(String str) {
        C0184a c0184a = (C0184a) this.f2762g;
        InterfaceC0310a interfaceC0310a = (InterfaceC0310a) c0184a.f2767g;
        if (C0184a.f2765i == null) {
            y yVar = new y();
            yVar.put("alias", 1010);
            yVar.put("allScroll", 1013);
            yVar.put("basic", 1000);
            yVar.put("cell", 1006);
            yVar.put("click", 1002);
            yVar.put("contextMenu", 1001);
            yVar.put("copy", 1011);
            yVar.put("forbidden", 1012);
            yVar.put("grab", 1020);
            yVar.put("grabbing", 1021);
            yVar.put("help", 1003);
            yVar.put("move", 1013);
            yVar.put("none", 0);
            yVar.put("noDrop", 1012);
            yVar.put("precise", 1007);
            yVar.put("text", 1008);
            yVar.put("resizeColumn", 1014);
            yVar.put("resizeDown", 1015);
            yVar.put("resizeUpLeft", 1016);
            yVar.put("resizeDownRight", 1017);
            yVar.put("resizeLeft", 1014);
            yVar.put("resizeLeftRight", 1014);
            yVar.put("resizeRight", 1014);
            yVar.put("resizeRow", 1015);
            yVar.put("resizeUp", 1015);
            yVar.put("resizeUpDown", 1015);
            yVar.put("resizeUpLeft", 1017);
            yVar.put("resizeUpRight", 1016);
            yVar.put("resizeUpLeftDownRight", 1017);
            yVar.put("resizeUpRightDownLeft", 1016);
            yVar.put("verticalText", 1009);
            yVar.put("wait", 1004);
            yVar.put("zoomIn", 1018);
            yVar.put("zoomOut", 1019);
            C0184a.f2765i = yVar;
        }
        interfaceC0310a.setPointerIcon(PointerIcon.getSystemIcon(((R1.o) ((InterfaceC0310a) c0184a.f2767g)).getContext(), ((Integer) C0184a.f2765i.getOrDefault(str, 1000)).intValue()));
    }

    public r0.j b() {
        Context context = (Context) this.f2762g;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        r0.j jVar = new r0.j();
        jVar.f5349f = C0685a.a(r0.l.f5357a);
        o oVar = new o(13, context);
        jVar.f5350g = oVar;
        jVar.f5351h = C0685a.a(new C0184a(oVar, new s0.e(oVar, 0), 16, false));
        o oVar2 = jVar.f5350g;
        jVar.f5352i = new o(15, oVar2);
        o2.a aVarA = C0685a.a(new C0184a(jVar.f5352i, C0685a.a(new s0.e(oVar2, 1)), 18, false));
        jVar.f5353j = aVarA;
        y1.d dVar = new y1.d(21);
        o oVar3 = jVar.f5350g;
        C0507h c0507h = new C0507h(oVar3, aVarA, dVar, 5);
        o2.a aVar = jVar.f5349f;
        o2.a aVar2 = jVar.f5351h;
        E e = new E(aVar, aVar2, c0507h, aVarA, aVarA, 5);
        s0 s0Var = new s0();
        s0Var.f4467f = oVar3;
        s0Var.f4468g = aVar2;
        s0Var.f4469h = aVarA;
        s0Var.f4470i = c0507h;
        s0Var.f4471j = aVar;
        s0Var.f4472k = aVarA;
        s0Var.f4473l = aVarA;
        jVar.f5354k = C0685a.a(new C0507h(e, s0Var, new C(aVar, aVarA, c0507h, aVarA), 4));
        return jVar;
    }

    public String d(String str, String str2) {
        C0194a c0194a = (C0194a) this.f2762g;
        Context contextCreateConfigurationContext = c0194a.f2803b;
        if (str2 != null) {
            Locale localeA = C0194a.a(str2);
            Configuration configuration = new Configuration(c0194a.f2803b.getResources().getConfiguration());
            configuration.setLocale(localeA);
            contextCreateConfigurationContext = c0194a.f2803b.createConfigurationContext(configuration);
        }
        int identifier = contextCreateConfigurationContext.getResources().getIdentifier(str, "string", c0194a.f2803b.getPackageName());
        if (identifier != 0) {
            return contextCreateConfigurationContext.getResources().getString(identifier);
        }
        return null;
    }

    public void f(int i3, C0134m c0134m) {
        io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) this.f2762g;
        jVar.d();
        jVar.f3818f = c0134m;
        jVar.e = new C0011l(2, i3);
        jVar.f3820h.e(jVar);
        C c3 = c0134m.f2112j;
        jVar.f3820h = new io.flutter.plugin.editing.f(c3 != null ? (C0136o) c3.f514h : null, jVar.f3814a);
        jVar.e(c0134m);
        jVar.f3821i = true;
        if (jVar.e.f77b == 3) {
            jVar.f3828p = false;
        }
        jVar.f3825m = null;
        jVar.f3820h.a(jVar);
    }

    public void g(double d3, double d4, double[] dArr) {
        io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) this.f2762g;
        jVar.getClass();
        double[] dArr2 = new double[4];
        boolean z3 = dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d;
        double d5 = dArr[12];
        double d6 = dArr[15];
        double d7 = d5 / d6;
        dArr2[1] = d7;
        dArr2[0] = d7;
        double d8 = dArr[13] / d6;
        dArr2[3] = d8;
        dArr2[2] = d8;
        u uVar = new u(z3, dArr, dArr2);
        uVar.b(d3, 0.0d);
        uVar.b(d3, d4);
        uVar.b(0.0d, d4);
        double d9 = jVar.f3814a.getContext().getResources().getDisplayMetrics().density;
        jVar.f3825m = new Rect((int) (dArr2[0] * d9), (int) (dArr2[2] * d9), (int) Math.ceil(dArr2[1] * d9), (int) Math.ceil(dArr2[3] * d9));
    }

    @Override // o2.a
    public Object get() {
        switch (this.f2761f) {
            case 13:
                return this.f2762g;
            default:
                return new C0738j(Integer.valueOf(C0738j.f5577i).intValue(), (Context) ((o) this.f2762g).f2762g, "com.google.android.datatransport.events");
        }
    }

    @Override // d.b
    public void h(Object obj) {
        C0297a c0297a = (C0297a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f2762g;
        proxyBillingActivityV2.getClass();
        Intent intent = c0297a.f3287b;
        int i3 = AbstractC0244q0.d(intent, "ProxyBillingActivityV2").f4788a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f2809A;
        if (resultReceiver != null) {
            resultReceiver.send(i3, intent == null ? null : intent.getExtras());
        }
        int i4 = c0297a.f3286a;
        if (i4 != -1 || i3 != 0) {
            AbstractC0244q0.g("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i4 + " and billing's responseCode: " + i3);
        }
        proxyBillingActivityV2.finish();
    }

    public void i(C0136o c0136o) {
        C0136o c0136o2;
        int i3;
        int i4;
        io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) this.f2762g;
        View view = jVar.f3814a;
        if (!jVar.f3821i && (c0136o2 = jVar.f3827o) != null && (i3 = c0136o2.f2122d) >= 0 && (i4 = c0136o2.e) > i3) {
            int i5 = i4 - i3;
            int i6 = c0136o.e;
            int i7 = c0136o.f2122d;
            boolean z3 = true;
            if (i5 == i6 - i7) {
                int i8 = 0;
                while (true) {
                    if (i8 >= i5) {
                        z3 = false;
                        break;
                    } else if (c0136o2.f2119a.charAt(i8 + i3) != c0136o.f2119a.charAt(i8 + i7)) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            jVar.f3821i = z3;
        }
        jVar.f3827o = c0136o;
        jVar.f3820h.f(c0136o);
        if (jVar.f3821i) {
            jVar.f3815b.restartInput(view);
            jVar.f3821i = false;
        }
    }

    @Override // W0.a
    public Object m(W0.h hVar) throws IOException {
        ((e1.n) this.f2762g).getClass();
        Bundle bundle = (Bundle) hVar.d();
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null || (string = bundle.getString("unregistered")) != null) {
            return string;
        }
        String string2 = bundle.getString("error");
        if ("RST".equals(string2)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string2 != null) {
            throw new IOException(string2);
        }
        String strValueOf = String.valueOf(bundle);
        Log.w("FirebaseInstanceId", d0.c(new StringBuilder(strValueOf.length() + 21), "Unexpected response: ", strValueOf), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    public /* synthetic */ o(int i3, Object obj) {
        this.f2761f = i3;
        this.f2762g = obj;
    }

    public /* synthetic */ o(n nVar) {
        this.f2761f = 10;
        this.f2762g = (D) nVar.f2760f;
    }
}
