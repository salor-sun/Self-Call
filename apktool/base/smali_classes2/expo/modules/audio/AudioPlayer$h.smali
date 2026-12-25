.class final Lexpo/modules/audio/AudioPlayer$h;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/audio/AudioPlayer;->w1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Lexpo/modules/audio/AudioPlayer;


# direct methods
.method constructor <init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer$h;->w:Lexpo/modules/audio/AudioPlayer;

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
    .locals 2

    .line 1
    new-instance v0, Lexpo/modules/audio/AudioPlayer$h;

    .line 2
    .line 3
    iget-object v1, p0, Lexpo/modules/audio/AudioPlayer$h;->w:Lexpo/modules/audio/AudioPlayer;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lexpo/modules/audio/AudioPlayer$h;-><init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lexpo/modules/audio/AudioPlayer$h;->v:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lexpo/modules/audio/AudioPlayer$h;->u:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v3, :cond_2

    .line 12
    .line 13
    if-ne v1, v2, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lexpo/modules/audio/AudioPlayer$h;->v:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, LAc/d;

    .line 18
    .line 19
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    move-object p1, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :cond_2
    iget-object v1, p0, Lexpo/modules/audio/AudioPlayer$h;->v:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, LAc/d;

    .line 35
    .line 36
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_3
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$h;->v:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, LAc/d;

    .line 46
    .line 47
    :goto_0
    sget-object v1, LMa/D;->a:LMa/D;

    .line 48
    .line 49
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer$h;->v:Ljava/lang/Object;

    .line 50
    .line 51
    iput v3, p0, Lexpo/modules/audio/AudioPlayer$h;->u:I

    .line 52
    .line 53
    invoke-interface {p1, v1, p0}, LAc/d;->d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-ne v1, v0, :cond_4

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    move-object v1, p1

    .line 61
    :goto_1
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$h;->w:Lexpo/modules/audio/AudioPlayer;

    .line 62
    .line 63
    invoke-static {p1}, Lexpo/modules/audio/AudioPlayer;->p0(Lexpo/modules/audio/AudioPlayer;)D

    .line 64
    .line 65
    .line 66
    move-result-wide v4

    .line 67
    double-to-long v4, v4

    .line 68
    iput-object v1, p0, Lexpo/modules/audio/AudioPlayer$h;->v:Ljava/lang/Object;

    .line 69
    .line 70
    iput v2, p0, Lexpo/modules/audio/AudioPlayer$h;->u:I

    .line 71
    .line 72
    invoke-static {v4, v5, p0}, Lxc/Y;->a(JLQa/e;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-ne p1, v0, :cond_0

    .line 77
    .line 78
    :goto_2
    return-object v0
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LAc/d;

    check-cast p2, LQa/e;

    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioPlayer$h;->z(LAc/d;LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final z(LAc/d;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioPlayer$h;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lexpo/modules/audio/AudioPlayer$h;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lexpo/modules/audio/AudioPlayer$h;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
