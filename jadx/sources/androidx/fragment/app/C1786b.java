package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.AbstractC1803k;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1786b implements Parcelable {
    public static final Parcelable.Creator<C1786b> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final CharSequence f23848A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final ArrayList f23849B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final ArrayList f23850C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final boolean f23851D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int[] f23852q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final ArrayList f23853r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int[] f23854s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final int[] f23855t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final int f23856u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final String f23857v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final int f23858w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f23859x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final CharSequence f23860y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final int f23861z;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1786b createFromParcel(Parcel parcel) {
            return new C1786b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1786b[] newArray(int i10) {
            return new C1786b[i10];
        }
    }

    C1786b(C1785a c1785a) {
        int size = c1785a.f24127c.size();
        this.f23852q = new int[size * 6];
        if (!c1785a.f24133i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f23853r = new ArrayList(size);
        this.f23854s = new int[size];
        this.f23855t = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            x.a aVar = (x.a) c1785a.f24127c.get(i11);
            int i12 = i10 + 1;
            this.f23852q[i10] = aVar.f24144a;
            ArrayList arrayList = this.f23853r;
            i iVar = aVar.f24145b;
            arrayList.add(iVar != null ? iVar.f23963v : null);
            int[] iArr = this.f23852q;
            iArr[i12] = aVar.f24146c ? 1 : 0;
            iArr[i10 + 2] = aVar.f24147d;
            iArr[i10 + 3] = aVar.f24148e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f24149f;
            i10 += 6;
            iArr[i13] = aVar.f24150g;
            this.f23854s[i11] = aVar.f24151h.ordinal();
            this.f23855t[i11] = aVar.f24152i.ordinal();
        }
        this.f23856u = c1785a.f24132h;
        this.f23857v = c1785a.f24135k;
        this.f23858w = c1785a.f23846v;
        this.f23859x = c1785a.f24136l;
        this.f23860y = c1785a.f24137m;
        this.f23861z = c1785a.f24138n;
        this.f23848A = c1785a.f24139o;
        this.f23849B = c1785a.f24140p;
        this.f23850C = c1785a.f24141q;
        this.f23851D = c1785a.f24142r;
    }

    private void a(C1785a c1785a) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f23852q.length) {
                c1785a.f24132h = this.f23856u;
                c1785a.f24135k = this.f23857v;
                c1785a.f24133i = true;
                c1785a.f24136l = this.f23859x;
                c1785a.f24137m = this.f23860y;
                c1785a.f24138n = this.f23861z;
                c1785a.f24139o = this.f23848A;
                c1785a.f24140p = this.f23849B;
                c1785a.f24141q = this.f23850C;
                c1785a.f24142r = this.f23851D;
                return;
            }
            x.a aVar = new x.a();
            int i12 = i10 + 1;
            aVar.f24144a = this.f23852q[i10];
            if (q.H0(2)) {
                Log.v("FragmentManager", "Instantiate " + c1785a + " op #" + i11 + " base fragment #" + this.f23852q[i12]);
            }
            aVar.f24151h = AbstractC1803k.b.values()[this.f23854s[i11]];
            aVar.f24152i = AbstractC1803k.b.values()[this.f23855t[i11]];
            int[] iArr = this.f23852q;
            int i13 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar.f24146c = z10;
            int i14 = iArr[i13];
            aVar.f24147d = i14;
            int i15 = iArr[i10 + 3];
            aVar.f24148e = i15;
            int i16 = i10 + 5;
            int i17 = iArr[i10 + 4];
            aVar.f24149f = i17;
            i10 += 6;
            int i18 = iArr[i16];
            aVar.f24150g = i18;
            c1785a.f24128d = i14;
            c1785a.f24129e = i15;
            c1785a.f24130f = i17;
            c1785a.f24131g = i18;
            c1785a.f(aVar);
            i11++;
        }
    }

    public C1785a b(q qVar) {
        C1785a c1785a = new C1785a(qVar);
        a(c1785a);
        c1785a.f23846v = this.f23858w;
        for (int i10 = 0; i10 < this.f23853r.size(); i10++) {
            String str = (String) this.f23853r.get(i10);
            if (str != null) {
                ((x.a) c1785a.f24127c.get(i10)).f24145b = qVar.d0(str);
            }
        }
        c1785a.t(1);
        return c1785a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f23852q);
        parcel.writeStringList(this.f23853r);
        parcel.writeIntArray(this.f23854s);
        parcel.writeIntArray(this.f23855t);
        parcel.writeInt(this.f23856u);
        parcel.writeString(this.f23857v);
        parcel.writeInt(this.f23858w);
        parcel.writeInt(this.f23859x);
        TextUtils.writeToParcel(this.f23860y, parcel, 0);
        parcel.writeInt(this.f23861z);
        TextUtils.writeToParcel(this.f23848A, parcel, 0);
        parcel.writeStringList(this.f23849B);
        parcel.writeStringList(this.f23850C);
        parcel.writeInt(this.f23851D ? 1 : 0);
    }

    C1786b(Parcel parcel) {
        this.f23852q = parcel.createIntArray();
        this.f23853r = parcel.createStringArrayList();
        this.f23854s = parcel.createIntArray();
        this.f23855t = parcel.createIntArray();
        this.f23856u = parcel.readInt();
        this.f23857v = parcel.readString();
        this.f23858w = parcel.readInt();
        this.f23859x = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f23860y = (CharSequence) creator.createFromParcel(parcel);
        this.f23861z = parcel.readInt();
        this.f23848A = (CharSequence) creator.createFromParcel(parcel);
        this.f23849B = parcel.createStringArrayList();
        this.f23850C = parcel.createStringArrayList();
        this.f23851D = parcel.readInt() != 0;
    }
}
