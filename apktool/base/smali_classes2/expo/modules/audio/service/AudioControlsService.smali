.class public final Lexpo/modules/audio/service/AudioControlsService;
.super LR2/R4;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/audio/service/AudioControlsService$a;,
        Lexpo/modules/audio/service/AudioControlsService$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 _2\u00020\u0001:\u0002`aB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u0003J\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0003J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008&\u0010$J1\u0010-\u001a\u00020\u000b2\u0008\u0010(\u001a\u0004\u0018\u00010\'2\n\u0008\u0002\u0010*\u001a\u0004\u0018\u00010)2\n\u0008\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0002\u00a2\u0006\u0004\u0008-\u0010.J!\u0010/\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\'2\u0008\u0010*\u001a\u0004\u0018\u00010)H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u00081\u0010\u0003J#\u00105\u001a\u00020\u000b2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000b02H\u0002\u00a2\u0006\u0004\u00085\u00106J-\u0010;\u001a\u00020\u000b2\u0006\u00108\u001a\u0002072\u0014\u0010:\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000109\u0012\u0004\u0012\u00020\u000b02H\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010=\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008=\u0010\u0003R\u0018\u0010A\u001a\u00060>R\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u0018\u0010T\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\u0018\u0010W\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR\u0014\u0010^\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010]\u00a8\u0006b"
    }
    d2 = {
        "Lexpo/modules/audio/service/AudioControlsService;",
        "LR2/R4;",
        "<init>",
        "()V",
        "Landroid/content/Intent;",
        "intent",
        "",
        "flags",
        "startId",
        "onStartCommand",
        "(Landroid/content/Intent;II)I",
        "LMa/D;",
        "onCreate",
        "LR2/c3;",
        "session",
        "",
        "startInForegroundRequired",
        "s",
        "(LR2/c3;Z)V",
        "LR2/c3$g;",
        "controllerInfo",
        "r",
        "(LR2/c3$g;)LR2/c3;",
        "Landroid/os/IBinder;",
        "onBind",
        "(Landroid/content/Intent;)Landroid/os/IBinder;",
        "onDestroy",
        "Q",
        "Landroid/app/PendingIntent;",
        "N",
        "()Landroid/app/PendingIntent;",
        "Landroid/app/Notification;",
        "O",
        "()Landroid/app/Notification;",
        "isPlaying",
        "e0",
        "(Z)V",
        "startInForeground",
        "Z",
        "Lexpo/modules/audio/AudioPlayer;",
        "player",
        "Lexpo/modules/audio/Metadata;",
        "metadata",
        "Lexpo/modules/audio/AudioLockScreenOptions;",
        "options",
        "a0",
        "(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V",
        "c0",
        "(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;)V",
        "P",
        "Lkotlin/Function1;",
        "LD1/N;",
        "block",
        "f0",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Ljava/net/URL;",
        "url",
        "Landroid/graphics/Bitmap;",
        "callback",
        "T",
        "(Ljava/net/URL;Lkotlin/jvm/functions/Function1;)V",
        "S",
        "Lexpo/modules/audio/service/AudioControlsService$a;",
        "x",
        "Lexpo/modules/audio/service/AudioControlsService$a;",
        "binder",
        "y",
        "LR2/c3;",
        "mediaSession",
        "z",
        "Lexpo/modules/audio/Metadata;",
        "currentMetadata",
        "A",
        "Lexpo/modules/audio/AudioPlayer;",
        "currentPlayer",
        "B",
        "Lexpo/modules/audio/AudioLockScreenOptions;",
        "currentOptions",
        "Lxc/N;",
        "C",
        "Lxc/N;",
        "scope",
        "D",
        "Ljava/net/URL;",
        "currentArtworkUrl",
        "E",
        "Landroid/graphics/Bitmap;",
        "currentArtwork",
        "LD1/N$d;",
        "F",
        "LD1/N$d;",
        "playbackListener",
        "R",
        "()I",
        "notificationId",
        "G",
        "a",
        "b",
        "expo-audio_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final G:Lexpo/modules/audio/service/AudioControlsService$b;

.field private static H:Lexpo/modules/audio/AudioPlayer;

.field private static I:Lexpo/modules/audio/Metadata;

.field private static J:Lexpo/modules/audio/AudioLockScreenOptions;

.field private static volatile K:Lexpo/modules/audio/service/AudioControlsService;


# instance fields
.field private A:Lexpo/modules/audio/AudioPlayer;

.field private B:Lexpo/modules/audio/AudioLockScreenOptions;

.field private final C:Lxc/N;

.field private D:Ljava/net/URL;

.field private E:Landroid/graphics/Bitmap;

.field private F:LD1/N$d;

.field private final x:Lexpo/modules/audio/service/AudioControlsService$a;

.field private y:LR2/c3;

.field private z:Lexpo/modules/audio/Metadata;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lexpo/modules/audio/service/AudioControlsService$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lexpo/modules/audio/service/AudioControlsService$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lexpo/modules/audio/service/AudioControlsService;->G:Lexpo/modules/audio/service/AudioControlsService$b;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LR2/R4;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lexpo/modules/audio/service/AudioControlsService$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lexpo/modules/audio/service/AudioControlsService$a;-><init>(Lexpo/modules/audio/service/AudioControlsService;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->x:Lexpo/modules/audio/service/AudioControlsService$a;

    .line 10
    .line 11
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lxc/O;->a(LQa/i;)Lxc/N;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->C:Lxc/N;

    .line 20
    .line 21
    return-void
.end method

.method public static synthetic A(LD1/N;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/audio/service/AudioControlsService;->W(LD1/N;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic B(LD1/N;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/audio/service/AudioControlsService;->V(LD1/N;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic C(LD1/N;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/audio/service/AudioControlsService;->Y(LD1/N;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic D(Lexpo/modules/audio/service/AudioControlsService;Landroid/graphics/Bitmap;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lexpo/modules/audio/service/AudioControlsService;->d0(Lexpo/modules/audio/service/AudioControlsService;Landroid/graphics/Bitmap;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic E(Lexpo/modules/audio/service/AudioControlsService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService;->P()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic F()Lexpo/modules/audio/service/AudioControlsService;
    .locals 1

    .line 1
    sget-object v0, Lexpo/modules/audio/service/AudioControlsService;->K:Lexpo/modules/audio/service/AudioControlsService;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic G(Lexpo/modules/audio/service/AudioControlsService;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lexpo/modules/audio/service/AudioControlsService;->Z(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic H(Lexpo/modules/audio/service/AudioControlsService;Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lexpo/modules/audio/service/AudioControlsService;->a0(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic I(Lexpo/modules/audio/Metadata;)V
    .locals 0

    .line 1
    sput-object p0, Lexpo/modules/audio/service/AudioControlsService;->I:Lexpo/modules/audio/Metadata;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic J(Lexpo/modules/audio/AudioLockScreenOptions;)V
    .locals 0

    .line 1
    sput-object p0, Lexpo/modules/audio/service/AudioControlsService;->J:Lexpo/modules/audio/AudioLockScreenOptions;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic K(Lexpo/modules/audio/AudioPlayer;)V
    .locals 0

    .line 1
    sput-object p0, Lexpo/modules/audio/service/AudioControlsService;->H:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic L(Lexpo/modules/audio/service/AudioControlsService;Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lexpo/modules/audio/service/AudioControlsService;->c0(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic M(Lexpo/modules/audio/service/AudioControlsService;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lexpo/modules/audio/service/AudioControlsService;->e0(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final N()Landroid/app/PendingIntent;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return-object v0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    const/high16 v2, 0xc000000

    .line 19
    .line 20
    invoke-static {p0, v1, v0, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method private final O()Landroid/app/Notification;
    .locals 4

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->y:LR2/c3;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    new-instance v2, LU0/n$d;

    .line 8
    .line 9
    const-string v3, "expo_audio_channel"

    .line 10
    .line 11
    invoke-direct {v2, p0, v3}, LU0/n$d;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget v3, LR2/K6;->h:I

    .line 15
    .line 16
    invoke-virtual {v2, v3}, LU0/n$d;->p(I)LU0/n$d;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-object v3, p0, Lexpo/modules/audio/service/AudioControlsService;->z:Lexpo/modules/audio/Metadata;

    .line 21
    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    invoke-virtual {v3}, Lexpo/modules/audio/Metadata;->getTitle()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    if-nez v3, :cond_2

    .line 29
    .line 30
    :cond_1
    const-string v3, "\u200e"

    .line 31
    .line 32
    :cond_2
    invoke-virtual {v2, v3}, LU0/n$d;->j(Ljava/lang/CharSequence;)LU0/n$d;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object v3, p0, Lexpo/modules/audio/service/AudioControlsService;->z:Lexpo/modules/audio/Metadata;

    .line 37
    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    invoke-virtual {v3}, Lexpo/modules/audio/Metadata;->getArtist()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    move-object v3, v1

    .line 46
    :goto_0
    invoke-virtual {v2, v3}, LU0/n$d;->i(Ljava/lang/CharSequence;)LU0/n$d;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iget-object v3, p0, Lexpo/modules/audio/service/AudioControlsService;->z:Lexpo/modules/audio/Metadata;

    .line 51
    .line 52
    if-eqz v3, :cond_4

    .line 53
    .line 54
    invoke-virtual {v3}, Lexpo/modules/audio/Metadata;->getAlbumTitle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    :cond_4
    invoke-virtual {v2, v1}, LU0/n$d;->r(Ljava/lang/CharSequence;)LU0/n$d;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iget-object v2, p0, Lexpo/modules/audio/service/AudioControlsService;->E:Landroid/graphics/Bitmap;

    .line 63
    .line 64
    invoke-virtual {v1, v2}, LU0/n$d;->l(Landroid/graphics/Bitmap;)LU0/n$d;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService;->N()Landroid/app/PendingIntent;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v1, v2}, LU0/n$d;->h(Landroid/app/PendingIntent;)LU0/n$d;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const/4 v2, 0x0

    .line 77
    invoke-virtual {v1, v2}, LU0/n$d;->e(Z)LU0/n$d;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-string v2, "transport"

    .line 82
    .line 83
    invoke-virtual {v1, v2}, LU0/n$d;->f(Ljava/lang/String;)LU0/n$d;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    const-string v2, "setCategory(...)"

    .line 88
    .line 89
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    new-instance v2, LR2/F6;

    .line 93
    .line 94
    invoke-direct {v2, v0}, LR2/F6;-><init>(LR2/c3;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v2}, LU0/n$d;->q(LU0/n$e;)LU0/n$d;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1}, LU0/n$d;->b()Landroid/app/Notification;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    return-object v0
.end method

.method private final P()V
    .locals 2

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->A:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lexpo/modules/audio/AudioPlayer;->m1(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->F:LD1/N$d;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, Lexpo/modules/audio/service/AudioControlsService;->A:Lexpo/modules/audio/AudioPlayer;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v1, v0}, LD1/N;->O(LD1/N$d;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    iput-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->F:LD1/N$d;

    .line 30
    .line 31
    iput-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->A:Lexpo/modules/audio/AudioPlayer;

    .line 32
    .line 33
    iput-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->z:Lexpo/modules/audio/Metadata;

    .line 34
    .line 35
    iget-object v1, p0, Lexpo/modules/audio/service/AudioControlsService;->y:LR2/c3;

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {v1}, LR2/c3;->p()V

    .line 40
    .line 41
    .line 42
    :cond_2
    iput-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->y:LR2/c3;

    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(I)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private final Q()V
    .locals 3

    .line 1
    const-string v0, "notification"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "null cannot be cast to non-null type android.app.NotificationManager"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Landroid/app/NotificationManager;

    .line 13
    .line 14
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v2, 0x1a

    .line 17
    .line 18
    if-lt v1, v2, :cond_0

    .line 19
    .line 20
    const-string v1, "expo_audio_channel"

    .line 21
    .line 22
    invoke-static {v0, v1}, Lm7/d;->a(Landroid/app/NotificationManager;Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    invoke-static {}, Lu8/a;->a()V

    .line 29
    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    invoke-static {v1, v1, v2}, Lm7/h;->a(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {v0, v1}, Lm7/e;->a(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method private final R()I
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->A:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const v0, 0x1602c60d

    .line 11
    .line 12
    .line 13
    return v0
.end method

.method private final S()V
    .locals 2

    .line 1
    const-string v0, "notification"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "null cannot be cast to non-null type android.app.NotificationManager"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Landroid/app/NotificationManager;

    .line 13
    .line 14
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService;->R()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->cancel(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private final T(Ljava/net/URL;Lkotlin/jvm/functions/Function1;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->D:Ljava/net/URL;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lexpo/modules/audio/service/AudioControlsService;->D:Ljava/net/URL;

    .line 10
    .line 11
    iget-object v1, p0, Lexpo/modules/audio/service/AudioControlsService;->C:Lxc/N;

    .line 12
    .line 13
    new-instance v4, Lexpo/modules/audio/service/AudioControlsService$c;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-direct {v4, p1, p2, v0}, Lexpo/modules/audio/service/AudioControlsService$c;-><init>(Ljava/net/URL;Lkotlin/jvm/functions/Function1;LQa/e;)V

    .line 17
    .line 18
    .line 19
    const/4 v5, 0x3

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-static/range {v1 .. v6}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method private static final U(LD1/N;)LMa/D;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LD1/N;->i()V

    .line 7
    .line 8
    .line 9
    sget-object p0, LMa/D;->a:LMa/D;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final V(LD1/N;)LMa/D;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LD1/N;->pause()V

    .line 7
    .line 8
    .line 9
    sget-object p0, LMa/D;->a:LMa/D;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final W(LD1/N;)LMa/D;
    .locals 1

    .line 1
    const-string v0, "player"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LD1/N;->v0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, LD1/N;->pause()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-interface {p0}, LD1/N;->i()V

    .line 17
    .line 18
    .line 19
    :goto_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 20
    .line 21
    return-object p0
.end method

.method private static final X(LD1/N;)LMa/D;
    .locals 4

    .line 1
    const-string v0, "player"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LD1/N;->H0()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const-wide/16 v2, 0x2710

    .line 11
    .line 12
    add-long/2addr v0, v2

    .line 13
    invoke-interface {p0, v0, v1}, LD1/N;->l(J)V

    .line 14
    .line 15
    .line 16
    sget-object p0, LMa/D;->a:LMa/D;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final Y(LD1/N;)LMa/D;
    .locals 4

    .line 1
    const-string v0, "player"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LD1/N;->H0()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const-wide/16 v2, 0x2710

    .line 11
    .line 12
    sub-long/2addr v0, v2

    .line 13
    invoke-interface {p0, v0, v1}, LD1/N;->l(J)V

    .line 14
    .line 15
    .line 16
    sget-object p0, LMa/D;->a:LMa/D;

    .line 17
    .line 18
    return-object p0
.end method

.method private final Z(Z)V
    .locals 2

    .line 1
    const-string v0, "notification"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "null cannot be cast to non-null type android.app.NotificationManager"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Landroid/app/NotificationManager;

    .line 13
    .line 14
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService;->O()Landroid/app/Notification;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    if-eqz p1, :cond_2

    .line 22
    .line 23
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v0, 0x1e

    .line 26
    .line 27
    if-lt p1, v0, :cond_1

    .line 28
    .line 29
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService;->R()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 v0, 0x2

    .line 34
    invoke-static {p0, p1, v1, v0}, LW8/a;->a(Lexpo/modules/audio/service/AudioControlsService;ILandroid/app/Notification;I)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService;->R()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-virtual {p0, p1, v1}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService;->R()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    invoke-virtual {v0, p1, v1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private final a0(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->F:LD1/N$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lexpo/modules/audio/service/AudioControlsService;->A:Lexpo/modules/audio/AudioPlayer;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v1, v0}, LD1/N;->O(LD1/N$d;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->F:LD1/N$d;

    .line 22
    .line 23
    iget-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->A:Lexpo/modules/audio/AudioPlayer;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lexpo/modules/audio/AudioPlayer;->m1(Z)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService;->S()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lexpo/modules/audio/service/AudioControlsService;->A:Lexpo/modules/audio/AudioPlayer;

    .line 35
    .line 36
    iput-object p2, p0, Lexpo/modules/audio/service/AudioControlsService;->z:Lexpo/modules/audio/Metadata;

    .line 37
    .line 38
    iput-object p3, p0, Lexpo/modules/audio/service/AudioControlsService;->B:Lexpo/modules/audio/AudioLockScreenOptions;

    .line 39
    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p2}, Lexpo/modules/audio/Metadata;->getArtworkUrl()Ljava/net/URL;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    if-eqz p2, :cond_2

    .line 47
    .line 48
    new-instance p3, LW8/b;

    .line 49
    .line 50
    invoke-direct {p3, p0}, LW8/b;-><init>(Lexpo/modules/audio/service/AudioControlsService;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, p2, p3}, Lexpo/modules/audio/service/AudioControlsService;->T(Ljava/net/URL;Lkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    const/4 p2, 0x1

    .line 57
    if-eqz p1, :cond_3

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lexpo/modules/audio/AudioPlayer;->m1(Z)V

    .line 60
    .line 61
    .line 62
    :cond_3
    if-eqz p1, :cond_5

    .line 63
    .line 64
    iget-object p3, p0, Lexpo/modules/audio/service/AudioControlsService;->y:LR2/c3;

    .line 65
    .line 66
    if-eqz p3, :cond_4

    .line 67
    .line 68
    invoke-virtual {p3}, LR2/c3;->p()V

    .line 69
    .line 70
    .line 71
    :cond_4
    new-instance p3, LR2/c3$b;

    .line 72
    .line 73
    invoke-virtual {p1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, LD1/N;

    .line 78
    .line 79
    invoke-direct {p3, p0, v0}, LR2/c3$b;-><init>(Landroid/content/Context;LD1/N;)V

    .line 80
    .line 81
    .line 82
    new-instance v0, LW8/k;

    .line 83
    .line 84
    invoke-direct {v0}, LW8/k;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p3, v0}, LR2/c3$b;->c(LR2/c3$d;)LR2/c3$b;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    invoke-virtual {p3}, LR2/c3$b;->b()LR2/c3;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    const-string v0, "build(...)"

    .line 96
    .line 97
    invoke-static {p3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, p3}, LR2/R4;->f(LR2/c3;)V

    .line 101
    .line 102
    .line 103
    iput-object p3, p0, Lexpo/modules/audio/service/AudioControlsService;->y:LR2/c3;

    .line 104
    .line 105
    invoke-virtual {p1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p3

    .line 109
    check-cast p3, Landroidx/media3/exoplayer/ExoPlayer;

    .line 110
    .line 111
    invoke-interface {p3}, LD1/N;->v0()Z

    .line 112
    .line 113
    .line 114
    move-result p3

    .line 115
    invoke-direct {p0, p3}, Lexpo/modules/audio/service/AudioControlsService;->e0(Z)V

    .line 116
    .line 117
    .line 118
    invoke-direct {p0, p2}, Lexpo/modules/audio/service/AudioControlsService;->Z(Z)V

    .line 119
    .line 120
    .line 121
    new-instance p2, Lexpo/modules/audio/service/AudioControlsService$d;

    .line 122
    .line 123
    invoke-direct {p2, p0}, Lexpo/modules/audio/service/AudioControlsService$d;-><init>(Lexpo/modules/audio/service/AudioControlsService;)V

    .line 124
    .line 125
    .line 126
    iput-object p2, p0, Lexpo/modules/audio/service/AudioControlsService;->F:LD1/N$d;

    .line 127
    .line 128
    invoke-virtual {p1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    check-cast p1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 133
    .line 134
    invoke-interface {p1, p2}, LD1/N;->D(LD1/N$d;)V

    .line 135
    .line 136
    .line 137
    invoke-direct {p0, v1}, Lexpo/modules/audio/service/AudioControlsService;->Z(Z)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_5
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService;->P()V

    .line 142
    .line 143
    .line 144
    return-void
.end method

.method private static final b0(Lexpo/modules/audio/service/AudioControlsService;Landroid/graphics/Bitmap;)LMa/D;
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/audio/service/AudioControlsService;->E:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lexpo/modules/audio/service/AudioControlsService;->Z(Z)V

    .line 5
    .line 6
    .line 7
    sget-object p0, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    return-object p0
.end method

.method private final c0(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->A:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    iget-object p1, p0, Lexpo/modules/audio/service/AudioControlsService;->z:Lexpo/modules/audio/Metadata;

    .line 10
    .line 11
    invoke-static {p2, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iput-object p2, p0, Lexpo/modules/audio/service/AudioControlsService;->z:Lexpo/modules/audio/Metadata;

    .line 19
    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    invoke-virtual {p2}, Lexpo/modules/audio/Metadata;->getArtworkUrl()Ljava/net/URL;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    new-instance p2, LW8/h;

    .line 29
    .line 30
    invoke-direct {p2, p0}, LW8/h;-><init>(Lexpo/modules/audio/service/AudioControlsService;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0, p1, p2}, Lexpo/modules/audio/service/AudioControlsService;->T(Ljava/net/URL;Lkotlin/jvm/functions/Function1;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    invoke-direct {p0, p1}, Lexpo/modules/audio/service/AudioControlsService;->Z(Z)V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_0
    return-void
.end method

.method private static final d0(Lexpo/modules/audio/service/AudioControlsService;Landroid/graphics/Bitmap;)LMa/D;
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/audio/service/AudioControlsService;->E:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lexpo/modules/audio/service/AudioControlsService;->Z(Z)V

    .line 5
    .line 6
    .line 7
    sget-object p0, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    return-object p0
.end method

.method private final e0(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->y:LR2/c3;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lexpo/modules/audio/service/AudioControlsService;->B:Lexpo/modules/audio/AudioLockScreenOptions;

    .line 12
    .line 13
    const-string v3, "build(...)"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v2}, Lexpo/modules/audio/AudioLockScreenOptions;->getShowSeekBackward()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-ne v2, v4, :cond_1

    .line 23
    .line 24
    new-instance v2, LR2/b$b;

    .line 25
    .line 26
    const v5, 0xe042

    .line 27
    .line 28
    .line 29
    invoke-direct {v2, v5}, LR2/b$b;-><init>(I)V

    .line 30
    .line 31
    .line 32
    const-string v5, "Seek Backward"

    .line 33
    .line 34
    invoke-virtual {v2, v5}, LR2/b$b;->b(Ljava/lang/CharSequence;)LR2/b$b;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2, v4}, LR2/b$b;->c(Z)LR2/b$b;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    new-instance v5, LR2/O6;

    .line 43
    .line 44
    const-string v6, "expo.modules.audio.action.SEEK_REWIND"

    .line 45
    .line 46
    sget-object v7, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-direct {v5, v6, v7}, LR2/O6;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v5}, LR2/b$b;->g(LR2/O6;)LR2/b$b;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2}, LR2/b$b;->a()LR2/b;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {v2, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    :cond_1
    new-instance v2, LR2/b$b;

    .line 66
    .line 67
    if-eqz p1, :cond_2

    .line 68
    .line 69
    const v5, 0xe034

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    const v5, 0xe037

    .line 74
    .line 75
    .line 76
    :goto_0
    invoke-direct {v2, v5}, LR2/b$b;-><init>(I)V

    .line 77
    .line 78
    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    const-string p1, "Pause"

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    const-string p1, "Play"

    .line 85
    .line 86
    :goto_1
    invoke-virtual {v2, p1}, LR2/b$b;->b(Ljava/lang/CharSequence;)LR2/b$b;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1, v4}, LR2/b$b;->c(Z)LR2/b$b;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p1, v4}, LR2/b$b;->f(I)LR2/b$b;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, LR2/b$b;->a()LR2/b;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-static {p1, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lexpo/modules/audio/service/AudioControlsService;->B:Lexpo/modules/audio/AudioLockScreenOptions;

    .line 109
    .line 110
    if-eqz p1, :cond_4

    .line 111
    .line 112
    invoke-virtual {p1}, Lexpo/modules/audio/AudioLockScreenOptions;->getShowSeekForward()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-ne p1, v4, :cond_4

    .line 117
    .line 118
    new-instance p1, LR2/b$b;

    .line 119
    .line 120
    const v2, 0xf6f4

    .line 121
    .line 122
    .line 123
    invoke-direct {p1, v2}, LR2/b$b;-><init>(I)V

    .line 124
    .line 125
    .line 126
    const-string v2, "Seek Forward"

    .line 127
    .line 128
    invoke-virtual {p1, v2}, LR2/b$b;->b(Ljava/lang/CharSequence;)LR2/b$b;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1, v4}, LR2/b$b;->c(Z)LR2/b$b;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    new-instance v2, LR2/O6;

    .line 137
    .line 138
    const-string v4, "expo.modules.audio.action.SEEK_FORWARD"

    .line 139
    .line 140
    sget-object v5, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 141
    .line 142
    invoke-direct {v2, v4, v5}, LR2/O6;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1, v2}, LR2/b$b;->g(LR2/O6;)LR2/b$b;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1}, LR2/b$b;->a()LR2/b;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-static {p1, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    :cond_4
    invoke-virtual {v0, v1}, LR2/c3;->q(Ljava/util/List;)V

    .line 160
    .line 161
    .line 162
    return-void
.end method

.method private final f0(Lkotlin/jvm/functions/Function1;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->A:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {v0}, LD1/N;->O0()Landroid/os/Looper;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "getApplicationLooper(...)"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v2, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    new-instance v2, Landroid/os/Handler;

    .line 38
    .line 39
    invoke-direct {v2, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 40
    .line 41
    .line 42
    new-instance v1, LW8/i;

    .line 43
    .line 44
    invoke-direct {v1, p1, v0}, LW8/i;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/media3/exoplayer/ExoPlayer;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void
.end method

.method private static final g0(Lkotlin/jvm/functions/Function1;Landroidx/media3/exoplayer/ExoPlayer;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Lexpo/modules/audio/service/AudioControlsService;Landroid/graphics/Bitmap;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lexpo/modules/audio/service/AudioControlsService;->b0(Lexpo/modules/audio/service/AudioControlsService;Landroid/graphics/Bitmap;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic x(LD1/N;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/audio/service/AudioControlsService;->U(LD1/N;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic y(Lkotlin/jvm/functions/Function1;Landroidx/media3/exoplayer/ExoPlayer;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lexpo/modules/audio/service/AudioControlsService;->g0(Lkotlin/jvm/functions/Function1;Landroidx/media3/exoplayer/ExoPlayer;)V

    return-void
.end method

.method public static synthetic z(LD1/N;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/audio/service/AudioControlsService;->X(LD1/N;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    invoke-super {p0, p1}, LR2/R4;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lexpo/modules/audio/service/AudioControlsService;->x:Lexpo/modules/audio/service/AudioControlsService$a;

    .line 8
    .line 9
    :cond_0
    return-object p1
.end method

.method public onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, LR2/R4;->onCreate()V

    .line 2
    .line 3
    .line 4
    sput-object p0, Lexpo/modules/audio/service/AudioControlsService;->K:Lexpo/modules/audio/service/AudioControlsService;

    .line 5
    .line 6
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService;->Q()V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lexpo/modules/audio/service/AudioControlsService;->H:Lexpo/modules/audio/AudioPlayer;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v1, Lexpo/modules/audio/service/AudioControlsService;->I:Lexpo/modules/audio/Metadata;

    .line 14
    .line 15
    sget-object v2, Lexpo/modules/audio/service/AudioControlsService;->J:Lexpo/modules/audio/AudioLockScreenOptions;

    .line 16
    .line 17
    invoke-direct {p0, v0, v1, v2}, Lexpo/modules/audio/service/AudioControlsService;->a0(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    sput-object v0, Lexpo/modules/audio/service/AudioControlsService;->H:Lexpo/modules/audio/AudioPlayer;

    .line 22
    .line 23
    sput-object v0, Lexpo/modules/audio/service/AudioControlsService;->I:Lexpo/modules/audio/Metadata;

    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public onDestroy()V
    .locals 3

    .line 1
    invoke-super {p0}, LR2/R4;->onDestroy()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    sput-object v0, Lexpo/modules/audio/service/AudioControlsService;->K:Lexpo/modules/audio/service/AudioControlsService;

    .line 6
    .line 7
    :try_start_0
    iget-object v1, p0, Lexpo/modules/audio/service/AudioControlsService;->C:Lxc/N;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-static {v1, v0, v2, v0}, Lxc/O;->d(Lxc/N;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    :catch_0
    iget-object v1, p0, Lexpo/modules/audio/service/AudioControlsService;->y:LR2/c3;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, LR2/c3;->p()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iput-object v0, p0, Lexpo/modules/audio/service/AudioControlsService;->A:Lexpo/modules/audio/AudioPlayer;

    .line 21
    .line 22
    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-eqz v0, :cond_6

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sparse-switch v1, :sswitch_data_0

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :sswitch_0
    const-string v1, "expo.modules.audio.action.PLAY"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    new-instance v0, LW8/c;

    .line 29
    .line 30
    invoke-direct {v0}, LW8/c;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0, v0}, Lexpo/modules/audio/service/AudioControlsService;->f0(Lkotlin/jvm/functions/Function1;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :sswitch_1
    const-string v1, "expo.modules.audio.action.SEEK_REWIND"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    new-instance v0, LW8/g;

    .line 47
    .line 48
    invoke-direct {v0}, LW8/g;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0, v0}, Lexpo/modules/audio/service/AudioControlsService;->f0(Lkotlin/jvm/functions/Function1;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :sswitch_2
    const-string v1, "expo.modules.audio.action.TOGGLE"

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_3

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    new-instance v0, LW8/e;

    .line 65
    .line 66
    invoke-direct {v0}, LW8/e;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-direct {p0, v0}, Lexpo/modules/audio/service/AudioControlsService;->f0(Lkotlin/jvm/functions/Function1;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :sswitch_3
    const-string v1, "expo.modules.audio.action.PAUSE"

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    new-instance v0, LW8/d;

    .line 83
    .line 84
    invoke-direct {v0}, LW8/d;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-direct {p0, v0}, Lexpo/modules/audio/service/AudioControlsService;->f0(Lkotlin/jvm/functions/Function1;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :sswitch_4
    const-string v1, "expo.modules.audio.action.SEEK_FORWARD"

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_5

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_5
    new-instance v0, LW8/f;

    .line 101
    .line 102
    invoke-direct {v0}, LW8/f;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-direct {p0, v0}, Lexpo/modules/audio/service/AudioControlsService;->f0(Lkotlin/jvm/functions/Function1;)V

    .line 106
    .line 107
    .line 108
    :cond_6
    :goto_1
    const/4 v0, 0x0

    .line 109
    invoke-direct {p0, v0}, Lexpo/modules/audio/service/AudioControlsService;->Z(Z)V

    .line 110
    .line 111
    .line 112
    invoke-super {p0, p1, p2, p3}, LR2/R4;->onStartCommand(Landroid/content/Intent;II)I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    return p1

    .line 117
    :sswitch_data_0
    .sparse-switch
        -0x79a87625 -> :sswitch_4
        -0x41f5b587 -> :sswitch_3
        0xad12711 -> :sswitch_2
        0x1844b6c5 -> :sswitch_1
        0x2729c631 -> :sswitch_0
    .end sparse-switch
.end method

.method public r(LR2/c3$g;)LR2/c3;
    .locals 1

    .line 1
    const-string v0, "controllerInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lexpo/modules/audio/service/AudioControlsService;->y:LR2/c3;

    .line 7
    .line 8
    return-object p1
.end method

.method public s(LR2/c3;Z)V
    .locals 1

    .line 1
    const-string v0, "session"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p2}, Lexpo/modules/audio/service/AudioControlsService;->Z(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
