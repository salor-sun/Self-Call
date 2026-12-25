package N1;

import D1.C0720b;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioTrack;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class Z implements P.f {
    private AudioTrack c(InterfaceC1179z.a aVar, C0720b c0720b, int i10, Context context) {
        AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(e(c0720b, aVar.f11377d)).setAudioFormat(G1.Y.O(aVar.f11375b, aVar.f11376c, aVar.f11374a)).setTransferMode(1).setBufferSizeInBytes(aVar.f11379f).setSessionId(i10);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            g(sessionId, aVar.f11378e);
        }
        if (i11 >= 34 && context != null) {
            sessionId.setContext(context);
        }
        return d(sessionId).build();
    }

    private AudioAttributes e(C0720b c0720b, boolean z10) {
        return z10 ? f() : c0720b.b().f3202a;
    }

    private AudioAttributes f() {
        return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
    }

    private void g(AudioTrack.Builder builder, boolean z10) {
        builder.setOffloadedPlayback(z10);
    }

    @Override // N1.P.f
    public final AudioTrack a(InterfaceC1179z.a aVar, C0720b c0720b, int i10, Context context) {
        return c(aVar, c0720b, i10, context);
    }

    protected AudioTrack.Builder d(AudioTrack.Builder builder) {
        return builder;
    }
}
