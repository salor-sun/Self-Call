package S2;

import G1.AbstractC0879a;
import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f16000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n.j f16001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f16002c;

    interface b {
        List A();

        String a();

        long b();

        v c();

        e d();

        void e(String str, Bundle bundle, ResultReceiver resultReceiver);

        f f();

        void g(a aVar);

        Bundle getExtras();

        m getMetadata();

        void h(a aVar, Handler handler);

        void i(int i10, int i11);

        boolean j(KeyEvent keyEvent);

        int k();

        void l(int i10, int i11);

        int m();

        void n(l lVar);

        boolean o();

        int p();

        boolean q();

        void r(l lVar, int i10);

        Object s();

        CharSequence v();
    }

    static class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final MediaController f16010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f16011b = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f16012c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final HashMap f16013d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final n.j f16014e;

        private static class a extends ResultReceiver {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final WeakReference f16015q;

            a(c cVar) {
                super(null);
                this.f16015q = new WeakReference(cVar);
            }

            @Override // android.os.ResultReceiver
            protected void onReceiveResult(int i10, Bundle bundle) {
                c cVar = (c) this.f16015q.get();
                if (cVar == null || bundle == null) {
                    return;
                }
                synchronized (cVar.f16011b) {
                    cVar.f16014e.f(S2.c.a.t(bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER")));
                    cVar.f16014e.g(p032c3.a.b(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                    cVar.t();
                }
            }
        }

        private static class b extends a.c {
            b(a aVar) {
                super(aVar);
            }

            @Override // S2.b
            public void A0() {
                throw new AssertionError();
            }

            @Override // S2.b
            public void M1(CharSequence charSequence) {
                throw new AssertionError();
            }

            @Override // S2.b
            public void R1(u uVar) {
                throw new AssertionError();
            }

            @Override // S2.b
            public void T(List list) {
                throw new AssertionError();
            }

            @Override // S2.b
            public void W0(m mVar) {
                throw new AssertionError();
            }

            @Override // S2.b
            public void n1(Bundle bundle) {
                throw new AssertionError();
            }
        }

        c(Context context, n.j jVar) {
            this.f16014e = jVar;
            this.f16010a = new MediaController(context, jVar.e());
            if (jVar.c() == null) {
                u();
            }
        }

        private void u() {
            e("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new a(this));
        }

        @Override // S2.j.b
        public List A() {
            List<MediaSession.QueueItem> queue = this.f16010a.getQueue();
            if (queue != null) {
                return n.h.b(queue);
            }
            return null;
        }

        @Override // S2.j.b
        public String a() {
            return this.f16010a.getPackageName();
        }

        @Override // S2.j.b
        public long b() {
            return this.f16010a.getFlags();
        }

        @Override // S2.j.b
        public v c() {
            S2.c cVarC = this.f16014e.c();
            if (cVarC != null) {
                try {
                    return cVarC.c();
                } catch (RemoteException | SecurityException e10) {
                    Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e10);
                }
            }
            PlaybackState playbackState = this.f16010a.getPlaybackState();
            if (playbackState != null) {
                return v.a(playbackState);
            }
            return null;
        }

        @Override // S2.j.b
        public e d() {
            MediaController.PlaybackInfo playbackInfo = this.f16010a.getPlaybackInfo();
            if (playbackInfo != null) {
                return new e(playbackInfo.getPlaybackType(), S2.a.f(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume());
            }
            return null;
        }

        @Override // S2.j.b
        public void e(String str, Bundle bundle, ResultReceiver resultReceiver) {
            this.f16010a.sendCommand(str, bundle, resultReceiver);
        }

        @Override // S2.j.b
        public f f() {
            MediaController.TransportControls transportControls = this.f16010a.getTransportControls();
            return Build.VERSION.SDK_INT >= 29 ? new C0232j(transportControls) : new i(transportControls);
        }

        @Override // S2.j.b
        public final void g(a aVar) {
            this.f16010a.unregisterCallback((MediaController.Callback) AbstractC0879a.e(aVar.f16003a));
            synchronized (this.f16011b) {
                S2.c cVarC = this.f16014e.c();
                if (cVarC != null) {
                    try {
                        b bVar = (b) this.f16013d.remove(aVar);
                        if (bVar != null) {
                            aVar.f16005c = null;
                            cVarC.M(bVar);
                        }
                    } catch (RemoteException | SecurityException e10) {
                        Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", e10);
                    }
                } else {
                    this.f16012c.remove(aVar);
                }
            }
        }

        @Override // S2.j.b
        public Bundle getExtras() {
            return this.f16010a.getExtras();
        }

        @Override // S2.j.b
        public m getMetadata() {
            MediaMetadata metadata = this.f16010a.getMetadata();
            if (metadata != null) {
                return m.b(metadata);
            }
            return null;
        }

        @Override // S2.j.b
        public final void h(a aVar, Handler handler) {
            this.f16010a.registerCallback((MediaController.Callback) AbstractC0879a.e(aVar.f16003a), handler);
            synchronized (this.f16011b) {
                S2.c cVarC = this.f16014e.c();
                if (cVarC != null) {
                    b bVar = new b(aVar);
                    this.f16013d.put(aVar, bVar);
                    aVar.f16005c = bVar;
                    try {
                        cVarC.V0(bVar);
                        aVar.m(13, null, null);
                    } catch (RemoteException | SecurityException e10) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e10);
                    }
                } else {
                    aVar.f16005c = null;
                    this.f16012c.add(aVar);
                }
            }
        }

        @Override // S2.j.b
        public void i(int i10, int i11) {
            this.f16010a.adjustVolume(i10, i11);
        }

        @Override // S2.j.b
        public boolean j(KeyEvent keyEvent) {
            return this.f16010a.dispatchMediaButtonEvent(keyEvent);
        }

        @Override // S2.j.b
        public int k() {
            S2.c cVarC = this.f16014e.c();
            if (cVarC == null) {
                return -1;
            }
            try {
                return cVarC.k();
            } catch (RemoteException | SecurityException e10) {
                Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", e10);
                return -1;
            }
        }

        @Override // S2.j.b
        public void l(int i10, int i11) {
            this.f16010a.setVolumeTo(i10, i11);
        }

        @Override // S2.j.b
        public int m() {
            return this.f16010a.getRatingType();
        }

        @Override // S2.j.b
        public void n(l lVar) {
            if ((b() & 4) == 0) {
                throw new UnsupportedOperationException("This session doesn't support queue management operations");
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", S2.d.a(lVar, MediaDescriptionCompat.CREATOR));
            e("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM", bundle, null);
        }

        @Override // S2.j.b
        public boolean o() {
            return this.f16014e.c() != null;
        }

        @Override // S2.j.b
        public int p() {
            S2.c cVarC = this.f16014e.c();
            if (cVarC == null) {
                return -1;
            }
            try {
                return cVarC.p();
            } catch (RemoteException | SecurityException e10) {
                Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", e10);
                return -1;
            }
        }

        @Override // S2.j.b
        public boolean q() {
            S2.c cVarC = this.f16014e.c();
            if (cVarC == null) {
                return false;
            }
            try {
                return cVarC.q();
            } catch (RemoteException | SecurityException e10) {
                Log.e("MediaControllerCompat", "Dead object in isCaptioningEnabled.", e10);
                return false;
            }
        }

        @Override // S2.j.b
        public void r(l lVar, int i10) {
            if ((b() & 4) == 0) {
                throw new UnsupportedOperationException("This session doesn't support queue management operations");
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", S2.d.a(lVar, MediaDescriptionCompat.CREATOR));
            bundle.putInt("android.support.v4.media.session.command.ARGUMENT_INDEX", i10);
            e("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT", bundle, null);
        }

        @Override // S2.j.b
        public Object s() {
            return this.f16010a;
        }

        void t() {
            S2.c cVarC = this.f16014e.c();
            if (cVarC == null) {
                return;
            }
            for (a aVar : this.f16012c) {
                b bVar = new b(aVar);
                this.f16013d.put(aVar, bVar);
                aVar.f16005c = bVar;
                try {
                    cVarC.V0(bVar);
                    aVar.m(13, null, null);
                } catch (RemoteException | SecurityException e10) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e10);
                }
            }
            this.f16012c.clear();
        }

        @Override // S2.j.b
        public CharSequence v() {
            return this.f16010a.getQueueTitle();
        }
    }

    static class d extends c {
        d(Context context, n.j jVar) {
            super(context, jVar);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f16016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final S2.a f16017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16018c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f16019d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f16020e;

        e(int i10, S2.a aVar, int i11, int i12, int i13) {
            this.f16016a = i10;
            this.f16017b = aVar;
            this.f16018c = i11;
            this.f16019d = i12;
            this.f16020e = i13;
        }

        public S2.a a() {
            return this.f16017b;
        }

        public int b() {
            return this.f16020e;
        }

        public int c() {
            return this.f16019d;
        }

        public int d() {
            return this.f16016a;
        }

        public int e() {
            return this.f16018c;
        }
    }

    public static abstract class f {
        f() {
        }

        public abstract void a();

        public abstract void b();

        public abstract void c();

        public abstract void d(String str, Bundle bundle);

        public abstract void e(String str, Bundle bundle);

        public abstract void f(Uri uri, Bundle bundle);

        public abstract void g();

        public abstract void h(String str, Bundle bundle);

        public abstract void i(String str, Bundle bundle);

        public abstract void j(Uri uri, Bundle bundle);

        public abstract void k();

        public abstract void l(long j10);

        public abstract void m(String str, Bundle bundle);

        public abstract void n(float f10);

        public abstract void o(int i10);

        public abstract void p(int i10);

        public abstract void q();

        public abstract void r();

        public abstract void s(long j10);

        public abstract void t();
    }

    static class g extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final MediaController.TransportControls f16021a;

        g(MediaController.TransportControls transportControls) {
            this.f16021a = transportControls;
        }

        @Override // S2.j.f
        public void a() {
            this.f16021a.fastForward();
        }

        @Override // S2.j.f
        public void b() {
            this.f16021a.pause();
        }

        @Override // S2.j.f
        public void c() {
            this.f16021a.play();
        }

        @Override // S2.j.f
        public void d(String str, Bundle bundle) {
            this.f16021a.playFromMediaId(str, bundle);
        }

        @Override // S2.j.f
        public void e(String str, Bundle bundle) {
            this.f16021a.playFromSearch(str, bundle);
        }

        @Override // S2.j.f
        public void k() {
            this.f16021a.rewind();
        }

        @Override // S2.j.f
        public void l(long j10) {
            this.f16021a.seekTo(j10);
        }

        @Override // S2.j.f
        public void m(String str, Bundle bundle) {
            j.x(str, bundle);
            this.f16021a.sendCustomAction(str, bundle);
        }

        @Override // S2.j.f
        public void n(float f10) {
            if (f10 == 0.0f) {
                throw new IllegalArgumentException("speed must not be zero");
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", f10);
            m("android.support.v4.media.session.action.SET_PLAYBACK_SPEED", bundle);
        }

        @Override // S2.j.f
        public void o(int i10) {
            Bundle bundle = new Bundle();
            bundle.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", i10);
            m("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle);
        }

        @Override // S2.j.f
        public void p(int i10) {
            Bundle bundle = new Bundle();
            bundle.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", i10);
            m("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle);
        }

        @Override // S2.j.f
        public void q() {
            this.f16021a.skipToNext();
        }

        @Override // S2.j.f
        public void r() {
            this.f16021a.skipToPrevious();
        }

        @Override // S2.j.f
        public void s(long j10) {
            this.f16021a.skipToQueueItem(j10);
        }

        @Override // S2.j.f
        public void t() {
            this.f16021a.stop();
        }
    }

    static class h extends g {
        h(MediaController.TransportControls transportControls) {
            super(transportControls);
        }

        @Override // S2.j.f
        public void f(Uri uri, Bundle bundle) {
            this.f16021a.playFromUri(uri, bundle);
        }
    }

    static class i extends h {
        i(MediaController.TransportControls transportControls) {
            super(transportControls);
        }

        @Override // S2.j.f
        public void g() {
            this.f16021a.prepare();
        }

        @Override // S2.j.f
        public void h(String str, Bundle bundle) {
            this.f16021a.prepareFromMediaId(str, bundle);
        }

        @Override // S2.j.f
        public void i(String str, Bundle bundle) {
            this.f16021a.prepareFromSearch(str, bundle);
        }

        @Override // S2.j.f
        public void j(Uri uri, Bundle bundle) {
            this.f16021a.prepareFromUri(uri, bundle);
        }
    }

    /* JADX INFO: renamed from: S2.j$j, reason: collision with other inner class name */
    static class C0232j extends i {
        C0232j(MediaController.TransportControls transportControls) {
            super(transportControls);
        }

        @Override // S2.j.g, S2.j.f
        public void n(float f10) {
            if (f10 == 0.0f) {
                throw new IllegalArgumentException("speed must not be zero");
            }
            this.f16021a.setPlaybackSpeed(f10);
        }
    }

    public j(Context context, n nVar) {
        this(context, nVar.e());
    }

    static void x(String str, Bundle bundle) {
        if (str == null) {
            return;
        }
        if (str.equals("android.support.v4.media.session.action.FOLLOW") || str.equals("android.support.v4.media.session.action.UNFOLLOW")) {
            if (bundle == null || !bundle.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE")) {
                throw new IllegalArgumentException("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action " + str + ".");
            }
        }
    }

    public void a(l lVar, int i10) {
        this.f16000a.r(lVar, i10);
    }

    public void b(int i10, int i11) {
        this.f16000a.i(i10, i11);
    }

    public boolean c(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.f16000a.j(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }

    public Bundle d() {
        return this.f16000a.getExtras();
    }

    public long e() {
        return this.f16000a.b();
    }

    public Object f() {
        return this.f16000a.s();
    }

    public m g() {
        return this.f16000a.getMetadata();
    }

    public String h() {
        return this.f16000a.a();
    }

    public e i() {
        return this.f16000a.d();
    }

    public v j() {
        return this.f16000a.c();
    }

    public List k() {
        return this.f16000a.A();
    }

    public CharSequence l() {
        return this.f16000a.v();
    }

    public int m() {
        return this.f16000a.m();
    }

    public int n() {
        return this.f16000a.k();
    }

    public int o() {
        return this.f16000a.p();
    }

    public f p() {
        return this.f16000a.f();
    }

    public boolean q() {
        return this.f16000a.q();
    }

    public boolean r() {
        return this.f16000a.o();
    }

    public void s(a aVar, Handler handler) {
        if (!this.f16002c.add(aVar)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        aVar.n(handler);
        this.f16000a.h(aVar, handler);
    }

    public void t(l lVar) {
        this.f16000a.n(lVar);
    }

    public void u(String str, Bundle bundle, ResultReceiver resultReceiver) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command must neither be null nor empty");
        }
        this.f16000a.e(str, bundle, resultReceiver);
    }

    public void v(int i10, int i11) {
        this.f16000a.l(i10, i11);
    }

    public void w(a aVar) {
        if (!this.f16002c.remove(aVar)) {
            Log.w("MediaControllerCompat", "the callback has never been registered");
            return;
        }
        try {
            this.f16000a.g(aVar);
        } finally {
            aVar.n(null);
        }
    }

    public j(Context context, n.j jVar) {
        this.f16002c = Collections.synchronizedSet(new HashSet());
        this.f16001b = jVar;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f16000a = new d(context, jVar);
        } else {
            this.f16000a = new c(context, jVar);
        }
    }

    public static abstract class a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MediaController.Callback f16003a = new C0231a(this);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        b f16004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        S2.b f16005c;

        /* JADX INFO: renamed from: S2.j$a$a, reason: collision with other inner class name */
        private static class C0231a extends MediaController.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference f16006a;

            C0231a(a aVar) {
                this.f16006a = new WeakReference(aVar);
            }

            @Override // android.media.session.MediaController.Callback
            public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                a aVar = (a) this.f16006a.get();
                if (aVar == null || playbackInfo == null) {
                    return;
                }
                aVar.a(new e(playbackInfo.getPlaybackType(), S2.a.f(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
            }

            @Override // android.media.session.MediaController.Callback
            public void onExtrasChanged(Bundle bundle) {
                n.a(bundle);
                a aVar = (a) this.f16006a.get();
                if (aVar != null) {
                    aVar.c(bundle);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onMetadataChanged(MediaMetadata mediaMetadata) {
                a aVar = (a) this.f16006a.get();
                if (aVar != null) {
                    aVar.d(m.b(mediaMetadata));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                a aVar = (a) this.f16006a.get();
                if (aVar == null || aVar.f16005c != null) {
                    return;
                }
                aVar.e(v.a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueChanged(List list) {
                a aVar = (a) this.f16006a.get();
                if (aVar != null) {
                    aVar.f(n.h.b(list));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueTitleChanged(CharSequence charSequence) {
                a aVar = (a) this.f16006a.get();
                if (aVar != null) {
                    aVar.g(charSequence);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionDestroyed() {
                a aVar = (a) this.f16006a.get();
                if (aVar != null) {
                    aVar.i();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionEvent(String str, Bundle bundle) {
                n.a(bundle);
                a aVar = (a) this.f16006a.get();
                if (aVar != null) {
                    aVar.j(str, bundle);
                }
            }
        }

        private class b extends Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f16007a;

            b(Looper looper) {
                super(looper);
                this.f16007a = false;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (this.f16007a) {
                    switch (message.what) {
                        case 1:
                            Bundle data = message.getData();
                            n.a(data);
                            a.this.j((String) message.obj, data);
                            break;
                        case 2:
                            a.this.e((v) message.obj);
                            break;
                        case 3:
                            a.this.d((m) message.obj);
                            break;
                        case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                            a.this.a((e) message.obj);
                            break;
                        case 5:
                            a.this.f((List) message.obj);
                            break;
                        case 6:
                            a.this.g((CharSequence) message.obj);
                            break;
                        case 7:
                            Bundle bundle = (Bundle) message.obj;
                            n.a(bundle);
                            a.this.c(bundle);
                            break;
                        case 8:
                            a.this.i();
                            break;
                        case 9:
                            a.this.h(((Integer) message.obj).intValue());
                            break;
                        case 11:
                            a.this.b(((Boolean) message.obj).booleanValue());
                            break;
                        case 12:
                            a.this.l(((Integer) message.obj).intValue());
                            break;
                        case 13:
                            a.this.k();
                            break;
                    }
                }
            }
        }

        public abstract void a(e eVar);

        public abstract void b(boolean z10);

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            m(8, null, null);
        }

        public abstract void c(Bundle bundle);

        public abstract void d(m mVar);

        public abstract void e(v vVar);

        public abstract void f(List list);

        public abstract void g(CharSequence charSequence);

        public abstract void h(int i10);

        public abstract void i();

        public abstract void j(String str, Bundle bundle);

        public abstract void k();

        public abstract void l(int i10);

        void m(int i10, Object obj, Bundle bundle) {
            b bVar = this.f16004b;
            if (bVar != null) {
                Message messageObtainMessage = bVar.obtainMessage(i10, obj);
                if (bundle != null) {
                    messageObtainMessage.setData(bundle);
                }
                messageObtainMessage.sendToTarget();
            }
        }

        void n(Handler handler) {
            if (handler != null) {
                b bVar = new b(handler.getLooper());
                this.f16004b = bVar;
                bVar.f16007a = true;
            } else {
                b bVar2 = this.f16004b;
                if (bVar2 != null) {
                    bVar2.f16007a = false;
                    bVar2.removeCallbacksAndMessages(null);
                    this.f16004b = null;
                }
            }
        }

        private static class c extends S2.b.a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final WeakReference f16009b;

            c(a aVar) {
                this.f16009b = new WeakReference(aVar);
            }

            @Override // S2.b
            public void B1(boolean z10) {
                a aVar = (a) this.f16009b.get();
                if (aVar != null) {
                    aVar.m(11, Boolean.valueOf(z10), null);
                }
            }

            @Override // S2.b
            public void H0(int i10) {
                a aVar = (a) this.f16009b.get();
                if (aVar != null) {
                    aVar.m(12, Integer.valueOf(i10), null);
                }
            }

            @Override // S2.b
            public void R() {
                a aVar = (a) this.f16009b.get();
                if (aVar != null) {
                    aVar.m(13, null, null);
                }
            }

            @Override // S2.b
            public void S(v vVar) {
                a aVar = (a) this.f16009b.get();
                if (aVar != null) {
                    aVar.m(2, vVar, null);
                }
            }

            @Override // S2.b
            public void onEvent(String str, Bundle bundle) {
                a aVar = (a) this.f16009b.get();
                if (aVar != null) {
                    aVar.m(1, str, bundle);
                }
            }

            @Override // S2.b
            public void w(int i10) {
                a aVar = (a) this.f16009b.get();
                if (aVar != null) {
                    aVar.m(9, Integer.valueOf(i10), null);
                }
            }

            @Override // S2.b
            public void L1(boolean z10) {
            }
        }
    }
}
