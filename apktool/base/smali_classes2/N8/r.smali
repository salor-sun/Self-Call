.class public abstract LN8/r;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static synthetic a(Lcom/android/billingclient/api/a;Lx3/D;Ljava/lang/String;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LN8/r;->j(Lcom/android/billingclient/api/a;Lx3/D;Ljava/lang/String;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, LN8/r;->e(Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;Lcom/android/billingclient/api/e;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic c(LN8/f;Ljava/lang/String;Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LN8/r;->k(LN8/f;Ljava/lang/String;Lcom/android/billingclient/api/e;Ljava/util/List;)V

    return-void
.end method

.method public static final d(Lcom/android/billingclient/api/a;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V
    .locals 7

    .line 1
    const-string v0, "productType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "skus"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "basePlanIdsBySku"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "onResult"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p2}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    invoke-interface {v4}, Ljava/util/Set;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    :cond_0
    move-object v3, p4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-instance v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    invoke-direct {v2, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lx3/D;->b()Lx3/D$a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0, p1}, Lx3/D$a;->b(Ljava/lang/String;)Lx3/D$a;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Lx3/D$a;->a()Lx3/D;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "build(...)"

    .line 54
    .line 55
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :try_start_0
    new-instance v1, LN8/q;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    move-object v5, p1

    .line 61
    move-object v6, p3

    .line 62
    move-object v3, p4

    .line 63
    :try_start_1
    invoke-direct/range {v1 .. v6}, LN8/q;-><init>(Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/a;->i(Lx3/D;Lx3/B;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :catch_0
    move-object v3, p4

    .line 71
    :catch_1
    const/4 p0, 0x1

    .line 72
    invoke-virtual {v2, p2, p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    if-eqz p0, :cond_2

    .line 77
    .line 78
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-interface {v3, p0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    :cond_2
    return-void

    .line 86
    :goto_0
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-interface {v3, p0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method private static final e(Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 4

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "purchaseList"

    .line 7
    .line 8
    invoke-static {p6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p5}, Lcom/android/billingclient/api/e;->c()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-interface {p6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p5

    .line 43
    :cond_2
    :goto_0
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result p6

    .line 47
    if-eqz p6, :cond_6

    .line 48
    .line 49
    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p6

    .line 53
    check-cast p6, Lx3/A;

    .line 54
    .line 55
    invoke-virtual {p6}, Lx3/A;->g()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v1, "getProducts(...)"

    .line 60
    .line 61
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    const/4 v2, 0x0

    .line 73
    if-eqz v1, :cond_4

    .line 74
    .line 75
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    move-object v3, v1

    .line 80
    check-cast v3, Ljava/lang/String;

    .line 81
    .line 82
    invoke-interface {p2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_3

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    move-object v1, v2

    .line 90
    :goto_1
    check-cast v1, Ljava/lang/String;

    .line 91
    .line 92
    if-eqz v1, :cond_5

    .line 93
    .line 94
    sget-object v0, LP8/a;->a:LP8/a;

    .line 95
    .line 96
    invoke-static {p6}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p4, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    check-cast v1, Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {v0, p6, p3, v1}, LP8/a;->h(Lx3/A;Ljava/lang/String;Ljava/lang/String;)LM8/i1;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    :cond_5
    if-eqz v2, :cond_2

    .line 110
    .line 111
    invoke-interface {p0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_6
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public static final f(Lcom/android/billingclient/api/a;LN8/v;LN8/h;Ljava/util/List;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/android/billingclient/api/a;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    move-object p1, p0

    .line 11
    move-object p0, v1

    .line 12
    move-object v1, p4

    .line 13
    move-object p4, p2

    .line 14
    move-object p2, p3

    .line 15
    move-object p3, v1

    .line 16
    invoke-virtual/range {p0 .. p5}, LN8/v;->g(Lcom/android/billingclient/api/a;Ljava/util/List;Ljava/lang/String;LN8/h;LQa/e;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, LM8/T$o;->w:LM8/T$o;

    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    sget-object p0, LM8/T$o;->w:LM8/T$o;

    .line 25
    .line 26
    throw p0
.end method

.method public static final g(Lcom/android/billingclient/api/a;LN8/v;LN8/h;Ljava/util/List;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/android/billingclient/api/a;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    move-object p1, p0

    .line 11
    move-object p0, v1

    .line 12
    move-object v1, p4

    .line 13
    move-object p4, p2

    .line 14
    move-object p2, p3

    .line 15
    move-object p3, v1

    .line 16
    invoke-virtual/range {p0 .. p5}, LN8/v;->h(Lcom/android/billingclient/api/a;Ljava/util/List;Ljava/lang/String;LN8/h;LQa/e;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, LM8/T$o;->w:LM8/T$o;

    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    sget-object p0, LM8/T$o;->w:LM8/T$o;

    .line 25
    .line 26
    throw p0
.end method

.method public static final h(Lcom/android/billingclient/api/a;LN8/h;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/android/billingclient/api/a;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-static {}, Lx3/D;->b()Lx3/D$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p2}, Lx3/D$a;->b(Ljava/lang/String;)Lx3/D$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "setProductType(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "subs"

    .line 23
    .line 24
    invoke-static {p2, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    if-eqz p3, :cond_0

    .line 31
    .line 32
    :try_start_0
    sget-object p3, LMa/q;->r:LMa/q$a;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    const-string v1, "setIncludeSuspended"

    .line 39
    .line 40
    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 41
    .line 42
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {p3, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    const/4 v1, 0x1

    .line 51
    invoke-static {v1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p3, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    invoke-static {p3}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catchall_0
    move-exception p3

    .line 68
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 69
    .line 70
    invoke-static {p3}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    invoke-static {p3}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    :cond_0
    :goto_0
    invoke-virtual {v0}, Lx3/D$a;->a()Lx3/D;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    const-string v0, "build(...)"

    .line 82
    .line 83
    invoke-static {p3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance v0, LN8/o;

    .line 87
    .line 88
    invoke-direct {v0, p0, p3, p2}, LN8/o;-><init>(Lcom/android/billingclient/api/a;Lx3/D;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p0, v0, p4}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_1
    sget-object p0, LM8/T$o;->w:LM8/T$o;

    .line 97
    .line 98
    throw p0

    .line 99
    :cond_2
    sget-object p0, LM8/T$o;->w:LM8/T$o;

    .line 100
    .line 101
    throw p0
.end method

.method public static synthetic i(Lcom/android/billingclient/api/a;LN8/h;Ljava/lang/String;ZLQa/e;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, LN8/r;->h(Lcom/android/billingclient/api/a;LN8/h;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final j(Lcom/android/billingclient/api/a;Lx3/D;Ljava/lang/String;LN8/f;)LMa/D;
    .locals 1

    .line 1
    const-string v0, "operation"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LN8/p;

    .line 7
    .line 8
    invoke-direct {v0, p3, p2}, LN8/p;-><init>(LN8/f;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/android/billingclient/api/a;->i(Lx3/D;Lx3/B;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, LMa/D;->a:LMa/D;

    .line 15
    .line 16
    return-object p0
.end method

.method private static final k(LN8/f;Ljava/lang/String;Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 4

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "purchaseList"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/android/billingclient/api/e;->c()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x2

    .line 16
    const/4 v2, 0x0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    new-instance p2, Ljava/util/ArrayList;

    .line 20
    .line 21
    const/16 v0, 0xa

    .line 22
    .line 23
    invoke-static {p3, v0}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-direct {p2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lx3/A;

    .line 45
    .line 46
    sget-object v3, LP8/a;->a:LP8/a;

    .line 47
    .line 48
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v0, p1, v2}, LP8/a;->h(Lx3/A;Ljava/lang/String;Ljava/lang/String;)LM8/i1;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {p2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-static {p0, p2, v2, v1, v2}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    invoke-static {p2}, LM8/U;->c(Lcom/android/billingclient/api/e;)LM8/T;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {p0, p1, v2, v1, v2}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public static final l(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "offers"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    move-object v3, v2

    .line 24
    check-cast v3, LN8/x;

    .line 25
    .line 26
    invoke-virtual {v3}, LN8/x;->b()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-static {v3, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object v2, v0

    .line 38
    :goto_0
    check-cast v2, LN8/x;

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v2}, LN8/x;->a()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move-object p1, v0

    .line 48
    :goto_1
    if-nez p1, :cond_6

    .line 49
    .line 50
    new-instance p1, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    :cond_3
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_5

    .line 64
    .line 65
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, LN8/x;

    .line 70
    .line 71
    invoke-virtual {v1}, LN8/x;->a()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    invoke-static {v1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-nez v2, :cond_4

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_4
    move-object v1, v0

    .line 85
    :goto_3
    if-eqz v1, :cond_3

    .line 86
    .line 87
    invoke-interface {p1, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    invoke-static {p1}, LNa/u;->c0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-static {p0}, LNa/u;->K0(Ljava/util/List;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast p0, Ljava/lang/String;

    .line 100
    .line 101
    return-object p0

    .line 102
    :cond_6
    return-object p1
.end method

.method public static final m(Lcom/android/billingclient/api/a;LN8/h;ZLQa/e;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p3, LN8/r$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LN8/r$a;

    .line 7
    .line 8
    iget v1, v0, LN8/r$a;->z:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LN8/r$a;->z:I

    .line 18
    .line 19
    :goto_0
    move-object v5, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, LN8/r$a;

    .line 22
    .line 23
    invoke-direct {v0, p3}, LN8/r$a;-><init>(LQa/e;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p3, v5, LN8/r$a;->y:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, v5, LN8/r$a;->z:I

    .line 34
    .line 35
    const/4 v8, 0x2

    .line 36
    const/4 v2, 0x1

    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    if-eq v1, v2, :cond_2

    .line 40
    .line 41
    if-ne v1, v8, :cond_1

    .line 42
    .line 43
    iget-object p0, v5, LN8/r$a;->w:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Ljava/util/Collection;

    .line 46
    .line 47
    iget-object p1, v5, LN8/r$a;->v:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, Ljava/util/List;

    .line 50
    .line 51
    iget-object p2, v5, LN8/r$a;->u:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p2, LN8/h;

    .line 54
    .line 55
    iget-object p2, v5, LN8/r$a;->t:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p2, Lcom/android/billingclient/api/a;

    .line 58
    .line 59
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_4

    .line 63
    .line 64
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_2
    iget-boolean p2, v5, LN8/r$a;->x:Z

    .line 73
    .line 74
    iget-object p0, v5, LN8/r$a;->w:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p0, Ljava/util/Collection;

    .line 77
    .line 78
    iget-object p1, v5, LN8/r$a;->v:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p1, Ljava/util/List;

    .line 81
    .line 82
    iget-object v1, v5, LN8/r$a;->u:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v1, LN8/h;

    .line 85
    .line 86
    iget-object v2, v5, LN8/r$a;->t:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v2, Lcom/android/billingclient/api/a;

    .line 89
    .line 90
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    move-object v9, v2

    .line 94
    move-object v2, v1

    .line 95
    move-object v1, v9

    .line 96
    goto :goto_2

    .line 97
    :cond_3
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    if-eqz p0, :cond_6

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/android/billingclient/api/a;->e()Z

    .line 103
    .line 104
    .line 105
    move-result p3

    .line 106
    if-eqz p3, :cond_6

    .line 107
    .line 108
    new-instance p3, Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 111
    .line 112
    .line 113
    iput-object p0, v5, LN8/r$a;->t:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object p1, v5, LN8/r$a;->u:Ljava/lang/Object;

    .line 116
    .line 117
    iput-object p3, v5, LN8/r$a;->v:Ljava/lang/Object;

    .line 118
    .line 119
    iput-object p3, v5, LN8/r$a;->w:Ljava/lang/Object;

    .line 120
    .line 121
    iput-boolean p2, v5, LN8/r$a;->x:Z

    .line 122
    .line 123
    iput v2, v5, LN8/r$a;->z:I

    .line 124
    .line 125
    const-string v3, "inapp"

    .line 126
    .line 127
    const/4 v4, 0x0

    .line 128
    const/16 v6, 0x8

    .line 129
    .line 130
    const/4 v7, 0x0

    .line 131
    move-object v1, p0

    .line 132
    move-object v2, p1

    .line 133
    invoke-static/range {v1 .. v7}, LN8/r;->i(Lcom/android/billingclient/api/a;LN8/h;Ljava/lang/String;ZLQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    if-ne p0, v0, :cond_4

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_4
    move-object p1, p3

    .line 141
    move-object p3, p0

    .line 142
    move-object p0, p1

    .line 143
    :goto_2
    check-cast p3, Ljava/lang/Iterable;

    .line 144
    .line 145
    invoke-static {p0, p3}, LNa/u;->B(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 146
    .line 147
    .line 148
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    iput-object p0, v5, LN8/r$a;->t:Ljava/lang/Object;

    .line 153
    .line 154
    invoke-static {v2}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    iput-object p0, v5, LN8/r$a;->u:Ljava/lang/Object;

    .line 159
    .line 160
    iput-object p1, v5, LN8/r$a;->v:Ljava/lang/Object;

    .line 161
    .line 162
    iput-object p1, v5, LN8/r$a;->w:Ljava/lang/Object;

    .line 163
    .line 164
    iput-boolean p2, v5, LN8/r$a;->x:Z

    .line 165
    .line 166
    iput v8, v5, LN8/r$a;->z:I

    .line 167
    .line 168
    const-string p0, "subs"

    .line 169
    .line 170
    invoke-static {v1, v2, p0, p2, v5}, LN8/r;->h(Lcom/android/billingclient/api/a;LN8/h;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    if-ne p3, v0, :cond_5

    .line 175
    .line 176
    :goto_3
    return-object v0

    .line 177
    :cond_5
    move-object p0, p1

    .line 178
    :goto_4
    check-cast p3, Ljava/lang/Iterable;

    .line 179
    .line 180
    invoke-static {p0, p3}, LNa/u;->B(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 181
    .line 182
    .line 183
    return-object p1

    .line 184
    :cond_6
    sget-object p0, LM8/T$o;->w:LM8/T$o;

    .line 185
    .line 186
    throw p0
.end method

.method public static synthetic n(Lcom/android/billingclient/api/a;LN8/h;ZLQa/e;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2, p3}, LN8/r;->m(Lcom/android/billingclient/api/a;LN8/h;ZLQa/e;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
