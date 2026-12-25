package expo.modules.audio;

import Z9.b;
import Z9.c;
import com.swmansion.reanimated.BuildConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u0012\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u0013\u0012\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u0012\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0017\u0010\f¨\u0006\u0019"}, d2 = {"Lexpo/modules/audio/AudioMode;", "LZ9/c;", "", "shouldPlayInBackground", "shouldRouteThroughEarpiece", "Lexpo/modules/audio/InterruptionMode;", "interruptionMode", "allowsBackgroundRecording", "<init>", "(ZLjava/lang/Boolean;Lexpo/modules/audio/InterruptionMode;Z)V", "Z", "getShouldPlayInBackground", "()Z", "getShouldPlayInBackground$annotations", "()V", "Ljava/lang/Boolean;", "getShouldRouteThroughEarpiece", "()Ljava/lang/Boolean;", "getShouldRouteThroughEarpiece$annotations", "Lexpo/modules/audio/InterruptionMode;", "getInterruptionMode", "()Lexpo/modules/audio/InterruptionMode;", "getInterruptionMode$annotations", "getAllowsBackgroundRecording", "getAllowsBackgroundRecording$annotations", "expo-audio_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class AudioMode implements c {
    private final boolean allowsBackgroundRecording;
    private final InterruptionMode interruptionMode;
    private final boolean shouldPlayInBackground;
    private final Boolean shouldRouteThroughEarpiece;

    public AudioMode(boolean z10, Boolean bool, InterruptionMode interruptionMode, boolean z11) {
        this.shouldPlayInBackground = z10;
        this.shouldRouteThroughEarpiece = bool;
        this.interruptionMode = interruptionMode;
        this.allowsBackgroundRecording = z11;
    }

    @b
    public static /* synthetic */ void getAllowsBackgroundRecording$annotations() {
    }

    @b
    public static /* synthetic */ void getInterruptionMode$annotations() {
    }

    @b
    public static /* synthetic */ void getShouldPlayInBackground$annotations() {
    }

    @b
    public static /* synthetic */ void getShouldRouteThroughEarpiece$annotations() {
    }

    public final boolean getAllowsBackgroundRecording() {
        return this.allowsBackgroundRecording;
    }

    public final InterruptionMode getInterruptionMode() {
        return this.interruptionMode;
    }

    public final boolean getShouldPlayInBackground() {
        return this.shouldPlayInBackground;
    }

    public final Boolean getShouldRouteThroughEarpiece() {
        return this.shouldRouteThroughEarpiece;
    }

    public /* synthetic */ AudioMode(boolean z10, Boolean bool, InterruptionMode interruptionMode, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, bool, interruptionMode, (i10 & 8) != 0 ? false : z11);
    }
}
