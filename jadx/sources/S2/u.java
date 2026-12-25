package S2;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class u implements Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16090q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16091r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16092s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f16093t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16094u;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u createFromParcel(Parcel parcel) {
            return new u(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public u[] newArray(int i10) {
            return new u[i10];
        }
    }

    public u(Parcel parcel) {
        this.f16090q = parcel.readInt();
        this.f16092s = parcel.readInt();
        this.f16093t = parcel.readInt();
        this.f16094u = parcel.readInt();
        this.f16091r = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f16090q);
        parcel.writeInt(this.f16092s);
        parcel.writeInt(this.f16093t);
        parcel.writeInt(this.f16094u);
        parcel.writeInt(this.f16091r);
    }
}
