package S2;

import G1.AbstractC0879a;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {
    void A0();

    void B1(boolean z10);

    void H0(int i10);

    void L1(boolean z10);

    void M1(CharSequence charSequence);

    void R();

    void R1(u uVar);

    void S(v vVar);

    void T(List list);

    void W0(m mVar);

    void n1(Bundle bundle);

    void onEvent(String str, Bundle bundle);

    void w(int i10);

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: S2.b$a$a, reason: collision with other inner class name */
        private static class C0225a implements b {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static b f15886c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private IBinder f15887b;

            C0225a(IBinder iBinder) {
                this.f15887b = iBinder;
            }

            @Override // S2.b
            public void H0(int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(i10);
                    if (this.f15887b.transact(12, parcelObtain, null, 1) || a.x() == null) {
                        return;
                    }
                    ((b) AbstractC0879a.e(a.x())).H0(i10);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // S2.b
            public void S(v vVar) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (vVar != null) {
                        parcelObtain.writeInt(1);
                        vVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f15887b.transact(3, parcelObtain, null, 1) || a.x() == null) {
                        return;
                    }
                    ((b) AbstractC0879a.e(a.x())).S(vVar);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f15887b;
            }

            @Override // S2.b
            public void onEvent(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f15887b.transact(1, parcelObtain, null, 1) || a.x() == null) {
                        return;
                    }
                    ((b) AbstractC0879a.e(a.x())).onEvent(str, bundle);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // S2.b
            public void w(int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(i10);
                    if (this.f15887b.transact(9, parcelObtain, null, 1) || a.x() == null) {
                        return;
                    }
                    ((b) AbstractC0879a.e(a.x())).w(i10);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        }

        public static b t(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new C0225a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }

        public static b x() {
            return C0225a.f15886c;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1598968902) {
                ((Parcel) AbstractC0879a.e(parcel2)).writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    onEvent(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    A0();
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    S(parcel.readInt() != 0 ? v.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    W0(parcel.readInt() != 0 ? m.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    T(parcel.createTypedArrayList(n.h.CREATOR));
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    M1(parcel.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    n1(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    R1(parcel.readInt() != 0 ? u.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    w(parcel.readInt());
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    L1(parcel.readInt() != 0);
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    B1(parcel.readInt() != 0);
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    H0(parcel.readInt());
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    R();
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
