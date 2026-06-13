package p148p0;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p046M0.AbstractC0511a;
import p144o0.C1905c;

/* JADX INFO: renamed from: p0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1922a {

    /* JADX INFO: renamed from: c */
    public static final String f5345c;

    /* JADX INFO: renamed from: d */
    public static final Set f5346d;

    /* JADX INFO: renamed from: e */
    public static final C1922a f5347e;

    /* JADX INFO: renamed from: f */
    public static final C1922a f5348f;

    /* JADX INFO: renamed from: a */
    public final String f5349a;

    /* JADX INFO: renamed from: b */
    public final String f5350b;

    static {
        String strM1039x = AbstractC0511a.m1039x("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f5345c = strM1039x;
        String strM1039x2 = AbstractC0511a.m1039x("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strM1039x3 = AbstractC0511a.m1039x("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f5346d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C1905c("proto"), new C1905c("json"))));
        f5347e = new C1922a(strM1039x, null);
        f5348f = new C1922a(strM1039x2, strM1039x3);
    }

    public C1922a(String str, String str2) {
        this.f5349a = str;
        this.f5350b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C1922a m3792a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C1922a(str2, str3);
    }
}
