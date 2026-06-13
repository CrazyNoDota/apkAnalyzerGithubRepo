package q2;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: q2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0646e extends M0.a {
    public static List N(Object... objArr) {
        if (objArr.length <= 0) {
            return l.f5286f;
        }
        List listAsList = Arrays.asList(objArr);
        A2.i.d(listAsList, "asList(...)");
        return listAsList;
    }
}
