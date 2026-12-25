.class final Le3/v$d;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le3/v;->g(Lq3/f;ILQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Lq3/f;

.field final synthetic w:Le3/v;

.field final synthetic x:Lr3/f;

.field final synthetic y:Le3/j;

.field final synthetic z:Le3/n;


# direct methods
.method constructor <init>(Lq3/f;Le3/v;Lr3/f;Le3/j;Le3/n;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le3/v$d;->v:Lq3/f;

    .line 2
    .line 3
    iput-object p2, p0, Le3/v$d;->w:Le3/v;

    .line 4
    .line 5
    iput-object p3, p0, Le3/v$d;->x:Lr3/f;

    .line 6
    .line 7
    iput-object p4, p0, Le3/v$d;->y:Le3/j;

    .line 8
    .line 9
    iput-object p5, p0, Le3/v$d;->z:Le3/n;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, LSa/m;-><init>(ILQa/e;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 7

    .line 1
    new-instance v0, Le3/v$d;

    .line 2
    .line 3
    iget-object v1, p0, Le3/v$d;->v:Lq3/f;

    .line 4
    .line 5
    iget-object v2, p0, Le3/v$d;->w:Le3/v;

    .line 6
    .line 7
    iget-object v3, p0, Le3/v$d;->x:Lr3/f;

    .line 8
    .line 9
    iget-object v4, p0, Le3/v$d;->y:Le3/j;

    .line 10
    .line 11
    iget-object v5, p0, Le3/v$d;->z:Le3/n;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Le3/v$d;-><init>(Lq3/f;Le3/v;Lr3/f;Le3/j;Le3/n;LQa/e;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Le3/v$d;->u:I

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
    return-object p1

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
    new-instance v3, Li3/d;

    .line 28
    .line 29
    iget-object v4, p0, Le3/v$d;->v:Lq3/f;

    .line 30
    .line 31
    iget-object p1, p0, Le3/v$d;->w:Le3/v;

    .line 32
    .line 33
    invoke-virtual {p1}, Le3/v;->c()Le3/h;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Le3/h;->g()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    iget-object v7, p0, Le3/v$d;->v:Lq3/f;

    .line 42
    .line 43
    iget-object v8, p0, Le3/v$d;->x:Lr3/f;

    .line 44
    .line 45
    iget-object v9, p0, Le3/v$d;->y:Le3/j;

    .line 46
    .line 47
    iget-object p1, p0, Le3/v$d;->z:Le3/n;

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    move v10, v2

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const/4 p1, 0x0

    .line 54
    move v10, p1

    .line 55
    :goto_0
    const/4 v6, 0x0

    .line 56
    invoke-direct/range {v3 .. v10}, Li3/d;-><init>(Lq3/f;Ljava/util/List;ILq3/f;Lr3/f;Le3/j;Z)V

    .line 57
    .line 58
    .line 59
    iput v2, p0, Le3/v$d;->u:I

    .line 60
    .line 61
    invoke-virtual {v3, p0}, Li3/d;->h(LQa/e;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v0, :cond_3

    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_3
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Le3/v$d;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Le3/v$d;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Le3/v$d;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Le3/v$d;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
