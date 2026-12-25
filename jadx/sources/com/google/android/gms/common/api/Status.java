package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p177m7.C2661a;
import p191n7.c;
import p219p7.AbstractC2806m;

/* JADX INFO: loaded from: classes2.dex */
public final class Status extends p233q7.a implements ReflectedParcelable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f31302q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f31303r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final PendingIntent f31304s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C2661a f31305t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Status f31296u = new Status(-1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Status f31297v = new Status(0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Status f31298w = new Status(14);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Status f31299x = new Status(8);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Status f31300y = new Status(15);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Status f31301z = new Status(16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Status f31294A = new Status(17);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Status f31295B = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new b();

    Status(int i10, String str, PendingIntent pendingIntent, C2661a c2661a) {
        this.f31302q = i10;
        this.f31303r = str;
        this.f31304s = pendingIntent;
        this.f31305t = c2661a;
    }

    public C2661a a() {
        return this.f31305t;
    }

    public int b() {
        return this.f31302q;
    }

    public String c() {
        return this.f31303r;
    }

    public boolean d() {
        return this.f31304s != null;
    }

    public final String e() {
        String str = this.f31303r;
        return str != null ? str : c.a(this.f31302q);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f31302q == status.f31302q && AbstractC2806m.a(this.f31303r, status.f31303r) && AbstractC2806m.a(this.f31304s, status.f31304s) && AbstractC2806m.a(this.f31305t, status.f31305t);
    }

    public int hashCode() {
        return AbstractC2806m.b(Integer.valueOf(this.f31302q), this.f31303r, this.f31304s, this.f31305t);
    }

    public String toString() {
        AbstractC2806m.a aVarC = AbstractC2806m.c(this);
        aVarC.a("statusCode", e());
        aVarC.a("resolution", this.f31304s);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = p233q7.c.a(parcel);
        p233q7.c.f(parcel, 1, b());
        p233q7.c.k(parcel, 2, c(), false);
        p233q7.c.j(parcel, 3, this.f31304s, i10, false);
        p233q7.c.j(parcel, 4, a(), i10, false);
        p233q7.c.b(parcel, iA);
    }

    public Status(int i10) {
        this(i10, (String) null);
    }

    public Status(C2661a c2661a, String str) {
        this(c2661a, str, 17);
    }

    public Status(int i10, String str) {
        this(i10, str, (PendingIntent) null);
    }

    public Status(C2661a c2661a, String str, int i10) {
        this(i10, str, c2661a.d(), c2661a);
    }

    public Status(int i10, String str, PendingIntent pendingIntent) {
        this(i10, str, pendingIntent, null);
    }
}
