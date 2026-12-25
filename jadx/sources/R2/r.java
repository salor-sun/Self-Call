package R2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public interface r extends IInterface {

    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static Object c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void d(Parcel parcel, Parcelable parcelable, int i10) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i10);
            }
        }
    }

    void A1(InterfaceC1389q interfaceC1389q, int i10, Surface surface);

    void B0(InterfaceC1389q interfaceC1389q, int i10);

    void C0(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder);

    void D1(InterfaceC1389q interfaceC1389q, int i10);

    void E(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle);

    void E0(InterfaceC1389q interfaceC1389q, int i10, int i11, int i12, int i13);

    void E1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle);

    void G0(InterfaceC1389q interfaceC1389q, int i10, String str, int i11, int i12, Bundle bundle);

    void G1(InterfaceC1389q interfaceC1389q, int i10, String str);

    void H1(InterfaceC1389q interfaceC1389q, int i10);

    void I(InterfaceC1389q interfaceC1389q, int i10, float f10);

    void I0(InterfaceC1389q interfaceC1389q, int i10, int i11, IBinder iBinder);

    void J(InterfaceC1389q interfaceC1389q, int i10, String str, Bundle bundle);

    void J0(InterfaceC1389q interfaceC1389q, int i10, long j10);

    void J1(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder, boolean z10);

    void K(InterfaceC1389q interfaceC1389q, int i10, String str, Bundle bundle);

    void K0(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle);

    void L(InterfaceC1389q interfaceC1389q, int i10, String str, int i11, int i12, Bundle bundle);

    void M0(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle);

    void O(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder, int i11, long j10);

    void P0(InterfaceC1389q interfaceC1389q, int i10, float f10);

    void Q0(InterfaceC1389q interfaceC1389q, int i10, int i11, Bundle bundle);

    void Q1(InterfaceC1389q interfaceC1389q, int i10);

    void R0(InterfaceC1389q interfaceC1389q, int i10, String str, Bundle bundle);

    void S0(InterfaceC1389q interfaceC1389q, int i10, int i11, int i12);

    void S1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle);

    void T0(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle);

    void U0(InterfaceC1389q interfaceC1389q, int i10, int i11, long j10);

    void W(InterfaceC1389q interfaceC1389q, int i10);

    void X0(InterfaceC1389q interfaceC1389q, int i10, int i11);

    void X1(InterfaceC1389q interfaceC1389q, int i10);

    void Y0(InterfaceC1389q interfaceC1389q, int i10);

    void Y1(InterfaceC1389q interfaceC1389q, int i10, int i11);

    void Z1(InterfaceC1389q interfaceC1389q);

    void a2(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, boolean z10);

    void b2(InterfaceC1389q interfaceC1389q, int i10);

    void c0(InterfaceC1389q interfaceC1389q, int i10, int i11, int i12);

    void c1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, boolean z10);

    void d1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, long j10);

    void d2(InterfaceC1389q interfaceC1389q, int i10);

    void e0(InterfaceC1389q interfaceC1389q, int i10);

    void e2(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle);

    void f0(InterfaceC1389q interfaceC1389q, int i10, int i11, Bundle bundle);

    void f1(InterfaceC1389q interfaceC1389q, int i10, int i11);

    void h0(InterfaceC1389q interfaceC1389q, int i10, boolean z10);

    void i0(InterfaceC1389q interfaceC1389q, int i10, String str);

    void i1(InterfaceC1389q interfaceC1389q, int i10, boolean z10);

    void i2(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, Bundle bundle2);

    void j1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle);

    void j2(InterfaceC1389q interfaceC1389q, int i10, boolean z10, int i11);

    void k0(InterfaceC1389q interfaceC1389q, int i10, int i11, int i12);

    void k2(InterfaceC1389q interfaceC1389q, int i10, int i11);

    void l0(InterfaceC1389q interfaceC1389q, int i10, boolean z10);

    void l1(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder);

    void m1(InterfaceC1389q interfaceC1389q, int i10);

    void n0(InterfaceC1389q interfaceC1389q, int i10, int i11);

    void o1(InterfaceC1389q interfaceC1389q, int i10);

    void s1(InterfaceC1389q interfaceC1389q, int i10);

    void u0(InterfaceC1389q interfaceC1389q, int i10, int i11);

    void v0(InterfaceC1389q interfaceC1389q, int i10, int i11, int i12, IBinder iBinder);

    void w0(InterfaceC1389q interfaceC1389q, int i10);

    void z0(InterfaceC1389q interfaceC1389q, int i10);

    void z1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle);

    public static abstract class a extends Binder implements r {

        /* JADX INFO: renamed from: R2.r$a$a, reason: collision with other inner class name */
        private static class C0209a implements r {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private IBinder f15231b;

            C0209a(IBinder iBinder) {
                this.f15231b = iBinder;
            }

            @Override // R2.r
            public void A1(InterfaceC1389q interfaceC1389q, int i10, Surface surface) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    b.d(parcelObtain, surface, 0);
                    this.f15231b.transact(3044, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void B0(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3040, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void C0(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f15231b.transact(3031, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void D1(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3046, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void E(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    b.d(parcelObtain, bundle, 0);
                    this.f15231b.transact(3015, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void E0(InterfaceC1389q interfaceC1389q, int i10, int i11, int i12, int i13) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeInt(i13);
                    this.f15231b.transact(3023, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void E1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    b.d(parcelObtain, bundle, 0);
                    this.f15231b.transact(3033, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void H1(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3034, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void I(InterfaceC1389q interfaceC1389q, int i10, float f10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeFloat(f10);
                    this.f15231b.transact(3028, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void I0(InterfaceC1389q interfaceC1389q, int i10, int i11, IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f15231b.transact(3032, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void J0(InterfaceC1389q interfaceC1389q, int i10, long j10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeLong(j10);
                    this.f15231b.transact(3038, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void J1(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f15231b.transact(3011, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void M0(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    b.d(parcelObtain, bundle, 0);
                    this.f15231b.transact(3014, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void O(InterfaceC1389q interfaceC1389q, int i10, IBinder iBinder, int i11, long j10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeLong(j10);
                    this.f15231b.transact(3012, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void P0(InterfaceC1389q interfaceC1389q, int i10, float f10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeFloat(f10);
                    this.f15231b.transact(3002, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void Q0(InterfaceC1389q interfaceC1389q, int i10, int i11, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    b.d(parcelObtain, bundle, 0);
                    this.f15231b.transact(3055, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void Q1(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3036, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void S0(InterfaceC1389q interfaceC1389q, int i10, int i11, int i12) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f15231b.transact(3022, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void S1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    b.d(parcelObtain, bundle, 0);
                    this.f15231b.transact(3027, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void U0(InterfaceC1389q interfaceC1389q, int i10, int i11, long j10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeLong(j10);
                    this.f15231b.transact(3039, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void W(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3025, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void X0(InterfaceC1389q interfaceC1389q, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f15231b.transact(3053, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void X1(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3026, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void Y0(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3041, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void Y1(InterfaceC1389q interfaceC1389q, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f15231b.transact(3037, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void Z1(InterfaceC1389q interfaceC1389q) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    this.f15231b.transact(3045, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void a2(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    b.d(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f15231b.transact(3009, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f15231b;
            }

            @Override // R2.r
            public void b2(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3047, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void c0(InterfaceC1389q interfaceC1389q, int i10, int i11, int i12) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f15231b.transact(3051, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void c1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    b.d(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f15231b.transact(3057, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void d1(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, long j10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    b.d(parcelObtain, bundle, 0);
                    parcelObtain.writeLong(j10);
                    this.f15231b.transact(3008, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void d2(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3004, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void e0(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3021, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void e2(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    b.d(parcelObtain, bundle, 0);
                    this.f15231b.transact(3048, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void f0(InterfaceC1389q interfaceC1389q, int i10, int i11, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    b.d(parcelObtain, bundle, 0);
                    this.f15231b.transact(3030, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void f1(InterfaceC1389q interfaceC1389q, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f15231b.transact(3003, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void h0(InterfaceC1389q interfaceC1389q, int i10, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f15231b.transact(3006, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void i1(InterfaceC1389q interfaceC1389q, int i10, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f15231b.transact(3013, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void i2(InterfaceC1389q interfaceC1389q, int i10, Bundle bundle, Bundle bundle2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    b.d(parcelObtain, bundle, 0);
                    b.d(parcelObtain, bundle2, 0);
                    this.f15231b.transact(3016, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void j2(InterfaceC1389q interfaceC1389q, int i10, boolean z10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeInt(i11);
                    this.f15231b.transact(3054, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void k0(InterfaceC1389q interfaceC1389q, int i10, int i11, int i12) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f15231b.transact(3020, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void k2(InterfaceC1389q interfaceC1389q, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f15231b.transact(3052, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void l0(InterfaceC1389q interfaceC1389q, int i10, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f15231b.transact(3018, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void m1(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3024, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void n0(InterfaceC1389q interfaceC1389q, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f15231b.transact(3017, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void o1(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3043, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void s1(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3005, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void u0(InterfaceC1389q interfaceC1389q, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f15231b.transact(3019, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void v0(InterfaceC1389q interfaceC1389q, int i10, int i11, int i12, IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f15231b.transact(3056, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void w0(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3042, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // R2.r
            public void z0(InterfaceC1389q interfaceC1389q, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1389q);
                    parcelObtain.writeInt(i10);
                    this.f15231b.transact(3035, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "androidx.media3.session.IMediaSession");
        }

        public static r t(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof r)) ? new C0209a(iBinder) : (r) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("androidx.media3.session.IMediaSession");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("androidx.media3.session.IMediaSession");
                return true;
            }
            switch (i10) {
                case 3002:
                    P0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                    return true;
                case 3003:
                    f1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3004:
                    d2(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3005:
                    s1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3006:
                    h0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3007:
                    j1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3008:
                    d1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR), parcel.readLong());
                    return true;
                case 3009:
                    a2(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                case 3010:
                    l1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3011:
                    J1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                    return true;
                case 3012:
                    O(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                    return true;
                case 3013:
                    i1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3014:
                    M0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3015:
                    E(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3016:
                    InterfaceC1389q interfaceC1389qT = InterfaceC1389q.a.t(parcel.readStrongBinder());
                    int i12 = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    i2(interfaceC1389qT, i12, (Bundle) b.c(parcel, creator), (Bundle) b.c(parcel, creator));
                    return true;
                case 3017:
                    n0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3018:
                    l0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3019:
                    u0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3020:
                    k0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3021:
                    e0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3022:
                    S0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3023:
                    E0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3024:
                    m1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3025:
                    W(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3026:
                    X1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3027:
                    S1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3028:
                    I(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                    return true;
                case 3029:
                    T0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3030:
                    f0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3031:
                    C0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3032:
                    I0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3033:
                    E1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3034:
                    H1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3035:
                    z0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3036:
                    Q1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3037:
                    Y1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3038:
                    J0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                    return true;
                case 3039:
                    U0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                    return true;
                case 3040:
                    B0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3041:
                    Y0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3042:
                    w0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3043:
                    o1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3044:
                    A1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Surface) b.c(parcel, Surface.CREATOR));
                    return true;
                case 3045:
                    Z1(InterfaceC1389q.a.t(parcel.readStrongBinder()));
                    return true;
                case 3046:
                    D1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3047:
                    b2(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3048:
                    e2(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3049:
                    K(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3050:
                    K0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3051:
                    c0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3052:
                    k2(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3053:
                    X0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3054:
                    j2(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                    return true;
                case 3055:
                    Q0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3056:
                    v0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3057:
                    c1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                default:
                    switch (i10) {
                        case 4001:
                            z1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                            return true;
                        case 4002:
                            i0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readString());
                            return true;
                        case 4003:
                            L(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                            return true;
                        case 4004:
                            J(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                            return true;
                        case 4005:
                            G0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                            return true;
                        case 4006:
                            R0(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                            return true;
                        case 4007:
                            G1(InterfaceC1389q.a.t(parcel.readStrongBinder()), parcel.readInt(), parcel.readString());
                            return true;
                        default:
                            return super.onTransact(i10, parcel, parcel2, i11);
                    }
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
