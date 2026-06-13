package y1;

import A2.i;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.WebSettings;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import b0.j;
import b2.s;
import j.InterfaceC0415o;
import j.MenuC0410j;
import j.SubMenuC0420t;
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
import k1.k;
import kz.oigroup.sapar.R;
import o0.EnumC0623d;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import t0.InterfaceC0686b;
import x0.C0717b;
import x0.C0718c;
import x0.EnumC0720e;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Q.a, InterfaceC0415o, k, InterfaceC0686b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static d f5589g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5590f;

    public /* synthetic */ d(int i3) {
        this.f5590f = i3;
    }

    public static void f(WebSettings webSettings, boolean z3) {
        C.k gVar;
        int i3 = 29;
        if (!j.f2757b.b()) {
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        try {
            gVar = new C.k(i3, (WebSettingsBoundaryInterface) T2.a.e(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) b0.k.f2758a.f2762g).convertSettings(webSettings)));
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e);
            gVar = new b0.g(i3, null);
        }
        gVar.B(z3);
    }

    @Override // k1.k
    public Object b(String str, Provider provider) {
        switch (this.f5590f) {
            case 14:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
            default:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
        }
    }

    public String c(List list) throws IOException {
        i.e(list, "list");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(list);
        objectOutputStream.flush();
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        i.d(strEncodeToString, "encodeToString(byteStream.toByteArray(), 0)");
        return strEncodeToString;
    }

    @Override // Q.a
    public CharSequence d(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        listPreference.getClass();
        if (TextUtils.isEmpty(null)) {
            return listPreference.f2602f.getString(R.string.not_set);
        }
        return null;
    }

    @Override // j.InterfaceC0415o
    public boolean e(SubMenuC0420t subMenuC0420t) {
        return false;
    }

    @Override // o2.a
    public Object get() {
        G0.f fVar = new G0.f(1);
        HashMap map = new HashMap();
        EnumC0623d enumC0623d = EnumC0623d.f5081f;
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(enumC0623d, new C0718c(30000L, 86400000L, setEmptySet));
        EnumC0623d enumC0623d2 = EnumC0623d.f5083h;
        Set setEmptySet2 = Collections.emptySet();
        if (setEmptySet2 == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(enumC0623d2, new C0718c(1000L, 86400000L, setEmptySet2));
        EnumC0623d enumC0623d3 = EnumC0623d.f5082g;
        if (Collections.emptySet() == null) {
            throw new NullPointerException("Null flags");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(EnumC0720e.f5510g)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(enumC0623d3, new C0718c(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() < EnumC0623d.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C0717b(fVar, map);
    }

    public /* synthetic */ d(int i3, Object obj) {
        this.f5590f = i3;
    }

    public d(O.k kVar) {
        this.f5590f = 3;
        i.e(kVar, "fragmentManager");
        new CopyOnWriteArrayList();
    }

    public d(T1.b bVar) {
        this.f5590f = 10;
        new C0.d(bVar, "flutter/deferredcomponent", s.f2781a, 19).P(new C.k(18, this));
        C0.d.F().getClass();
        new HashMap();
    }

    @Override // j.InterfaceC0415o
    public void a(MenuC0410j menuC0410j, boolean z3) {
    }
}
