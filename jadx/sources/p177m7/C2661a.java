package p177m7;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import p219p7.AbstractC2806m;
import p233q7.a;
import p233q7.c;

/* JADX INFO: renamed from: m7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2661a extends a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f39358q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f39359r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final PendingIntent f39360s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f39361t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Integer f39362u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C2661a f39357v = new C2661a(0);
    public static final Parcelable.Creator<C2661a> CREATOR = new t();

    C2661a(int i10, int i11, PendingIntent pendingIntent, String str, Integer num) {
        this.f39358q = i10;
        this.f39359r = i11;
        this.f39360s = pendingIntent;
        this.f39361t = str;
        this.f39362u = num;
    }

    static String g(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case -1:
                return "UNKNOWN";
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i10) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
                        sb2.append("UNKNOWN_ERROR_CODE(");
                        sb2.append(i10);
                        sb2.append(")");
                        return sb2.toString();
                }
        }
    }

    public Integer a() {
        return this.f39362u;
    }

    public int b() {
        return this.f39359r;
    }

    public String c() {
        return this.f39361t;
    }

    public PendingIntent d() {
        return this.f39360s;
    }

    public boolean e() {
        return (this.f39359r == 0 || this.f39360s == null) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2661a)) {
            return false;
        }
        C2661a c2661a = (C2661a) obj;
        return this.f39359r == c2661a.f39359r && AbstractC2806m.a(this.f39360s, c2661a.f39360s) && AbstractC2806m.a(this.f39361t, c2661a.f39361t) && AbstractC2806m.a(this.f39362u, c2661a.f39362u);
    }

    public boolean f() {
        return this.f39359r == 0;
    }

    public int hashCode() {
        return AbstractC2806m.b(Integer.valueOf(this.f39359r), this.f39360s, this.f39361t, this.f39362u);
    }

    public String toString() {
        AbstractC2806m.a aVarC = AbstractC2806m.c(this);
        aVarC.a("statusCode", g(this.f39359r));
        aVarC.a("resolution", this.f39360s);
        aVarC.a("message", this.f39361t);
        aVarC.a("clientMethodKey", this.f39362u);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f39358q;
        int iA = c.a(parcel);
        c.f(parcel, 1, i11);
        c.f(parcel, 2, b());
        c.j(parcel, 3, d(), i10, false);
        c.k(parcel, 4, c(), false);
        c.h(parcel, 5, a(), false);
        c.b(parcel, iA);
    }

    public C2661a(int i10) {
        this(i10, null, null);
    }

    public C2661a(int i10, PendingIntent pendingIntent) {
        this(i10, pendingIntent, null);
    }

    public C2661a(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str, null);
    }
}
