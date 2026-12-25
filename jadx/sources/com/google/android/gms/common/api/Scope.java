package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p219p7.AbstractC2807n;
import p233q7.c;

/* JADX INFO: loaded from: classes2.dex */
public final class Scope extends p233q7.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f31292q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f31293r;

    Scope(int i10, String str) {
        AbstractC2807n.e(str, "scopeUri must not be null or empty");
        this.f31292q = i10;
        this.f31293r = str;
    }

    public String a() {
        return this.f31293r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f31293r.equals(((Scope) obj).f31293r);
        }
        return false;
    }

    public int hashCode() {
        return this.f31293r.hashCode();
    }

    public String toString() {
        return this.f31293r;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f31292q;
        int iA = c.a(parcel);
        c.f(parcel, 1, i11);
        c.k(parcel, 2, a(), false);
        c.b(parcel, iA);
    }

    public Scope(String str) {
        this(1, str);
    }
}
