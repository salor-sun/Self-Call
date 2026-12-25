package p359z7;

import android.os.Parcel;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p303v7.b;
import p303v7.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends b implements f {
    public e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // p303v7.b
    protected final boolean o2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 3:
                c.b(parcel);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                c.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                c.b(parcel);
                break;
            case 7:
                c.b(parcel);
                break;
            case 8:
                l lVar = (l) c.a(parcel, l.CREATOR);
                c.b(parcel);
                W1(lVar);
                break;
            case 9:
                c.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
