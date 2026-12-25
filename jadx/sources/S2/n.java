package S2;

import G1.AbstractC0879a;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.Rating;
import android.media.VolumeProvider;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f16044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final S2.j f16045b;

    class a extends b {
        a() {
        }
    }

    interface c {
        void a();

        boolean b();

        v c();

        void d(int i10);

        j e();

        void f(m mVar);

        void g(String str, Bundle bundle);

        void h(CharSequence charSequence);

        void i(int i10);

        void j(int i10);

        void k(q.b bVar);

        void l(List list);

        void m(x xVar);

        String n();

        void o(PendingIntent pendingIntent);

        void p(int i10);

        b q();

        void r(b bVar, Handler handler);

        void s(int i10);

        void setExtras(Bundle bundle);

        void t(PendingIntent pendingIntent);

        void u(v vVar);

        void v(boolean z10);

        Object w();

        q.b x();
    }

    static class e extends d {
        e(Context context, String str, Bundle bundle) {
            super(context, str, bundle);
        }

        @Override // S2.n.c
        public void i(int i10) {
            this.f16054a.setRatingType(i10);
        }
    }

    static class g extends f {
        g(Context context, String str, Bundle bundle) {
            super(context, str, bundle);
        }

        @Override // S2.n.d
        public MediaSession y(Context context, String str, Bundle bundle) {
            return p.a(context, str, bundle);
        }
    }

    public static final class h implements Parcelable {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final l f16071q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final long f16072r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private MediaSession.QueueItem f16073s;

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

        public h(l lVar, long j10) {
            this(null, lVar, j10);
        }

        public static h a(MediaSession.QueueItem queueItem) {
            return new h(queueItem, l.a(queueItem.getDescription()), queueItem.getQueueId());
        }

        public static List b(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(a((MediaSession.QueueItem) it.next()));
            }
            return arrayList;
        }

        public l c() {
            return this.f16071q;
        }

        public long d() {
            return this.f16072r;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public MediaSession.QueueItem e() {
            MediaSession.QueueItem queueItem = this.f16073s;
            if (queueItem != null) {
                return queueItem;
            }
            MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(this.f16071q.f(), this.f16072r);
            this.f16073s = queueItem2;
            return queueItem2;
        }

        public String toString() {
            return "MediaSession.QueueItem { Description=" + this.f16071q + ", Id=" + this.f16072r + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f16071q.writeToParcel(parcel, i10);
            parcel.writeLong(this.f16072r);
        }

        private h(MediaSession.QueueItem queueItem, l lVar, long j10) {
            if (j10 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f16071q = lVar;
            this.f16072r = j10;
            this.f16073s = queueItem;
        }

        h(Parcel parcel) {
            this.f16071q = l.CREATOR.createFromParcel(parcel);
            this.f16072r = parcel.readLong();
        }
    }

    static final class i implements Parcelable {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        ResultReceiver f16074q;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        i(Parcel parcel) {
            this.f16074q = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f16074q.writeToParcel(parcel, i10);
        }
    }

    public static final class j implements Parcelable {
        public static final Parcelable.Creator<j> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f16075q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final MediaSession.Token f16076r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private S2.c f16077s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private p032c3.b f16078t;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public j createFromParcel(Parcel parcel) {
                return new j((MediaSession.Token) AbstractC0879a.e((MediaSession.Token) parcel.readParcelable(null)));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public j[] newArray(int i10) {
                return new j[i10];
            }
        }

        j(MediaSession.Token token) {
            this(token, null);
        }

        public static j a(MediaSession.Token token) {
            return b(token, null);
        }

        static j b(MediaSession.Token token, S2.c cVar) {
            return new j(token, cVar);
        }

        S2.c c() {
            S2.c cVar;
            synchronized (this.f16075q) {
                cVar = this.f16077s;
            }
            return cVar;
        }

        public p032c3.b d() {
            p032c3.b bVar;
            synchronized (this.f16075q) {
                bVar = this.f16078t;
            }
            return bVar;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public MediaSession.Token e() {
            return this.f16076r;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof j) {
                return this.f16076r.equals(((j) obj).f16076r);
            }
            return false;
        }

        void f(S2.c cVar) {
            synchronized (this.f16075q) {
                this.f16077s = cVar;
            }
        }

        public void g(p032c3.b bVar) {
            synchronized (this.f16075q) {
                this.f16078t = bVar;
            }
        }

        public int hashCode() {
            return this.f16076r.hashCode();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f16076r, i10);
        }

        j(MediaSession.Token token, S2.c cVar) {
            this(token, cVar, null);
        }

        j(MediaSession.Token token, S2.c cVar, p032c3.b bVar) {
            this.f16075q = new Object();
            this.f16076r = token;
            this.f16077s = cVar;
            this.f16078t = bVar;
        }
    }

    public n(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null && (componentName = S2.i.a(context)) == null) {
            Log.i("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            this.f16044a = new g(context, str, bundle);
        } else if (i10 >= 28) {
            this.f16044a = new f(context, str, bundle);
        } else {
            this.f16044a = new e(context, str, bundle);
        }
        Looper looperMyLooper = Looper.myLooper();
        k(new a(), new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper));
        this.f16044a.t(pendingIntent);
        this.f16045b = new S2.j(context, this);
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) AbstractC0879a.e(n.class.getClassLoader()));
        }
    }

    static v f(v vVar, m mVar) {
        long j10;
        if (vVar == null) {
            return vVar;
        }
        long jE = -1;
        if (vVar.m() == -1) {
            return vVar;
        }
        if (vVar.s() != 3 && vVar.s() != 4 && vVar.s() != 5) {
            return vVar;
        }
        long j11 = vVar.j();
        if (j11 <= 0) {
            return vVar;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jK = ((long) (vVar.k() * (jElapsedRealtime - j11))) + vVar.m();
        if (mVar != null && mVar.a("android.media.metadata.DURATION")) {
            jE = mVar.e("android.media.metadata.DURATION");
        }
        if (jE < 0 || jK <= jE) {
            j10 = jK < 0 ? 0L : jK;
        } else {
            j10 = jE;
        }
        return new v.c(vVar).h(vVar.s(), j10, vVar.k(), jElapsedRealtime).b();
    }

    public static Bundle y(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public S2.j b() {
        return this.f16045b;
    }

    public final q.b c() {
        return this.f16044a.x();
    }

    public Object d() {
        return this.f16044a.w();
    }

    public j e() {
        return this.f16044a.e();
    }

    public boolean g() {
        return this.f16044a.b();
    }

    public void h() {
        this.f16044a.a();
    }

    public void i(String str, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("event cannot be null or empty");
        }
        this.f16044a.g(str, bundle);
    }

    public void j(boolean z10) {
        this.f16044a.v(z10);
    }

    public void k(b bVar, Handler handler) {
        this.f16044a.r(bVar, handler);
    }

    public void l(Bundle bundle) {
        this.f16044a.setExtras(bundle);
    }

    public void m(int i10) {
        this.f16044a.d(i10);
    }

    public void n(PendingIntent pendingIntent) {
        this.f16044a.t(pendingIntent);
    }

    public void o(m mVar) {
        this.f16044a.f(mVar);
    }

    public void p(v vVar) {
        this.f16044a.u(vVar);
    }

    public void q(int i10) {
        this.f16044a.p(i10);
    }

    public void r(x xVar) {
        this.f16044a.m(xVar);
    }

    public void s(List list) {
        if (list != null) {
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if (hashSet.contains(Long.valueOf(hVar.d()))) {
                    Log.e("MediaSessionCompat", "Found duplicate queue id: " + hVar.d(), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(hVar.d()));
            }
        }
        this.f16044a.l(list);
    }

    public void t(CharSequence charSequence) {
        this.f16044a.h(charSequence);
    }

    public void u(int i10) {
        this.f16044a.i(i10);
    }

    public void v(int i10) {
        this.f16044a.j(i10);
    }

    public void w(PendingIntent pendingIntent) {
        this.f16044a.o(pendingIntent);
    }

    public void x(int i10) {
        this.f16044a.s(i10);
    }

    public static abstract class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f16049c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        a f16051e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f16047a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final MediaSession.Callback f16048b = new C0233b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        WeakReference f16050d = new WeakReference(null);

        private class a extends Handler {
            a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                c cVar;
                b bVar;
                a aVar;
                if (message.what == 1) {
                    synchronized (b.this.f16047a) {
                        cVar = (c) b.this.f16050d.get();
                        bVar = b.this;
                        aVar = bVar.f16051e;
                    }
                    if (cVar == null || bVar != cVar.q() || aVar == null) {
                        return;
                    }
                    cVar.k((q.b) message.obj);
                    b.this.a(cVar, aVar);
                    cVar.k(null);
                }
            }
        }

        /* JADX INFO: renamed from: S2.n$b$b, reason: collision with other inner class name */
        private class C0233b extends MediaSession.Callback {
            C0233b() {
            }

            private void a(c cVar) {
                cVar.k(null);
            }

            private d b() {
                d dVar;
                synchronized (b.this.f16047a) {
                    dVar = (d) b.this.f16050d.get();
                }
                if (dVar == null || b.this != dVar.q()) {
                    return null;
                }
                return dVar;
            }

            private void c(c cVar) {
                if (Build.VERSION.SDK_INT >= 28) {
                    return;
                }
                String strN = cVar.n();
                if (TextUtils.isEmpty(strN)) {
                    strN = "android.media.session.MediaController";
                }
                cVar.k(new q.b(strN, -1, -1));
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                n.a(bundle);
                c(dVarB);
                try {
                    h hVar = null;
                    IBinder iBinderAsBinder = null;
                    hVar = null;
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        if (resultReceiver != null) {
                            Bundle bundle2 = new Bundle();
                            j jVarE = dVarB.e();
                            S2.c cVarC = jVarE.c();
                            if (cVarC != null) {
                                iBinderAsBinder = cVarC.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", iBinderAsBinder);
                            p032c3.a.c(bundle2, "android.support.v4.media.session.SESSION_TOKEN2", jVarE.d());
                            resultReceiver.send(0, bundle2);
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        if (bundle != null) {
                            b.this.b((l) S2.d.a(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), l.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        if (bundle != null) {
                            b.this.c((l) S2.d.a(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), l.CREATOR), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        if (bundle != null) {
                            b.this.q((l) S2.d.a(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), l.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        List list = dVarB.f16062i;
                        if (list != null && bundle != null) {
                            int i10 = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                            if (i10 >= 0 && i10 < list.size()) {
                                hVar = (h) list.get(i10);
                            }
                            if (hVar != null) {
                                b.this.q(hVar.c());
                            }
                        }
                    } else {
                        b.this.d(str, bundle, resultReceiver);
                    }
                } catch (BadParcelableException unused) {
                    Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                }
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCustomAction(String str, Bundle bundle) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                n.a(bundle);
                c(dVarB);
                try {
                    if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                        if (bundle != null) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            n.a(bundle2);
                            b.this.l(uri, bundle2);
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                        b.this.m();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                        if (bundle != null) {
                            String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                            Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            n.a(bundle3);
                            b.this.n(string, bundle3);
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                        if (bundle != null) {
                            String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                            Bundle bundle4 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            n.a(bundle4);
                            b.this.o(string2, bundle4);
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                        if (bundle != null) {
                            Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            Bundle bundle5 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            n.a(bundle5);
                            b.this.p(uri2, bundle5);
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                        if (bundle != null) {
                            b.this.t(bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED"));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                        if (bundle != null) {
                            b.this.x(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                        if (bundle != null) {
                            b.this.y(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                        if (bundle != null) {
                            w wVar = (w) S2.d.a(bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), w.CREATOR);
                            Bundle bundle6 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            n.a(bundle6);
                            b.this.w(wVar, bundle6);
                        }
                    } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                        b.this.e(str, bundle);
                    } else if (bundle != null) {
                        b.this.u(bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                    }
                } catch (BadParcelableException unused) {
                    Log.e("MediaSessionCompat", "Could not unparcel the data.");
                }
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onFastForward() {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.f();
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public boolean onMediaButtonEvent(Intent intent) {
                d dVarB = b();
                if (dVarB == null) {
                    return false;
                }
                c(dVarB);
                boolean zG = b.this.g(intent);
                a(dVarB);
                return zG || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPause() {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.h();
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlay() {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.i();
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromMediaId(String str, Bundle bundle) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                n.a(bundle);
                c(dVarB);
                b.this.j(str, bundle);
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromSearch(String str, Bundle bundle) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                n.a(bundle);
                c(dVarB);
                b.this.k(str, bundle);
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromUri(Uri uri, Bundle bundle) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                n.a(bundle);
                c(dVarB);
                b.this.l(uri, bundle);
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepare() {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.m();
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromMediaId(String str, Bundle bundle) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                n.a(bundle);
                c(dVarB);
                b.this.n(str, bundle);
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromSearch(String str, Bundle bundle) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                n.a(bundle);
                c(dVarB);
                b.this.o(str, bundle);
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromUri(Uri uri, Bundle bundle) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                n.a(bundle);
                c(dVarB);
                b.this.p(uri, bundle);
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onRewind() {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.r();
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSeekTo(long j10) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.s(j10);
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSetPlaybackSpeed(float f10) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.u(f10);
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSetRating(Rating rating) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.v(w.a(rating));
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToNext() {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.z();
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToPrevious() {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.A();
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToQueueItem(long j10) {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.B(j10);
                a(dVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onStop() {
                d dVarB = b();
                if (dVarB == null) {
                    return;
                }
                c(dVarB);
                b.this.C();
                a(dVarB);
            }
        }

        void D(c cVar, Handler handler) {
            synchronized (this.f16047a) {
                try {
                    this.f16050d = new WeakReference(cVar);
                    a aVar = this.f16051e;
                    a aVar2 = null;
                    if (aVar != null) {
                        aVar.removeCallbacksAndMessages(null);
                    }
                    if (handler != null) {
                        aVar2 = new a(handler.getLooper());
                    }
                    this.f16051e = aVar2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void a(c cVar, Handler handler) {
            if (this.f16049c) {
                this.f16049c = false;
                handler.removeMessages(1);
                v vVarC = cVar.c();
                long jB = vVarC == null ? 0L : vVarC.b();
                boolean z10 = vVarC != null && vVarC.s() == 3;
                boolean z11 = (516 & jB) != 0;
                boolean z12 = (jB & 514) != 0;
                if (z10 && z12) {
                    h();
                } else {
                    if (z10 || !z11) {
                        return;
                    }
                    i();
                }
            }
        }

        public boolean g(Intent intent) {
            c cVar;
            a aVar;
            KeyEvent keyEvent;
            if (Build.VERSION.SDK_INT >= 27) {
                return false;
            }
            synchronized (this.f16047a) {
                cVar = (c) this.f16050d.get();
                aVar = this.f16051e;
            }
            if (cVar == null || aVar == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                return false;
            }
            q.b bVarX = cVar.x();
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 79 && keyCode != 85) {
                a(cVar, aVar);
                return false;
            }
            if (keyEvent.getRepeatCount() != 0) {
                a(cVar, aVar);
            } else if (this.f16049c) {
                aVar.removeMessages(1);
                this.f16049c = false;
                v vVarC = cVar.c();
                if (((vVarC == null ? 0L : vVarC.b()) & 32) != 0) {
                    z();
                }
            } else {
                this.f16049c = true;
                aVar.sendMessageDelayed(aVar.obtainMessage(1, bVarX), ViewConfiguration.getDoubleTapTimeout());
            }
            return true;
        }

        public void A() {
        }

        public void C() {
        }

        public void f() {
        }

        public void h() {
        }

        public void i() {
        }

        public void m() {
        }

        public void r() {
        }

        public void z() {
        }

        public void B(long j10) {
        }

        public void b(l lVar) {
        }

        public void q(l lVar) {
        }

        public void s(long j10) {
        }

        public void t(boolean z10) {
        }

        public void u(float f10) {
        }

        public void v(w wVar) {
        }

        public void x(int i10) {
        }

        public void y(int i10) {
        }

        public void c(l lVar, int i10) {
        }

        public void e(String str, Bundle bundle) {
        }

        public void j(String str, Bundle bundle) {
        }

        public void k(String str, Bundle bundle) {
        }

        public void l(Uri uri, Bundle bundle) {
        }

        public void n(String str, Bundle bundle) {
        }

        public void o(String str, Bundle bundle) {
        }

        public void p(Uri uri, Bundle bundle) {
        }

        public void w(w wVar, Bundle bundle) {
        }

        public void d(String str, Bundle bundle, ResultReceiver resultReceiver) {
        }
    }

    static class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MediaSession f16054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a f16055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final j f16056c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f16058e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        v f16061h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        List f16062i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        m f16063j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f16064k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f16065l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f16066m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f16067n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        b f16068o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        q.b f16069p;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Object f16057d = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f16059f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final RemoteCallbackList f16060g = new RemoteCallbackList();

        d(Context context, String str, Bundle bundle) {
            MediaSession mediaSessionY = y(context, str, bundle);
            this.f16054a = mediaSessionY;
            a aVar = new a(this);
            this.f16055b = aVar;
            this.f16056c = new j(mediaSessionY.getSessionToken(), aVar);
            this.f16058e = bundle;
            d(3);
        }

        @Override // S2.n.c
        public void a() {
            this.f16059f = true;
            this.f16060g.kill();
            if (Build.VERSION.SDK_INT == 27) {
                try {
                    Field declaredField = this.f16054a.getClass().getDeclaredField("mCallback");
                    declaredField.setAccessible(true);
                    Handler handler = (Handler) declaredField.get(this.f16054a);
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                } catch (Exception e10) {
                    Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e10);
                }
            }
            this.f16054a.setCallback(null);
            this.f16055b.z();
            this.f16054a.release();
        }

        @Override // S2.n.c
        public boolean b() {
            return this.f16054a.isActive();
        }

        @Override // S2.n.c
        public v c() {
            return this.f16061h;
        }

        @Override // S2.n.c
        public void d(int i10) {
            this.f16054a.setFlags(i10 | 3);
        }

        @Override // S2.n.c
        public j e() {
            return this.f16056c;
        }

        @Override // S2.n.c
        public void f(m mVar) {
            this.f16063j = mVar;
            this.f16054a.setMetadata(mVar == null ? null : mVar.f());
        }

        @Override // S2.n.c
        public void g(String str, Bundle bundle) {
            this.f16054a.sendSessionEvent(str, bundle);
        }

        @Override // S2.n.c
        public void h(CharSequence charSequence) {
            this.f16054a.setQueueTitle(charSequence);
        }

        @Override // S2.n.c
        public void j(int i10) {
            if (this.f16066m != i10) {
                this.f16066m = i10;
                synchronized (this.f16057d) {
                    for (int iBeginBroadcast = this.f16060g.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                        try {
                            ((S2.b) this.f16060g.getBroadcastItem(iBeginBroadcast)).w(i10);
                        } catch (RemoteException | SecurityException e10) {
                            Log.e("MediaSessionCompat", "Dead object in setRepeatMode.", e10);
                        }
                    }
                    this.f16060g.finishBroadcast();
                }
            }
        }

        @Override // S2.n.c
        public void k(q.b bVar) {
            synchronized (this.f16057d) {
                this.f16069p = bVar;
            }
        }

        @Override // S2.n.c
        public void l(List list) {
            this.f16062i = list;
            if (list == null) {
                this.f16054a.setQueue(null);
                return;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h) it.next()).e());
            }
            this.f16054a.setQueue(arrayList);
        }

        @Override // S2.n.c
        public void m(x xVar) {
            this.f16054a.setPlaybackToRemote((VolumeProvider) xVar.a());
        }

        @Override // S2.n.c
        public String n() {
            try {
                return (String) this.f16054a.getClass().getMethod("getCallingPackage", null).invoke(this.f16054a, null);
            } catch (Exception e10) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e10);
                return null;
            }
        }

        @Override // S2.n.c
        public void o(PendingIntent pendingIntent) {
            this.f16054a.setSessionActivity(pendingIntent);
        }

        @Override // S2.n.c
        public void p(int i10) {
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i10);
            this.f16054a.setPlaybackToLocal(builder.build());
        }

        @Override // S2.n.c
        public b q() {
            b bVar;
            synchronized (this.f16057d) {
                bVar = this.f16068o;
            }
            return bVar;
        }

        @Override // S2.n.c
        public void r(b bVar, Handler handler) {
            synchronized (this.f16057d) {
                try {
                    this.f16068o = bVar;
                    this.f16054a.setCallback(bVar == null ? null : bVar.f16048b, handler);
                    if (bVar != null) {
                        bVar.D(this, handler);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // S2.n.c
        public void s(int i10) {
            if (this.f16067n != i10) {
                this.f16067n = i10;
                synchronized (this.f16057d) {
                    for (int iBeginBroadcast = this.f16060g.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                        try {
                            ((S2.b) this.f16060g.getBroadcastItem(iBeginBroadcast)).H0(i10);
                        } catch (RemoteException | SecurityException e10) {
                            Log.e("MediaSessionCompat", "Dead object in setShuffleMode.", e10);
                        }
                    }
                    this.f16060g.finishBroadcast();
                }
            }
        }

        @Override // S2.n.c
        public void setExtras(Bundle bundle) {
            this.f16054a.setExtras(bundle);
        }

        @Override // S2.n.c
        public void t(PendingIntent pendingIntent) {
            this.f16054a.setMediaButtonReceiver(pendingIntent);
        }

        @Override // S2.n.c
        public void u(v vVar) {
            this.f16061h = vVar;
            synchronized (this.f16057d) {
                for (int iBeginBroadcast = this.f16060g.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((S2.b) this.f16060g.getBroadcastItem(iBeginBroadcast)).S(vVar);
                    } catch (RemoteException | SecurityException e10) {
                        Log.e("MediaSessionCompat", "Dead object in setPlaybackState.", e10);
                    }
                }
                this.f16060g.finishBroadcast();
            }
            this.f16054a.setPlaybackState(vVar.l());
        }

        @Override // S2.n.c
        public void v(boolean z10) {
            this.f16054a.setActive(z10);
        }

        @Override // S2.n.c
        public Object w() {
            return this.f16054a;
        }

        @Override // S2.n.c
        public q.b x() {
            q.b bVar;
            synchronized (this.f16057d) {
                bVar = this.f16069p;
            }
            return bVar;
        }

        public MediaSession y(Context context, String str, Bundle bundle) {
            return new MediaSession(context, str);
        }

        private static class a extends S2.c.a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final WeakReference f16070b;

            a(d dVar) {
                this.f16070b = new WeakReference(dVar);
            }

            @Override // S2.c
            public List A() {
                return null;
            }

            @Override // S2.c
            public void D(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // S2.c
            public boolean F() {
                return false;
            }

            @Override // S2.c
            public void F0(int i10) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void H(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void M(S2.b bVar) {
                d dVar = (d) this.f16070b.get();
                if (dVar == null || bVar == null) {
                    return;
                }
                dVar.f16060g.unregister(bVar);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (dVar.f16057d) {
                }
            }

            @Override // S2.c
            public PendingIntent N() {
                throw new AssertionError();
            }

            @Override // S2.c
            public void N0(long j10) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void N1(int i10, int i11, String str) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void P1(boolean z10) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void Q(w wVar, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void V0(S2.b bVar) {
                d dVar = (d) this.f16070b.get();
                if (dVar == null || bVar == null) {
                    return;
                }
                dVar.f16060g.register(bVar, new q.b("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
                synchronized (dVar.f16057d) {
                }
            }

            @Override // S2.c
            public void X(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // S2.c
            public Bundle Y() {
                d dVar = (d) this.f16070b.get();
                if (dVar == null || dVar.f16058e == null) {
                    return null;
                }
                return new Bundle(dVar.f16058e);
            }

            @Override // S2.c
            public void Z(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void Z0(w wVar) {
                throw new AssertionError();
            }

            @Override // S2.c
            public String a() {
                throw new AssertionError();
            }

            @Override // S2.c
            public long b() {
                throw new AssertionError();
            }

            @Override // S2.c
            public void b0(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // S2.c
            public v c() {
                d dVar = (d) this.f16070b.get();
                if (dVar != null) {
                    return n.f(dVar.f16061h, dVar.f16063j);
                }
                return null;
            }

            @Override // S2.c
            public void d0(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void e1(int i10, int i11, String str) {
                throw new AssertionError();
            }

            @Override // S2.c
            public u f2() {
                throw new AssertionError();
            }

            @Override // S2.c
            public void g() {
                throw new AssertionError();
            }

            @Override // S2.c
            public void g0(l lVar) {
                throw new AssertionError();
            }

            @Override // S2.c
            public Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // S2.c
            public m getMetadata() {
                throw new AssertionError();
            }

            @Override // S2.c
            public void h(float f10) {
                throw new AssertionError();
            }

            @Override // S2.c
            public boolean h1() {
                throw new AssertionError();
            }

            @Override // S2.c
            public void i() {
                throw new AssertionError();
            }

            @Override // S2.c
            public void j(int i10) {
                throw new AssertionError();
            }

            @Override // S2.c
            public int k() {
                d dVar = (d) this.f16070b.get();
                if (dVar != null) {
                    return dVar.f16066m;
                }
                return -1;
            }

            @Override // S2.c
            public void k1(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void l(long j10) {
                throw new AssertionError();
            }

            @Override // S2.c
            public int m() {
                d dVar = (d) this.f16070b.get();
                if (dVar != null) {
                    return dVar.f16064k;
                }
                return 0;
            }

            @Override // S2.c
            public void n(l lVar) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void next() {
                throw new AssertionError();
            }

            @Override // S2.c
            public String o() {
                throw new AssertionError();
            }

            @Override // S2.c
            public int p() {
                d dVar = (d) this.f16070b.get();
                if (dVar != null) {
                    return dVar.f16067n;
                }
                return -1;
            }

            @Override // S2.c
            public void p1(String str, Bundle bundle, i iVar) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void pause() {
                throw new AssertionError();
            }

            @Override // S2.c
            public void previous() {
                throw new AssertionError();
            }

            @Override // S2.c
            public boolean q() {
                d dVar = (d) this.f16070b.get();
                return dVar != null && dVar.f16065l;
            }

            @Override // S2.c
            public boolean q0(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void r() {
                throw new AssertionError();
            }

            @Override // S2.c
            public void r0(l lVar, int i10) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void s(int i10) {
                throw new AssertionError();
            }

            @Override // S2.c
            public void stop() {
                throw new AssertionError();
            }

            @Override // S2.c
            public void t1() {
                throw new AssertionError();
            }

            @Override // S2.c
            public CharSequence v() {
                throw new AssertionError();
            }

            public void z() {
                this.f16070b.clear();
            }

            @Override // S2.c
            public void O0(boolean z10) {
            }
        }
    }

    static class f extends e {
        f(Context context, String str, Bundle bundle) {
            super(context, str, bundle);
        }

        @Override // S2.n.d, S2.n.c
        public final q.b x() {
            return new q.b(this.f16054a.getCurrentControllerInfo());
        }

        @Override // S2.n.d, S2.n.c
        public void k(q.b bVar) {
        }
    }
}
