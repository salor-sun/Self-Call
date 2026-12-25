package E1;

import D1.C0720b;
import G1.AbstractC0879a;
import G1.Y;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager.OnAudioFocusChangeListener f4432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f4433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0720b f4434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f4435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f4436f;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AudioManager.OnAudioFocusChangeListener f4438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f4439c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C0720b f4440d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f4441e;

        public g a() {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f4438b;
            if (onAudioFocusChangeListener != null) {
                return new g(this.f4437a, onAudioFocusChangeListener, (Handler) AbstractC0879a.e(this.f4439c), this.f4440d, this.f4441e);
            }
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
        }

        public b b(C0720b c0720b) {
            AbstractC0879a.e(c0720b);
            this.f4440d = c0720b;
            return this;
        }

        public b c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            AbstractC0879a.e(onAudioFocusChangeListener);
            AbstractC0879a.e(handler);
            this.f4438b = onAudioFocusChangeListener;
            this.f4439c = handler;
            return this;
        }

        public b d(boolean z10) {
            this.f4441e = z10;
            return this;
        }

        public b(int i10) {
            this.f4440d = C0720b.f3188h;
            this.f4437a = i10;
        }

        private b(g gVar) {
            this.f4437a = gVar.e();
            this.f4438b = gVar.f();
            this.f4439c = gVar.d();
            this.f4440d = gVar.b();
            this.f4441e = gVar.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f4442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioManager.OnAudioFocusChangeListener f4443b;

        c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            this.f4443b = onAudioFocusChangeListener;
            this.f4442a = Y.B(handler.getLooper(), null);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i10) {
            Y.f1(this.f4442a, new Runnable() { // from class: E1.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4444q.f4443b.onAudioFocusChange(i10);
                }
            });
        }
    }

    g(int i10, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, C0720b c0720b, boolean z10) {
        this.f4431a = i10;
        this.f4433c = handler;
        this.f4434d = c0720b;
        this.f4435e = z10;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 26) {
            this.f4432b = new c(onAudioFocusChangeListener, handler);
        } else {
            this.f4432b = onAudioFocusChangeListener;
        }
        if (i11 >= 26) {
            this.f4436f = E1.a.a(i10).setAudioAttributes(c0720b.b().f3202a).setWillPauseWhenDucked(z10).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
        } else {
            this.f4436f = null;
        }
    }

    public b a() {
        return new b();
    }

    public C0720b b() {
        return this.f4434d;
    }

    AudioFocusRequest c() {
        return f.a(AbstractC0879a.e(this.f4436f));
    }

    public Handler d() {
        return this.f4433c;
    }

    public int e() {
        return this.f4431a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f4431a == gVar.f4431a && this.f4435e == gVar.f4435e && Objects.equals(this.f4432b, gVar.f4432b) && Objects.equals(this.f4433c, gVar.f4433c) && Objects.equals(this.f4434d, gVar.f4434d);
    }

    public AudioManager.OnAudioFocusChangeListener f() {
        return this.f4432b;
    }

    public boolean g() {
        return this.f4435e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f4431a), this.f4432b, this.f4433c, this.f4434d, Boolean.valueOf(this.f4435e));
    }
}
