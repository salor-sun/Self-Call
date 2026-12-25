package S2;

import G1.AbstractC0879a;
import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.List;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f15890b = Log.isLoggable("MediaBrowserCompat", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f15891a;

    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f15892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference f15893b;

        a(g gVar) {
            this.f15892a = new WeakReference(gVar);
        }

        void a(Messenger messenger) {
            this.f15893b = new WeakReference(messenger);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference weakReference = this.f15893b;
            if (weakReference == null) {
                return;
            }
            Messenger messenger = (Messenger) weakReference.get();
            g gVar = (g) this.f15892a.get();
            if (messenger == null || gVar == null) {
                return;
            }
            Bundle data = message.getData();
            n.a(data);
            try {
                if (message.what == 3) {
                    Bundle bundle = data.getBundle("data_options");
                    n.a(bundle);
                    Bundle bundle2 = data.getBundle("data_notify_children_changed_options");
                    n.a(bundle2);
                    gVar.c(messenger, data.getString("data_media_item_id"), S2.d.b(data.getParcelableArrayList("data_media_item_list"), h.CREATOR), bundle, bundle2);
                    return;
                }
                Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
            } catch (BadParcelableException unused) {
                Log.e("MediaBrowserCompat", "Could not unparcel the data.");
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MediaBrowser.ConnectionCallback f15894a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        InterfaceC0227b f15895b;

        private class a extends MediaBrowser.ConnectionCallback {
            a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                InterfaceC0227b interfaceC0227b = b.this.f15895b;
                if (interfaceC0227b != null) {
                    interfaceC0227b.a();
                }
                b.this.a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                InterfaceC0227b interfaceC0227b = b.this.f15895b;
                if (interfaceC0227b != null) {
                    interfaceC0227b.d();
                }
                b.this.b();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                InterfaceC0227b interfaceC0227b = b.this.f15895b;
                if (interfaceC0227b != null) {
                    interfaceC0227b.g();
                }
                b.this.c();
            }
        }

        /* JADX INFO: renamed from: S2.e$b$b, reason: collision with other inner class name */
        interface InterfaceC0227b {
            void a();

            void d();

            void g();
        }

        public abstract void a();

        public abstract void b();

        public abstract void c();

        void d(InterfaceC0227b interfaceC0227b) {
            this.f15895b = interfaceC0227b;
        }
    }

    interface c {
        void b();

        n.j e();

        void f();
    }

    /* JADX INFO: renamed from: S2.e$e, reason: collision with other inner class name */
    static class C0228e extends d {
        C0228e(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            super(context, componentName, bVar, bundle);
        }
    }

    static class f extends C0228e {
        f(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            super(context, componentName, bVar, bundle);
        }
    }

    interface g {
        void c(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2);
    }

    public static class h implements Parcelable {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f15906q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final l f15907r;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i10) {
                return new h[i10];
            }
        }

        h(Parcel parcel) {
            this.f15906q = parcel.readInt();
            this.f15907r = l.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaItem{mFlags=" + this.f15906q + ", mDescription=" + this.f15907r + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f15906q);
            this.f15907r.writeToParcel(parcel, i10);
        }
    }

    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Messenger f15908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f15909b;

        public i(IBinder iBinder, Bundle bundle) {
            this.f15908a = new Messenger(iBinder);
            this.f15909b = bundle;
        }

        private void b(int i10, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 1;
            if (bundle != null) {
                messageObtain.setData(bundle);
            }
            messageObtain.replyTo = messenger;
            this.f15908a.send(messageObtain);
        }

        void a(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putInt("data_calling_pid", Process.myPid());
            bundle.putBundle("data_root_hints", this.f15909b);
            b(6, bundle, messenger);
        }

        void c(Messenger messenger) throws RemoteException {
            b(7, null, messenger);
        }
    }

    public e(Context context, ComponentName componentName, b bVar, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f15891a = new f(context, componentName, bVar, bundle);
        } else {
            this.f15891a = new C0228e(context, componentName, bVar, bundle);
        }
    }

    public void a() {
        Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
        this.f15891a.b();
    }

    public void b() {
        this.f15891a.f();
    }

    public n.j c() {
        return this.f15891a.e();
    }

    static class d implements c, g, b.InterfaceC0227b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f15897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final MediaBrowser f15898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final Bundle f15899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final a f15900d = new a(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final C2856a f15901e = new C2856a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f15902f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected i f15903g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected Messenger f15904h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private n.j f15905i;

        d(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            this.f15897a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f15899c = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bundle2.putInt("extra_calling_pid", Process.myPid());
            bVar.d(this);
            this.f15898b = new MediaBrowser(context, componentName, (MediaBrowser.ConnectionCallback) AbstractC0879a.e(bVar.f15894a), bundle2);
        }

        @Override // S2.e.b.InterfaceC0227b
        public void a() {
            try {
                Bundle extras = this.f15898b.getExtras();
                if (extras == null) {
                    return;
                }
                this.f15902f = extras.getInt("extra_service_version", 0);
                IBinder binder = extras.getBinder("extra_messenger");
                if (binder != null) {
                    i iVar = new i(binder, this.f15899c);
                    this.f15903g = iVar;
                    Messenger messenger = new Messenger(this.f15900d);
                    this.f15904h = messenger;
                    this.f15900d.a(messenger);
                    try {
                        iVar.a(this.f15897a, messenger);
                    } catch (RemoteException unused) {
                        Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                    }
                }
                S2.c cVarT = S2.c.a.t(extras.getBinder("extra_session_binder"));
                if (cVarT != null) {
                    this.f15905i = n.j.b(this.f15898b.getSessionToken(), cVarT);
                }
            } catch (IllegalStateException e10) {
                Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e10);
            }
        }

        @Override // S2.e.c
        public void b() {
            this.f15898b.connect();
        }

        @Override // S2.e.g
        public void c(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2) {
            if (this.f15904h != messenger) {
                return;
            }
            if (str != null) {
                android.support.v4.media.session.b.a(this.f15901e.get(str));
            }
            if (e.f15890b) {
                Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
            }
        }

        @Override // S2.e.c
        public n.j e() {
            if (this.f15905i == null) {
                this.f15905i = n.j.a(this.f15898b.getSessionToken());
            }
            return this.f15905i;
        }

        @Override // S2.e.c
        public void f() {
            Messenger messenger;
            i iVar = this.f15903g;
            if (iVar != null && (messenger = this.f15904h) != null) {
                try {
                    iVar.c(messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            this.f15898b.disconnect();
        }

        @Override // S2.e.b.InterfaceC0227b
        public void g() {
            this.f15903g = null;
            this.f15904h = null;
            this.f15905i = null;
            this.f15900d.a(null);
        }

        @Override // S2.e.b.InterfaceC0227b
        public void d() {
        }
    }
}
