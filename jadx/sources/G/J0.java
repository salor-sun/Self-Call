package G;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
final class J0 extends O1 implements Parcelable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f5677t = new b(null);
    public static final Parcelable.Creator<J0> CREATOR = new a();

    public static final class a implements Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public J0 createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public J0 createFromParcel(Parcel parcel, ClassLoader classLoader) {
            P1 p1G;
            if (classLoader == null) {
                classLoader = a.class.getClassLoader();
            }
            Object value = parcel.readValue(classLoader);
            int i10 = parcel.readInt();
            if (i10 == 0) {
                p1G = Q1.g();
            } else if (i10 == 1) {
                p1G = Q1.k();
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("Unsupported MutableState policy " + i10 + " was restored");
                }
                p1G = Q1.h();
            }
            return new J0(value, p1G);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public J0[] newArray(int i10) {
            return new J0[i10];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public J0(Object obj, P1 p10) {
        super(obj, p10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11;
        parcel.writeValue(getValue());
        P1 p1C = c();
        if (p026bb.n.c(p1C, Q1.g())) {
            i11 = 0;
        } else if (p026bb.n.c(p1C, Q1.k())) {
            i11 = 1;
        } else {
            if (!p026bb.n.c(p1C, Q1.h())) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i11 = 2;
        }
        parcel.writeInt(i11);
    }
}
