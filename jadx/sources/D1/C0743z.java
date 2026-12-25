package D1;

import G1.AbstractC0879a;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: D1.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0743z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3420c = G1.Y.G0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3421d = G1.Y.G0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3423b;

    public C0743z(String str, String str2) {
        this.f3422a = G1.Y.X0(str);
        this.f3423b = str2;
    }

    public static C0743z a(Bundle bundle) {
        return new C0743z(bundle.getString(f3420c), (String) AbstractC0879a.e(bundle.getString(f3421d)));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f3422a;
        if (str != null) {
            bundle.putString(f3420c, str);
        }
        bundle.putString(f3421d, this.f3423b);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C0743z c0743z = (C0743z) obj;
            if (Objects.equals(this.f3422a, c0743z.f3422a) && Objects.equals(this.f3423b, c0743z.f3423b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f3423b.hashCode() * 31;
        String str = this.f3422a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
