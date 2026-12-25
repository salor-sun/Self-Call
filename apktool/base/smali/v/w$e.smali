.class final Lv/w$e;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv/w;->i(Li0/J;Lab/o;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Li0/J;

.field final synthetic x:Lab/o;

.field final synthetic y:Lkotlin/jvm/functions/Function1;

.field final synthetic z:Lv/u;


# direct methods
.method constructor <init>(Li0/J;Lab/o;Lkotlin/jvm/functions/Function1;Lv/u;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv/w$e;->w:Li0/J;

    .line 2
    .line 3
    iput-object p2, p0, Lv/w$e;->x:Lab/o;

    .line 4
    .line 5
    iput-object p3, p0, Lv/w$e;->y:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iput-object p4, p0, Lv/w$e;->z:Lv/u;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, LSa/m;-><init>(ILQa/e;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 6

    .line 1
    new-instance v0, Lv/w$e;

    .line 2
    .line 3
    iget-object v1, p0, Lv/w$e;->w:Li0/J;

    .line 4
    .line 5
    iget-object v2, p0, Lv/w$e;->x:Lab/o;

    .line 6
    .line 7
    iget-object v3, p0, Lv/w$e;->y:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iget-object v4, p0, Lv/w$e;->z:Lv/u;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lv/w$e;-><init>(Li0/J;Lab/o;Lkotlin/jvm/functions/Function1;Lv/u;LQa/e;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lv/w$e;->v:Ljava/lang/Object;

    .line 16
    .line 17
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
    iget v1, p0, Lv/w$e;->u:I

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
    iget-object p1, p0, Lv/w$e;->v:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v4, p1

    .line 30
    check-cast v4, Lxc/N;

    .line 31
    .line 32
    iget-object p1, p0, Lv/w$e;->w:Li0/J;

    .line 33
    .line 34
    new-instance v3, Lv/w$e$a;

    .line 35
    .line 36
    iget-object v5, p0, Lv/w$e;->x:Lab/o;

    .line 37
    .line 38
    iget-object v6, p0, Lv/w$e;->y:Lkotlin/jvm/functions/Function1;

    .line 39
    .line 40
    iget-object v7, p0, Lv/w$e;->z:Lv/u;

    .line 41
    .line 42
    const/4 v8, 0x0

    .line 43
    invoke-direct/range {v3 .. v8}, Lv/w$e$a;-><init>(Lxc/N;Lab/o;Lkotlin/jvm/functions/Function1;Lv/u;LQa/e;)V

    .line 44
    .line 45
    .line 46
    iput v2, p0, Lv/w$e;->u:I

    .line 47
    .line 48
    invoke-static {p1, v3, p0}, Lv/q;->d(Li0/J;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-ne p1, v0, :cond_2

    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_2
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 56
    .line 57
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
    invoke-virtual {p0, p1, p2}, Lv/w$e;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lv/w$e;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lv/w$e;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lv/w$e;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
