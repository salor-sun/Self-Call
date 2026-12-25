package expo.modules.audio.service;

import D1.N;
import Ma.D;
import Ma.r;
import Qa.e;
import R2.C1269b;
import R2.C1281c3;
import R2.F6;
import R2.K6;
import R2.O6;
import R2.R4;
import Ra.b;
import Sa.m;
import W8.k;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.audio.AudioLockScreenOptions;
import expo.modules.audio.AudioPlayer;
import expo.modules.audio.service.AudioControlsService;
import java.net.URL;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p177m7.h;
import p336xc.AbstractC3149k;
import p336xc.C3134c0;
import p336xc.O;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 _2\u00020\u0001:\u0002`aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010$J1\u0010-\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000bH\u0002¢\u0006\u0004\b1\u0010\u0003J#\u00105\u001a\u00020\u000b2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000b02H\u0002¢\u0006\u0004\b5\u00106J-\u0010;\u001a\u00020\u000b2\u0006\u00108\u001a\u0002072\u0014\u0010:\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000109\u0012\u0004\u0012\u00020\u000b02H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u0010\u0003R\u0018\u0010A\u001a\u00060>R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010T\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010W\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006b"}, d2 = {"Lexpo/modules/audio/service/AudioControlsService;", "LR2/R4;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "LMa/D;", "onCreate", "LR2/c3;", "session", "", "startInForegroundRequired", "s", "(LR2/c3;Z)V", "LR2/c3$g;", "controllerInfo", "r", "(LR2/c3$g;)LR2/c3;", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "Q", "Landroid/app/PendingIntent;", "N", "()Landroid/app/PendingIntent;", "Landroid/app/Notification;", "O", "()Landroid/app/Notification;", "isPlaying", "e0", "(Z)V", "startInForeground", "Z", "Lexpo/modules/audio/AudioPlayer;", "player", "Lexpo/modules/audio/Metadata;", "metadata", "Lexpo/modules/audio/AudioLockScreenOptions;", "options", "a0", "(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V", "c0", "(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;)V", "P", "Lkotlin/Function1;", "LD1/N;", "block", "f0", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/net/URL;", "url", "Landroid/graphics/Bitmap;", "callback", "T", "(Ljava/net/URL;Lkotlin/jvm/functions/Function1;)V", "S", "Lexpo/modules/audio/service/AudioControlsService$a;", "x", "Lexpo/modules/audio/service/AudioControlsService$a;", "binder", "y", "LR2/c3;", "mediaSession", "z", "Lexpo/modules/audio/Metadata;", "currentMetadata", "A", "Lexpo/modules/audio/AudioPlayer;", "currentPlayer", "B", "Lexpo/modules/audio/AudioLockScreenOptions;", "currentOptions", "Lxc/N;", "C", "Lxc/N;", "scope", "D", "Ljava/net/URL;", "currentArtworkUrl", "E", "Landroid/graphics/Bitmap;", "currentArtwork", "LD1/N$d;", "F", "LD1/N$d;", "playbackListener", "R", "()I", "notificationId", "G", "a", "b", "expo-audio_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class AudioControlsService extends R4 {

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static AudioPlayer f34876H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static expo.modules.audio.Metadata f34877I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static AudioLockScreenOptions f34878J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static volatile AudioControlsService f34879K;

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private AudioPlayer currentPlayer;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private AudioLockScreenOptions currentOptions;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private URL currentArtworkUrl;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private Bitmap currentArtwork;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private N.d playbackListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private C1281c3 mediaSession;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private expo.modules.audio.Metadata currentMetadata;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final a binder = new a();

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final p336xc.N scope = O.a(C3134c0.b());

    public final class a extends Binder {
        public a() {
        }
    }

    /* JADX INFO: renamed from: expo.modules.audio.service.AudioControlsService$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void d(Companion companion, Context context, AudioPlayer audioPlayer, expo.modules.audio.Metadata metadata, AudioLockScreenOptions audioLockScreenOptions, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                metadata = null;
            }
            if ((i10 & 8) != 0) {
                audioLockScreenOptions = null;
            }
            companion.c(context, audioPlayer, metadata, audioLockScreenOptions);
        }

        public final void a() {
            AudioControlsService audioControlsServiceB = b();
            if (audioControlsServiceB != null) {
                audioControlsServiceB.P();
            }
        }

        public final AudioControlsService b() {
            return AudioControlsService.f34879K;
        }

        public final void c(Context context, AudioPlayer audioPlayer, expo.modules.audio.Metadata metadata, AudioLockScreenOptions audioLockScreenOptions) {
            n.g(context, "context");
            AudioControlsService audioControlsServiceB = b();
            if (audioControlsServiceB != null) {
                audioControlsServiceB.a0(audioPlayer, metadata, audioLockScreenOptions);
                return;
            }
            Intent intent = new Intent(context, (Class<?>) AudioControlsService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
            AudioControlsService.f34876H = audioPlayer;
            AudioControlsService.f34877I = metadata;
            AudioControlsService.f34878J = audioLockScreenOptions;
        }

        public final void e(AudioPlayer audioPlayer, expo.modules.audio.Metadata metadata) {
            n.g(audioPlayer, "player");
            AudioControlsService audioControlsServiceB = b();
            if (audioControlsServiceB != null) {
                audioControlsServiceB.c0(audioPlayer, metadata);
            }
        }

        private Companion() {
        }
    }

    static final class c extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34890u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ URL f34891v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1 f34892w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(URL url, Function1 function1, e eVar) {
            super(2, eVar);
            this.f34891v = url;
            this.f34892w = function1;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return new c(this.f34891v, this.f34892w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            b.e();
            if (this.f34890u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            try {
                this.f34892w.c(BitmapFactory.decodeStream(this.f34891v.openConnection().getInputStream()));
            } catch (Exception unused) {
                this.f34892w.c(null);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, e eVar) {
            return ((c) m(n10, eVar)).t(D.f10906a);
        }
    }

    public static final class d implements N.d {
        d() {
        }

        @Override // D1.N.d
        public void H(int i10) {
            AudioControlsService.this.Z(false);
        }

        @Override // D1.N.d
        public void x0(boolean z10) {
            AudioControlsService.this.e0(z10);
            AudioControlsService.this.Z(false);
        }
    }

    private final PendingIntent N() {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage == null) {
            return null;
        }
        return PendingIntent.getActivity(this, 0, launchIntentForPackage, 201326592);
    }

    private final Notification O() {
        String title;
        C1281c3 c1281c3 = this.mediaSession;
        if (c1281c3 == null) {
            return null;
        }
        U0.n.d dVarP = new U0.n.d(this, "expo_audio_channel").p(K6.f14499h);
        expo.modules.audio.Metadata metadata = this.currentMetadata;
        if (metadata == null || (title = metadata.getTitle()) == null) {
            title = "\u200e";
        }
        U0.n.d dVarJ = dVarP.j(title);
        expo.modules.audio.Metadata metadata2 = this.currentMetadata;
        U0.n.d dVarI = dVarJ.i(metadata2 != null ? metadata2.getArtist() : null);
        expo.modules.audio.Metadata metadata3 = this.currentMetadata;
        U0.n.d dVarF = dVarI.r(metadata3 != null ? metadata3.getAlbumTitle() : null).l(this.currentArtwork).h(N()).e(false).f("transport");
        n.f(dVarF, "setCategory(...)");
        dVarF.q(new F6(c1281c3));
        return dVarF.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P() {
        AudioPlayer audioPlayer;
        ExoPlayer exoPlayer;
        AudioPlayer audioPlayer2 = this.currentPlayer;
        if (audioPlayer2 != null) {
            audioPlayer2.m1(false);
        }
        N.d dVar = this.playbackListener;
        if (dVar != null && (audioPlayer = this.currentPlayer) != null && (exoPlayer = (ExoPlayer) audioPlayer.getRef()) != null) {
            exoPlayer.O(dVar);
        }
        this.playbackListener = null;
        this.currentPlayer = null;
        this.currentMetadata = null;
        C1281c3 c1281c3 = this.mediaSession;
        if (c1281c3 != null) {
            c1281c3.p();
        }
        this.mediaSession = null;
        stopForeground(1);
    }

    private final void Q() {
        Object systemService = getSystemService("notification");
        n.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT < 26 || notificationManager.getNotificationChannel("expo_audio_channel") != null) {
            return;
        }
        p290u8.a.a();
        notificationManager.createNotificationChannel(h.a("expo_audio_channel", "expo_audio_channel", 2));
    }

    private final int R() {
        AudioPlayer audioPlayer = this.currentPlayer;
        if (audioPlayer != null) {
            return audioPlayer.hashCode();
        }
        return 369280525;
    }

    private final void S() {
        Object systemService = getSystemService("notification");
        n.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancel(R());
    }

    private final void T(URL url, Function1 callback) {
        if (n.c(url, this.currentArtworkUrl)) {
            return;
        }
        this.currentArtworkUrl = url;
        AbstractC3149k.d(this.scope, null, null, new c(url, callback, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D U(N n10) {
        n.g(n10, "it");
        n10.i();
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D V(N n10) {
        n.g(n10, "it");
        n10.pause();
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D W(N n10) {
        n.g(n10, "player");
        if (n10.v0()) {
            n10.pause();
        } else {
            n10.i();
        }
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D X(N n10) {
        n.g(n10, "player");
        n10.l(n10.H0() + 10000);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D Y(N n10) {
        n.g(n10, "player");
        n10.l(n10.H0() - 10000);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(boolean startInForeground) {
        Object systemService = getSystemService("notification");
        n.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        Notification notificationO = O();
        if (notificationO == null) {
            return;
        }
        if (!startInForeground) {
            notificationManager.notify(R(), notificationO);
        } else if (Build.VERSION.SDK_INT >= 30) {
            startForeground(R(), notificationO, 2);
        } else {
            startForeground(R(), notificationO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(AudioPlayer player, expo.modules.audio.Metadata metadata, AudioLockScreenOptions options) {
        URL artworkUrl;
        AudioPlayer audioPlayer;
        ExoPlayer exoPlayer;
        N.d dVar = this.playbackListener;
        if (dVar != null && (audioPlayer = this.currentPlayer) != null && (exoPlayer = (ExoPlayer) audioPlayer.getRef()) != null) {
            exoPlayer.O(dVar);
        }
        this.playbackListener = null;
        AudioPlayer audioPlayer2 = this.currentPlayer;
        if (audioPlayer2 != null) {
            audioPlayer2.m1(false);
        }
        S();
        this.currentPlayer = player;
        this.currentMetadata = metadata;
        this.currentOptions = options;
        if (metadata != null && (artworkUrl = metadata.getArtworkUrl()) != null) {
            T(artworkUrl, new Function1() { // from class: W8.b
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return AudioControlsService.b0(this.f18223q, (Bitmap) obj);
                }
            });
        }
        if (player != null) {
            player.m1(true);
        }
        if (player == null) {
            P();
            return;
        }
        C1281c3 c1281c3 = this.mediaSession;
        if (c1281c3 != null) {
            c1281c3.p();
        }
        C1281c3 c1281c3B = new C1281c3.b(this, (N) player.getRef()).c(new k()).b();
        n.f(c1281c3B, "build(...)");
        f(c1281c3B);
        this.mediaSession = c1281c3B;
        e0(((ExoPlayer) player.getRef()).v0());
        Z(true);
        d dVar2 = new d();
        this.playbackListener = dVar2;
        ((ExoPlayer) player.getRef()).D(dVar2);
        Z(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D b0(AudioControlsService audioControlsService, Bitmap bitmap) {
        audioControlsService.currentArtwork = bitmap;
        audioControlsService.Z(false);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(AudioPlayer player, expo.modules.audio.Metadata metadata) {
        URL artworkUrl;
        if (!n.c(player, this.currentPlayer) || n.c(metadata, this.currentMetadata)) {
            return;
        }
        this.currentMetadata = metadata;
        if (metadata == null || (artworkUrl = metadata.getArtworkUrl()) == null) {
            Z(false);
        } else {
            T(artworkUrl, new Function1() { // from class: W8.h
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return AudioControlsService.d0(this.f18224q, (Bitmap) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D d0(AudioControlsService audioControlsService, Bitmap bitmap) {
        audioControlsService.currentArtwork = bitmap;
        audioControlsService.Z(false);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0(boolean isPlaying) {
        C1281c3 c1281c3 = this.mediaSession;
        if (c1281c3 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        AudioLockScreenOptions audioLockScreenOptions = this.currentOptions;
        if (audioLockScreenOptions != null && audioLockScreenOptions.getShowSeekBackward()) {
            C1269b c1269bA = new C1269b.C0207b(57410).b("Seek Backward").c(true).g(new O6("expo.modules.audio.action.SEEK_REWIND", Bundle.EMPTY)).a();
            n.f(c1269bA, "build(...)");
            arrayList.add(c1269bA);
        }
        C1269b c1269bA2 = new C1269b.C0207b(isPlaying ? 57396 : 57399).b(isPlaying ? "Pause" : "Play").c(true).f(1).a();
        n.f(c1269bA2, "build(...)");
        arrayList.add(c1269bA2);
        AudioLockScreenOptions audioLockScreenOptions2 = this.currentOptions;
        if (audioLockScreenOptions2 != null && audioLockScreenOptions2.getShowSeekForward()) {
            C1269b c1269bA3 = new C1269b.C0207b(63220).b("Seek Forward").c(true).g(new O6("expo.modules.audio.action.SEEK_FORWARD", Bundle.EMPTY)).a();
            n.f(c1269bA3, "build(...)");
            arrayList.add(c1269bA3);
        }
        c1281c3.q(arrayList);
    }

    private final void f0(final Function1 block) {
        final ExoPlayer exoPlayer;
        AudioPlayer audioPlayer = this.currentPlayer;
        if (audioPlayer == null || (exoPlayer = (ExoPlayer) audioPlayer.getRef()) == null) {
            return;
        }
        Looper looperO0 = exoPlayer.O0();
        n.f(looperO0, "getApplicationLooper(...)");
        if (n.c(Looper.myLooper(), looperO0)) {
            block.c(exoPlayer);
        } else {
            new Handler(looperO0).post(new Runnable() { // from class: W8.i
                @Override // java.lang.Runnable
                public final void run() {
                    AudioControlsService.g0(block, exoPlayer);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(Function1 function1, ExoPlayer exoPlayer) {
        function1.c(exoPlayer);
    }

    @Override // R2.R4, android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder iBinderOnBind = super.onBind(intent);
        return iBinderOnBind == null ? this.binder : iBinderOnBind;
    }

    @Override // R2.R4, android.app.Service
    public void onCreate() {
        super.onCreate();
        f34879K = this;
        Q();
        AudioPlayer audioPlayer = f34876H;
        if (audioPlayer != null) {
            a0(audioPlayer, f34877I, f34878J);
            f34876H = null;
            f34877I = null;
        }
    }

    @Override // R2.R4, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f34879K = null;
        try {
            O.d(this.scope, null, 1, null);
        } catch (Exception unused) {
        }
        C1281c3 c1281c3 = this.mediaSession;
        if (c1281c3 != null) {
            c1281c3.p();
        }
        this.currentPlayer = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // R2.R4, android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -2041083429:
                    if (action.equals("expo.modules.audio.action.SEEK_FORWARD")) {
                        f0(new Function1() { // from class: W8.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj) {
                                return AudioControlsService.X((N) obj);
                            }
                        });
                    }
                    break;
                case -1106621831:
                    if (action.equals("expo.modules.audio.action.PAUSE")) {
                        f0(new Function1() { // from class: W8.d
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj) {
                                return AudioControlsService.V((N) obj);
                            }
                        });
                    }
                    break;
                case 181479185:
                    if (action.equals("expo.modules.audio.action.TOGGLE")) {
                        f0(new Function1() { // from class: W8.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj) {
                                return AudioControlsService.W((N) obj);
                            }
                        });
                    }
                    break;
                case 407156421:
                    if (action.equals("expo.modules.audio.action.SEEK_REWIND")) {
                        f0(new Function1() { // from class: W8.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj) {
                                return AudioControlsService.Y((N) obj);
                            }
                        });
                    }
                    break;
                case 657049137:
                    if (action.equals("expo.modules.audio.action.PLAY")) {
                        f0(new Function1() { // from class: W8.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj) {
                                return AudioControlsService.U((N) obj);
                            }
                        });
                    }
                    break;
            }
        }
        Z(false);
        return super.onStartCommand(intent, flags, startId);
    }

    @Override // R2.R4
    public C1281c3 r(C1281c3.g controllerInfo) {
        n.g(controllerInfo, "controllerInfo");
        return this.mediaSession;
    }

    @Override // R2.R4
    public void s(C1281c3 session, boolean startInForegroundRequired) {
        n.g(session, "session");
        Z(startInForegroundRequired);
    }
}
