.class final LM8/i0$Y;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;-><init>(Landroid/content/Context;LM8/c;Ldev/hyo/openiap/listener/UserChoiceBillingListener;Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:I

.field synthetic w:Ljava/lang/Object;


# direct methods
.method constructor <init>(LQa/e;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0, p1}, LSa/m;-><init>(ILQa/e;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 1

    .line 1
    new-instance v0, LM8/i0$Y;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LM8/i0$Y;-><init>(LQa/e;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, LM8/i0$Y;->w:Ljava/lang/Object;

    .line 7
    .line 8
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, LM8/i0$Y;->w:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LM8/V1;

    .line 4
    .line 5
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, p0, LM8/i0$Y;->v:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    if-ne v2, v3, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, LM8/i0$Y;->u:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, LM8/E1;

    .line 19
    .line 20
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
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
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, LM8/V1;->b()LM8/o1;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    sget-object v2, LM8/o1;->s:LM8/o1;

    .line 40
    .line 41
    if-ne p1, v2, :cond_4

    .line 42
    .line 43
    invoke-virtual {v0}, LM8/V1;->a()LM8/E1;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    if-eqz v4, :cond_3

    .line 48
    .line 49
    iput-object v0, p0, LM8/i0$Y;->w:Ljava/lang/Object;

    .line 50
    .line 51
    invoke-static {v4}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, LM8/i0$Y;->u:Ljava/lang/Object;

    .line 56
    .line 57
    iput v3, p0, LM8/i0$Y;->v:I

    .line 58
    .line 59
    const-string v5, "OpenIapModule"

    .line 60
    .line 61
    const/4 v6, 0x0

    .line 62
    const/4 v8, 0x4

    .line 63
    const/4 v9, 0x0

    .line 64
    move-object v7, p0

    .line 65
    invoke-static/range {v4 .. v9}, LP8/e;->k(LM8/E1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v1, :cond_2

    .line 70
    .line 71
    return-object v1

    .line 72
    :cond_2
    :goto_0
    move-object v3, p1

    .line 73
    check-cast v3, LM8/F1;

    .line 74
    .line 75
    invoke-virtual {v0}, LM8/V1;->b()LM8/o1;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    new-instance v1, LM8/W1;

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    const/4 v5, 0x1

    .line 83
    const/4 v6, 0x0

    .line 84
    invoke-direct/range {v1 .. v6}, LM8/W1;-><init>(Ljava/util/List;LM8/F1;LM8/o1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 85
    .line 86
    .line 87
    return-object v1

    .line 88
    :cond_3
    new-instance p1, LM8/T$d;

    .line 89
    .line 90
    const-string v0, "Missing IAPKit verification parameters"

    .line 91
    .line 92
    invoke-direct {p1, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p1

    .line 96
    :cond_4
    new-instance p1, LM8/T$f;

    .line 97
    .line 98
    const/4 v0, 0x0

    .line 99
    invoke-direct {p1, v0, v3, v0}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 100
    .line 101
    .line 102
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM8/V1;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LM8/i0$Y;->z(LM8/V1;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(LM8/V1;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$Y;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$Y;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$Y;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
