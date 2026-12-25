package p264sa;

import T9.k;
import android.content.Context;
import java.lang.ref.WeakReference;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final Context a(WeakReference weakReference) throws k {
        n.g(weakReference, "<this>");
        Context context = (Context) weakReference.get();
        if (context != null) {
            return context;
        }
        throw new k();
    }
}
