.class final LM8/O0$b;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/O0;->c(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Lkotlin/jvm/functions/Function1;

.field final synthetic x:Lkotlin/jvm/functions/Function1;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/O0$b;->w:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iput-object p2, p0, LM8/O0$b;->x:Lkotlin/jvm/functions/Function1;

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
    .locals 3

    .line 1
    new-instance v0, LM8/O0$b;

    .line 2
    .line 3
    iget-object v1, p0, LM8/O0$b;->w:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iget-object v2, p0, LM8/O0$b;->x:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LM8/O0$b;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LM8/O0$b;->v:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, LM8/O0$b;->v:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lxc/N;

    .line 5
    .line 6
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v2, p0, LM8/O0$b;->u:I

    .line 11
    .line 12
    const/4 v7, 0x1

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    if-ne v2, v7, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    new-instance v4, LM8/O0$b$a;

    .line 33
    .line 34
    iget-object p1, p0, LM8/O0$b;->w:Lkotlin/jvm/functions/Function1;

    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    invoke-direct {v4, p1, v8}, LM8/O0$b$a;-><init>(Lkotlin/jvm/functions/Function1;LQa/e;)V

    .line 38
    .line 39
    .line 40
    const/4 v5, 0x3

    .line 41
    const/4 v6, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-static/range {v1 .. v6}, Lxc/i;->b(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/V;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v4, LM8/O0$b$b;

    .line 49
    .line 50
    iget-object v2, p0, LM8/O0$b;->x:Lkotlin/jvm/functions/Function1;

    .line 51
    .line 52
    invoke-direct {v4, v2, v8}, LM8/O0$b$b;-><init>(Lkotlin/jvm/functions/Function1;LQa/e;)V

    .line 53
    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-static/range {v1 .. v6}, Lxc/i;->b(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/V;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const/4 v3, 0x2

    .line 61
    new-array v3, v3, [Lxc/V;

    .line 62
    .line 63
    const/4 v4, 0x0

    .line 64
    aput-object p1, v3, v4

    .line 65
    .line 66
    aput-object v2, v3, v7

    .line 67
    .line 68
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, LM8/O0$b;->v:Ljava/lang/Object;

    .line 73
    .line 74
    iput v7, p0, LM8/O0$b;->u:I

    .line 75
    .line 76
    invoke-static {v3, p0}, Lxc/f;->b([Lxc/V;LQa/e;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_2

    .line 81
    .line 82
    return-object v0

    .line 83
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
    invoke-virtual {p0, p1, p2}, LM8/O0$b;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LM8/O0$b;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/O0$b;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/O0$b;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
