package I1;

import android.util.Log;
import java.util.Arrays;
import java.util.regex.Pattern;
import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f536d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f539c;

    public J(String str, String str2) {
        String strSubstring;
        if (str2 == null || !str2.startsWith("/topics/")) {
            strSubstring = str2;
        } else {
            Log.w("FirebaseMessaging", "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in " + str + ".");
            strSubstring = str2.substring(8);
        }
        if (strSubstring == null || !f536d.matcher(strSubstring).matches()) {
            throw new IllegalArgumentException(d0.b("Invalid topic name: ", strSubstring, " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."));
        }
        this.f537a = strSubstring;
        this.f538b = str;
        this.f539c = str + "!" + str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J)) {
            return false;
        }
        J j3 = (J) obj;
        return this.f537a.equals(j3.f537a) && this.f538b.equals(j3.f538b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f538b, this.f537a});
    }
}
