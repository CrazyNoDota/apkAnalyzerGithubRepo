package p096b0;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.PointerIcon;
import android.view.View;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.AbstractC1064D;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import io.flutter.plugin.editing.C1470f;
import io.flutter.plugin.editing.C1474j;
import java.io.IOException;
import java.util.Locale;
import p004B.C0059l;
import p021F0.C0186u;
import p033I1.C0271C;
import p033I1.C0273E;
import p066R1.C0668o;
import p066R1.C0678y;
import p081W0.AbstractC0804h;
import p081W0.InterfaceC0797a;
import p084X0.C0831o;
import p094a2.C0887m;
import p094a2.C0889o;
import p098b2.C1024a;
import p102c2.C1053a;
import p103d.C1305a;
import p103d.InterfaceC1306b;
import p106d2.InterfaceC1323a;
import p108e1.C1338n;
import p128k.AbstractC1664d0;
import p128k.C1694s0;
import p131k2.C1744h;
import p133l1.C1767a;
import p146o2.InterfaceC1913a;
import p156r0.AbstractC2035l;
import p156r0.C2033j;
import p159s0.C2061e;
import p162t0.C2071a;
import p162t0.InterfaceC2072b;
import p179y0.C2165j;
import p180y1.C2169d;

/* JADX INFO: renamed from: b0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1022o implements InterfaceC1306b, InterfaceC2072b, InterfaceC0797a {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f2896f;

    /* JADX INFO: renamed from: g */
    public Object f2897g;

    public /* synthetic */ C1022o() {
        this.f2896f = 12;
    }

    /* JADX INFO: renamed from: c */
    public static C1022o m2209c(byte[] bArr, C0831o c0831o) {
        if (c0831o == null) {
            throw new NullPointerException("SecretKeyAccess required");
        }
        return new C1022o(8, C1767a.m3668a(bArr));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2210e(int i3) {
        return (48 <= i3 && i3 <= 57) || i3 == 35 || i3 == 42;
    }

    /* JADX INFO: renamed from: a */
    public void m2211a(String str) {
        C1024a c1024a = (C1024a) this.f2897g;
        InterfaceC1323a interfaceC1323a = (InterfaceC1323a) c1024a.f2902g;
        if (C1024a.f2900i == null) {
            C0678y c0678y = new C0678y();
            c0678y.put("alias", 1010);
            c0678y.put("allScroll", 1013);
            c0678y.put("basic", 1000);
            c0678y.put("cell", 1006);
            c0678y.put("click", 1002);
            c0678y.put("contextMenu", 1001);
            c0678y.put("copy", 1011);
            c0678y.put("forbidden", 1012);
            c0678y.put("grab", 1020);
            c0678y.put("grabbing", 1021);
            c0678y.put("help", 1003);
            c0678y.put("move", 1013);
            c0678y.put("none", 0);
            c0678y.put("noDrop", 1012);
            c0678y.put("precise", 1007);
            c0678y.put("text", 1008);
            c0678y.put("resizeColumn", 1014);
            c0678y.put("resizeDown", 1015);
            c0678y.put("resizeUpLeft", 1016);
            c0678y.put("resizeDownRight", 1017);
            c0678y.put("resizeLeft", 1014);
            c0678y.put("resizeLeftRight", 1014);
            c0678y.put("resizeRight", 1014);
            c0678y.put("resizeRow", 1015);
            c0678y.put("resizeUp", 1015);
            c0678y.put("resizeUpDown", 1015);
            c0678y.put("resizeUpLeft", 1017);
            c0678y.put("resizeUpRight", 1016);
            c0678y.put("resizeUpLeftDownRight", 1017);
            c0678y.put("resizeUpRightDownLeft", 1016);
            c0678y.put("verticalText", 1009);
            c0678y.put("wait", 1004);
            c0678y.put("zoomIn", 1018);
            c0678y.put("zoomOut", 1019);
            C1024a.f2900i = c0678y;
        }
        interfaceC1323a.setPointerIcon(PointerIcon.getSystemIcon(((C0668o) ((InterfaceC1323a) c1024a.f2902g)).getContext(), ((Integer) C1024a.f2900i.getOrDefault(str, 1000)).intValue()));
    }

    /* JADX INFO: renamed from: b */
    public C2033j m2212b() {
        Context context = (Context) this.f2897g;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        C2033j c2033j = new C2033j();
        c2033j.f5600f = C2071a.m3914a(AbstractC2035l.f5608a);
        C1022o c1022o = new C1022o(13, context);
        c2033j.f5601g = c1022o;
        c2033j.f5602h = C2071a.m3914a(new C1024a(c1022o, new C2061e(c1022o, 0), 16, false));
        C1022o c1022o2 = c2033j.f5601g;
        c2033j.f5603i = new C1022o(15, c1022o2);
        InterfaceC1913a interfaceC1913aM3914a = C2071a.m3914a(new C1024a(c2033j.f5603i, C2071a.m3914a(new C2061e(c1022o2, 1)), 18, false));
        c2033j.f5604j = interfaceC1913aM3914a;
        C2169d c2169d = new C2169d(21);
        C1022o c1022o3 = c2033j.f5601g;
        C1744h c1744h = new C1744h(c1022o3, interfaceC1913aM3914a, c2169d, 5);
        InterfaceC1913a interfaceC1913a = c2033j.f5600f;
        InterfaceC1913a interfaceC1913a2 = c2033j.f5602h;
        C0273E c0273e = new C0273E(interfaceC1913a, interfaceC1913a2, c1744h, interfaceC1913aM3914a, interfaceC1913aM3914a, 5);
        C1694s0 c1694s0 = new C1694s0();
        c1694s0.f4678f = c1022o3;
        c1694s0.f4679g = interfaceC1913a2;
        c1694s0.f4680h = interfaceC1913aM3914a;
        c1694s0.f4681i = c1744h;
        c1694s0.f4682j = interfaceC1913a;
        c1694s0.f4683k = interfaceC1913aM3914a;
        c1694s0.f4684l = interfaceC1913aM3914a;
        c2033j.f5605k = C2071a.m3914a(new C1744h(c0273e, c1694s0, new C0271C(interfaceC1913a, interfaceC1913aM3914a, c1744h, interfaceC1913aM3914a), 4));
        return c2033j;
    }

    /* JADX INFO: renamed from: d */
    public String m2213d(String str, String str2) {
        C1053a c1053a = (C1053a) this.f2897g;
        Context contextCreateConfigurationContext = c1053a.f2939b;
        if (str2 != null) {
            Locale localeM2262a = C1053a.m2262a(str2);
            Configuration configuration = new Configuration(c1053a.f2939b.getResources().getConfiguration());
            configuration.setLocale(localeM2262a);
            contextCreateConfigurationContext = c1053a.f2939b.createConfigurationContext(configuration);
        }
        int identifier = contextCreateConfigurationContext.getResources().getIdentifier(str, "string", c1053a.f2939b.getPackageName());
        if (identifier != 0) {
            return contextCreateConfigurationContext.getResources().getString(identifier);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public void m2214f(int i3, C0887m c0887m) {
        C1474j c1474j = (C1474j) this.f2897g;
        c1474j.m3138d();
        c1474j.f3995f = c0887m;
        c1474j.f3994e = new C0059l(2, i3);
        c1474j.f3997h.m3103e(c1474j);
        C0271C c0271c = c0887m.f2216j;
        c1474j.f3997h = new C1470f(c0271c != null ? (C0889o) c0271c.f548h : null, c1474j.f3990a);
        c1474j.m3139e(c0887m);
        c1474j.f3998i = true;
        if (c1474j.f3994e.f83b == 3) {
            c1474j.f4005p = false;
        }
        c1474j.f4002m = null;
        c1474j.f3997h.m3099a(c1474j);
    }

    /* JADX INFO: renamed from: g */
    public void m2215g(double d3, double d4, double[] dArr) {
        C1474j c1474j = (C1474j) this.f2897g;
        c1474j.getClass();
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
        C0186u c0186u = new C0186u(z3, dArr, dArr2);
        c0186u.m572b(d3, 0.0d);
        c0186u.m572b(d3, d4);
        c0186u.m572b(0.0d, d4);
        double d9 = c1474j.f3990a.getContext().getResources().getDisplayMetrics().density;
        c1474j.f4002m = new Rect((int) (dArr2[0] * d9), (int) (dArr2[2] * d9), (int) Math.ceil(dArr2[1] * d9), (int) Math.ceil(dArr2[3] * d9));
    }

    @Override // p146o2.InterfaceC1913a
    public Object get() {
        switch (this.f2896f) {
            case 13:
                return this.f2897g;
            default:
                return new C2165j(Integer.valueOf(C2165j.f5840i).intValue(), (Context) ((C1022o) this.f2897g).f2897g, "com.google.android.datatransport.events");
        }
    }

    @Override // p103d.InterfaceC1306b
    /* JADX INFO: renamed from: h */
    public void mo2204h(Object obj) {
        C1305a c1305a = (C1305a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f2897g;
        proxyBillingActivityV2.getClass();
        Intent intent = c1305a.f3436b;
        int i3 = AbstractC1197q0.m2552d(intent, "ProxyBillingActivityV2").f5011a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f2945A;
        if (resultReceiver != null) {
            resultReceiver.send(i3, intent == null ? null : intent.getExtras());
        }
        int i4 = c1305a.f3435a;
        if (i4 != -1 || i3 != 0) {
            AbstractC1197q0.m2555g("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i4 + " and billing's responseCode: " + i3);
        }
        proxyBillingActivityV2.finish();
    }

    /* JADX INFO: renamed from: i */
    public void m2216i(C0889o c0889o) {
        C0889o c0889o2;
        int i3;
        int i4;
        C1474j c1474j = (C1474j) this.f2897g;
        View view = c1474j.f3990a;
        if (!c1474j.f3998i && (c0889o2 = c1474j.f4004o) != null && (i3 = c0889o2.f2226d) >= 0 && (i4 = c0889o2.f2227e) > i3) {
            int i5 = i4 - i3;
            int i6 = c0889o.f2227e;
            int i7 = c0889o.f2226d;
            boolean z3 = true;
            if (i5 == i6 - i7) {
                int i8 = 0;
                while (true) {
                    if (i8 >= i5) {
                        z3 = false;
                        break;
                    } else if (c0889o2.f2223a.charAt(i8 + i3) != c0889o.f2223a.charAt(i8 + i7)) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            c1474j.f3998i = z3;
        }
        c1474j.f4004o = c0889o;
        c1474j.f3997h.m3104f(c0889o);
        if (c1474j.f3998i) {
            c1474j.f3991b.restartInput(view);
            c1474j.f3998i = false;
        }
    }

    @Override // p081W0.InterfaceC0797a
    /* JADX INFO: renamed from: m */
    public Object mo156m(AbstractC0804h abstractC0804h) throws IOException {
        ((C1338n) this.f2897g).getClass();
        Bundle bundle = (Bundle) abstractC0804h.mo1491d();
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
        Log.w("FirebaseInstanceId", AbstractC1664d0.m3553c(new StringBuilder(strValueOf.length() + 21), "Unexpected response: ", strValueOf), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    public /* synthetic */ C1022o(int i3, Object obj) {
        this.f2896f = i3;
        this.f2897g = obj;
    }

    public /* synthetic */ C1022o(C1021n c1021n) {
        this.f2896f = 10;
        this.f2897g = (AbstractC1064D) c1021n.f2895f;
    }
}
