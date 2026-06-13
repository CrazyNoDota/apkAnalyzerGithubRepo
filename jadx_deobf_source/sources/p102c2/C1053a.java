package p102c2;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;
import p009C0.C0098d;
import p096b0.C1022o;
import p183z1.C2186g;

/* JADX INFO: renamed from: c2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1053a {

    /* JADX INFO: renamed from: a */
    public final C2186g f2938a;

    /* JADX INFO: renamed from: b */
    public final Context f2939b;

    public C1053a(Context context, C2186g c2186g) {
        C1022o c1022o = new C1022o(1, this);
        this.f2939b = context;
        this.f2938a = c2186g;
        c2186g.f5877h = c1022o;
    }

    /* JADX INFO: renamed from: a */
    public static Locale m2262a(String str) {
        Locale.Builder builder = new Locale.Builder();
        String[] strArrSplit = str.replace('_', '-').split("-");
        builder.setLanguage(strArrSplit[0]);
        int i3 = 1;
        if (strArrSplit.length > 1 && strArrSplit[1].length() == 4) {
            builder.setScript(strArrSplit[1]);
            i3 = 2;
        }
        if (strArrSplit.length > i3 && strArrSplit[i3].length() >= 2 && strArrSplit[i3].length() <= 3) {
            builder.setRegion(strArrSplit[i3]);
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: b */
    public final void m2263b(Configuration configuration) {
        ArrayList<Locale> arrayList = new ArrayList();
        LocaleList locales = configuration.getLocales();
        int size = locales.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(locales.get(i3));
        }
        C2186g c2186g = this.f2938a;
        c2186g.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Locale locale : arrayList) {
            locale.getLanguage();
            locale.getCountry();
            locale.getVariant();
            arrayList2.add(locale.getLanguage());
            arrayList2.add(locale.getCountry());
            arrayList2.add(locale.getScript());
            arrayList2.add(locale.getVariant());
        }
        ((C0098d) c2186g.f5876g).m416G("setLocale", arrayList2, null);
    }
}
