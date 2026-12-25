package p014b;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final boolean f26338q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final Handler f26339r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    p014b.a f26340s;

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

    /* JADX INFO: renamed from: b.b$b, reason: collision with other inner class name */
    class BinderC0357b extends p014b.a.AbstractBinderC0355a {
        BinderC0357b() {
        }

        @Override // p014b.a
        public void b1(int i10, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f26339r;
            if (handler != null) {
                handler.post(bVar.new c(i10, bundle));
            } else {
                bVar.a(i10, bundle);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final int f26342q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final Bundle f26343r;

        c(int i10, Bundle bundle) {
            this.f26342q = i10;
            this.f26343r = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f26342q, this.f26343r);
        }
    }

    b(Parcel parcel) {
        this.f26340s = p014b.a.AbstractBinderC0355a.t(parcel.readStrongBinder());
    }

    public void b(int i10, Bundle bundle) {
        if (this.f26338q) {
            Handler handler = this.f26339r;
            if (handler != null) {
                handler.post(new c(i10, bundle));
                return;
            } else {
                a(i10, bundle);
                return;
            }
        }
        p014b.a aVar = this.f26340s;
        if (aVar != null) {
            try {
                aVar.b1(i10, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.f26340s == null) {
                    this.f26340s = new BinderC0357b();
                }
                parcel.writeStrongBinder(this.f26340s.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void a(int i10, Bundle bundle) {
    }
}
