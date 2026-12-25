package p316w6;

import android.content.Context;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f44954a = new b();

    private b() {
    }

    public static final boolean a(Context context) {
        n.g(context, "context");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }
}
