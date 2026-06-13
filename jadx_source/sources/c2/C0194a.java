package c2;

import C0.d;
import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import b0.o;
import java.util.ArrayList;
import java.util.Locale;
import z1.g;

/* JADX INFO: renamed from: c2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0194a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f2802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2803b;

    public C0194a(Context context, g gVar) {
        o oVar = new o(1, this);
        this.f2803b = context;
        this.f2802a = gVar;
        gVar.f5613h = oVar;
    }

    public static Locale a(String str) {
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

    public final void b(Configuration configuration) {
        ArrayList<Locale> arrayList = new ArrayList();
        LocaleList locales = configuration.getLocales();
        int size = locales.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(locales.get(i3));
        }
        g gVar = this.f2802a;
        gVar.getClass();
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
        ((d) gVar.f5612g).G("setLocale", arrayList2, null);
    }
}
