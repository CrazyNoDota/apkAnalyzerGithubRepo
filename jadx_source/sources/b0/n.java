package b0;

import I1.C;
import I1.C0032g;
import J.C0087s;
import android.content.Intent;
import android.os.ResultReceiver;
import android.os.SystemClock;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.D;
import d.C0297a;
import i2.C0374d;
import i2.C0382l;
import i2.C0395y;
import j.C0406f;
import j.InterfaceC0415o;
import j.MenuC0410j;
import j.MenuItemC0411k;
import j.RunnableC0405e;
import j.SubMenuC0420t;
import j.ViewOnKeyListenerC0407g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import k.C0464i;
import k.InterfaceC0467l;
import k.J;
import m0.C0547h;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p.C0627b;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class n implements m, io.flutter.plugin.editing.a, J, InterfaceC0415o, InterfaceC0467l, k1.i, L2.d, d.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2760f;

    public /* synthetic */ n(Object obj) {
        this.f2760f = obj;
    }

    @Override // j.InterfaceC0415o
    public void a(MenuC0410j menuC0410j, boolean z3) {
        if (menuC0410j instanceof SubMenuC0420t) {
            ((SubMenuC0420t) menuC0410j).f4204v.j().c(false);
        }
        InterfaceC0415o interfaceC0415o = ((C0464i) this.f2760f).f4385j;
        if (interfaceC0415o != null) {
            interfaceC0415o.a(menuC0410j, z3);
        }
    }

    @Override // k.J
    public void b(MenuC0410j menuC0410j, MenuItemC0411k menuItemC0411k) {
        ViewOnKeyListenerC0407g viewOnKeyListenerC0407g = (ViewOnKeyListenerC0407g) this.f2760f;
        viewOnKeyListenerC0407g.f4107k.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC0407g.f4109m;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (menuC0410j == ((C0406f) arrayList.get(i3)).f4096b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            return;
        }
        int i4 = i3 + 1;
        viewOnKeyListenerC0407g.f4107k.postAtTime(new RunnableC0405e(this, i4 < arrayList.size() ? (C0406f) arrayList.get(i4) : null, menuItemC0411k, menuC0410j), menuC0410j, SystemClock.uptimeMillis() + 200);
    }

    @Override // k1.i
    public Object c(String str) {
        return ((k1.k) this.f2760f).b(str, null);
    }

    @Override // j.InterfaceC0415o
    public boolean e(SubMenuC0420t subMenuC0420t) {
        if (subMenuC0420t == null) {
            return false;
        }
        subMenuC0420t.w.getClass();
        C0464i c0464i = (C0464i) this.f2760f;
        c0464i.getClass();
        InterfaceC0415o interfaceC0415o = c0464i.f4385j;
        if (interfaceC0415o != null) {
            return interfaceC0415o.e(subMenuC0420t);
        }
        return false;
    }

    @Override // b0.m
    public String[] f() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f2760f).getSupportedFeatures();
    }

    @Override // L2.d
    public Object g(L2.e eVar, InterfaceC0670d interfaceC0670d) {
        Object objG = ((L2.d) this.f2760f).g(new C0087s(eVar, 1), interfaceC0670d);
        return objG == EnumC0678a.f5389f ? objG : C0638h.f5170a;
    }

    @Override // b0.m
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) T2.a.e(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2760f).getStatics());
    }

    @Override // b0.m
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) T2.a.e(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2760f).getWebkitToCompatConverter());
    }

    @Override // d.b
    public void h(Object obj) {
        C0297a c0297a = (C0297a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f2760f;
        proxyBillingActivityV2.getClass();
        Intent intent = c0297a.f3287b;
        int i3 = AbstractC0244q0.d(intent, "ProxyBillingActivityV2").f4788a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f2812z;
        if (resultReceiver != null) {
            resultReceiver.send(i3, intent == null ? null : intent.getExtras());
        }
        int i4 = c0297a.f3286a;
        if (i4 != -1 || i3 != 0) {
            AbstractC0244q0.g("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i4 + " and billing's responseCode: " + i3);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // k.J
    public void i(MenuC0410j menuC0410j, MenuItemC0411k menuItemC0411k) {
        ((ViewOnKeyListenerC0407g) this.f2760f).f4107k.removeCallbacksAndMessages(menuC0410j);
    }

    public void j(C0547h c0547h, List list) {
        C0382l c0382lS = M0.a.s(c0547h);
        List listT = M0.a.t(list);
        C0395y c0395y = new C0395y();
        c0395y.f3722a = c0382lS;
        if (listT == null) {
            throw new IllegalStateException("Nonnull field \"purchases\" is null.");
        }
        c0395y.f3723b = listT;
        G0.f fVar = new G0.f(13);
        o oVar = (o) this.f2760f;
        oVar.getClass();
        new C((b2.g) oVar.f2762g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onPurchasesUpdated", (b2.l) C0374d.f3638d, (G0.f) null).o(new ArrayList(Collections.singletonList(c0395y)), new C0032g(fVar, 8, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onPurchasesUpdated"));
    }

    public void k(Exception exc) {
        q1.i iVar = (q1.i) this.f2760f;
        iVar.getClass();
        if (p.g.f5104k.c(iVar, null, new C0627b(exc))) {
            p.g.d(iVar);
        }
    }

    public void l(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Product list cannot be empty.");
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m0.n nVar = (m0.n) it.next();
            if (!"play_pass_subs".equals(nVar.f4817b)) {
                hashSet.add(nVar.f4817b);
            }
        }
        if (hashSet.size() > 1) {
            throw new IllegalArgumentException("All products should be of the same product type.");
        }
        this.f2760f = D.p(arrayList);
    }
}
