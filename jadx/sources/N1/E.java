package N1;

import D1.C0720b;
import D1.C0739v;
import G1.AbstractC0879a;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class E implements P.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f11124b;

    private static final class a {
        public static C1165k a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? C1165k.f11334d : new C1165k.b().e(true).g(z10).d();
        }
    }

    private static final class b {
        public static C1165k a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return C1165k.f11334d;
            }
            return new C1165k.b().e(true).f(Build.VERSION.SDK_INT > 32 && playbackOffloadSupport == 2).g(z10).d();
        }
    }

    public E(Context context) {
        this.f11123a = context == null ? null : context.getApplicationContext();
    }

    private boolean b(Context context) {
        Boolean bool = this.f11124b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context != null) {
            String parameters = E1.m.c(context).getParameters("offloadVariableRateSupported");
            this.f11124b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        } else {
            this.f11124b = Boolean.FALSE;
        }
        return this.f11124b.booleanValue();
    }

    @Override // N1.P.d
    public C1165k a(C0739v c0739v, C0720b c0720b) {
        AbstractC0879a.e(c0739v);
        AbstractC0879a.e(c0720b);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || c0739v.f3333H == -1) {
            return C1165k.f11334d;
        }
        boolean zB = b(this.f11123a);
        int iF = D1.I.f((String) AbstractC0879a.e(c0739v.f3357o), c0739v.f3353k);
        if (iF == 0 || i10 < G1.Y.N(iF)) {
            return C1165k.f11334d;
        }
        int iP = G1.Y.P(c0739v.f3332G);
        if (iP == 0) {
            return C1165k.f11334d;
        }
        try {
            AudioFormat audioFormatO = G1.Y.O(c0739v.f3333H, iP, iF);
            return i10 >= 31 ? b.a(audioFormatO, c0720b.b().f3202a, zB) : a.a(audioFormatO, c0720b.b().f3202a, zB);
        } catch (IllegalArgumentException unused) {
            return C1165k.f11334d;
        }
    }
}
