package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2213k implements IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IBinder f31705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31706c;

    protected AbstractC2213k(IBinder iBinder, String str) {
        this.f31705b = iBinder;
        this.f31706c = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f31705b;
    }

    protected final void o2(int i10, Parcel parcel) {
        try {
            this.f31705b.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    protected final Parcel t() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f31706c);
        return parcelObtain;
    }

    protected final Parcel x(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f31705b.transact(i10, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    protected final void z(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f31705b.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
