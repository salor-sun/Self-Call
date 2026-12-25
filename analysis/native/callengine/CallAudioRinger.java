/* original: p290u8.u */
package com.lalstelf.selfcall.callengine;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: renamed from: com.lalstelf.selfcall.callengine.CallAudioRinger */
public final class CallAudioRinger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CallAudioRinger f43572a = new CallAudioRinger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f43573b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static MediaPlayer f43574c;

    private CallAudioRinger() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(MediaPlayer mediaPlayer) {
        mediaPlayer.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(MediaPlayer mediaPlayer, int i10, int i11) {
        Log.w("CallEngine", "audio message error " + i10 + "/" + i11);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(android.app.Service service, MediaPlayer mediaPlayer) {
        if (f43574c == mediaPlayer) {
            Log.d("CallEngine", "audio message finished");
        }
    }

    public final void d(Context context, String str) {
        int i10;
        int ringerMode;
        n.g(context, "context");
        n.g(str, "requestedMode");
        if (f43573b != -1) {
            return;
        }
        int i11 = 1;
        if (n.c(str, "vibrate")) {
            i10 = 1;
        } else if (!n.c(str, "silent")) {
            return;
        } else {
            i10 = 0;
        }
        if (i10 != 0 || com.lalstelf.p042selfcall.callengine.a.f33203a.c(context)) {
            i11 = i10;
        } else {
            Log.w("CallEngine", "no DND access, silent ring degraded to vibrate");
        }
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null && i11 < (ringerMode = audioManager.getRingerMode())) {
            try {
                audioManager.setRingerMode(i11);
                f43573b = ringerMode;
                Log.d("CallEngine", "ringer mode overridden: " + ringerMode + " -> " + i11);
            } catch (SecurityException e10) {
                Log.w("CallEngine", "ringer mode override rejected: " + e10);
            }
        }
    }

    public final void e() {
        try {
            MediaPlayer mediaPlayer = f43574c;
            Log.d("CallEngine", "audio message pause (player=" + (mediaPlayer != null) + ", playing=" + (mediaPlayer != null ? Boolean.valueOf(mediaPlayer.isPlaying()) : null) + ")");
            if (mediaPlayer != null) {
                if (!mediaPlayer.isPlaying()) {
                    mediaPlayer = null;
                }
                if (mediaPlayer != null) {
                    mediaPlayer.pause();
                }
            }
        } catch (Throwable th) {
            Log.w("CallEngine", "audio message pause failed: " + th);
        }
    }

    public final void f(Context context) {
        n.g(context, "context");
        int i10 = f43573b;
        if (i10 == -1) {
            return;
        }
        f43573b = -1;
        try {
            Object systemService = context.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                audioManager.setRingerMode(i10);
            }
            Log.d("CallEngine", "ringer mode restored: " + i10);
        } catch (Throwable th) {
            Log.w("CallEngine", "ringer mode restore failed: " + th);
        }
    }

    public final void g() {
        try {
            MediaPlayer mediaPlayer = f43574c;
            Log.d("CallEngine", "audio message resume (player=" + (mediaPlayer != null) + ", playing=" + (mediaPlayer != null ? Boolean.valueOf(mediaPlayer.isPlaying()) : null) + ")");
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer = null;
                }
                if (mediaPlayer != null) {
                    mediaPlayer.start();
                }
            }
        } catch (Throwable th) {
            Log.w("CallEngine", "audio message resume failed: " + th);
        }
    }

    public final void h(Context context, String str, final android.app.Service service) {
        n.g(context, "context");
        if (str == null || q.i0(str)) {
            return;
        }
        l();
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build());
            mediaPlayer.setDataSource(context, Uri.parse(str));
            mediaPlayer.setLooping(false);
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: u8.r
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    u.i(mediaPlayer2);
                }
            });
            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: u8.s
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer2, int i10, int i11) {
                    return u.j(mediaPlayer2, i10, i11);
                }
            });
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: u8.t
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    k(service, mediaPlayer2);
                }
            });
            mediaPlayer.prepareAsync();
            f43574c = mediaPlayer;
            Log.d("CallEngine", "audio message starting");
        } catch (Throwable th) {
            Log.w("CallEngine", "audio message failed: " + th);
            l();
        }
    }

    public final void l() {
        MediaPlayer mediaPlayer = f43574c;
        if (mediaPlayer == null) {
            return;
        }
        f43574c = null;
        try {
            mediaPlayer.stop();
        } catch (Throwable unused) {
        }
        try {
            mediaPlayer.release();
        } catch (Throwable th) {
            Log.w("CallEngine", "audio message release failed: " + th);
        }
    }
}