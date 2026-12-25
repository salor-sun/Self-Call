package F1;

import G1.AbstractC0879a;
import G1.Y;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f5058c = Y.G0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5059d = Y.G0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5061b;

    public i(String str, int i10) {
        this.f5060a = str;
        this.f5061b = i10;
    }

    public static i a(Bundle bundle) {
        return new i((String) AbstractC0879a.e(bundle.getString(f5058c)), bundle.getInt(f5059d));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f5058c, this.f5060a);
        bundle.putInt(f5059d, this.f5061b);
        return bundle;
    }
}
