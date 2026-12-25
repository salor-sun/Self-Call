.class final LV8/d$r;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV8/d;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:F

.field final synthetic w:Lexpo/modules/audio/AudioPlayer;


# direct methods
.method constructor <init>(FLexpo/modules/audio/AudioPlayer;LQa/e;)V
    .locals 0

    .line 1
    iput p1, p0, LV8/d$r;->v:F

    .line 2
    .line 3
    iput-object p2, p0, LV8/d$r;->w:Lexpo/modules/audio/AudioPlayer;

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
    new-instance p1, LV8/d$r;

    .line 2
    .line 3
    iget v0, p0, LV8/d$r;->v:F

    .line 4
    .line 5
    iget-object v1, p0, LV8/d$r;->w:Lexpo/modules/audio/AudioPlayer;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, LV8/d$r;-><init>(FLexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, LV8/d$r;->u:I

    .line 5
    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget p1, p0, LV8/d$r;->v:F

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    cmpg-float v0, p1, v0

    .line 15
    .line 16
    if-gtz v0, :cond_0

    .line 17
    .line 18
    const p1, 0x3dcccccd    # 0.1f

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/high16 v0, 0x40000000    # 2.0f

    .line 23
    .line 24
    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    :goto_0
    iget-object v0, p0, LV8/d$r;->w:Lexpo/modules/audio/AudioPlayer;

    .line 29
    .line 30
    invoke-virtual {v0}, Lexpo/modules/audio/AudioPlayer;->c1()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const/high16 v0, 0x3f800000    # 1.0f

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v0, p1

    .line 40
    :goto_1
    iget-object v1, p0, LV8/d$r;->w:Lexpo/modules/audio/AudioPlayer;

    .line 41
    .line 42
    invoke-virtual {v1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 47
    .line 48
    new-instance v2, LD1/M;

    .line 49
    .line 50
    invoke-direct {v2, p1, v0}, LD1/M;-><init>(FF)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v1, v2}, LD1/N;->f(LD1/M;)V

    .line 54
    .line 55
    .line 56
    sget-object p1, LMa/D;->a:LMa/D;

    .line 57
    .line 58
    return-object p1

    .line 59
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LV8/d$r;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LV8/d$r;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LV8/d$r;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LV8/d$r;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
