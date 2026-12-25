.class final LM8/i0$n;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;->R0(LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:I

.field final synthetic x:LM8/i0;


# direct methods
.method constructor <init>(LM8/i0;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$n;->x:LM8/i0;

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

.method public static synthetic A(LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LM8/i0$n;->E(LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final D(Ljava/lang/reflect/Method;Lcom/android/billingclient/api/a;LN8/f;)LMa/D;
    .locals 3

    .line 1
    const-class v0, Lx3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v2, LM8/q0;

    .line 12
    .line 13
    invoke-direct {v2, p2}, LM8/q0;-><init>(LN8/f;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v0, v2}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    sget-object p0, LMa/D;->a:LMa/D;

    .line 28
    .line 29
    return-object p0
.end method

.method private static final E(LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const-string p1, "OpenIapModule"

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const-string v0, "onAlternativeBillingOnlyTokenResponse"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz p2, :cond_6

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    aget-object p2, p3, p2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object p2, v1

    .line 23
    :goto_0
    instance-of v0, p2, Lcom/android/billingclient/api/e;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    check-cast p2, Lcom/android/billingclient/api/e;

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object p2, v1

    .line 31
    :goto_1
    if-eqz p3, :cond_2

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-static {p3, v0}, LNa/n;->a0([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object p3, v1

    .line 40
    :goto_2
    const/4 v2, 0x2

    .line 41
    if-eqz p2, :cond_4

    .line 42
    .line 43
    invoke-virtual {p2}, Lcom/android/billingclient/api/e;->c()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_4

    .line 48
    .line 49
    if-eqz p3, :cond_4

    .line 50
    .line 51
    :try_start_0
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    const-string v0, "getExternalTransactionToken"

    .line 56
    .line 57
    invoke-virtual {p2, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p2, p3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    instance-of p3, p2, Ljava/lang/String;

    .line 66
    .line 67
    if-eqz p3, :cond_3

    .line 68
    .line 69
    check-cast p2, Ljava/lang/String;

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :catch_0
    move-exception v0

    .line 73
    move-object p2, v0

    .line 74
    goto :goto_4

    .line 75
    :cond_3
    move-object p2, v1

    .line 76
    :goto_3
    sget-object p3, LM8/V;->a:LM8/V;

    .line 77
    .line 78
    const-string v0, "\u2713 External transaction token created"

    .line 79
    .line 80
    invoke-virtual {p3, v0, p1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p0, p2, v1, v2, v1}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    goto :goto_6

    .line 87
    :goto_4
    sget-object p3, LM8/V;->a:LM8/V;

    .line 88
    .line 89
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    new-instance v3, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    const-string v4, "Failed to extract token: "

    .line 99
    .line 100
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p3, v0, p2, p1}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p0, v1, v1, v2, v1}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_4
    sget-object v3, LM8/V;->a:LM8/V;

    .line 118
    .line 119
    if-eqz p2, :cond_5

    .line 120
    .line 121
    invoke-virtual {p2}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    goto :goto_5

    .line 126
    :cond_5
    move-object p1, v1

    .line 127
    :goto_5
    new-instance p2, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string p3, "Token creation failed: "

    .line 133
    .line 134
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    const/4 v7, 0x2

    .line 145
    const/4 v8, 0x0

    .line 146
    const/4 v5, 0x0

    .line 147
    const-string v6, "OpenIapModule"

    .line 148
    .line 149
    invoke-static/range {v3 .. v8}, LM8/V;->e(LM8/V;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    invoke-static {p0, v1, v1, v2, v1}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_6
    :goto_6
    return-object v1
.end method

.method public static synthetic z(Ljava/lang/reflect/Method;Lcom/android/billingclient/api/a;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM8/i0$n;->D(Ljava/lang/reflect/Method;Lcom/android/billingclient/api/a;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$n;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$n;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$n;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 1

    .line 1
    new-instance p1, LM8/i0$n;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$n;->x:LM8/i0;

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, LM8/i0$n;-><init>(LM8/i0;LQa/e;)V

    .line 6
    .line 7
    .line 8
    return-object p1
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
    iget v1, p0, LM8/i0$n;->w:I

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
    iget-object v0, p0, LM8/i0$n;->v:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Ljava/lang/reflect/Method;

    .line 15
    .line 16
    iget-object v0, p0, LM8/i0$n;->u:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 19
    .line 20
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object p1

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
    iget-object p1, p0, LM8/i0$n;->x:LM8/i0;

    .line 36
    .line 37
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/android/billingclient/api/a;->e()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    sget-object v1, LM8/V;->a:LM8/V;

    .line 50
    .line 51
    const-string v3, "Creating alternative billing reporting token..."

    .line 52
    .line 53
    const-string v4, "OpenIapModule"

    .line 54
    .line 55
    invoke-virtual {v1, v3, v4}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const-class v3, Lx3/f;

    .line 63
    .line 64
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    const-string v4, "createAlternativeBillingOnlyReportingDetailsAsync"

    .line 69
    .line 70
    invoke-virtual {v1, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iget-object v3, p0, LM8/i0$n;->x:LM8/i0;

    .line 75
    .line 76
    invoke-static {v3}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    new-instance v4, LM8/p0;

    .line 81
    .line 82
    invoke-direct {v4, v1, p1}, LM8/p0;-><init>(Ljava/lang/reflect/Method;Lcom/android/billingclient/api/a;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    iput-object v5, p0, LM8/i0$n;->u:Ljava/lang/Object;

    .line 90
    .line 91
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iput-object v1, p0, LM8/i0$n;->v:Ljava/lang/Object;

    .line 96
    .line 97
    iput v2, p0, LM8/i0$n;->w:I

    .line 98
    .line 99
    invoke-virtual {v3, p1, v4, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-ne p1, v0, :cond_2

    .line 104
    .line 105
    return-object v0

    .line 106
    :cond_2
    return-object p1

    .line 107
    :cond_3
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 108
    .line 109
    throw p1

    .line 110
    :cond_4
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 111
    .line 112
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
    invoke-virtual {p0, p1, p2}, LM8/i0$n;->C(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
