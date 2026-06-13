package kz.oigroup.sapar;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import p003A2.AbstractC0011i;
import p066R1.AbstractActivityC0657d;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC0657d {
    @Override // p066R1.AbstractActivityC0657d, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            Log.d("EGOV_DEBUG", "onCreate Intent flags: " + Integer.toHexString(intent.getFlags()));
            Log.d("EGOV_DEBUG", "onCreate Intent data: " + intent.getData());
        }
    }

    @Override // p066R1.AbstractActivityC0657d, android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC0011i.m26e(intent, "intent");
        super.onNewIntent(intent);
        Log.d("EGOV_DEBUG", "onNewIntent flags: " + Integer.toHexString(intent.getFlags()));
        Log.d("EGOV_DEBUG", "onNewIntent data: " + intent.getData());
    }
}
