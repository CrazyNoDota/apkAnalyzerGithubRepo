package kz.oigroup.sapar;

import A2.i;
import R1.AbstractActivityC0099d;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC0099d {
    @Override // R1.AbstractActivityC0099d, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            Log.d("EGOV_DEBUG", "onCreate Intent flags: " + Integer.toHexString(intent.getFlags()));
            Log.d("EGOV_DEBUG", "onCreate Intent data: " + intent.getData());
        }
    }

    @Override // R1.AbstractActivityC0099d, android.app.Activity
    public final void onNewIntent(Intent intent) {
        i.e(intent, "intent");
        super.onNewIntent(intent);
        Log.d("EGOV_DEBUG", "onNewIntent flags: " + Integer.toHexString(intent.getFlags()));
        Log.d("EGOV_DEBUG", "onNewIntent data: " + intent.getData());
    }
}
