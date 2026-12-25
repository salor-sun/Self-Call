package R2;

import G1.AbstractC0879a;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class O6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final AbstractC1937u f14641d = AbstractC1937u.G(40010);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final AbstractC1937u f14642e = AbstractC1937u.L(50000, 50001, 50002, 50003, 50004, 50005, 50006);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f14643f = G1.Y.G0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f14644g = G1.Y.G0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f14645h = G1.Y.G0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f14648c;

    public O6(int i10) {
        AbstractC0879a.b(i10 != 0, "commandCode shouldn't be COMMAND_CODE_CUSTOM");
        this.f14646a = i10;
        this.f14647b = "";
        this.f14648c = Bundle.EMPTY;
    }

    public static O6 a(Bundle bundle) {
        int i10 = bundle.getInt(f14643f, 0);
        if (i10 != 0) {
            return new O6(i10);
        }
        String str = (String) AbstractC0879a.e(bundle.getString(f14644g));
        Bundle bundle2 = bundle.getBundle(f14645h);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new O6(str, bundle2);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f14643f, this.f14646a);
        bundle.putString(f14644g, this.f14647b);
        bundle.putBundle(f14645h, this.f14648c);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof O6)) {
            return false;
        }
        O6 o10 = (O6) obj;
        return this.f14646a == o10.f14646a && TextUtils.equals(this.f14647b, o10.f14647b);
    }

    public int hashCode() {
        return Objects.hash(this.f14647b, Integer.valueOf(this.f14646a));
    }

    public O6(String str, Bundle bundle) {
        this.f14646a = 0;
        this.f14647b = (String) AbstractC0879a.e(str);
        this.f14648c = new Bundle((Bundle) AbstractC0879a.e(bundle));
    }
}
