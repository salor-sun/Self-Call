package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes2.dex */
final class u implements Comparable, Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Calendar f32438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f32439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int f32440s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final int f32441t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final int f32442u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final long f32443v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f32444w;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u createFromParcel(Parcel parcel) {
            return u.f(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public u[] newArray(int i10) {
            return new u[i10];
        }
    }

    private u(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarE = C.e(calendar);
        this.f32438q = calendarE;
        this.f32439r = calendarE.get(2);
        this.f32440s = calendarE.get(1);
        this.f32441t = calendarE.getMaximum(7);
        this.f32442u = calendarE.getActualMaximum(5);
        this.f32443v = calendarE.getTimeInMillis();
    }

    static u f(int i10, int i11) {
        Calendar calendarM = C.m();
        calendarM.set(1, i10);
        calendarM.set(2, i11);
        return new u(calendarM);
    }

    static u g(long j10) {
        Calendar calendarM = C.m();
        calendarM.setTimeInMillis(j10);
        return new u(calendarM);
    }

    static u h() {
        return new u(C.k());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(u uVar) {
        return this.f32438q.compareTo(uVar.f32438q);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f32439r == uVar.f32439r && this.f32440s == uVar.f32440s;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f32439r), Integer.valueOf(this.f32440s)});
    }

    int j(int i10) {
        int i11 = this.f32438q.get(7);
        if (i10 <= 0) {
            i10 = this.f32438q.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f32441t : i12;
    }

    long l(int i10) {
        Calendar calendarE = C.e(this.f32438q);
        calendarE.set(5, i10);
        return calendarE.getTimeInMillis();
    }

    int m(long j10) {
        Calendar calendarE = C.e(this.f32438q);
        calendarE.setTimeInMillis(j10);
        return calendarE.get(5);
    }

    String s() {
        if (this.f32444w == null) {
            this.f32444w = k.j(this.f32438q.getTimeInMillis());
        }
        return this.f32444w;
    }

    long w() {
        return this.f32438q.getTimeInMillis();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f32440s);
        parcel.writeInt(this.f32439r);
    }

    u x(int i10) {
        Calendar calendarE = C.e(this.f32438q);
        calendarE.add(2, i10);
        return new u(calendarE);
    }

    int z(u uVar) {
        if (this.f32438q instanceof GregorianCalendar) {
            return ((uVar.f32440s - this.f32440s) * 12) + (uVar.f32439r - this.f32439r);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }
}
