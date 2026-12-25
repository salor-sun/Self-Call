package p171m1;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Parcelable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Parcelable f39216q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f39215r = new C0514a();
    public static final Parcelable.Creator<a> CREATOR = new b();

    /* JADX INFO: renamed from: m1.a$a, reason: collision with other inner class name */
    class C0514a extends a {
        C0514a() {
            super((C0514a) null);
        }
    }

    class b implements Parcelable.ClassLoaderCreator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return a.f39215r;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* synthetic */ a(C0514a c0514a) {
        this();
    }

    public final Parcelable a() {
        return this.f39216q;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f39216q, i10);
    }

    private a() {
        this.f39216q = null;
    }

    protected a(Parcelable parcelable) {
        if (parcelable != null) {
            this.f39216q = parcelable == f39215r ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    protected a(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f39216q = parcelable == null ? f39215r : parcelable;
    }
}
