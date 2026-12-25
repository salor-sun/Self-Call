.class final Lu9/f$c;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu9/f;->h(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:LW9/c;

.field final synthetic w:Ljava/lang/String;

.field final synthetic x:Ljava/util/Map;


# direct methods
.method constructor <init>(LW9/c;Ljava/lang/String;Ljava/util/Map;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/f$c;->v:LW9/c;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/f$c;->w:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lu9/f$c;->x:Ljava/util/Map;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance p1, Lu9/f$c;

    .line 2
    .line 3
    iget-object v0, p0, Lu9/f$c;->v:LW9/c;

    .line 4
    .line 5
    iget-object v1, p0, Lu9/f$c;->w:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lu9/f$c;->x:Ljava/util/Map;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Lu9/f$c;-><init>(LW9/c;Ljava/lang/String;Ljava/util/Map;LQa/e;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lu9/f$c;->u:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lu9/f$c;->v:LW9/c;

    .line 12
    .line 13
    iget-object v0, p0, Lu9/f$c;->w:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v1, p0, Lu9/f$c;->x:Ljava/util/Map;

    .line 16
    .line 17
    invoke-virtual {p1, v0, v1}, LW9/c;->j(Ljava/lang/String;Ljava/util/Map;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, LMa/D;->a:LMa/D;

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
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
    invoke-virtual {p0, p1, p2}, Lu9/f$c;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lu9/f$c;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/f$c;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/f$c;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
