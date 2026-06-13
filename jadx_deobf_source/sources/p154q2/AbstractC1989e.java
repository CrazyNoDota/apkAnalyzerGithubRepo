package p154q2;

import java.util.Arrays;
import java.util.List;
import p003A2.AbstractC0011i;
import p046M0.AbstractC0511a;

/* JADX INFO: renamed from: q2.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1989e extends AbstractC0511a {
    /* JADX INFO: renamed from: N */
    public static List m3823N(Object... objArr) {
        if (objArr.length <= 0) {
            return C1996l.f5533f;
        }
        List listAsList = Arrays.asList(objArr);
        AbstractC0011i.m25d(listAsList, "asList(...)");
        return listAsList;
    }
}
