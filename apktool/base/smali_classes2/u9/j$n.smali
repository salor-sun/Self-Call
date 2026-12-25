.class final Lu9/j$n;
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
    iput-object p1, p0, Lu9/j$n;->v:Lu9/j;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$n;->w:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lu9/j$n;->x:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lu9/j$n;->y:LL9/s;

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
    new-instance v0, Lu9/j$n;

    .line 2
    .line 3
    iget-object v1, p0, Lu9/j$n;->v:Lu9/j;

    .line 4
    .line 5
    iget-object v2, p0, Lu9/j$n;->w:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lu9/j$n;->x:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lu9/j$n;->y:LL9/s;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lu9/j$n;-><init>(Lu9/j;Ljava/lang/String;Ljava/lang/String;LL9/s;LQa/e;)V

    .line 13
    .line 14
    .line 15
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
    iget v1, p0, Lu9/j$n;->u:I

    .line 6
    .line 7
    const-string v2, "createBillingProgramReportingDetailsAndroid"

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :try_start_1
    iget-object p1, p0, Lu9/j$n;->v:Lu9/j;

    .line 32
    .line 33
    iget-object v1, p0, Lu9/j$n;->w:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p1, v1}, Lu9/j;->z(Lu9/j;Ljava/lang/String;)LM8/i;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object v1, p0, Lu9/j$n;->v:Lu9/j;

    .line 40
    .line 41
    invoke-static {v1}, Lu9/j;->v(Lu9/j;)LO8/g;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iget-object v4, p0, Lu9/j$n;->v:Lu9/j;

    .line 46
    .line 47
    iget-object v5, p0, Lu9/j$n;->x:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v4, v5}, Lu9/j;->A(Lu9/j;Ljava/lang/String;)LM8/q;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    iput v3, p0, Lu9/j$n;->u:I

    .line 54
    .line 55
    invoke-virtual {v1, p1, v4, p0}, LO8/g;->r(LM8/i;LM8/q;LQa/e;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v0, :cond_2

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_2
    :goto_0
    check-cast p1, LM8/l;

    .line 63
    .line 64
    const-string v0, "billingProgram"

    .line 65
    .line 66
    iget-object v1, p0, Lu9/j$n;->w:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v1, "externalTransactionToken"

    .line 73
    .line 74
    invoke-virtual {p1}, LM8/l;->a()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {v1, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    filled-new-array {v0, p1}, [Lkotlin/Pair;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-static {p1}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 91
    .line 92
    invoke-virtual {v0, v2, p1}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lu9/j$n;->y:LL9/s;

    .line 96
    .line 97
    invoke-interface {v0, p1}, LL9/s;->f(Ljava/util/Map;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :goto_1
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 102
    .line 103
    invoke-virtual {v0, v2, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lu9/j$n;->y:LL9/s;

    .line 107
    .line 108
    sget-object v1, LM8/T$z;->z:LM8/T$z$a;

    .line 109
    .line 110
    invoke-virtual {v1}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-interface {v0, v1, v2, p1}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    :goto_2
    sget-object p1, LMa/D;->a:LMa/D;

    .line 122
    .line 123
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
    invoke-virtual {p0, p1, p2}, Lu9/j$n;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lu9/j$n;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$n;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$n;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
