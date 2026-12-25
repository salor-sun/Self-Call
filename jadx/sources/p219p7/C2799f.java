package p219p7;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import p177m7.C2663c;
import p233q7.a;

/* JADX INFO: renamed from: p7.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2799f extends a {
    public static final Parcelable.Creator<C2799f> CREATOR = new Z();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    static final Scope[] f41298E = new Scope[0];

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    static final C2663c[] f41299F = new C2663c[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final boolean f41300A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final int f41301B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    boolean f41302C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final String f41303D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f41304q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f41305r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int f41306s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String f41307t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    IBinder f41308u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Scope[] f41309v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Bundle f41310w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Account f41311x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    C2663c[] f41312y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    C2663c[] f41313z;

    C2799f(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C2663c[] c2663cArr, C2663c[] c2663cArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f41298E : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        c2663cArr = c2663cArr == null ? f41299F : c2663cArr;
        c2663cArr2 = c2663cArr2 == null ? f41299F : c2663cArr2;
        this.f41304q = i10;
        this.f41305r = i11;
        this.f41306s = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f41307t = "com.google.android.gms";
        } else {
            this.f41307t = str;
        }
        if (i10 < 2) {
            this.f41311x = iBinder != null ? AbstractBinderC2794a.z(InterfaceC2802i.a.x(iBinder)) : null;
        } else {
            this.f41308u = iBinder;
            this.f41311x = account;
        }
        this.f41309v = scopeArr;
        this.f41310w = bundle;
        this.f41312y = c2663cArr;
        this.f41313z = c2663cArr2;
        this.f41300A = z10;
        this.f41301B = i13;
        this.f41302C = z11;
        this.f41303D = str2;
    }

    public String a() {
        return this.f41303D;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Z.a(this, parcel, i10);
    }
}
