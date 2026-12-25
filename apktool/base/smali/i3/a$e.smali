.class final Li3/a$e;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li3/a;->h(Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:Lbb/D;

.field final synthetic B:Le3/j;

.field u:I

.field final synthetic v:Li3/a;

.field final synthetic w:Lbb/D;

.field final synthetic x:Lbb/D;

.field final synthetic y:Lq3/f;

.field final synthetic z:Ljava/lang/Object;


# direct methods
.method constructor <init>(Li3/a;Lbb/D;Lbb/D;Lq3/f;Ljava/lang/Object;Lbb/D;Le3/j;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li3/a$e;->v:Li3/a;

    .line 2
    .line 3
    iput-object p2, p0, Li3/a$e;->w:Lbb/D;

    .line 4
    .line 5
    iput-object p3, p0, Li3/a$e;->x:Lbb/D;

    .line 6
    .line 7
    iput-object p4, p0, Li3/a$e;->y:Lq3/f;

    .line 8
    .line 9
    iput-object p5, p0, Li3/a$e;->z:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p6, p0, Li3/a$e;->A:Lbb/D;

    .line 12
    .line 13
    iput-object p7, p0, Li3/a$e;->B:Le3/j;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, LSa/m;-><init>(ILQa/e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 9

    .line 1
    new-instance v0, Li3/a$e;

    .line 2
    .line 3
    iget-object v1, p0, Li3/a$e;->v:Li3/a;

    .line 4
    .line 5
    iget-object v2, p0, Li3/a$e;->w:Lbb/D;

    .line 6
    .line 7
    iget-object v3, p0, Li3/a$e;->x:Lbb/D;

    .line 8
    .line 9
    iget-object v4, p0, Li3/a$e;->y:Lq3/f;

    .line 10
    .line 11
    iget-object v5, p0, Li3/a$e;->z:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v6, p0, Li3/a$e;->A:Lbb/D;

    .line 14
    .line 15
    iget-object v7, p0, Li3/a$e;->B:Le3/j;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Li3/a$e;-><init>(Li3/a;Lbb/D;Lbb/D;Lq3/f;Ljava/lang/Object;Lbb/D;Le3/j;LQa/e;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Li3/a$e;->u:I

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
    iget-object v1, p0, Li3/a$e;->v:Li3/a;

    .line 28
    .line 29
    iget-object p1, p0, Li3/a$e;->w:Lbb/D;

    .line 30
    .line 31
    iget-object p1, p1, Lbb/D;->q:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, Lh3/o;

    .line 34
    .line 35
    iget-object v3, p0, Li3/a$e;->x:Lbb/D;

    .line 36
    .line 37
    iget-object v3, v3, Lbb/D;->q:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v3, Le3/h;

    .line 40
    .line 41
    iget-object v4, p0, Li3/a$e;->y:Lq3/f;

    .line 42
    .line 43
    iget-object v5, p0, Li3/a$e;->z:Ljava/lang/Object;

    .line 44
    .line 45
    iget-object v6, p0, Li3/a$e;->A:Lbb/D;

    .line 46
    .line 47
    iget-object v6, v6, Lbb/D;->q:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v6, Lq3/o;

    .line 50
    .line 51
    iget-object v7, p0, Li3/a$e;->B:Le3/j;

    .line 52
    .line 53
    iput v2, p0, Li3/a$e;->u:I

    .line 54
    .line 55
    move-object v8, p0

    .line 56
    move-object v2, p1

    .line 57
    invoke-static/range {v1 .. v8}, Li3/a;->b(Li3/a;Lh3/o;Le3/h;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v0, :cond_2

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_2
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
    invoke-virtual {p0, p1, p2}, Li3/a$e;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Li3/a$e;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Li3/a$e;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Li3/a$e;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
