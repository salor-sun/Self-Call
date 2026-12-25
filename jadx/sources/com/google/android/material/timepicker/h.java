package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
class h implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e f33095q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final e f33096r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int f33097s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f33098t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f33099u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f33100v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f33101w;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h[] newArray(int i10) {
            return new h[i10];
        }
    }

    public h() {
        this(0);
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return b(resources, charSequence, "%02d");
    }

    public static String b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int g(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    public int c() {
        return this.f33097s == 1 ? B7.i.f1552j : B7.i.f1554l;
    }

    public int d() {
        if (this.f33097s == 1) {
            return this.f33098t % 24;
        }
        int i10 = this.f33098t;
        if (i10 % 12 == 0) {
            return 12;
        }
        return this.f33101w == 1 ? i10 - 12 : i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public e e() {
        return this.f33096r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f33098t == hVar.f33098t && this.f33099u == hVar.f33099u && this.f33097s == hVar.f33097s && this.f33100v == hVar.f33100v;
    }

    public e f() {
        return this.f33095q;
    }

    public void h(int i10) {
        if (this.f33097s == 1) {
            this.f33098t = i10;
        } else {
            this.f33098t = (i10 % 12) + (this.f33101w != 1 ? 0 : 12);
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f33097s), Integer.valueOf(this.f33098t), Integer.valueOf(this.f33099u), Integer.valueOf(this.f33100v)});
    }

    public void i(int i10) {
        this.f33101w = g(i10);
        this.f33098t = i10;
    }

    public void j(int i10) {
        this.f33099u = i10 % 60;
    }

    public void k(int i10) {
        if (i10 != this.f33101w) {
            this.f33101w = i10;
            int i11 = this.f33098t;
            if (i11 < 12 && i10 == 1) {
                this.f33098t = i11 + 12;
            } else {
                if (i11 < 12 || i10 != 0) {
                    return;
                }
                this.f33098t = i11 - 12;
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f33098t);
        parcel.writeInt(this.f33099u);
        parcel.writeInt(this.f33100v);
        parcel.writeInt(this.f33097s);
    }

    public h(int i10) {
        this(0, 0, 10, i10);
    }

    public h(int i10, int i11, int i12, int i13) {
        this.f33098t = i10;
        this.f33099u = i11;
        this.f33100v = i12;
        this.f33097s = i13;
        this.f33101w = g(i10);
        this.f33095q = new e(59);
        this.f33096r = new e(i13 == 1 ? 23 : 12);
    }

    protected h(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
