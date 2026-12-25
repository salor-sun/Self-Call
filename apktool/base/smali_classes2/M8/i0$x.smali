.class final LM8/i0$x;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;->n1(LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:I

.field final synthetic w:LM8/i0;


# direct methods
.method constructor <init>(LM8/i0;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$x;->w:LM8/i0;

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

.method public static synthetic A(LN8/f;Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/c;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM8/i0$x;->E(LN8/f;Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/c;)V

    return-void
.end method

.method private static final D(Lcom/android/billingclient/api/a;LN8/f;)LMa/D;
    .locals 2

    .line 1
    invoke-static {}, Lx3/u;->a()Lx3/u$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lx3/u$a;->a()Lx3/u;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LM8/B0;

    .line 10
    .line 11
    invoke-direct {v1, p1}, LM8/B0;-><init>(LN8/f;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/android/billingclient/api/a;->d(Lx3/u;Lx3/j;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, LMa/D;->a:LMa/D;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final E(LN8/f;Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/c;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, LM8/U;->c(Lcom/android/billingclient/api/e;)LM8/T;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p0, p1, v2, v1, v2}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    if-eqz p2, :cond_1

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {p2}, Lcom/android/billingclient/api/c;->b()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move-object p1, v2

    .line 27
    :goto_0
    invoke-static {p1}, LN8/j;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p0, p1, v2, v1, v2}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V
    :try_end_0
    .catch LM8/T; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :goto_1
    invoke-static {p0, p1, v2, v1, v2}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static synthetic z(Lcom/android/billingclient/api/a;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LM8/i0$x;->D(Lcom/android/billingclient/api/a;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$x;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$x;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$x;->t(Ljava/lang/Object;)Ljava/lang/Object;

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
    new-instance p1, LM8/i0$x;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$x;->w:LM8/i0;

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, LM8/i0$x;-><init>(LM8/i0;LQa/e;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LM8/i0$x;->v:I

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
    iget-object v0, p0, LM8/i0$x;->u:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception p1

    .line 21
    goto :goto_1

    .line 22
    :catch_1
    move-exception p1

    .line 23
    goto :goto_3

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
    iget-object p1, p0, LM8/i0$x;->w:LM8/i0;

    .line 36
    .line 37
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_6

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/android/billingclient/api/a;->e()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_5

    .line 48
    .line 49
    :try_start_1
    iget-object v1, p0, LM8/i0$x;->w:LM8/i0;

    .line 50
    .line 51
    invoke-static {v1}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-instance v3, LM8/A0;

    .line 56
    .line 57
    invoke-direct {v3, p1}, LM8/A0;-><init>(Lcom/android/billingclient/api/a;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    iput-object v4, p0, LM8/i0$x;->u:Ljava/lang/Object;

    .line 65
    .line 66
    iput v2, p0, LM8/i0$x;->v:I

    .line 67
    .line 68
    invoke-virtual {v1, p1, v3, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_2

    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/String;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 76
    .line 77
    return-object p1

    .line 78
    :goto_1
    instance-of v0, p1, LM8/T;

    .line 79
    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    move-object v0, p1

    .line 83
    check-cast v0, LM8/T;

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_3
    const/4 v0, 0x0

    .line 87
    :goto_2
    if-nez v0, :cond_4

    .line 88
    .line 89
    new-instance v0, LM8/T$z;

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-direct {v0, p1}, LM8/T$z;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    sget-object p1, LM8/V;->a:LM8/V;

    .line 99
    .line 100
    invoke-virtual {v0}, LM8/T;->getMessage()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    new-instance v2, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    const-string v3, "getStorefront failed: "

    .line 110
    .line 111
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const-string v2, "OpenIapModule"

    .line 122
    .line 123
    invoke-virtual {p1, v1, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, LM8/i0$x;->w:LM8/i0;

    .line 127
    .line 128
    invoke-static {p1, v0}, LM8/i0;->P(LM8/i0;LM8/T;)V

    .line 129
    .line 130
    .line 131
    throw v0

    .line 132
    :goto_3
    throw p1

    .line 133
    :cond_5
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 134
    .line 135
    new-instance v0, LM8/i0$x$a;

    .line 136
    .line 137
    iget-object v1, p0, LM8/i0$x;->w:LM8/i0;

    .line 138
    .line 139
    invoke-direct {v0, v1}, LM8/i0$x$a;-><init>(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-static {p1, v0}, LN8/j;->b(LM8/T;Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;

    .line 143
    .line 144
    .line 145
    new-instance p1, LMa/g;

    .line 146
    .line 147
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 148
    .line 149
    .line 150
    throw p1

    .line 151
    :cond_6
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 152
    .line 153
    new-instance v0, LM8/i0$x$b;

    .line 154
    .line 155
    iget-object v1, p0, LM8/i0$x;->w:LM8/i0;

    .line 156
    .line 157
    invoke-direct {v0, v1}, LM8/i0$x$b;-><init>(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-static {p1, v0}, LN8/j;->b(LM8/T;Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;

    .line 161
    .line 162
    .line 163
    new-instance p1, LMa/g;

    .line 164
    .line 165
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 166
    .line 167
    .line 168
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
    invoke-virtual {p0, p1, p2}, LM8/i0$x;->C(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
