package N1;

import D1.C0720b;
import G1.AbstractC0879a;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: renamed from: N1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1163i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f11319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f11320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f11321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f11322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f11323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C1159e f11324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C1164j f11325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C0720b f11326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11327j;

    /* JADX INFO: renamed from: N1.i$b */
    private static final class b {
        public static void a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            E1.m.c(context).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        public static void b(Context context, AudioDeviceCallback audioDeviceCallback) {
            E1.m.c(context).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    /* JADX INFO: renamed from: N1.i$c */
    private final class c extends AudioDeviceCallback {
        private c() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            C1163i c1163i = C1163i.this;
            c1163i.f(C1159e.e(c1163i.f11318a, C1163i.this.f11326i, C1163i.this.f11325h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (G1.Y.u(audioDeviceInfoArr, C1163i.this.f11325h)) {
                C1163i.this.f11325h = null;
            }
            C1163i c1163i = C1163i.this;
            c1163i.f(C1159e.e(c1163i.f11318a, C1163i.this.f11326i, C1163i.this.f11325h));
        }
    }

    /* JADX INFO: renamed from: N1.i$d */
    private final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f11329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f11330b;

        public d(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f11329a = contentResolver;
            this.f11330b = uri;
        }

        public void a() {
            this.f11329a.registerContentObserver(this.f11330b, false, this);
        }

        public void b() {
            this.f11329a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            C1163i c1163i = C1163i.this;
            c1163i.f(C1159e.e(c1163i.f11318a, C1163i.this.f11326i, C1163i.this.f11325h));
        }
    }

    /* JADX INFO: renamed from: N1.i$e */
    private final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            C1163i c1163i = C1163i.this;
            c1163i.f(C1159e.f(context, intent, c1163i.f11326i, C1163i.this.f11325h));
        }
    }

    /* JADX INFO: renamed from: N1.i$f */
    public interface f {
        void a(C1159e c1159e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    C1163i(Context context, f fVar, C0720b c0720b, C1164j c1164j) {
        Context applicationContext = context.getApplicationContext();
        this.f11318a = applicationContext;
        this.f11319b = (f) AbstractC0879a.e(fVar);
        this.f11326i = c0720b;
        this.f11325h = c1164j;
        Handler handlerE = G1.Y.E();
        this.f11320c = handlerE;
        this.f11321d = new c();
        this.f11322e = new e();
        Uri uriI = C1159e.i();
        this.f11323f = uriI != null ? new d(handlerE, applicationContext.getContentResolver(), uriI) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(C1159e c1159e) {
        if (!this.f11327j || c1159e.equals(this.f11324g)) {
            return;
        }
        this.f11324g = c1159e;
        this.f11319b.a(c1159e);
    }

    public void g(C1159e c1159e) {
        f(c1159e);
    }

    public C1159e h() {
        if (this.f11327j) {
            return (C1159e) AbstractC0879a.e(this.f11324g);
        }
        this.f11327j = true;
        d dVar = this.f11323f;
        if (dVar != null) {
            dVar.a();
        }
        c cVar = this.f11321d;
        if (cVar != null) {
            b.a(this.f11318a, cVar, this.f11320c);
        }
        C1159e c1159eF = C1159e.f(this.f11318a, this.f11318a.registerReceiver(this.f11322e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f11320c), this.f11326i, this.f11325h);
        this.f11324g = c1159eF;
        return c1159eF;
    }

    public void i(C0720b c0720b) {
        this.f11326i = c0720b;
        f(C1159e.e(this.f11318a, c0720b, this.f11325h));
    }

    public void j(AudioDeviceInfo audioDeviceInfo) {
        C1164j c1164j = this.f11325h;
        if (Objects.equals(audioDeviceInfo, c1164j == null ? null : c1164j.f11333a)) {
            return;
        }
        C1164j c1164j2 = audioDeviceInfo != null ? new C1164j(audioDeviceInfo) : null;
        this.f11325h = c1164j2;
        f(C1159e.e(this.f11318a, this.f11326i, c1164j2));
    }

    public void k() {
        if (this.f11327j) {
            this.f11324g = null;
            c cVar = this.f11321d;
            if (cVar != null) {
                b.b(this.f11318a, cVar);
            }
            this.f11318a.unregisterReceiver(this.f11322e);
            d dVar = this.f11323f;
            if (dVar != null) {
                dVar.b();
            }
            this.f11327j = false;
        }
    }
}
