package p205o7;

import android.app.Activity;
import androidx.fragment.app.j;
import p219p7.AbstractC2807n;

/* JADX INFO: renamed from: o7.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2723f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f40623a;

    public C2723f(Activity activity) {
        AbstractC2807n.g(activity, "Activity must not be null");
        this.f40623a = activity;
    }

    public final boolean a() {
        return this.f40623a instanceof j;
    }

    public final boolean b() {
        return this.f40623a instanceof Activity;
    }

    public final Activity c() {
        return (Activity) this.f40623a;
    }

    public final j d() {
        return (j) this.f40623a;
    }
}
