.class final Lexpo/modules/audio/AudioPlayer$j;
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

.field final synthetic v:Lexpo/modules/audio/AudioPlayer;


# direct methods
.method constructor <init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/audio/AudioPlayer$j;->v:Lexpo/modules/audio/AudioPlayer;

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
    new-instance p1, Lexpo/modules/audio/AudioPlayer$j;

    .line 2
    .line 3
    iget-object v0, p0, Lexpo/modules/audio/AudioPlayer$j;->v:Lexpo/modules/audio/AudioPlayer;

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, Lexpo/modules/audio/AudioPlayer$j;-><init>(Lexpo/modules/audio/AudioPlayer;LQa/e;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lexpo/modules/audio/AudioPlayer$j;->u:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$j;->v:Lexpo/modules/audio/AudioPlayer;

    .line 28
    .line 29
    invoke-static {p1}, Lexpo/modules/audio/AudioPlayer;->b0(Lexpo/modules/audio/AudioPlayer;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    iget-object p1, p0, Lexpo/modules/audio/AudioPlayer$j;->v:Lexpo/modules/audio/AudioPlayer;

    .line 36
    .line 37
    iput v2, p0, Lexpo/modules/audio/AudioPlayer$j;->u:I

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-static {p1, v1, p0, v2, v1}, Lexpo/modules/audio/AudioPlayer;->l1(Lexpo/modules/audio/AudioPlayer;Ljava/util/Map;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-ne p1, v0, :cond_2

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_2
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 48
    .line 49
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LMa/D;

    check-cast p2, LQa/e;

    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioPlayer$j;->z(LMa/D;LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final z(LMa/D;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioPlayer$j;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lexpo/modules/audio/AudioPlayer$j;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lexpo/modules/audio/AudioPlayer$j;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
