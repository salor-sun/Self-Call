package D1;

import G1.AbstractC0879a;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: renamed from: D1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0734p implements Comparator, Parcelable {
    public static final Parcelable.Creator<C0734p> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b[] f3276q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3277r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f3278s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3279t;

    /* JADX INFO: renamed from: D1.p$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0734p createFromParcel(Parcel parcel) {
            return new C0734p(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0734p[] newArray(int i10) {
            return new C0734p[i10];
        }
    }

    /* JADX INFO: renamed from: D1.p$b */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f3280q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final UUID f3281r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final String f3282s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final String f3283t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final byte[] f3284u;

        /* JADX INFO: renamed from: D1.p$b$a */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean a(b bVar) {
            return c() && !bVar.c() && d(bVar.f3281r);
        }

        public b b(byte[] bArr) {
            return new b(this.f3281r, this.f3282s, this.f3283t, bArr);
        }

        public boolean c() {
            return this.f3284u != null;
        }

        public boolean d(UUID uuid) {
            return AbstractC0728j.f3236a.equals(this.f3281r) || uuid.equals(this.f3281r);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            return Objects.equals(this.f3282s, bVar.f3282s) && Objects.equals(this.f3283t, bVar.f3283t) && Objects.equals(this.f3281r, bVar.f3281r) && Arrays.equals(this.f3284u, bVar.f3284u);
        }

        public int hashCode() {
            if (this.f3280q == 0) {
                int iHashCode = this.f3281r.hashCode() * 31;
                String str = this.f3282s;
                this.f3280q = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f3283t.hashCode()) * 31) + Arrays.hashCode(this.f3284u);
            }
            return this.f3280q;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f3281r.getMostSignificantBits());
            parcel.writeLong(this.f3281r.getLeastSignificantBits());
            parcel.writeString(this.f3282s);
            parcel.writeString(this.f3283t);
            parcel.writeByteArray(this.f3284u);
        }

        public b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f3281r = (UUID) AbstractC0879a.e(uuid);
            this.f3282s = str;
            this.f3283t = I.u((String) AbstractC0879a.e(str2));
            this.f3284u = bArr;
        }

        b(Parcel parcel) {
            this.f3281r = new UUID(parcel.readLong(), parcel.readLong());
            this.f3282s = parcel.readString();
            this.f3283t = (String) G1.Y.l(parcel.readString());
            this.f3284u = parcel.createByteArray();
        }
    }

    public C0734p(List list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    private static boolean b(ArrayList arrayList, int i10, UUID uuid) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (((b) arrayList.get(i11)).f3281r.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    public static C0734p d(C0734p c0734p, C0734p c0734p2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (c0734p != null) {
            str = c0734p.f3278s;
            for (b bVar : c0734p.f3276q) {
                if (bVar.c()) {
                    arrayList.add(bVar);
                }
            }
        } else {
            str = null;
        }
        if (c0734p2 != null) {
            if (str == null) {
                str = c0734p2.f3278s;
            }
            int size = arrayList.size();
            for (b bVar2 : c0734p2.f3276q) {
                if (bVar2.c() && !b(arrayList, size, bVar2.f3281r)) {
                    arrayList.add(bVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C0734p(str, arrayList);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        UUID uuid = AbstractC0728j.f3236a;
        if (uuid.equals(bVar.f3281r)) {
            return uuid.equals(bVar2.f3281r) ? 0 : 1;
        }
        return bVar.f3281r.compareTo(bVar2.f3281r);
    }

    public C0734p c(String str) {
        return Objects.equals(this.f3278s, str) ? this : new C0734p(str, false, this.f3276q);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public b e(int i10) {
        return this.f3276q[i10];
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0734p.class == obj.getClass()) {
            C0734p c0734p = (C0734p) obj;
            if (Objects.equals(this.f3278s, c0734p.f3278s) && Arrays.equals(this.f3276q, c0734p.f3276q)) {
                return true;
            }
        }
        return false;
    }

    public C0734p f(C0734p c0734p) {
        String str;
        String str2 = this.f3278s;
        AbstractC0879a.g(str2 == null || (str = c0734p.f3278s) == null || TextUtils.equals(str2, str));
        String str3 = this.f3278s;
        if (str3 == null) {
            str3 = c0734p.f3278s;
        }
        return new C0734p(str3, (b[]) G1.Y.Z0(this.f3276q, c0734p.f3276q));
    }

    public int hashCode() {
        if (this.f3277r == 0) {
            String str = this.f3278s;
            this.f3277r = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f3276q);
        }
        return this.f3277r;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f3278s);
        parcel.writeTypedArray(this.f3276q, 0);
    }

    public C0734p(String str, List list) {
        this(str, false, (b[]) list.toArray(new b[0]));
    }

    public C0734p(b... bVarArr) {
        this((String) null, bVarArr);
    }

    public C0734p(String str, b... bVarArr) {
        this(str, true, bVarArr);
    }

    private C0734p(String str, boolean z10, b... bVarArr) {
        this.f3278s = str;
        bVarArr = z10 ? (b[]) bVarArr.clone() : bVarArr;
        this.f3276q = bVarArr;
        this.f3279t = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    C0734p(Parcel parcel) {
        this.f3278s = parcel.readString();
        b[] bVarArr = (b[]) G1.Y.l((b[]) parcel.createTypedArray(b.CREATOR));
        this.f3276q = bVarArr;
        this.f3279t = bVarArr.length;
    }
}
