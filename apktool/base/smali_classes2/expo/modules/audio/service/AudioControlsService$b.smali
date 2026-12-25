.class public final Lexpo/modules/audio/service/AudioControlsService$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/audio/service/AudioControlsService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lexpo/modules/audio/service/AudioControlsService$b;-><init>()V

    return-void
.end method

.method public static synthetic d(Lexpo/modules/audio/service/AudioControlsService$b;Landroid/content/Context;Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;ILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 5
    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    move-object p4, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lexpo/modules/audio/service/AudioControlsService$b;->c(Landroid/content/Context;Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lexpo/modules/audio/service/AudioControlsService$b;->b()Lexpo/modules/audio/service/AudioControlsService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Lexpo/modules/audio/service/AudioControlsService;->E(Lexpo/modules/audio/service/AudioControlsService;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final b()Lexpo/modules/audio/service/AudioControlsService;
    .locals 1

    .line 1
    invoke-static {}, Lexpo/modules/audio/service/AudioControlsService;->F()Lexpo/modules/audio/service/AudioControlsService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final c(Landroid/content/Context;Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V
    .locals 3

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lexpo/modules/audio/service/AudioControlsService$b;->b()Lexpo/modules/audio/service/AudioControlsService;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {v0, p2, p3, p4}, Lexpo/modules/audio/service/AudioControlsService;->H(Lexpo/modules/audio/service/AudioControlsService;Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 17
    .line 18
    const-class v1, Lexpo/modules/audio/service/AudioControlsService;

    .line 19
    .line 20
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 21
    .line 22
    .line 23
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v2, 0x1a

    .line 26
    .line 27
    if-lt v1, v2, :cond_1

    .line 28
    .line 29
    invoke-static {p1, v0}, LW8/j;->a(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p1, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-static {p2}, Lexpo/modules/audio/service/AudioControlsService;->K(Lexpo/modules/audio/AudioPlayer;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p3}, Lexpo/modules/audio/service/AudioControlsService;->I(Lexpo/modules/audio/Metadata;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p4}, Lexpo/modules/audio/service/AudioControlsService;->J(Lexpo/modules/audio/AudioLockScreenOptions;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final e(Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;)V
    .locals 1

    .line 1
    const-string v0, "player"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lexpo/modules/audio/service/AudioControlsService$b;->b()Lexpo/modules/audio/service/AudioControlsService;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {v0, p1, p2}, Lexpo/modules/audio/service/AudioControlsService;->L(Lexpo/modules/audio/service/AudioControlsService;Lexpo/modules/audio/AudioPlayer;Lexpo/modules/audio/Metadata;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
