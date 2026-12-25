package D1;

import G1.AbstractC0879a;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3042c = G1.Y.G0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3043d = G1.Y.G0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f3044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC1937u f3045b;

    public Y(X x10, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= x10.f3037a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f3044a = x10;
        this.f3045b = AbstractC1937u.z(list);
    }

    public static Y a(Bundle bundle) {
        return new Y(X.b((Bundle) AbstractC0879a.e(bundle.getBundle(f3042c))), p066e8.f.c((int[]) AbstractC0879a.e(bundle.getIntArray(f3043d))));
    }

    public int b() {
        return this.f3044a.f3039c;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f3042c, this.f3044a.h());
        bundle.putIntArray(f3043d, p066e8.f.o(this.f3045b));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Y.class == obj.getClass()) {
            Y y10 = (Y) obj;
            if (this.f3044a.equals(y10.f3044a) && this.f3045b.equals(y10.f3045b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f3044a.hashCode() + (this.f3045b.hashCode() * 31);
    }
}
