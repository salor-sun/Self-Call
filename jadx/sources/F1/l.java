package F1;

import G1.AbstractC0879a;
import G1.Y;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5068b = Y.G0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5069a;

    public l(String str) {
        this.f5069a = str;
    }

    public static l a(Bundle bundle) {
        return new l((String) AbstractC0879a.e(bundle.getString(f5068b)));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f5068b, this.f5069a);
        return bundle;
    }
}
