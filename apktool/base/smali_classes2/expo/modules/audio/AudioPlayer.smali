.class public final Lexpo/modules/audio/AudioPlayer;
.super Lexpo/modules/kotlin/sharedobjects/SharedRef;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/audio/AudioPlayer$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lexpo/modules/kotlin/sharedobjects/SharedRef<",
        "Landroidx/media3/exoplayer/ExoPlayer;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0002\u0008 \n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0007\u0018\u0000 ~2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u007fB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J-\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\"\u0010#J\u0015\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\t\u00a2\u0006\u0004\u0008%\u0010&J\u001b\u0010*\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010)0\'\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008,\u0010 J\u000f\u0010-\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008-\u0010 J\u000f\u0010.\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008.\u0010 J\u001d\u00102\u001a\u0008\u0012\u0004\u0012\u00020\r012\u0006\u00100\u001a\u00020/H\u0002\u00a2\u0006\u0004\u00082\u00103J*\u00105\u001a\u00020\u00122\u0018\u0008\u0002\u00104\u001a\u0012\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010\'H\u0082@\u00a2\u0006\u0004\u00085\u00106J\u001d\u00108\u001a\u00020\u00122\u000c\u00107\u001a\u0008\u0012\u0004\u0012\u00020\r01H\u0002\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010<\u001a\u00020(2\u0006\u0010;\u001a\u00020:H\u0002\u00a2\u0006\u0004\u0008<\u0010=J\u000f\u0010>\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008>\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0017\u0010E\u001a\u00020(8\u0006\u00a2\u0006\u000c\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010DR\"\u0010K\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008F\u0010G\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010#R\"\u0010O\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008L\u0010G\u001a\u0004\u0008M\u0010I\"\u0004\u0008N\u0010#R\"\u0010S\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008P\u0010G\u001a\u0004\u0008Q\u0010I\"\u0004\u0008R\u0010#R\"\u0010Z\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008T\u0010U\u001a\u0004\u0008V\u0010W\"\u0004\u0008X\u0010YR0\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0012\u0018\u00010[8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\\\u0010]\u001a\u0004\u0008^\u0010_\"\u0004\u0008`\u0010aR\"\u0010f\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008c\u0010G\u001a\u0004\u0008d\u0010I\"\u0004\u0008e\u0010#R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR\u0016\u0010k\u001a\u00020i8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010jR\u0016\u0010m\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008l\u0010GR\u0018\u0010p\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010oR\u0016\u0010r\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008q\u0010GR\u001b\u0010\u0004\u001a\u00020\u00038BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008s\u0010t\u001a\u0004\u0008u\u0010vR\u0018\u0010y\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010xR\u0011\u0010{\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\u0008z\u0010WR\u0011\u0010}\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\u0008|\u0010W\u00a8\u0006\u0080\u0001"
    }
    d2 = {
        "Lexpo/modules/audio/AudioPlayer;",
        "Lexpo/modules/kotlin/sharedobjects/SharedRef;",
        "Landroidx/media3/exoplayer/ExoPlayer;",
        "Landroid/content/Context;",
        "context",
        "LL9/c;",
        "appContext",
        "LZ1/D;",
        "source",
        "",
        "updateInterval",
        "<init>",
        "(Landroid/content/Context;LL9/c;LZ1/D;D)V",
        "",
        "volume",
        "Lxc/w0;",
        "v1",
        "(Ljava/lang/Float;)Lxc/w0;",
        "LMa/D;",
        "o1",
        "(LZ1/D;)V",
        "",
        "active",
        "Lexpo/modules/audio/Metadata;",
        "metadata",
        "Lexpo/modules/audio/AudioLockScreenOptions;",
        "options",
        "n1",
        "(ZLexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V",
        "x1",
        "(Lexpo/modules/audio/Metadata;)V",
        "N0",
        "()V",
        "enabled",
        "u1",
        "(Z)V",
        "seekTime",
        "i1",
        "(D)V",
        "",
        "",
        "",
        "V0",
        "()Ljava/util/Map;",
        "S",
        "w1",
        "M0",
        "",
        "chunk",
        "",
        "W0",
        "([B)Ljava/util/List;",
        "map",
        "k1",
        "(Ljava/util/Map;LQa/e;)Ljava/lang/Object;",
        "sample",
        "j1",
        "(Ljava/util/List;)V",
        "",
        "state",
        "h1",
        "(I)Ljava/lang/String;",
        "R0",
        "u",
        "D",
        "v",
        "Ljava/lang/String;",
        "a1",
        "()Ljava/lang/String;",
        "id",
        "w",
        "Z",
        "c1",
        "()Z",
        "s1",
        "preservesPitch",
        "x",
        "g1",
        "r1",
        "isPaused",
        "y",
        "f1",
        "p1",
        "isMuted",
        "z",
        "F",
        "d1",
        "()F",
        "t1",
        "(F)V",
        "previousVolume",
        "Lkotlin/Function1;",
        "A",
        "Lkotlin/jvm/functions/Function1;",
        "b1",
        "()Lkotlin/jvm/functions/Function1;",
        "q1",
        "(Lkotlin/jvm/functions/Function1;)V",
        "onPlaybackStateChange",
        "B",
        "e1",
        "m1",
        "isActiveForLockScreen",
        "C",
        "Lexpo/modules/audio/Metadata;",
        "Lxc/N;",
        "Lxc/N;",
        "playerScope",
        "E",
        "samplingEnabled",
        "Landroid/media/audiofx/Visualizer;",
        "Landroid/media/audiofx/Visualizer;",
        "visualizer",
        "G",
        "playing",
        "H",
        "Lkotlin/Lazy;",
        "X0",
        "()Landroid/content/Context;",
        "I",
        "Lxc/w0;",
        "updateJob",
        "Y0",
        "currentTime",
        "Z0",
        "duration",
        "J",
        "a",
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
.field public static final J:Lexpo/modules/audio/AudioPlayer$a;

.field private static final K:Ljava/lang/String;


# instance fields
.field private A:Lkotlin/jvm/functions/Function1;

.field private B:Z

.field private C:Lexpo/modules/audio/Metadata;

.field private D:Lxc/N;

.field private E:Z

.field private F:Landroid/media/audiofx/Visualizer;

.field private G:Z

.field private final H:Lkotlin/Lazy;

.field private I:Lxc/w0;

.field private final u:D

.field private final v:Ljava/lang/String;

.field private w:Z

.field private x:Z

.field private y:Z

.field private z:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lexpo/modules/audio/AudioPlayer$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lexpo/modules/audio/AudioPlayer$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lexpo/modules/audio/AudioPlayer;->J:Lexpo/modules/audio/AudioPlayer$a;

    .line 8
    .line 9
    const-class v0, Lexpo/modules/audio/AudioPlayer;

    .line 10
    .line 11
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lib/d;->A()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lexpo/modules/audio/AudioPlayer;->K:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LL9/c;LZ1/D;D)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "appContext"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->g(Landroid/os/Looper;)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    sget-object v0, LD1/b;->h:LD1/b;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {p1, v0, v1}, Landroidx/media3/exoplayer/ExoPlayer$b;->f(LD1/b;Z)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-wide/16 v0, 0x2710

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Landroidx/media3/exoplayer/ExoPlayer$b;->i(J)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1, v0, v1}, Landroidx/media3/exoplayer/ExoPlayer$b;->h(J)Landroidx/media3/exoplayer/ExoPlayer$b;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Landroidx/media3/exoplayer/ExoPlayer$b;->e()Landroidx/media3/exoplayer/ExoPlayer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p0, p1, p2}, Lexpo/modules/kotlin/sharedobjects/SharedRef;-><init>(Ljava/lang/Object;LL9/c;)V

    .line 46
    .line 47
    .line 48
    iput-wide p4, p0, Lexpo/modules/audio/AudioPlayer;->u:D

    .line 49
    .line 50
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const-string p4, "toString(...)"

    .line 59
    .line 60
    invoke-static {p1, p4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer;->v:Ljava/lang/String;

    .line 64
    .line 65
    const/4 p1, 0x1

    .line 66
    iput-boolean p1, p0, Lexpo/modules/audio/AudioPlayer;->w:Z

    .line 67
    .line 68
    const/high16 p1, 0x3f800000    # 1.0f

    .line 69
    .line 70
    iput p1, p0, Lexpo/modules/audio/AudioPlayer;->z:F

    .line 71
    .line 72
    invoke-static {}, Lxc/c0;->a()Lxc/J;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {p1}, Lxc/O;->a(LQa/i;)Lxc/N;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer;->D:Lxc/N;

    .line 81
    .line 82
    new-instance p1, LV8/f;

    .line 83
    .line 84
    invoke-direct {p1, p2}, LV8/f;-><init>(LL9/c;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer;->H:Lkotlin/Lazy;

    .line 92
    .line 93
    invoke-direct {p0}, Lexpo/modules/audio/AudioPlayer;->M0()V

    .line 94
    .line 95
    .line 96
    if-eqz p3, :cond_0

    .line 97
    .line 98
    invoke-virtual {p0, p3}, Lexpo/modules/audio/AudioPlayer;->o1(LZ1/D;)V

    .line 99
    .line 100
    .line 101
    :cond_0
    return-void
.end method

.method public static final synthetic B0(Lexpo/modules/audio/AudioPlayer;Ljava/util/Map;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lexpo/modules/audio/AudioPlayer;->k1(Ljava/util/Map;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic G0(Lexpo/modules/audio/AudioPlayer;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lexpo/modules/audio/AudioPlayer;->G:Z

    .line 2
    .line 3
    return-void
.end method

.method private final M0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 6
    .line 7
    new-instance v1, Lexpo/modules/audio/AudioPlayer$b;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lexpo/modules/audio/AudioPlayer$b;-><init>(Lexpo/modules/audio/AudioPlayer;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, LD1/N;->D(LD1/N$d;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static final Q0(LL9/c;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-virtual {p0}, LL9/c;->y()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, LT9/k;

    .line 9
    .line 10
    invoke-direct {p0}, LT9/k;-><init>()V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method private final R0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioPlayer;->F:Landroid/media/audiofx/Visualizer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/media/audiofx/Visualizer;

    .line 6
    .line 7
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 12
    .line 13
    invoke-interface {v1}, Landroidx/media3/exoplayer/ExoPlayer;->p0()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {v0, v1}, Landroid/media/audiofx/Visualizer;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Landroid/media/audiofx/Visualizer;->getCaptureSizeRange()[I

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x1

    .line 25
    aget v1, v1, v2

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/media/audiofx/Visualizer;->setCaptureSize(I)I

    .line 28
    .line 29
    .line 30
    new-instance v1, Lexpo/modules/audio/AudioPlayer$c;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Lexpo/modules/audio/AudioPlayer$c;-><init>(Lexpo/modules/audio/AudioPlayer;)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Landroid/media/audiofx/Visualizer;->getMaxCaptureRate()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    div-int/lit8 v3, v3, 0x2

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/media/audiofx/Visualizer;->setDataCaptureListener(Landroid/media/audiofx/Visualizer$OnDataCaptureListener;IZZ)I

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Landroid/media/audiofx/Visualizer;->setEnabled(Z)I

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lexpo/modules/audio/AudioPlayer;->F:Landroid/media/audiofx/Visualizer;

    .line 49
    .line 50
    :cond_0
    return-void
.end method

.method public static synthetic W(LL9/c;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-static {p0}, Lexpo/modules/audio/AudioPlayer;->Q0(LL9/c;)Landroid/content/Context;

    move-result-object p0

    return-object p0
.end method

.method private final W0([B)Ljava/util/List;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    array-length v1, p1

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_0

    .line 10
    .line 11
    aget-byte v3, p1, v2

    .line 12
    .line 13
    and-int/lit16 v3, v3, 0xff

    .line 14
    .line 15
    add-int/lit8 v3, v3, -0x80

    .line 16
    .line 17
    int-to-double v3, v3

    .line 18
    const-wide/high16 v5, 0x4060000000000000L    # 128.0

    .line 19
    .line 20
    div-double/2addr v3, v5

    .line 21
    double-to-float v3, v3

    .line 22
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-object v0
.end method

.method private final X0()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioPlayer;->H:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final synthetic Y(Lexpo/modules/audio/AudioPlayer;[B)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lexpo/modules/audio/AudioPlayer;->W0([B)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic a0(Lexpo/modules/audio/AudioPlayer;)Lxc/N;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/audio/AudioPlayer;->D:Lxc/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b0(Lexpo/modules/audio/AudioPlayer;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lexpo/modules/audio/AudioPlayer;->G:Z

    .line 2
    .line 3
    return p0
.end method

.method private final h1(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_3

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    const-string p1, "unknown"

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    const-string p1, "ended"

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_1
    const-string p1, "ready"

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_2
    const-string p1, "buffering"

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_3
    const-string p1, "idle"

    .line 26
    .line 27
    return-object p1
.end method

.method private final j1(Ljava/util/List;)V
    .locals 2

    .line 1
    const-string v0, "frames"

    .line 2
    .line 3
    invoke-static {v0, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, LNa/O;->f(Lkotlin/Pair;)Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "channels"

    .line 16
    .line 17
    invoke-static {v0, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 26
    .line 27
    invoke-interface {v0}, LD1/N;->H0()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v1, "timestamp"

    .line 36
    .line 37
    invoke-static {v1, v0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    filled-new-array {p1, v0}, [Lkotlin/Pair;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string v0, "audioSampleUpdate"

    .line 50
    .line 51
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p0, v0, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method private final k1(Ljava/util/Map;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->c()Lxc/G0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lexpo/modules/audio/AudioPlayer$e;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lexpo/modules/audio/AudioPlayer$e;-><init>(Lexpo/modules/audio/AudioPlayer;Ljava/util/Map;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-ne p1, p2, :cond_0

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 23
    .line 24
    return-object p1
.end method

.method static synthetic l1(Lexpo/modules/audio/AudioPlayer;Ljava/util/Map;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Lexpo/modules/audio/AudioPlayer;->k1(Ljava/util/Map;LQa/e;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic o0(Lexpo/modules/audio/AudioPlayer;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lexpo/modules/audio/AudioPlayer;->E:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic p0(Lexpo/modules/audio/AudioPlayer;)D
    .locals 2

    .line 1
    iget-wide v0, p0, Lexpo/modules/audio/AudioPlayer;->u:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic r0(Lexpo/modules/audio/AudioPlayer;)Landroid/media/audiofx/Visualizer;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/audio/AudioPlayer;->F:Landroid/media/audiofx/Visualizer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic v0(Lexpo/modules/audio/AudioPlayer;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lexpo/modules/audio/AudioPlayer;->h1(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final w1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioPlayer;->I:Lxc/w0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, Lxc/w0$a;->a(Lxc/w0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    new-instance v0, Lexpo/modules/audio/AudioPlayer$h;

    .line 11
    .line 12
    invoke-direct {v0, p0, v1}, Lexpo/modules/audio/AudioPlayer$h;-><init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LAc/e;->k(Lkotlin/jvm/functions/Function2;)LAc/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v2, Lexpo/modules/audio/AudioPlayer$i;

    .line 20
    .line 21
    invoke-direct {v2, p0, v1}, Lexpo/modules/audio/AudioPlayer$i;-><init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v2}, LAc/e;->p(LAc/c;Lkotlin/jvm/functions/Function2;)LAc/c;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v2, Lexpo/modules/audio/AudioPlayer$j;

    .line 29
    .line 30
    invoke-direct {v2, p0, v1}, Lexpo/modules/audio/AudioPlayer$j;-><init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v2}, LAc/e;->o(LAc/c;Lkotlin/jvm/functions/Function2;)LAc/c;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lexpo/modules/audio/AudioPlayer;->D:Lxc/N;

    .line 38
    .line 39
    invoke-static {v0, v1}, LAc/e;->m(LAc/c;Lxc/N;)Lxc/w0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lexpo/modules/audio/AudioPlayer;->I:Lxc/w0;

    .line 44
    .line 45
    return-void
.end method

.method public static final synthetic x0(Lexpo/modules/audio/AudioPlayer;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lexpo/modules/audio/AudioPlayer;->j1(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final N0()V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lexpo/modules/audio/AudioPlayer;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lexpo/modules/audio/service/AudioControlsService;->G:Lexpo/modules/audio/service/AudioControlsService$b;

    .line 6
    .line 7
    invoke-direct {p0}, Lexpo/modules/audio/AudioPlayer;->X0()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/16 v6, 0xc

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    invoke-static/range {v1 .. v7}, Lexpo/modules/audio/service/AudioControlsService$b;->d(Lexpo/modules/audio/service/AudioControlsService$b;Landroid/content/Context;Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public S()V
    .locals 7

    .line 1
    invoke-super {p0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->S()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->o()LL9/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, LL9/c;->u()Lxc/N;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    new-instance v4, Lexpo/modules/audio/AudioPlayer$g;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-direct {v4, p0, v0}, Lexpo/modules/audio/AudioPlayer$g;-><init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 20
    .line 21
    .line 22
    const/4 v5, 0x3

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-static/range {v1 .. v6}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final V0()Ljava/util/Map;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 8
    .line 9
    invoke-interface {v1}, LD1/N;->g0()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    cmpg-float v1, v1, v2

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    move v1, v3

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v1, v2

    .line 23
    :goto_0
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Landroidx/media3/exoplayer/ExoPlayer;

    .line 28
    .line 29
    invoke-interface {v4}, LD1/N;->k()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-ne v4, v3, :cond_1

    .line 34
    .line 35
    move v4, v3

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v4, v2

    .line 38
    :goto_1
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    check-cast v5, Landroidx/media3/exoplayer/ExoPlayer;

    .line 43
    .line 44
    invoke-interface {v5}, LD1/N;->c()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    const/4 v6, 0x3

    .line 49
    if-ne v5, v6, :cond_2

    .line 50
    .line 51
    move v5, v3

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    move v5, v2

    .line 54
    :goto_2
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    check-cast v6, Landroidx/media3/exoplayer/ExoPlayer;

    .line 59
    .line 60
    invoke-interface {v6}, LD1/N;->c()I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    const/4 v7, 0x2

    .line 65
    if-ne v6, v7, :cond_3

    .line 66
    .line 67
    move v6, v3

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    move v6, v2

    .line 70
    :goto_3
    const-string v7, "id"

    .line 71
    .line 72
    iget-object v8, v0, Lexpo/modules/audio/AudioPlayer;->v:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {v7, v8}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    invoke-virtual {v0}, Lexpo/modules/audio/AudioPlayer;->Y0()F

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    const-string v8, "currentTime"

    .line 87
    .line 88
    invoke-static {v8, v7}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    check-cast v7, Landroidx/media3/exoplayer/ExoPlayer;

    .line 97
    .line 98
    invoke-interface {v7}, LD1/N;->c()I

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    invoke-direct {v0, v7}, Lexpo/modules/audio/AudioPlayer;->h1(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    const-string v8, "playbackState"

    .line 107
    .line 108
    invoke-static {v8, v7}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 109
    .line 110
    .line 111
    move-result-object v11

    .line 112
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    check-cast v7, Landroidx/media3/exoplayer/ExoPlayer;

    .line 117
    .line 118
    invoke-interface {v7}, LD1/N;->v0()Z

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    const-string v8, "playing"

    .line 123
    .line 124
    if-eqz v7, :cond_4

    .line 125
    .line 126
    move-object v7, v8

    .line 127
    goto :goto_4

    .line 128
    :cond_4
    const-string v7, "paused"

    .line 129
    .line 130
    :goto_4
    const-string v12, "timeControlStatus"

    .line 131
    .line 132
    invoke-static {v12, v7}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 133
    .line 134
    .line 135
    move-result-object v12

    .line 136
    const-string v7, "reasonForWaitingToPlay"

    .line 137
    .line 138
    const/4 v13, 0x0

    .line 139
    invoke-static {v7, v13}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 140
    .line 141
    .line 142
    move-result-object v13

    .line 143
    const-string v7, "mute"

    .line 144
    .line 145
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-static {v7, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 150
    .line 151
    .line 152
    move-result-object v14

    .line 153
    invoke-virtual {v0}, Lexpo/modules/audio/AudioPlayer;->Z0()F

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    const-string v7, "duration"

    .line 162
    .line 163
    invoke-static {v7, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 164
    .line 165
    .line 166
    move-result-object v15

    .line 167
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 172
    .line 173
    invoke-interface {v1}, LD1/N;->v0()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-static {v8, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 182
    .line 183
    .line 184
    move-result-object v16

    .line 185
    const-string v1, "loop"

    .line 186
    .line 187
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    invoke-static {v1, v4}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 192
    .line 193
    .line 194
    move-result-object v17

    .line 195
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 200
    .line 201
    invoke-interface {v1}, LD1/N;->c()I

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    const/4 v4, 0x4

    .line 206
    if-ne v1, v4, :cond_5

    .line 207
    .line 208
    move v2, v3

    .line 209
    :cond_5
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    const-string v2, "didJustFinish"

    .line 214
    .line 215
    invoke-static {v2, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 216
    .line 217
    .line 218
    move-result-object v18

    .line 219
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 224
    .line 225
    invoke-interface {v1}, LD1/N;->c()I

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    if-ne v1, v4, :cond_6

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_6
    move v3, v5

    .line 233
    :goto_5
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    const-string v2, "isLoaded"

    .line 238
    .line 239
    invoke-static {v2, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 240
    .line 241
    .line 242
    move-result-object v19

    .line 243
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 248
    .line 249
    invoke-interface {v1}, LD1/N;->e()LD1/M;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    iget v1, v1, LD1/M;->a:F

    .line 254
    .line 255
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    const-string v2, "playbackRate"

    .line 260
    .line 261
    invoke-static {v2, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 262
    .line 263
    .line 264
    move-result-object v20

    .line 265
    iget-boolean v1, v0, Lexpo/modules/audio/AudioPlayer;->w:Z

    .line 266
    .line 267
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    const-string v2, "shouldCorrectPitch"

    .line 272
    .line 273
    invoke-static {v2, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 274
    .line 275
    .line 276
    move-result-object v21

    .line 277
    const-string v1, "isBuffering"

    .line 278
    .line 279
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 284
    .line 285
    .line 286
    move-result-object v22

    .line 287
    filled-new-array/range {v9 .. v22}, [Lkotlin/Pair;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-static {v1}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    return-object v1
.end method

.method public final Y0()F
    .locals 2

    .line 1
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 6
    .line 7
    invoke-interface {v0}, LD1/N;->H0()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    long-to-float v0, v0

    .line 12
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 13
    .line 14
    div-float/2addr v0, v1

    .line 15
    return v0
.end method

.method public final Z0()F
    .locals 4

    .line 1
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 6
    .line 7
    invoke-interface {v0}, LD1/N;->getDuration()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    cmp-long v0, v0, v2

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 25
    .line 26
    invoke-interface {v0}, LD1/N;->getDuration()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    long-to-float v0, v0

    .line 31
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 32
    .line 33
    div-float/2addr v0, v1

    .line 34
    return v0

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    return v0
.end method

.method public final a1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioPlayer;->v:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b1()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/AudioPlayer;->A:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lexpo/modules/audio/AudioPlayer;->w:Z

    .line 2
    .line 3
    return v0
.end method

.method public final d1()F
    .locals 1

    .line 1
    iget v0, p0, Lexpo/modules/audio/AudioPlayer;->z:F

    .line 2
    .line 3
    return v0
.end method

.method public final e1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lexpo/modules/audio/AudioPlayer;->B:Z

    .line 2
    .line 3
    return v0
.end method

.method public final f1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lexpo/modules/audio/AudioPlayer;->y:Z

    .line 2
    .line 3
    return v0
.end method

.method public final g1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lexpo/modules/audio/AudioPlayer;->x:Z

    .line 2
    .line 3
    return v0
.end method

.method public final i1(D)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 6
    .line 7
    const-wide/16 v1, 0x3e8

    .line 8
    .line 9
    long-to-double v1, v1

    .line 10
    mul-double/2addr p1, v1

    .line 11
    double-to-long p1, p1

    .line 12
    invoke-interface {v0, p1, p2}, LD1/N;->l(J)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lexpo/modules/audio/AudioPlayer;->D:Lxc/N;

    .line 16
    .line 17
    new-instance v4, Lexpo/modules/audio/AudioPlayer$d;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-direct {v4, p0, p1}, Lexpo/modules/audio/AudioPlayer$d;-><init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 21
    .line 22
    .line 23
    const/4 v5, 0x3

    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-static/range {v1 .. v6}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final m1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lexpo/modules/audio/AudioPlayer;->B:Z

    .line 2
    .line 3
    return-void
.end method

.method public final n1(ZLexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V
    .locals 7

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p2, p0, Lexpo/modules/audio/AudioPlayer;->C:Lexpo/modules/audio/Metadata;

    .line 4
    .line 5
    sget-object p1, Lexpo/modules/audio/service/AudioControlsService;->G:Lexpo/modules/audio/service/AudioControlsService$b;

    .line 6
    .line 7
    invoke-direct {p0}, Lexpo/modules/audio/AudioPlayer;->X0()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0, p0, p2, p3}, Lexpo/modules/audio/service/AudioControlsService$b;->c(Landroid/content/Context;Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-boolean p1, p0, Lexpo/modules/audio/AudioPlayer;->B:Z

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    sget-object v0, Lexpo/modules/audio/service/AudioControlsService;->G:Lexpo/modules/audio/service/AudioControlsService$b;

    .line 20
    .line 21
    invoke-direct {p0}, Lexpo/modules/audio/AudioPlayer;->X0()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/16 v5, 0xc

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-static/range {v0 .. v6}, Lexpo/modules/audio/service/AudioControlsService$b;->d(Lexpo/modules/audio/service/AudioControlsService$b;Landroid/content/Context;Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final o1(LZ1/D;)V
    .locals 1

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer;->b(LZ1/D;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 20
    .line 21
    invoke-interface {p1}, LD1/N;->g()V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lexpo/modules/audio/AudioPlayer;->w1()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final p1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lexpo/modules/audio/AudioPlayer;->y:Z

    .line 2
    .line 3
    return-void
.end method

.method public final q1(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer;->A:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-void
.end method

.method public final r1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lexpo/modules/audio/AudioPlayer;->x:Z

    .line 2
    .line 3
    return-void
.end method

.method public final s1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lexpo/modules/audio/AudioPlayer;->w:Z

    .line 2
    .line 3
    return-void
.end method

.method public final t1(F)V
    .locals 0

    .line 1
    iput p1, p0, Lexpo/modules/audio/AudioPlayer;->z:F

    .line 2
    .line 3
    return-void
.end method

.method public final u1(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->o()LL9/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, LL9/c;->y()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v1, "android.permission.RECORD_AUDIO"

    .line 14
    .line 15
    invoke-static {v0, v1}, LV0/b;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    sget-object p1, Lexpo/modules/audio/AudioPlayer;->K:Ljava/lang/String;

    .line 22
    .line 23
    const-string v0, "\'android.permission.RECORD_AUDIO\' is required to use audio sampling. Please request this permission and try again."

    .line 24
    .line 25
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iput-boolean p1, p0, Lexpo/modules/audio/AudioPlayer;->E:Z

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-direct {p0}, Lexpo/modules/audio/AudioPlayer;->R0()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer;->F:Landroid/media/audiofx/Visualizer;

    .line 38
    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/media/audiofx/Visualizer;->release()V

    .line 42
    .line 43
    .line 44
    :cond_2
    const/4 p1, 0x0

    .line 45
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer;->F:Landroid/media/audiofx/Visualizer;

    .line 46
    .line 47
    return-void
.end method

.method public final v1(Ljava/lang/Float;)Lxc/w0;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->o()LL9/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LL9/c;->u()Lxc/N;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    new-instance v5, Lexpo/modules/audio/AudioPlayer$f;

    .line 15
    .line 16
    invoke-direct {v5, p1, p0, v1}, Lexpo/modules/audio/AudioPlayer$f;-><init>(Ljava/lang/Float;Lexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 17
    .line 18
    .line 19
    const/4 v6, 0x3

    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-static/range {v2 .. v7}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    return-object v1
.end method

.method public final x1(Lexpo/modules/audio/Metadata;)V
    .locals 1

    .line 1
    const-string v0, "metadata"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lexpo/modules/audio/AudioPlayer;->B:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer;->C:Lexpo/modules/audio/Metadata;

    .line 11
    .line 12
    sget-object v0, Lexpo/modules/audio/service/AudioControlsService;->G:Lexpo/modules/audio/service/AudioControlsService$b;

    .line 13
    .line 14
    invoke-virtual {v0, p0, p1}, Lexpo/modules/audio/service/AudioControlsService$b;->e(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
