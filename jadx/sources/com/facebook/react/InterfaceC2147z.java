package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;

/* JADX INFO: renamed from: com.facebook.react.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2147z {
    N5.a d(String str);

    boolean e();

    O5.a f(Context context, String str, Bundle bundle);

    M5.e g();

    void h(Context context);

    ReactContext i();

    void j(Activity activity);

    void k(Activity activity, Z5.a aVar);

    void l(Activity activity);

    LifecycleState m();

    void n(Activity activity);

    void onActivityResult(Activity activity, int i10, int i11, Intent intent);

    void onNewIntent(Intent intent);

    void onWindowFocusChange(boolean z10);
}
