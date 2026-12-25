package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2121q0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {
    public static final ReactContext a(View view) {
        p026bb.n.g(view, "view");
        return C2121q0.d(view);
    }

    public static final int b(Context context) {
        p026bb.n.g(context, "context");
        return C2121q0.e(context);
    }
}
