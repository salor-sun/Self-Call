.class final Lu9/j$u;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu9/j;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Lu9/j;

.field final synthetic w:Ljava/lang/String;

.field final synthetic x:Ljava/lang/String;

.field final synthetic y:LL9/s;


# direct methods
.method constructor <init>(Lu9/j;Ljava/lang/String;Ljava/lang/String;LL9/s;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$u;->v:Lu9/j;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$u;->w:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lu9/j$u;->x:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lu9/j$u;->y:LL9/s;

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
    new-instance v0, Lu9/j$u;

    .line 2
    .line 3
    iget-object v1, p0, Lu9/j$u;->v:Lu9/j;

    .line 4
    .line 5
    iget-object v2, p0, Lu9/j$u;->w:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lu9/j$u;->x:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lu9/j$u;->y:LL9/s;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lu9/j$u;-><init>(Lu9/j;Ljava/lang/String;Ljava/lang/String;LL9/s;LQa/e;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lu9/j$u;->u:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "deepLinkToSubscriptionsAndroid"

    .line 9
    .line 10
    const/4 v4, 0x1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-ne v1, v4, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception p1

    .line 20
    goto :goto_1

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
    :try_start_1
    iget-object p1, p0, Lu9/j$u;->v:Lu9/j;

    .line 33
    .line 34
    invoke-static {p1}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, LM8/i0;->h1()Lkotlin/jvm/functions/Function2;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v1, LM8/n;

    .line 43
    .line 44
    iget-object v5, p0, Lu9/j$u;->w:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v6, p0, Lu9/j$u;->x:Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {v1, v5, v6}, LM8/n;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iput v4, p0, Lu9/j$u;->u:I

    .line 52
    .line 53
    invoke-interface {p1, v1, p0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-ne p1, v0, :cond_2

    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_2
    :goto_0
    sget-object p1, Lu9/g;->a:Lu9/g;

    .line 61
    .line 62
    invoke-static {v4}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p1, v3, v0}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lu9/j$u;->y:LL9/s;

    .line 70
    .line 71
    invoke-interface {p1, v2}, LL9/s;->resolve(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :goto_1
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 76
    .line 77
    invoke-virtual {v0, v3, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lu9/j$u;->y:LL9/s;

    .line 81
    .line 82
    sget-object v1, LM8/T$z;->z:LM8/T$z$a;

    .line 83
    .line 84
    invoke-virtual {v1}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-interface {v0, v1, p1, v2}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    :goto_2
    sget-object p1, LMa/D;->a:LMa/D;

    .line 96
    .line 97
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
    invoke-virtual {p0, p1, p2}, Lu9/j$u;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lu9/j$u;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$u;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$u;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
