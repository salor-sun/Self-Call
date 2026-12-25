package D1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements Comparable, Parcelable {
    public static final Parcelable.Creator<Q> CREATOR = new a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f2973t = G1.Y.G0(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f2974u = G1.Y.G0(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f2975v = G1.Y.G0(2);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f2976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2977r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2978s;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Q createFromParcel(Parcel parcel) {
            return new Q(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Q[] newArray(int i10) {
            return new Q[i10];
        }
    }

    public Q(int i10, int i11, int i12) {
        this.f2976q = i10;
        this.f2977r = i11;
        this.f2978s = i12;
    }

    public static Q f(Bundle bundle) {
        return new Q(bundle.getInt(f2973t, 0), bundle.getInt(f2974u, 0), bundle.getInt(f2975v, 0));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Q q10) {
        int i10 = this.f2976q - q10.f2976q;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f2977r - q10.f2977r;
        return i11 == 0 ? this.f2978s - q10.f2978s : i11;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Q.class == obj.getClass()) {
            Q q10 = (Q) obj;
            if (this.f2976q == q10.f2976q && this.f2977r == q10.f2977r && this.f2978s == q10.f2978s) {
                return true;
            }
        }
        return false;
    }

    public Bundle g() {
        Bundle bundle = new Bundle();
        int i10 = this.f2976q;
        if (i10 != 0) {
            bundle.putInt(f2973t, i10);
        }
        int i11 = this.f2977r;
        if (i11 != 0) {
            bundle.putInt(f2974u, i11);
        }
        int i12 = this.f2978s;
        if (i12 != 0) {
            bundle.putInt(f2975v, i12);
        }
        return bundle;
    }

    public int hashCode() {
        return (((this.f2976q * 31) + this.f2977r) * 31) + this.f2978s;
    }

    public String toString() {
        return this.f2976q + "." + this.f2977r + "." + this.f2978s;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f2976q);
        parcel.writeInt(this.f2977r);
        parcel.writeInt(this.f2978s);
    }

    Q(Parcel parcel) {
        this.f2976q = parcel.readInt();
        this.f2977r = parcel.readInt();
        this.f2978s = parcel.readInt();
    }
}
