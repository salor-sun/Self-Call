package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class m implements C2292a.c {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f32336q;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    /* synthetic */ m(long j10, a aVar) {
        this(j10);
    }

    public static m a(long j10) {
        return new m(j10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f32336q == ((m) obj).f32336q;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f32336q)});
    }

    @Override // com.google.android.material.datepicker.C2292a.c
    public boolean r(long j10) {
        return j10 >= this.f32336q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f32336q);
    }

    private m(long j10) {
        this.f32336q = j10;
    }
}
