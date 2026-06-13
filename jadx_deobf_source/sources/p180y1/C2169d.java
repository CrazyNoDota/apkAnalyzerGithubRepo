package p180y1;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.WebSettings;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.Provider;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kz.oigroup.sapar.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p003A2.AbstractC0011i;
import p008C.C0087k;
import p009C0.C0098d;
import p024G0.C0214f;
import p053O.C0589k;
import p060Q.InterfaceC0619a;
import p073T1.C0765b;
import p074T2.AbstractC0776a;
import p096b0.AbstractC1017j;
import p096b0.AbstractC1018k;
import p096b0.C1014g;
import p098b2.C1042s;
import p124j.InterfaceC1538o;
import p124j.MenuC1533j;
import p124j.SubMenuC1543t;
import p130k1.InterfaceC1716k;
import p144o0.EnumC1906d;
import p162t0.InterfaceC2072b;
import p176x0.C2134b;
import p176x0.C2135c;
import p176x0.EnumC2137e;

/* JADX INFO: renamed from: y1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2169d implements InterfaceC0619a, InterfaceC1538o, InterfaceC1716k, InterfaceC2072b {

    /* JADX INFO: renamed from: g */
    public static C2169d f5853g;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5854f;

    public /* synthetic */ C2169d(int i3) {
        this.f5854f = i3;
    }

    /* JADX INFO: renamed from: f */
    public static void m4001f(WebSettings webSettings, boolean z3) {
        C0087k c1014g;
        int i3 = 29;
        if (!AbstractC1017j.f2892b.mo2198b()) {
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        try {
            c1014g = new C0087k(i3, (WebSettingsBoundaryInterface) AbstractC0776a.m1438e(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) AbstractC1018k.f2893a.f2897g).convertSettings(webSettings)));
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e);
            c1014g = new C1014g(i3, null);
        }
        c1014g.mo378B(z3);
    }

    @Override // p130k1.InterfaceC1716k
    /* JADX INFO: renamed from: b */
    public Object mo491b(String str, Provider provider) {
        switch (this.f5854f) {
            case 14:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
            default:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m4002c(List list) throws IOException {
        AbstractC0011i.m26e(list, "list");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(list);
        objectOutputStream.flush();
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        AbstractC0011i.m25d(strEncodeToString, "encodeToString(byteStream.toByteArray(), 0)");
        return strEncodeToString;
    }

    @Override // p060Q.InterfaceC0619a
    /* JADX INFO: renamed from: d */
    public CharSequence mo617d(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        listPreference.getClass();
        if (TextUtils.isEmpty(null)) {
            return listPreference.f2729f.getString(R.string.not_set);
        }
        return null;
    }

    @Override // p124j.InterfaceC1538o
    /* JADX INFO: renamed from: e */
    public boolean mo2203e(SubMenuC1543t subMenuC1543t) {
        return false;
    }

    @Override // p146o2.InterfaceC1913a
    public Object get() {
        C0214f c0214f = new C0214f(1);
        HashMap map = new HashMap();
        EnumC1906d enumC1906d = EnumC1906d.f5316f;
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(enumC1906d, new C2135c(30000L, 86400000L, setEmptySet));
        EnumC1906d enumC1906d2 = EnumC1906d.f5318h;
        Set setEmptySet2 = Collections.emptySet();
        if (setEmptySet2 == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(enumC1906d2, new C2135c(1000L, 86400000L, setEmptySet2));
        EnumC1906d enumC1906d3 = EnumC1906d.f5317g;
        if (Collections.emptySet() == null) {
            throw new NullPointerException("Null flags");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(EnumC2137e.f5769g)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(enumC1906d3, new C2135c(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() < EnumC1906d.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C2134b(c0214f, map);
    }

    public /* synthetic */ C2169d(int i3, Object obj) {
        this.f5854f = i3;
    }

    public C2169d(C0589k c0589k) {
        this.f5854f = 3;
        AbstractC0011i.m26e(c0589k, "fragmentManager");
        new CopyOnWriteArrayList();
    }

    public C2169d(C0765b c0765b) {
        this.f5854f = 10;
        new C0098d(c0765b, "flutter/deferredcomponent", C1042s.f2916a, 19).m423P(new C0087k(18, this));
        C0098d.m407F().getClass();
        new HashMap();
    }

    @Override // p124j.InterfaceC1538o
    /* JADX INFO: renamed from: a */
    public void mo2200a(MenuC1533j menuC1533j, boolean z3) {
    }
}
