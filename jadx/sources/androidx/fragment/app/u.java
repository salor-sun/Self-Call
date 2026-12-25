package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.AbstractC1803k;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes.dex */
final class u implements Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final int f24099A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final String f24100B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final int f24101C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final boolean f24102D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final String f24103q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final String f24104r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final boolean f24105s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final int f24106t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final int f24107u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final String f24108v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final boolean f24109w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final boolean f24110x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final boolean f24111y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final boolean f24112z;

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

    u(i iVar) {
        this.f24103q = iVar.getClass().getName();
        this.f24104r = iVar.f23963v;
        this.f24105s = iVar.f23918E;
        this.f24106t = iVar.f23927N;
        this.f24107u = iVar.f23928O;
        this.f24108v = iVar.f23929P;
        this.f24109w = iVar.f23932S;
        this.f24110x = iVar.f23916C;
        this.f24111y = iVar.f23931R;
        this.f24112z = iVar.f23930Q;
        this.f24099A = iVar.f23948i0.ordinal();
        this.f24100B = iVar.f23966y;
        this.f24101C = iVar.f23967z;
        this.f24102D = iVar.f23940a0;
    }

    i a(m mVar, ClassLoader classLoader) {
        i iVarA = mVar.a(classLoader, this.f24103q);
        iVarA.f23963v = this.f24104r;
        iVarA.f23918E = this.f24105s;
        iVarA.f23920G = true;
        iVarA.f23927N = this.f24106t;
        iVarA.f23928O = this.f24107u;
        iVarA.f23929P = this.f24108v;
        iVarA.f23932S = this.f24109w;
        iVarA.f23916C = this.f24110x;
        iVarA.f23931R = this.f24111y;
        iVarA.f23930Q = this.f24112z;
        iVarA.f23948i0 = AbstractC1803k.b.values()[this.f24099A];
        iVarA.f23966y = this.f24100B;
        iVarA.f23967z = this.f24101C;
        iVarA.f23940a0 = this.f24102D;
        return iVarA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sb2.append("FragmentState{");
        sb2.append(this.f24103q);
        sb2.append(" (");
        sb2.append(this.f24104r);
        sb2.append(")}:");
        if (this.f24105s) {
            sb2.append(" fromLayout");
        }
        if (this.f24107u != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f24107u));
        }
        String str = this.f24108v;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f24108v);
        }
        if (this.f24109w) {
            sb2.append(" retainInstance");
        }
        if (this.f24110x) {
            sb2.append(" removing");
        }
        if (this.f24111y) {
            sb2.append(" detached");
        }
        if (this.f24112z) {
            sb2.append(" hidden");
        }
        if (this.f24100B != null) {
            sb2.append(" targetWho=");
            sb2.append(this.f24100B);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f24101C);
        }
        if (this.f24102D) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f24103q);
        parcel.writeString(this.f24104r);
        parcel.writeInt(this.f24105s ? 1 : 0);
        parcel.writeInt(this.f24106t);
        parcel.writeInt(this.f24107u);
        parcel.writeString(this.f24108v);
        parcel.writeInt(this.f24109w ? 1 : 0);
        parcel.writeInt(this.f24110x ? 1 : 0);
        parcel.writeInt(this.f24111y ? 1 : 0);
        parcel.writeInt(this.f24112z ? 1 : 0);
        parcel.writeInt(this.f24099A);
        parcel.writeString(this.f24100B);
        parcel.writeInt(this.f24101C);
        parcel.writeInt(this.f24102D ? 1 : 0);
    }

    u(Parcel parcel) {
        this.f24103q = parcel.readString();
        this.f24104r = parcel.readString();
        this.f24105s = parcel.readInt() != 0;
        this.f24106t = parcel.readInt();
        this.f24107u = parcel.readInt();
        this.f24108v = parcel.readString();
        this.f24109w = parcel.readInt() != 0;
        this.f24110x = parcel.readInt() != 0;
        this.f24111y = parcel.readInt() != 0;
        this.f24112z = parcel.readInt() != 0;
        this.f24099A = parcel.readInt();
        this.f24100B = parcel.readString();
        this.f24101C = parcel.readInt();
        this.f24102D = parcel.readInt() != 0;
    }
}
