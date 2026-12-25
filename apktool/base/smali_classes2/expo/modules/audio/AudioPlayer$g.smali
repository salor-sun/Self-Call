.class final Lexpo/modules/audio/AudioPlayer$g;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/audio/AudioPlayer;->S()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Lexpo/modules/audio/AudioPlayer;


# direct methods
.method constructor <init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer$g;->v:Lexpo/modules/audio/AudioPlayer;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 1

    .line 1
    new-instance p1, Lexpo/modules/audio/AudioPlayer$g;

    .line 2
    .line 3
    iget-object v0, p0, Lexpo/modules/audio/AudioPlayer$g;->v:Lexpo/modules/audio/AudioPlayer;

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, Lexpo/modules/audio/AudioPlayer$g;-><init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lexpo/modules/audio/AudioPlayer$g;->u:I

    .line 5
    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$g;->v:Lexpo/modules/audio/AudioPlayer;

    .line 12
    .line 13
    invoke-virtual {p1}, Lexpo/modules/audio/AudioPlayer;->e1()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    sget-object p1, Lexpo/modules/audio/service/AudioControlsService;->G:Lexpo/modules/audio/service/AudioControlsService$b;

    .line 20
    .line 21
    invoke-virtual {p1}, Lexpo/modules/audio/service/AudioControlsService$b;->a()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$g;->v:Lexpo/modules/audio/AudioPlayer;

    .line 25
    .line 26
    invoke-static {p1}, Lexpo/modules/audio/AudioPlayer;->a0(Lexpo/modules/audio/AudioPlayer;)Lxc/N;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 v0, 0x1

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-static {p1, v1, v0, v1}, Lxc/O;->d(Lxc/N;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$g;->v:Lexpo/modules/audio/AudioPlayer;

    .line 36
    .line 37
    invoke-static {p1}, Lexpo/modules/audio/AudioPlayer;->r0(Lexpo/modules/audio/AudioPlayer;)Landroid/media/audiofx/Visualizer;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/media/audiofx/Visualizer;->release()V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$g;->v:Lexpo/modules/audio/AudioPlayer;

    .line 47
    .line 48
    invoke-virtual {p1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 53
    .line 54
    invoke-interface {p1}, Landroidx/media3/exoplayer/ExoPlayer;->a()V

    .line 55
    .line 56
    .line 57
    sget-object p1, LMa/D;->a:LMa/D;

    .line 58
    .line 59
    return-object p1

    .line 60
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    check-cast p2, LQa/e;

    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioPlayer$g;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioPlayer$g;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lexpo/modules/audio/AudioPlayer$g;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lexpo/modules/audio/AudioPlayer$g;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
