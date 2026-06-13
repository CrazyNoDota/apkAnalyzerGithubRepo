package p030H2;

import java.nio.charset.Charset;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: H2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0250a {

    /* JADX INFO: renamed from: a */
    public static final Charset f494a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        AbstractC0011i.m25d(charsetForName, "forName(...)");
        f494a = charsetForName;
        AbstractC0011i.m25d(Charset.forName("UTF-16"), "forName(...)");
        AbstractC0011i.m25d(Charset.forName("UTF-16BE"), "forName(...)");
        AbstractC0011i.m25d(Charset.forName("UTF-16LE"), "forName(...)");
        AbstractC0011i.m25d(Charset.forName("US-ASCII"), "forName(...)");
        AbstractC0011i.m25d(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
