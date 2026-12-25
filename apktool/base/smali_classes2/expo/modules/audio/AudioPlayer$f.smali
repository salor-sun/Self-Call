.class final Lexpo/modules/audio/AudioPlayer$f;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/audio/AudioPlayer;->v1(Ljava/lang/Float;)Lxc/w0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Ljava/lang/Float;

.field final synthetic w:Lexpo/modules/audio/AudioPlayer;


# direct methods
.method constructor <init>(Ljava/lang/Float;Lexpo/modules/audio/AudioPlayer;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer$f;->v:Ljava/lang/Float;

    .line 2
    .line 3
    iput-object p2, p0, Lexpo/modules/audio/AudioPlayer$f;->w:Lexpo/modules/audio/AudioPlayer;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance p1, Lexpo/modules/audio/AudioPlayer$f;

    .line 2
    .line 3
    iget-object v0, p0, Lexpo/modules/audio/AudioPlayer$f;->v:Ljava/lang/Float;

    .line 4
    .line 5
    iget-object v1, p0, Lexpo/modules/audio/AudioPlayer$f;->w:Lexpo/modules/audio/AudioPlayer;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lexpo/modules/audio/AudioPlayer$f;-><init>(Ljava/lang/Float;Lexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lexpo/modules/audio/AudioPlayer$f;->u:I

    .line 5
    .line 6
    if-nez v0, :cond_3

    .line 7
    .line 8
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$f;->v:Ljava/lang/Float;

    .line 12
    .line 13
    const/high16 v0, 0x3f800000    # 1.0f

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {p1, v1, v0}, Lhb/g;->l(FFF)F

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    :cond_0
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$f;->w:Lexpo/modules/audio/AudioPlayer;

    .line 27
    .line 28
    invoke-virtual {p1}, Lexpo/modules/audio/AudioPlayer;->f1()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    cmpl-float p1, v0, v1

    .line 35
    .line 36
    if-lez p1, :cond_1

    .line 37
    .line 38
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$f;->w:Lexpo/modules/audio/AudioPlayer;

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lexpo/modules/audio/AudioPlayer;->t1(F)V

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$f;->w:Lexpo/modules/audio/AudioPlayer;

    .line 44
    .line 45
    invoke-virtual {p1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 50
    .line 51
    invoke-interface {p1, v1}, LD1/N;->m(F)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$f;->w:Lexpo/modules/audio/AudioPlayer;

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Lexpo/modules/audio/AudioPlayer;->t1(F)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$f;->w:Lexpo/modules/audio/AudioPlayer;

    .line 61
    .line 62
    invoke-virtual {p1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 67
    .line 68
    invoke-interface {p1, v0}, LD1/N;->m(F)V

    .line 69
    .line 70
    .line 71
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 72
    .line 73
    return-object p1

    .line 74
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 75
    .line 76
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 77
    .line 78
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    check-cast p2, LQa/e;

    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioPlayer$f;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioPlayer$f;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lexpo/modules/audio/AudioPlayer$f;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lexpo/modules/audio/AudioPlayer$f;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
