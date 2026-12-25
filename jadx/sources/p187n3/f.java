package p187n3;

import V0.b;
import android.content.Context;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final void a() {
        if (n.c(Looper.myLooper(), Looper.getMainLooper())) {
            throw new NetworkOnMainThreadException();
        }
    }

    public static final boolean b(Context context, String str) {
        return b.a(context, str) == 0;
    }
}
