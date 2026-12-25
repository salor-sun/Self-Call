package S2;

import G1.AbstractC0879a;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface c extends IInterface {
    List A();

    void D(String str, Bundle bundle);

    boolean F();

    void F0(int i10);

    void H(Uri uri, Bundle bundle);

    void M(b bVar);

    PendingIntent N();

    void N0(long j10);

    void N1(int i10, int i11, String str);

    void O0(boolean z10);

    void P1(boolean z10);

    void Q(w wVar, Bundle bundle);

    void V0(b bVar);

    void X(String str, Bundle bundle);

    Bundle Y();

    void Z(String str, Bundle bundle);

    void Z0(w wVar);

    String a();

    long b();

    void b0(String str, Bundle bundle);

    v c();

    void d0(Uri uri, Bundle bundle);

    void e1(int i10, int i11, String str);

    u f2();

    void g();

    void g0(l lVar);

    Bundle getExtras();

    m getMetadata();

    void h(float f10);

    boolean h1();

    void i();

    void j(int i10);

    int k();

    void k1(String str, Bundle bundle);

    void l(long j10);

    int m();

    void n(l lVar);

    void next();

    String o();

    int p();

    void p1(String str, Bundle bundle, n.i iVar);

    void pause();

    void previous();

    boolean q();

    boolean q0(KeyEvent keyEvent);

    void r();

    void r0(l lVar, int i10);

    void s(int i10);

    void stop();

    void t1();

    CharSequence v();

    public static abstract class a extends Binder implements c {

        /* JADX INFO: renamed from: S2.c$a$a, reason: collision with other inner class name */
        private static class C0226a implements c {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static c f15888c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private IBinder f15889b;

            C0226a(IBinder iBinder) {
                this.f15889b = iBinder;
            }

            @Override // S2.c
            public void M(b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (this.f15889b.transact(4, parcelObtain, parcelObtain2, 0) || a.x() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((c) AbstractC0879a.e(a.x())).M(bVar);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // S2.c
            public void V0(b bVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
                    if (this.f15889b.transact(3, parcelObtain, parcelObtain2, 0) || a.x() == null) {
                        parcelObtain2.readException();
                    } else {
                        ((c) AbstractC0879a.e(a.x())).V0(bVar);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f15889b;
            }

            @Override // S2.c
            public v c() {
                v vVarCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f15889b.transact(28, parcelObtain, parcelObtain2, 0) || a.x() == null) {
                        parcelObtain2.readException();
                        vVarCreateFromParcel = parcelObtain2.readInt() != 0 ? v.CREATOR.createFromParcel(parcelObtain2) : null;
                    } else {
                        vVarCreateFromParcel = ((c) AbstractC0879a.e(a.x())).c();
                    }
                    return vVarCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // S2.c
            public int k() {
                int iK;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f15889b.transact(37, parcelObtain, parcelObtain2, 0) || a.x() == null) {
                        parcelObtain2.readException();
                        iK = parcelObtain2.readInt();
                    } else {
                        iK = ((c) AbstractC0879a.e(a.x())).k();
                    }
                    return iK;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // S2.c
            public int m() {
                int iM;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f15889b.transact(32, parcelObtain, parcelObtain2, 0) || a.x() == null) {
                        parcelObtain2.readException();
                        iM = parcelObtain2.readInt();
                    } else {
                        iM = ((c) AbstractC0879a.e(a.x())).m();
                    }
                    return iM;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // S2.c
            public int p() {
                int iP;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (this.f15889b.transact(47, parcelObtain, parcelObtain2, 0) || a.x() == null) {
                        parcelObtain2.readException();
                        iP = parcelObtain2.readInt();
                    } else {
                        iP = ((c) AbstractC0879a.e(a.x())).p();
                    }
                    return iP;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // S2.c
            public boolean q() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f15889b.transact(45, parcelObtain, parcelObtain2, 0) && a.x() != null) {
                        return ((c) AbstractC0879a.e(a.x())).q();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "android.support.v4.media.session.IMediaSession");
        }

        public static c t(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) ? new C0226a(iBinder) : (c) iInterfaceQueryLocalInterface;
        }

        public static c x() {
            return C0226a.f15888c;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1598968902) {
                ((Parcel) AbstractC0879a.e(parcel2)).writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    p1(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? n.i.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zQ0 = q0(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeInt(zQ0 ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    V0(b.a.t(parcel.readStrongBinder()));
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    M(b.a.t(parcel.readStrongBinder()));
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zH1 = h1();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeInt(zH1 ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String strA = a();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeString(strA);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String strO = o();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeString(strO);
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    PendingIntent pendingIntentN = N();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    if (pendingIntentN != null) {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(1);
                        pendingIntentN.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(0);
                    }
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    long jB = b();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeLong(jB);
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    u uVarF2 = f2();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    if (uVarF2 != null) {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(1);
                        uVarF2.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(0);
                    }
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    N1(parcel.readInt(), parcel.readInt(), parcel.readString());
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    e1(parcel.readInt(), parcel.readInt(), parcel.readString());
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    i();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Z(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    b0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    d0(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    N0(parcel.readLong());
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    pause();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    stop();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    next();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    previous();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    t1();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    r();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    l(parcel.readLong());
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Z0(parcel.readInt() != 0 ? w.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    D(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 27:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    m metadata = getMetadata();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    if (metadata != null) {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(1);
                        metadata.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(0);
                    }
                    return true;
                case 28:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    v vVarC = c();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    if (vVarC != null) {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(1);
                        vVarC.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(0);
                    }
                    return true;
                case 29:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    List listA = A();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeTypedList(listA);
                    return true;
                case 30:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    CharSequence charSequenceV = v();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    if (charSequenceV != null) {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(1);
                        TextUtils.writeToParcel(charSequenceV, parcel2, 1);
                    } else {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(0);
                    }
                    return true;
                case 31:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle extras = getExtras();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    if (extras != null) {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(1);
                        extras.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(0);
                    }
                    return true;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iM = m();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeInt(iM);
                    return true;
                case 33:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    g();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    X(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    k1(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 36:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    H(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 37:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iK = k();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeInt(iK);
                    return true;
                case 38:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zF = F();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeInt(zF ? 1 : 0);
                    return true;
                case 39:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    j(parcel.readInt());
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 40:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    O0(parcel.readInt() != 0);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 41:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    g0(parcel.readInt() != 0 ? l.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 42:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    r0(parcel.readInt() != 0 ? l.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 43:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    n(parcel.readInt() != 0 ? l.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 44:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    F0(parcel.readInt());
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 45:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zQ = q();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeInt(zQ ? 1 : 0);
                    return true;
                case 46:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    P1(parcel.readInt() != 0);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 47:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int iP = p();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeInt(iP);
                    return true;
                case 48:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    s(parcel.readInt());
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 49:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    h(parcel.readFloat());
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    return true;
                case 50:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle bundleY = Y();
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
                    if (bundleY != null) {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(1);
                        bundleY.writeToParcel(parcel2, 1);
                    } else {
                        ((Parcel) AbstractC0879a.e(parcel2)).writeInt(0);
                    }
                    return true;
                case 51:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Q(parcel.readInt() != 0 ? w.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    ((Parcel) AbstractC0879a.e(parcel2)).writeNoException();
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
