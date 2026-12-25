package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1787c implements Parcelable {
    public static final Parcelable.Creator<C1787c> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final List f23862q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final List f23863r;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1787c createFromParcel(Parcel parcel) {
            return new C1787c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1787c[] newArray(int i10) {
            return new C1787c[i10];
        }
    }

    C1787c(Parcel parcel) {
        this.f23862q = parcel.createStringArrayList();
        this.f23863r = parcel.createTypedArrayList(C1786b.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f23862q);
        parcel.writeTypedList(this.f23863r);
    }
}
