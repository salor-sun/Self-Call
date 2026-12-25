package androidx.media3.exoplayer;

import D1.C0720b;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.media3.exoplayer.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1828g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p009a8.q f24763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f24764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f24765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0720b f24766d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24768f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private E1.g f24770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24771i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f24769g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24767e = 0;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.g$a */
    public interface a {
        void d(float f10);

        void h(int i10);
    }

    public C1828g(final Context context, Looper looper, a aVar) {
        this.f24763a = p009a8.r.a(new p009a8.q() { // from class: androidx.media3.exoplayer.f
            @Override // p009a8.q
            public final Object get() {
                return E1.m.c(context);
            }
        });
        this.f24765c = aVar;
        this.f24764b = new Handler(looper);
    }

    private void c() {
        int i10 = this.f24767e;
        if (i10 == 1 || i10 == 0 || this.f24770h == null) {
            return;
        }
        E1.m.b((AudioManager) this.f24763a.get(), this.f24770h);
    }

    private static int d(C0720b c0720b) {
        if (c0720b == null) {
            return 0;
        }
        switch (c0720b.f3197c) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                AbstractC0899v.i("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return 2;
            case 3:
                return 0;
            case 11:
                if (c0720b.f3195a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                AbstractC0899v.i("AudioFocusManager", "Unidentified audio usage: " + c0720b.f3197c);
                return 0;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return 4;
        }
    }

    private void e(int i10) {
        a aVar = this.f24765c;
        if (aVar != null) {
            aVar.h(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !o()) {
                l(4);
                return;
            } else {
                e(0);
                l(3);
                return;
            }
        }
        if (i10 == -1) {
            e(-1);
            c();
            l(1);
        } else if (i10 == 1) {
            l(2);
            e(1);
        } else {
            AbstractC0899v.i("AudioFocusManager", "Unknown focus change type: " + i10);
        }
    }

    private int i() {
        if (this.f24767e == 2) {
            return 1;
        }
        if (j() == 1) {
            l(2);
            return 1;
        }
        l(1);
        return -1;
    }

    private int j() {
        E1.g gVar = this.f24770h;
        if (gVar == null || this.f24771i) {
            this.f24770h = (gVar == null ? new E1.g.b(this.f24768f) : gVar.a()).b((C0720b) AbstractC0879a.e(this.f24766d)).d(o()).c(new AudioManager.OnAudioFocusChangeListener() { // from class: androidx.media3.exoplayer.e
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i10) {
                    this.f24746a.g(i10);
                }
            }, this.f24764b).a();
            this.f24771i = false;
        }
        return E1.m.h((AudioManager) this.f24763a.get(), this.f24770h);
    }

    private void l(int i10) {
        if (this.f24767e == i10) {
            return;
        }
        this.f24767e = i10;
        float f10 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f24769g == f10) {
            return;
        }
        this.f24769g = f10;
        a aVar = this.f24765c;
        if (aVar != null) {
            aVar.d(f10);
        }
    }

    private boolean m(int i10) {
        return i10 != 1 && this.f24768f == 1;
    }

    private boolean o() {
        C0720b c0720b = this.f24766d;
        return c0720b != null && c0720b.f3195a == 1;
    }

    public float f() {
        return this.f24769g;
    }

    public void h() {
        this.f24765c = null;
        c();
        l(0);
    }

    public void k(C0720b c0720b) {
        if (Objects.equals(this.f24766d, c0720b)) {
            return;
        }
        this.f24766d = c0720b;
        int iD = d(c0720b);
        this.f24768f = iD;
        boolean z10 = true;
        if (iD != 1 && iD != 0) {
            z10 = false;
        }
        AbstractC0879a.b(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int n(boolean z10, int i10) {
        if (!m(i10)) {
            c();
            l(0);
            return 1;
        }
        if (z10) {
            return i();
        }
        int i11 = this.f24767e;
        if (i11 != 1) {
            return i11 != 3 ? 1 : 0;
        }
        return -1;
    }
}
