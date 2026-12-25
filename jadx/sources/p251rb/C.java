package p251rb;

import android.support.v4.media.session.b;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final G f42486a = new G("InvalidModuleNotifier");

    public static final void a(H h10) {
        n.g(h10, "<this>");
        b.a(h10.D(f42486a));
        throw new B("Accessing invalid module descriptor " + h10);
    }
}
