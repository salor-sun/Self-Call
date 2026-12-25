package D1;

import G1.InterfaceC0887i;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class L extends Exception {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f2930t = G1.Y.G0(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f2931u = G1.Y.G0(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f2932v = G1.Y.G0(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f2933w = G1.Y.G0(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f2934x = G1.Y.G0(4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f2935y = G1.Y.G0(5);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f2936q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f2937r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Bundle f2938s;

    public L(String str, Throwable th, int i10, Bundle bundle) {
        this(str, th, i10, bundle, InterfaceC0887i.f6170a.e());
    }

    private static RemoteException a(String str) {
        return new RemoteException(str);
    }

    private static Throwable b(Class cls, String str) {
        return (Throwable) cls.getConstructor(String.class).newInstance(str);
    }

    public static L d(Bundle bundle) {
        return new L(bundle);
    }

    private static Throwable e(Bundle bundle) {
        String string = bundle.getString(f2933w);
        String string2 = bundle.getString(f2934x);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(string, true, L.class.getClassLoader());
            Throwable thB = Throwable.class.isAssignableFrom(cls) ? b(cls, string2) : null;
            return thB == null ? a(string2) : thB;
        } catch (Throwable unused) {
            return a(string2);
        }
    }

    private static Bundle f(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f2935y);
        return bundle2 != null ? bundle2 : Bundle.EMPTY;
    }

    public boolean c(L l10) {
        if (this == l10) {
            return true;
        }
        if (l10 != null && getClass() == l10.getClass()) {
            Throwable cause = getCause();
            Throwable cause2 = l10.getCause();
            if (cause == null || cause2 == null) {
                if (cause == null && cause2 == null) {
                }
            } else if (!Objects.equals(cause.getMessage(), cause2.getMessage()) || !cause.getClass().equals(cause2.getClass())) {
                return false;
            }
            if (this.f2936q == l10.f2936q && Objects.equals(getMessage(), l10.getMessage()) && this.f2937r == l10.f2937r) {
                return true;
            }
        }
        return false;
    }

    public Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putInt(f2930t, this.f2936q);
        bundle.putLong(f2931u, this.f2937r);
        bundle.putString(f2932v, getMessage());
        bundle.putBundle(f2935y, this.f2938s);
        Throwable cause = getCause();
        if (cause != null) {
            bundle.putString(f2933w, cause.getClass().getName());
            bundle.putString(f2934x, cause.getMessage());
        }
        return bundle;
    }

    protected L(Bundle bundle) {
        this(bundle.getString(f2932v), e(bundle), bundle.getInt(f2930t, 1000), f(bundle), bundle.getLong(f2931u, SystemClock.elapsedRealtime()));
    }

    protected L(String str, Throwable th, int i10, Bundle bundle, long j10) {
        super(str, th);
        this.f2936q = i10;
        this.f2938s = bundle;
        this.f2937r = j10;
    }
}
