package expo.modules.audio;

import Ac.AbstractC0653e;
import Ac.InterfaceC0652d;
import D1.A;
import D1.C0720b;
import Ma.D;
import Ma.r;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import Sa.m;
import T9.k;
import android.content.Context;
import android.media.audiofx.Visualizer;
import android.util.Log;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.react.modules.appstate.AppStateModule;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.audio.AudioPlayer;
import expo.modules.audio.service.AudioControlsService;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.a;
import p026bb.E;
import p026bb.n;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3149k;
import p336xc.C3134c0;
import p336xc.InterfaceC3173w0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 ~2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u007fB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0015¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\t¢\u0006\u0004\b%\u0010&J\u001b\u0010*\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010)0'¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0012H\u0016¢\u0006\u0004\b,\u0010 J\u000f\u0010-\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010 J\u000f\u0010.\u001a\u00020\u0012H\u0002¢\u0006\u0004\b.\u0010 J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\r012\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J*\u00105\u001a\u00020\u00122\u0018\b\u0002\u00104\u001a\u0012\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010'H\u0082@¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020\u00122\f\u00107\u001a\b\u0012\u0004\u0012\u00020\r01H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020(2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0012H\u0002¢\u0006\u0004\b>\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0017\u0010E\u001a\u00020(8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\"\u0010K\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010#R\"\u0010O\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010G\u001a\u0004\bM\u0010I\"\u0004\bN\u0010#R\"\u0010S\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010G\u001a\u0004\bQ\u0010I\"\u0004\bR\u0010#R\"\u0010Z\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR0\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0012\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010f\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010G\u001a\u0004\bd\u0010I\"\u0004\be\u0010#R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010k\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010jR\u0016\u0010m\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010GR\u0018\u0010p\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010oR\u0016\u0010r\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010GR\u001b\u0010\u0004\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0018\u0010y\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0011\u0010{\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bz\u0010WR\u0011\u0010}\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b|\u0010W¨\u0006\u0080\u0001"}, d2 = {"Lexpo/modules/audio/AudioPlayer;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Landroidx/media3/exoplayer/ExoPlayer;", "Landroid/content/Context;", "context", "LL9/c;", "appContext", "LZ1/D;", "source", "", "updateInterval", "<init>", "(Landroid/content/Context;LL9/c;LZ1/D;D)V", "", "volume", "Lxc/w0;", "v1", "(Ljava/lang/Float;)Lxc/w0;", "LMa/D;", "o1", "(LZ1/D;)V", "", AppStateModule.APP_STATE_ACTIVE, "Lexpo/modules/audio/Metadata;", "metadata", "Lexpo/modules/audio/AudioLockScreenOptions;", "options", "n1", "(ZLexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V", "x1", "(Lexpo/modules/audio/Metadata;)V", "N0", "()V", "enabled", "u1", "(Z)V", "seekTime", "i1", "(D)V", "", "", "", "V0", "()Ljava/util/Map;", "S", "w1", "M0", "", "chunk", "", "W0", "([B)Ljava/util/List;", "map", "k1", "(Ljava/util/Map;LQa/e;)Ljava/lang/Object;", "sample", "j1", "(Ljava/util/List;)V", "", "state", "h1", "(I)Ljava/lang/String;", "R0", "u", "D", "v", "Ljava/lang/String;", "a1", "()Ljava/lang/String;", "id", "w", "Z", "c1", "()Z", "s1", "preservesPitch", "x", "g1", "r1", "isPaused", "y", "f1", "p1", "isMuted", "z", "F", "d1", "()F", "t1", "(F)V", "previousVolume", "Lkotlin/Function1;", "A", "Lkotlin/jvm/functions/Function1;", "b1", "()Lkotlin/jvm/functions/Function1;", "q1", "(Lkotlin/jvm/functions/Function1;)V", "onPlaybackStateChange", "B", "e1", "m1", "isActiveForLockScreen", "C", "Lexpo/modules/audio/Metadata;", "Lxc/N;", "Lxc/N;", "playerScope", "E", "samplingEnabled", "Landroid/media/audiofx/Visualizer;", "Landroid/media/audiofx/Visualizer;", "visualizer", "G", "playing", "H", "Lkotlin/Lazy;", "X0", "()Landroid/content/Context;", "I", "Lxc/w0;", "updateJob", "Y0", "currentTime", "Z0", "duration", "J", "a", "expo-audio_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class AudioPlayer extends SharedRef<ExoPlayer> {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final String f34808K = E.b(AudioPlayer.class).A();

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private Function1 onPlaybackStateChange;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private boolean isActiveForLockScreen;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private Metadata metadata;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private N playerScope;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private boolean samplingEnabled;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private Visualizer visualizer;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean playing;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final Lazy context;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3173w0 updateJob;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final double updateInterval;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean preservesPitch;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isPaused;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean isMuted;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private float previousVolume;

    public static final class b implements D1.N.d {

        static final class a extends m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f34825u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ AudioPlayer f34826v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ boolean f34827w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(AudioPlayer audioPlayer, boolean z10, Qa.e eVar) {
                super(2, eVar);
                this.f34826v = audioPlayer;
                this.f34827w = z10;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f34826v, this.f34827w, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f34825u;
                if (i10 == 0) {
                    r.b(obj);
                    AudioPlayer audioPlayer = this.f34826v;
                    Map mapF = O.f(v.a("isLoaded", Sa.b.a(!this.f34827w)));
                    this.f34825u = 1;
                    if (audioPlayer.k1(mapF, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(D.f10906a);
            }
        }

        /* JADX INFO: renamed from: expo.modules.audio.AudioPlayer$b$b, reason: collision with other inner class name */
        static final class C0458b extends m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f34828u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ AudioPlayer f34829v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ boolean f34830w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0458b(AudioPlayer audioPlayer, boolean z10, Qa.e eVar) {
                super(2, eVar);
                this.f34829v = audioPlayer;
                this.f34830w = z10;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new C0458b(this.f34829v, this.f34830w, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f34828u;
                if (i10 == 0) {
                    r.b(obj);
                    AudioPlayer audioPlayer = this.f34829v;
                    Map mapF = O.f(v.a("playing", Sa.b.a(this.f34830w)));
                    this.f34828u = 1;
                    if (audioPlayer.k1(mapF, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((C0458b) m(n10, eVar)).t(D.f10906a);
            }
        }

        static final class c extends m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f34831u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ AudioPlayer f34832v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(AudioPlayer audioPlayer, Qa.e eVar) {
                super(2, eVar);
                this.f34832v = audioPlayer;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new c(this.f34832v, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f34831u;
                if (i10 == 0) {
                    r.b(obj);
                    AudioPlayer audioPlayer = this.f34832v;
                    this.f34831u = 1;
                    if (AudioPlayer.l1(audioPlayer, null, this, 1, null) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((c) m(n10, eVar)).t(D.f10906a);
            }
        }

        static final class d extends m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f34833u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ AudioPlayer f34834v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ int f34835w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(AudioPlayer audioPlayer, int i10, Qa.e eVar) {
                super(2, eVar);
                this.f34834v = audioPlayer;
                this.f34835w = i10;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new d(this.f34834v, this.f34835w, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f34833u;
                if (i10 == 0) {
                    r.b(obj);
                    AudioPlayer audioPlayer = this.f34834v;
                    Map mapF = O.f(v.a("playbackState", audioPlayer.h1(this.f34835w)));
                    this.f34833u = 1;
                    if (audioPlayer.k1(mapF, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((d) m(n10, eVar)).t(D.f10906a);
            }
        }

        b() {
        }

        @Override // D1.N.d
        public void H(int i10) {
            AbstractC3149k.d(AudioPlayer.this.playerScope, null, null, new d(AudioPlayer.this, i10, null), 3, null);
        }

        @Override // D1.N.d
        public void V(A a10, int i10) {
            AbstractC3149k.d(AudioPlayer.this.playerScope, null, null, new c(AudioPlayer.this, null), 3, null);
        }

        @Override // D1.N.d
        public void f0(boolean z10) {
            AbstractC3149k.d(AudioPlayer.this.playerScope, null, null, new a(AudioPlayer.this, z10, null), 3, null);
        }

        @Override // D1.N.d
        public void x0(boolean z10) {
            AudioPlayer.this.playing = z10;
            AbstractC3149k.d(AudioPlayer.this.playerScope, null, null, new C0458b(AudioPlayer.this, z10, null), 3, null);
            Function1 onPlaybackStateChange = AudioPlayer.this.getOnPlaybackStateChange();
            if (onPlaybackStateChange != null) {
                onPlaybackStateChange.c(Boolean.valueOf(z10));
            }
        }
    }

    public static final class c implements Visualizer.OnDataCaptureListener {
        c() {
        }

        @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
        public void onFftDataCapture(Visualizer visualizer, byte[] bArr, int i10) {
        }

        @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
        public void onWaveFormDataCapture(Visualizer visualizer, byte[] bArr, int i10) {
            if (bArr != null) {
                AudioPlayer audioPlayer = AudioPlayer.this;
                if (audioPlayer.samplingEnabled && ((ExoPlayer) audioPlayer.getRef()).v0()) {
                    audioPlayer.j1(audioPlayer.W0(bArr));
                }
            }
        }
    }

    static final class d extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34837u;

        d(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return AudioPlayer.this.new d(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f34837u;
            if (i10 == 0) {
                r.b(obj);
                AudioPlayer audioPlayer = AudioPlayer.this;
                this.f34837u = 1;
                if (AudioPlayer.l1(audioPlayer, null, this, 1, null) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((d) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class e extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34839u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Map f34841w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Map map, Qa.e eVar) {
            super(2, eVar);
            this.f34841w = map;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return AudioPlayer.this.new e(this.f34841w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Map mapO;
            Ra.b.e();
            if (this.f34839u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            Map mapV0 = AudioPlayer.this.V0();
            Map map = this.f34841w;
            if (map != null && (mapO = O.o(mapV0, map)) != null) {
                mapV0 = mapO;
            }
            AudioPlayer.this.b("playbackStatusUpdate", mapV0);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((e) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class f extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34842u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Float f34843v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ AudioPlayer f34844w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Float f10, AudioPlayer audioPlayer, Qa.e eVar) {
            super(2, eVar);
            this.f34843v = f10;
            this.f34844w = audioPlayer;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new f(this.f34843v, this.f34844w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f34842u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            Float f10 = this.f34843v;
            float fL = f10 != null ? p111hb.g.l(f10.floatValue(), 0.0f, 1.0f) : 1.0f;
            if (this.f34844w.getIsMuted()) {
                if (fL > 0.0f) {
                    this.f34844w.t1(fL);
                }
                ((ExoPlayer) this.f34844w.getRef()).m(0.0f);
            } else {
                this.f34844w.t1(fL);
                ((ExoPlayer) this.f34844w.getRef()).m(fL);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((f) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class g extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34845u;

        g(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return AudioPlayer.this.new g(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f34845u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            if (AudioPlayer.this.getIsActiveForLockScreen()) {
                AudioControlsService.INSTANCE.a();
            }
            p336xc.O.d(AudioPlayer.this.playerScope, null, 1, null);
            Visualizer visualizer = AudioPlayer.this.visualizer;
            if (visualizer != null) {
                visualizer.release();
            }
            ((ExoPlayer) AudioPlayer.this.getRef()).a();
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((g) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class h extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34847u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f34848v;

        h(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            h hVar = AudioPlayer.this.new h(eVar);
            hVar.f34848v = obj;
            return hVar;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003b  */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
        
            if (p336xc.Y.a(r4, r6) == r0) goto L18;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004b -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r6.f34847u
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r6.f34848v
                Ac.d r1 = (Ac.InterfaceC0652d) r1
                Ma.r.b(r7)
            L15:
                r7 = r1
                goto L2e
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1f:
                java.lang.Object r1 = r6.f34848v
                Ac.d r1 = (Ac.InterfaceC0652d) r1
                Ma.r.b(r7)
                goto L3c
            L27:
                Ma.r.b(r7)
                java.lang.Object r7 = r6.f34848v
                Ac.d r7 = (Ac.InterfaceC0652d) r7
            L2e:
                Ma.D r1 = Ma.D.f10906a
                r6.f34848v = r7
                r6.f34847u = r3
                java.lang.Object r1 = r7.d(r1, r6)
                if (r1 != r0) goto L3b
                goto L4d
            L3b:
                r1 = r7
            L3c:
                expo.modules.audio.AudioPlayer r7 = expo.modules.audio.AudioPlayer.this
                double r4 = expo.modules.audio.AudioPlayer.p0(r7)
                long r4 = (long) r4
                r6.f34848v = r1
                r6.f34847u = r2
                java.lang.Object r7 = p336xc.Y.a(r4, r6)
                if (r7 != r0) goto L15
            L4d:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: expo.modules.audio.AudioPlayer.h.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            return ((h) m(interfaceC0652d, eVar)).t(D.f10906a);
        }
    }

    static final class i extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34850u;

        i(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return AudioPlayer.this.new i(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f34850u;
            if (i10 == 0) {
                r.b(obj);
                AudioPlayer audioPlayer = AudioPlayer.this;
                this.f34850u = 1;
                if (AudioPlayer.l1(audioPlayer, null, this, 1, null) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            return ((i) m(interfaceC0652d, eVar)).t(D.f10906a);
        }
    }

    static final class j extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34852u;

        j(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return AudioPlayer.this.new j(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f34852u;
            if (i10 == 0) {
                r.b(obj);
                if (AudioPlayer.this.playing) {
                    AudioPlayer audioPlayer = AudioPlayer.this;
                    this.f34852u = 1;
                    if (AudioPlayer.l1(audioPlayer, null, this, 1, null) == objE) {
                        return objE;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(D d10, Qa.e eVar) {
            return ((j) m(d10, eVar)).t(D.f10906a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPlayer(Context context, final L9.c cVar, Z1.D d10, double d11) {
        super(new ExoPlayer.b(context).g(context.getMainLooper()).f(C0720b.f3188h, false).i(10000L).h(10000L).e(), cVar);
        n.g(context, "context");
        n.g(cVar, "appContext");
        this.updateInterval = d11;
        String string = UUID.randomUUID().toString();
        n.f(string, "toString(...)");
        this.id = string;
        this.preservesPitch = true;
        this.previousVolume = 1.0f;
        this.playerScope = p336xc.O.a(C3134c0.a());
        this.context = Ma.j.b(new a() { // from class: V8.f
            @Override // p012ab.a
            public final Object invoke() {
                return AudioPlayer.Q0(cVar);
            }
        });
        M0();
        if (d10 != null) {
            o1(d10);
        }
    }

    private final void M0() {
        ((ExoPlayer) getRef()).D(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context Q0(L9.c cVar) throws k {
        Context contextY = cVar.y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    private final void R0() {
        if (this.visualizer == null) {
            Visualizer visualizer = new Visualizer(((ExoPlayer) getRef()).p0());
            visualizer.setCaptureSize(Visualizer.getCaptureSizeRange()[1]);
            visualizer.setDataCaptureListener(new c(), Visualizer.getMaxCaptureRate() / 2, true, false);
            visualizer.setEnabled(true);
            this.visualizer = visualizer;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List W0(byte[] chunk) {
        ArrayList arrayList = new ArrayList(chunk.length);
        for (byte b10 : chunk) {
            arrayList.add(Float.valueOf((float) (((double) ((b10 & 255) - 128)) / 128.0d)));
        }
        return arrayList;
    }

    private final Context X0() {
        return (Context) this.context.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String h1(int state) {
        if (state == 1) {
            return "idle";
        }
        if (state == 2) {
            return "buffering";
        }
        if (state != 3) {
            return state != 4 ? "unknown" : "ended";
        }
        return "ready";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j1(List sample) {
        b("audioSampleUpdate", O.l(v.a("channels", AbstractC1199u.e(O.f(v.a("frames", sample)))), v.a("timestamp", Long.valueOf(((ExoPlayer) getRef()).H0()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object k1(Map map, Qa.e eVar) {
        Object objF = AbstractC3145i.f(C3134c0.c(), new e(map, null), eVar);
        return objF == Ra.b.e() ? objF : D.f10906a;
    }

    static /* synthetic */ Object l1(AudioPlayer audioPlayer, Map map, Qa.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = null;
        }
        return audioPlayer.k1(map, eVar);
    }

    private final void w1() {
        InterfaceC3173w0 interfaceC3173w0 = this.updateJob;
        if (interfaceC3173w0 != null) {
            InterfaceC3173w0.a.a(interfaceC3173w0, null, 1, null);
        }
        this.updateJob = AbstractC0653e.m(AbstractC0653e.o(AbstractC0653e.p(AbstractC0653e.k(new h(null)), new i(null)), new j(null)), this.playerScope);
    }

    public final void N0() {
        if (this.isActiveForLockScreen) {
            AudioControlsService.Companion.d(AudioControlsService.INSTANCE, X0(), null, null, null, 12, null);
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void S() {
        N nU;
        super.S();
        L9.c cVarO = o();
        if (cVarO == null || (nU = cVarO.u()) == null) {
            return;
        }
        AbstractC3149k.d(nU, null, null, new g(null), 3, null);
    }

    public final Map V0() {
        return O.l(v.a("id", this.id), v.a("currentTime", Float.valueOf(Y0())), v.a("playbackState", h1(((ExoPlayer) getRef()).c())), v.a("timeControlStatus", ((ExoPlayer) getRef()).v0() ? "playing" : "paused"), v.a("reasonForWaitingToPlay", null), v.a("mute", Boolean.valueOf(((ExoPlayer) getRef()).g0() == 0.0f)), v.a("duration", Float.valueOf(Z0())), v.a("playing", Boolean.valueOf(((ExoPlayer) getRef()).v0())), v.a("loop", Boolean.valueOf(((ExoPlayer) getRef()).k() == 1)), v.a("didJustFinish", Boolean.valueOf(((ExoPlayer) getRef()).c() == 4)), v.a("isLoaded", Boolean.valueOf(((ExoPlayer) getRef()).c() != 4 ? ((ExoPlayer) getRef()).c() == 3 : true)), v.a("playbackRate", Float.valueOf(((ExoPlayer) getRef()).e().f2942a)), v.a("shouldCorrectPitch", Boolean.valueOf(this.preservesPitch)), v.a("isBuffering", Boolean.valueOf(((ExoPlayer) getRef()).c() == 2)));
    }

    public final float Y0() {
        return ((ExoPlayer) getRef()).H0() / 1000.0f;
    }

    public final float Z0() {
        if (((ExoPlayer) getRef()).getDuration() != -9223372036854775807L) {
            return ((ExoPlayer) getRef()).getDuration() / 1000.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final Function1 getOnPlaybackStateChange() {
        return this.onPlaybackStateChange;
    }

    /* JADX INFO: renamed from: c1, reason: from getter */
    public final boolean getPreservesPitch() {
        return this.preservesPitch;
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public final float getPreviousVolume() {
        return this.previousVolume;
    }

    /* JADX INFO: renamed from: e1, reason: from getter */
    public final boolean getIsActiveForLockScreen() {
        return this.isActiveForLockScreen;
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public final boolean getIsMuted() {
        return this.isMuted;
    }

    /* JADX INFO: renamed from: g1, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    public final void i1(double seekTime) {
        ((ExoPlayer) getRef()).l((long) (seekTime * 1000));
        AbstractC3149k.d(this.playerScope, null, null, new d(null), 3, null);
    }

    public final void m1(boolean z10) {
        this.isActiveForLockScreen = z10;
    }

    public final void n1(boolean active, Metadata metadata, AudioLockScreenOptions options) {
        if (active) {
            this.metadata = metadata;
            AudioControlsService.INSTANCE.c(X0(), this, metadata, options);
        } else if (this.isActiveForLockScreen) {
            AudioControlsService.Companion.d(AudioControlsService.INSTANCE, X0(), null, null, null, 12, null);
        }
    }

    public final void o1(Z1.D source) {
        n.g(source, "source");
        ((ExoPlayer) getRef()).b(source);
        ((ExoPlayer) getRef()).g();
        w1();
    }

    public final void p1(boolean z10) {
        this.isMuted = z10;
    }

    public final void q1(Function1 function1) {
        this.onPlaybackStateChange = function1;
    }

    public final void r1(boolean z10) {
        this.isPaused = z10;
    }

    public final void s1(boolean z10) {
        this.preservesPitch = z10;
    }

    public final void t1(float f10) {
        this.previousVolume = f10;
    }

    public final void u1(boolean enabled) {
        Context contextY;
        L9.c cVarO = o();
        if (cVarO != null && (contextY = cVarO.y()) != null && V0.b.a(contextY, "android.permission.RECORD_AUDIO") != 0) {
            Log.d(f34808K, "'android.permission.RECORD_AUDIO' is required to use audio sampling. Please request this permission and try again.");
            return;
        }
        this.samplingEnabled = enabled;
        if (enabled) {
            R0();
            return;
        }
        Visualizer visualizer = this.visualizer;
        if (visualizer != null) {
            visualizer.release();
        }
        this.visualizer = null;
    }

    public final InterfaceC3173w0 v1(Float volume) {
        N nU;
        L9.c cVarO = o();
        if (cVarO == null || (nU = cVarO.u()) == null) {
            return null;
        }
        return AbstractC3149k.d(nU, null, null, new f(volume, this, null), 3, null);
    }

    public final void x1(Metadata metadata) {
        n.g(metadata, "metadata");
        if (this.isActiveForLockScreen) {
            this.metadata = metadata;
            AudioControlsService.INSTANCE.e(this, metadata);
        }
    }
}
