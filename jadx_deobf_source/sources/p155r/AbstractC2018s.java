package p155r;

import android.app.Notification;
import android.app.Person;

/* JADX INFO: renamed from: r.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2018s {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m3881a(Notification.Builder builder, Person person) {
        return builder.addPerson(person);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Action.Builder m3882b(Notification.Action.Builder builder, int i3) {
        return builder.setSemanticAction(i3);
    }
}
