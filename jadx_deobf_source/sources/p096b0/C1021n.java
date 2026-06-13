package p096b0;

import android.content.Intent;
import android.os.ResultReceiver;
import android.os.SystemClock;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.AbstractC1064D;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import io.flutter.plugin.editing.InterfaceC1465a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0294g;
import p035J.C0424s;
import p044L2.InterfaceC0483d;
import p044L2.InterfaceC0484e;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p103d.C1305a;
import p103d.InterfaceC1306b;
import p123i2.C1429d;
import p123i2.C1437l;
import p123i2.C1450y;
import p124j.C1529f;
import p124j.InterfaceC1538o;
import p124j.MenuC1533j;
import p124j.MenuItemC1534k;
import p124j.RunnableC1528e;
import p124j.SubMenuC1543t;
import p124j.ViewOnKeyListenerC1530g;
import p128k.C1673i;
import p128k.InterfaceC1641J;
import p128k.InterfaceC1679l;
import p130k1.InterfaceC1714i;
import p130k1.InterfaceC1716k;
import p136m0.C1800h;
import p136m0.C1806n;
import p147p.AbstractFutureC1920g;
import p147p.C1915b;
import p150p2.C1949h;
import p153q1.ScheduledFutureC1982i;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;

/* JADX INFO: renamed from: b0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1021n implements InterfaceC1020m, InterfaceC1465a, InterfaceC1641J, InterfaceC1538o, InterfaceC1679l, InterfaceC1714i, InterfaceC0483d, InterfaceC1306b {

    /* JADX INFO: renamed from: f */
    public Object f2895f;

    public /* synthetic */ C1021n(Object obj) {
        this.f2895f = obj;
    }

    @Override // p124j.InterfaceC1538o
    /* JADX INFO: renamed from: a */
    public void mo2200a(MenuC1533j menuC1533j, boolean z3) {
        if (menuC1533j instanceof SubMenuC1543t) {
            ((SubMenuC1543t) menuC1533j).f4400v.mo3272j().m3265c(false);
        }
        InterfaceC1538o interfaceC1538o = ((C1673i) this.f2895f).f4590j;
        if (interfaceC1538o != null) {
            interfaceC1538o.mo2200a(menuC1533j, z3);
        }
    }

    @Override // p128k.InterfaceC1641J
    /* JADX INFO: renamed from: b */
    public void mo2201b(MenuC1533j menuC1533j, MenuItemC1534k menuItemC1534k) {
        ViewOnKeyListenerC1530g viewOnKeyListenerC1530g = (ViewOnKeyListenerC1530g) this.f2895f;
        viewOnKeyListenerC1530g.f4297k.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC1530g.f4299m;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (menuC1533j == ((C1529f) arrayList.get(i3)).f4286b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            return;
        }
        int i4 = i3 + 1;
        viewOnKeyListenerC1530g.f4297k.postAtTime(new RunnableC1528e(this, i4 < arrayList.size() ? (C1529f) arrayList.get(i4) : null, menuItemC1534k, menuC1533j), menuC1533j, SystemClock.uptimeMillis() + 200);
    }

    @Override // p130k1.InterfaceC1714i
    /* JADX INFO: renamed from: c */
    public Object mo2202c(String str) {
        return ((InterfaceC1716k) this.f2895f).mo491b(str, null);
    }

    @Override // p124j.InterfaceC1538o
    /* JADX INFO: renamed from: e */
    public boolean mo2203e(SubMenuC1543t subMenuC1543t) {
        if (subMenuC1543t == null) {
            return false;
        }
        subMenuC1543t.f4401w.getClass();
        C1673i c1673i = (C1673i) this.f2895f;
        c1673i.getClass();
        InterfaceC1538o interfaceC1538o = c1673i.f4590j;
        if (interfaceC1538o != null) {
            return interfaceC1538o.mo2203e(subMenuC1543t);
        }
        return false;
    }

    @Override // p096b0.InterfaceC1020m
    /* JADX INFO: renamed from: f */
    public String[] mo2199f() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f2895f).getSupportedFeatures();
    }

    @Override // p044L2.InterfaceC0483d
    /* JADX INFO: renamed from: g */
    public Object mo384g(InterfaceC0484e interfaceC0484e, InterfaceC2042d interfaceC2042d) {
        Object objMo384g = ((InterfaceC0483d) this.f2895f).mo384g(new C0424s(interfaceC0484e, 1), interfaceC2042d);
        return objMo384g == EnumC2064a.f5641f ? objMo384g : C1949h.f5410a;
    }

    @Override // p096b0.InterfaceC1020m
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) AbstractC0776a.m1438e(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2895f).getStatics());
    }

    @Override // p096b0.InterfaceC1020m
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) AbstractC0776a.m1438e(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2895f).getWebkitToCompatConverter());
    }

    @Override // p103d.InterfaceC1306b
    /* JADX INFO: renamed from: h */
    public void mo2204h(Object obj) {
        C1305a c1305a = (C1305a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f2895f;
        proxyBillingActivityV2.getClass();
        Intent intent = c1305a.f3436b;
        int i3 = AbstractC1197q0.m2552d(intent, "ProxyBillingActivityV2").f5011a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f2948z;
        if (resultReceiver != null) {
            resultReceiver.send(i3, intent == null ? null : intent.getExtras());
        }
        int i4 = c1305a.f3435a;
        if (i4 != -1 || i3 != 0) {
            AbstractC1197q0.m2555g("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i4 + " and billing's responseCode: " + i3);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // p128k.InterfaceC1641J
    /* JADX INFO: renamed from: i */
    public void mo2205i(MenuC1533j menuC1533j, MenuItemC1534k menuItemC1534k) {
        ((ViewOnKeyListenerC1530g) this.f2895f).f4297k.removeCallbacksAndMessages(menuC1533j);
    }

    /* JADX INFO: renamed from: j */
    public void m2206j(C1800h c1800h, List list) {
        C1437l c1437lM1034s = AbstractC0511a.m1034s(c1800h);
        List listM1035t = AbstractC0511a.m1035t(list);
        C1450y c1450y = new C1450y();
        c1450y.f3889a = c1437lM1034s;
        if (listM1035t == null) {
            throw new IllegalStateException("Nonnull field \"purchases\" is null.");
        }
        c1450y.f3890b = listM1035t;
        C0214f c0214f = new C0214f(13);
        C1022o c1022o = (C1022o) this.f2895f;
        c1022o.getClass();
        new C0271C((InterfaceC1030g) c1022o.f2897g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onPurchasesUpdated", (InterfaceC1035l) C1429d.f3800d, (C0214f) null).m699o(new ArrayList(Collections.singletonList(c1450y)), new C0294g(c0214f, 8, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onPurchasesUpdated"));
    }

    /* JADX INFO: renamed from: k */
    public void m2207k(Exception exc) {
        ScheduledFutureC1982i scheduledFutureC1982i = (ScheduledFutureC1982i) this.f2895f;
        scheduledFutureC1982i.getClass();
        if (AbstractFutureC1920g.f5340k.mo1692c(scheduledFutureC1982i, null, new C1915b(exc))) {
            AbstractFutureC1920g.m3786d(scheduledFutureC1982i);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m2208l(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Product list cannot be empty.");
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1806n c1806n = (C1806n) it.next();
            if (!"play_pass_subs".equals(c1806n.f5044b)) {
                hashSet.add(c1806n.f5044b);
            }
        }
        if (hashSet.size() > 1) {
            throw new IllegalArgumentException("All products should be of the same product type.");
        }
        this.f2895f = AbstractC1064D.m2284p(arrayList);
    }
}
