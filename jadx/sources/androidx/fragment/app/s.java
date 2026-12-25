package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class s implements Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f24083q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList f24084r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    C1786b[] f24085s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f24086t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String f24087u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ArrayList f24088v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ArrayList f24089w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    ArrayList f24090x;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s createFromParcel(Parcel parcel) {
            return new s(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public s[] newArray(int i10) {
            return new s[i10];
        }
    }

    public s() {
        this.f24087u = null;
        this.f24088v = new ArrayList();
        this.f24089w = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f24083q);
        parcel.writeStringList(this.f24084r);
        parcel.writeTypedArray(this.f24085s, i10);
        parcel.writeInt(this.f24086t);
        parcel.writeString(this.f24087u);
        parcel.writeStringList(this.f24088v);
        parcel.writeTypedList(this.f24089w);
        parcel.writeTypedList(this.f24090x);
    }

    public s(Parcel parcel) {
        this.f24087u = null;
        this.f24088v = new ArrayList();
        this.f24089w = new ArrayList();
        this.f24083q = parcel.createStringArrayList();
        this.f24084r = parcel.createStringArrayList();
        this.f24085s = (C1786b[]) parcel.createTypedArray(C1786b.CREATOR);
        this.f24086t = parcel.readInt();
        this.f24087u = parcel.readString();
        this.f24088v = parcel.createStringArrayList();
        this.f24089w = parcel.createTypedArrayList(C1787c.CREATOR);
        this.f24090x = parcel.createTypedArrayList(q.l.CREATOR);
    }
}
