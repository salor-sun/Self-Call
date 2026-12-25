package p288u6;

import android.content.Context;
import android.os.Build;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f43499a = new a();

    private a() {
    }

    public static final boolean a(Context context) {
        n.g(context, "context");
        return Build.VERSION.SDK_INT >= 36 && context.getApplicationInfo().targetSdkVersion >= 36;
    }
}
