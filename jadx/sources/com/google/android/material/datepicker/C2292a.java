package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.material.datepicker.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2292a implements Parcelable {
    public static final Parcelable.Creator<C2292a> CREATOR = new C0423a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final u f32289q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final u f32290r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final c f32291s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private u f32292t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f32293u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f32294v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f32295w;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    class C0423a implements Parcelable.Creator {
        C0423a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2292a createFromParcel(Parcel parcel) {
            return new C2292a((u) parcel.readParcelable(u.class.getClassLoader()), (u) parcel.readParcelable(u.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (u) parcel.readParcelable(u.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2292a[] newArray(int i10) {
            return new C2292a[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$c */
    public interface c extends Parcelable {
        boolean r(long j10);
    }

    /* synthetic */ C2292a(u uVar, u uVar2, c cVar, u uVar3, int i10, C0423a c0423a) {
        this(uVar, uVar2, cVar, uVar3, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2292a)) {
            return false;
        }
        C2292a c2292a = (C2292a) obj;
        return this.f32289q.equals(c2292a.f32289q) && this.f32290r.equals(c2292a.f32290r) && p073f1.c.a(this.f32292t, c2292a.f32292t) && this.f32293u == c2292a.f32293u && this.f32291s.equals(c2292a.f32291s);
    }

    u f(u uVar) {
        if (uVar.compareTo(this.f32289q) < 0) {
            return this.f32289q;
        }
        return uVar.compareTo(this.f32290r) > 0 ? this.f32290r : uVar;
    }

    public c g() {
        return this.f32291s;
    }

    u h() {
        return this.f32290r;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f32289q, this.f32290r, this.f32292t, Integer.valueOf(this.f32293u), this.f32291s});
    }

    int i() {
        return this.f32293u;
    }

    int j() {
        return this.f32295w;
    }

    u k() {
        return this.f32292t;
    }

    u l() {
        return this.f32289q;
    }

    int m() {
        return this.f32294v;
    }

    boolean s(long j10) {
        if (this.f32289q.l(1) > j10) {
            return false;
        }
        u uVar = this.f32290r;
        return j10 <= uVar.l(uVar.f32442u);
    }

    void t(u uVar) {
        this.f32292t = uVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f32289q, 0);
        parcel.writeParcelable(this.f32290r, 0);
        parcel.writeParcelable(this.f32292t, 0);
        parcel.writeParcelable(this.f32291s, 0);
        parcel.writeInt(this.f32293u);
    }

    private C2292a(u uVar, u uVar2, c cVar, u uVar3, int i10) {
        Objects.requireNonNull(uVar, "start cannot be null");
        Objects.requireNonNull(uVar2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f32289q = uVar;
        this.f32290r = uVar2;
        this.f32292t = uVar3;
        this.f32293u = i10;
        this.f32291s = cVar;
        if (uVar3 != null && uVar.compareTo(uVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (uVar3 != null && uVar3.compareTo(uVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > C.m().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f32295w = uVar.z(uVar2) + 1;
        this.f32294v = (uVar2.f32440s - uVar.f32440s) + 1;
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$b */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f32296f = C.a(u.f(1900, 0).f32443v);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final long f32297g = C.a(u.f(2100, 11).f32443v);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f32298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f32299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f32300c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f32301d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f32302e;

        public b() {
            this.f32298a = f32296f;
            this.f32299b = f32297g;
            this.f32302e = m.a(Long.MIN_VALUE);
        }

        public C2292a a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f32302e);
            u uVarG = u.g(this.f32298a);
            u uVarG2 = u.g(this.f32299b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f32300c;
            return new C2292a(uVarG, uVarG2, cVar, l10 == null ? null : u.g(l10.longValue()), this.f32301d, null);
        }

        public b b(int i10) {
            this.f32301d = i10;
            return this;
        }

        public b c(long j10) {
            this.f32300c = Long.valueOf(j10);
            return this;
        }

        public b d(c cVar) {
            Objects.requireNonNull(cVar, "validator cannot be null");
            this.f32302e = cVar;
            return this;
        }

        b(C2292a c2292a) {
            this.f32298a = f32296f;
            this.f32299b = f32297g;
            this.f32302e = m.a(Long.MIN_VALUE);
            this.f32298a = c2292a.f32289q.f32443v;
            this.f32299b = c2292a.f32290r.f32443v;
            this.f32300c = Long.valueOf(c2292a.f32292t.f32443v);
            this.f32301d = c2292a.f32293u;
            this.f32302e = c2292a.f32291s;
        }
    }
}
