.class final LV8/d$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV8/d;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Lexpo/modules/audio/AudioPlayer;

.field final synthetic r:LV8/d;

.field final synthetic s:Lexpo/modules/audio/AudioSource;


# direct methods
.method constructor <init>(Lexpo/modules/audio/AudioPlayer;LV8/d;Lexpo/modules/audio/AudioSource;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV8/d$m;->q:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    iput-object p2, p0, LV8/d$m;->r:LV8/d;

    .line 4
    .line 5
    iput-object p3, p0, LV8/d$m;->s:Lexpo/modules/audio/AudioSource;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, LV8/d$m;->q:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 8
    .line 9
    invoke-interface {v0}, LD1/N;->Z()LD1/N$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/16 v1, 0x14

    .line 14
    .line 15
    invoke-virtual {v0, v1}, LD1/N$b;->c(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, LV8/d$m;->r:LV8/d;

    .line 22
    .line 23
    iget-object v1, p0, LV8/d$m;->s:Lexpo/modules/audio/AudioSource;

    .line 24
    .line 25
    invoke-static {v0, v1}, LV8/d;->p(LV8/d;Lexpo/modules/audio/AudioSource;)LZ1/D;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, LV8/d$m;->q:Lexpo/modules/audio/AudioPlayer;

    .line 30
    .line 31
    invoke-virtual {v1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 36
    .line 37
    invoke-interface {v1}, LD1/N;->v0()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-object v2, p0, LV8/d$m;->q:Lexpo/modules/audio/AudioPlayer;

    .line 44
    .line 45
    iget-object v3, p0, LV8/d$m;->r:LV8/d;

    .line 46
    .line 47
    invoke-virtual {v2, v0}, Lexpo/modules/audio/AudioPlayer;->o1(LZ1/D;)V

    .line 48
    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-static {v3}, LV8/d;->u(LV8/d;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_0

    .line 57
    .line 58
    invoke-static {v3}, LV8/d;->C(LV8/d;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    invoke-virtual {v2}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 66
    .line 67
    invoke-interface {v0}, LD1/N;->i()V

    .line 68
    .line 69
    .line 70
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV8/d$m;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
