package p033I1;

import android.util.Log;
import java.util.Arrays;
import java.util.regex.Pattern;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: I1.J */
/* JADX INFO: loaded from: classes.dex */
public final class C0278J {

    /* JADX INFO: renamed from: d */
    public static final Pattern f570d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a */
    public final String f571a;

    /* JADX INFO: renamed from: b */
    public final String f572b;

    /* JADX INFO: renamed from: c */
    public final String f573c;

    public C0278J(String str, String str2) {
        String strSubstring;
        if (str2 == null || !str2.startsWith("/topics/")) {
            strSubstring = str2;
        } else {
            Log.w("FirebaseMessaging", "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in " + str + ".");
            strSubstring = str2.substring(8);
        }
        if (strSubstring == null || !f570d.matcher(strSubstring).matches()) {
            throw new IllegalArgumentException(AbstractC1664d0.m3552b("Invalid topic name: ", strSubstring, " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."));
        }
        this.f571a = strSubstring;
        this.f572b = str;
        this.f573c = str + "!" + str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0278J)) {
            return false;
        }
        C0278J c0278j = (C0278J) obj;
        return this.f571a.equals(c0278j.f571a) && this.f572b.equals(c0278j.f572b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f572b, this.f571a});
    }
}
