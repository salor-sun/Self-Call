.class final LM8/i0$S;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;->i(Landroid/app/Activity;LM8/k;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:Landroid/app/Activity;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:I

.field x:I

.field final synthetic y:LM8/i0;

.field final synthetic z:LM8/k;


# direct methods
.method constructor <init>(LM8/i0;LM8/k;Landroid/app/Activity;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$S;->y:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$S;->z:LM8/k;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$S;->A:Landroid/app/Activity;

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

.method public static synthetic A(LM8/i0;LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LM8/i0$S;->E(LM8/i0;LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final D(ILM8/k;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;LN8/f;)LMa/D;
    .locals 9

    .line 1
    const-string v0, "OpenIapModule"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x0

    .line 6
    :try_start_0
    const-class v4, Lx3/m;

    .line 7
    .line 8
    const-class v5, Lx3/m$a;

    .line 9
    .line 10
    const-string v6, "newBuilder"

    .line 11
    .line 12
    invoke-virtual {v4, v6, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    invoke-virtual {v6, v3, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    const-string v7, "setBillingProgram"

    .line 21
    .line 22
    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 23
    .line 24
    filled-new-array {v8}, [Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v8

    .line 28
    invoke-virtual {v5, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {v7, v6, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    const-string p0, "setExternalTransactionToken"

    .line 44
    .line 45
    const-class v7, Ljava/lang/String;

    .line 46
    .line 47
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {v5, p0, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p1}, LM8/k;->b()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p0, v6, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    const-string p0, "build"

    .line 67
    .line 68
    invoke-virtual {v5, p0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0, v6, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    const-class p1, Lx3/l;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    filled-new-array {p1}, [Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    new-instance v7, LM8/L0;

    .line 87
    .line 88
    invoke-direct {v7, p4, p5}, LM8/L0;-><init>(LM8/i0;LN8/f;)V

    .line 89
    .line 90
    .line 91
    invoke-static {v5, v6, v7}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p4

    .line 95
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    const-string v6, "showBillingProgramInformationDialog"

    .line 100
    .line 101
    const-class v7, Landroid/app/Activity;

    .line 102
    .line 103
    filled-new-array {v7, v4, p1}, [Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {v5, v6, p1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    filled-new-array {p3, p0, p4}, [Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p1, p2, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :catch_0
    move-exception p0

    .line 120
    goto :goto_0

    .line 121
    :catch_1
    move-exception p0

    .line 122
    goto :goto_1

    .line 123
    :catch_2
    move-exception p0

    .line 124
    goto :goto_2

    .line 125
    :goto_0
    sget-object p1, LM8/V;->a:LM8/V;

    .line 126
    .line 127
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    new-instance p3, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string p4, "Failed to show Billing Program information dialog: "

    .line 137
    .line 138
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    new-instance p1, LM8/T$t;

    .line 152
    .line 153
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    if-nez p2, :cond_0

    .line 158
    .line 159
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    :cond_0
    invoke-direct {p1, p2}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-static {p5, p1, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    goto :goto_3

    .line 174
    :goto_1
    sget-object p1, LM8/V;->a:LM8/V;

    .line 175
    .line 176
    const-string p2, "BillingProgramInformationDialogParams not found. Requires Billing Library 9.1.0+"

    .line 177
    .line 178
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    new-instance p0, LM8/T$f;

    .line 182
    .line 183
    invoke-direct {p0, v3, v1, v3}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 184
    .line 185
    .line 186
    invoke-static {p5, p0, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :goto_2
    sget-object p1, LM8/V;->a:LM8/V;

    .line 191
    .line 192
    const-string p2, "showBillingProgramInformationDialog not found. Requires Billing Library 9.1.0+"

    .line 193
    .line 194
    invoke-virtual {p1, p2, p0, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    new-instance p0, LM8/T$f;

    .line 198
    .line 199
    invoke-direct {p0, v3, v1, v3}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 200
    .line 201
    .line 202
    invoke-static {p5, p0, v3, v2, v3}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :goto_3
    sget-object p0, LMa/D;->a:LMa/D;

    .line 206
    .line 207
    return-object p0
.end method

.method private static final E(LM8/i0;LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-string p3, "onBillingProgramInformationDialogResponse"

    .line 6
    .line 7
    invoke-static {p2, p3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const/4 p3, 0x0

    .line 12
    if-eqz p2, :cond_3

    .line 13
    .line 14
    if-eqz p4, :cond_0

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    aget-object p2, p4, p2

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p2, p3

    .line 21
    :goto_0
    instance-of p4, p2, Lcom/android/billingclient/api/e;

    .line 22
    .line 23
    if-eqz p4, :cond_1

    .line 24
    .line 25
    check-cast p2, Lcom/android/billingclient/api/e;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move-object p2, p3

    .line 29
    :goto_1
    if-nez p2, :cond_2

    .line 30
    .line 31
    const-string p2, "Missing Billing Program information dialog result"

    .line 32
    .line 33
    invoke-static {p0, p2}, LM8/i0;->I(LM8/i0;Ljava/lang/String;)Lcom/android/billingclient/api/e;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    :cond_2
    invoke-static {p2}, LP8/c;->a(Lcom/android/billingclient/api/e;)LM8/m;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const/4 p2, 0x2

    .line 42
    invoke-static {p1, p0, p3, p2, p3}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_3
    return-object p3
.end method

.method public static synthetic z(ILM8/k;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LM8/i0$S;->D(ILM8/k;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$S;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$S;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$S;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance p1, LM8/i0$S;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$S;->y:LM8/i0;

    .line 4
    .line 5
    iget-object v1, p0, LM8/i0$S;->z:LM8/k;

    .line 6
    .line 7
    iget-object v2, p0, LM8/i0$S;->A:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, LM8/i0$S;-><init>(LM8/i0;LM8/k;Landroid/app/Activity;LQa/e;)V

    .line 10
    .line 11
    .line 12
    return-object p1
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
    iget v1, p0, LM8/i0$S;->x:I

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
    iget-object v0, p0, LM8/i0$S;->v:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, LM8/i;

    .line 15
    .line 16
    iget-object v0, p0, LM8/i0$S;->u:Ljava/lang/Object;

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
    iget-object p1, p0, LM8/i0$S;->y:LM8/i0;

    .line 36
    .line 37
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    if-eqz v6, :cond_5

    .line 42
    .line 43
    invoke-virtual {v6}, Lcom/android/billingclient/api/a;->e()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_4

    .line 48
    .line 49
    iget-object p1, p0, LM8/i0$S;->y:LM8/i0;

    .line 50
    .line 51
    iget-object v1, p0, LM8/i0$S;->z:LM8/k;

    .line 52
    .line 53
    invoke-virtual {v1}, LM8/k;->a()LM8/i;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {p1, v1}, LM8/i0;->F(LM8/i0;LM8/i;)LM8/i;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object v1, p0, LM8/i0$S;->y:LM8/i0;

    .line 62
    .line 63
    invoke-static {v1, p1}, LM8/i0;->H(LM8/i0;LM8/i;)I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    sget-object v1, LM8/i;->x:LM8/i;

    .line 68
    .line 69
    if-ne p1, v1, :cond_3

    .line 70
    .line 71
    iget-object v1, p0, LM8/i0$S;->y:LM8/i0;

    .line 72
    .line 73
    invoke-static {v1}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iget-object v5, p0, LM8/i0$S;->z:LM8/k;

    .line 78
    .line 79
    iget-object v7, p0, LM8/i0$S;->A:Landroid/app/Activity;

    .line 80
    .line 81
    iget-object v8, p0, LM8/i0$S;->y:LM8/i0;

    .line 82
    .line 83
    new-instance v3, LM8/K0;

    .line 84
    .line 85
    invoke-direct/range {v3 .. v8}, LM8/K0;-><init>(ILM8/k;Lcom/android/billingclient/api/a;Landroid/app/Activity;LM8/i0;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v6}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    iput-object v5, p0, LM8/i0$S;->u:Ljava/lang/Object;

    .line 93
    .line 94
    invoke-static {p1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iput-object p1, p0, LM8/i0$S;->v:Ljava/lang/Object;

    .line 99
    .line 100
    iput v4, p0, LM8/i0$S;->w:I

    .line 101
    .line 102
    iput v2, p0, LM8/i0$S;->x:I

    .line 103
    .line 104
    invoke-virtual {v1, v6, v3, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-ne p1, v0, :cond_2

    .line 109
    .line 110
    return-object v0

    .line 111
    :cond_2
    return-object p1

    .line 112
    :cond_3
    new-instance p1, LM8/T$d;

    .line 113
    .line 114
    const-string v0, "showBillingProgramInformationDialog only supports BILLING_CHOICE"

    .line 115
    .line 116
    invoke-direct {p1, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p1

    .line 120
    :cond_4
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 121
    .line 122
    throw p1

    .line 123
    :cond_5
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 124
    .line 125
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
    invoke-virtual {p0, p1, p2}, LM8/i0$S;->C(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
