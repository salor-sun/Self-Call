package E1;

import G1.AbstractC0879a;
import G1.AbstractC0880b;
import G1.AbstractC0899v;
import G1.C0890l;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AudioManager f4448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f4449b;

    public static /* synthetic */ void a(Context context, C0890l c0890l) {
        f4448a = (AudioManager) context.getSystemService("audio");
        c0890l.f();
    }

    public static int b(AudioManager audioManager, g gVar) {
        return Build.VERSION.SDK_INT >= 26 ? audioManager.abandonAudioFocusRequest(gVar.c()) : audioManager.abandonAudioFocus(gVar.f());
    }

    public static synchronized AudioManager c(Context context) {
        try {
            final Context applicationContext = context.getApplicationContext();
            if (f4449b != applicationContext) {
                f4448a = null;
            }
            AudioManager audioManager = f4448a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                final C0890l c0890l = new C0890l();
                AbstractC0880b.a().execute(new Runnable() { // from class: E1.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.a(applicationContext, c0890l);
                    }
                });
                c0890l.b();
                return (AudioManager) AbstractC0879a.e(f4448a);
            }
            AudioManager audioManager2 = (AudioManager) applicationContext.getSystemService("audio");
            f4448a = audioManager2;
            return (AudioManager) AbstractC0879a.e(audioManager2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static int d(AudioManager audioManager, int i10) {
        return audioManager.getStreamMaxVolume(i10);
    }

    public static int e(AudioManager audioManager, int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return audioManager.getStreamMinVolume(i10);
        }
        return 0;
    }

    public static int f(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            AbstractC0899v.j("AudioManagerCompat", "Could not retrieve stream volume for stream type " + i10, e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    public static boolean g(AudioManager audioManager, int i10) {
        return audioManager.isStreamMute(i10);
    }

    public static int h(AudioManager audioManager, g gVar) {
        return Build.VERSION.SDK_INT >= 26 ? audioManager.requestAudioFocus(gVar.c()) : audioManager.requestAudioFocus(gVar.f(), gVar.b().c(), gVar.e());
    }
}
