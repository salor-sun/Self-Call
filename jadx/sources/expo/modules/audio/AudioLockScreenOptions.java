package expo.modules.audio;

import Z9.b;
import Z9.c;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0007\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0007\u0012\u0004\b\r\u0010\u000b\u001a\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lexpo/modules/audio/AudioLockScreenOptions;", "LZ9/c;", "", "showSeekForward", "showSeekBackward", "<init>", "(ZZ)V", "Z", "getShowSeekForward", "()Z", "getShowSeekForward$annotations", "()V", "getShowSeekBackward", "getShowSeekBackward$annotations", "expo-audio_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class AudioLockScreenOptions implements c {
    private final boolean showSeekBackward;
    private final boolean showSeekForward;

    public AudioLockScreenOptions(boolean z10, boolean z11) {
        this.showSeekForward = z10;
        this.showSeekBackward = z11;
    }

    @b
    public static /* synthetic */ void getShowSeekBackward$annotations() {
    }

    @b
    public static /* synthetic */ void getShowSeekForward$annotations() {
    }

    public final boolean getShowSeekBackward() {
        return this.showSeekBackward;
    }

    public final boolean getShowSeekForward() {
        return this.showSeekForward;
    }
}
