package H2;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f462a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        A2.i.d(charsetForName, "forName(...)");
        f462a = charsetForName;
        A2.i.d(Charset.forName("UTF-16"), "forName(...)");
        A2.i.d(Charset.forName("UTF-16BE"), "forName(...)");
        A2.i.d(Charset.forName("UTF-16LE"), "forName(...)");
        A2.i.d(Charset.forName("US-ASCII"), "forName(...)");
        A2.i.d(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
