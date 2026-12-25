package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class l implements C2292a.c {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f32335q;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return new l(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i10) {
            return new l[i10];
        }
    }

    /* synthetic */ l(long j10, a aVar) {
        this(j10);
    }

    public static l a(long j10) {
        return new l(j10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f32335q == ((l) obj).f32335q;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f32335q)});
    }

    @Override // com.google.android.material.datepicker.C2292a.c
    public boolean r(long j10) {
        return j10 <= this.f32335q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f32335q);
    }

    private l(long j10) {
        this.f32335q = j10;
    }
}
