.class final LM8/i0$r$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$r;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:LM8/i0;


# direct methods
.method constructor <init>(LM8/i0;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$r$a;->w:LM8/i0;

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

.method private static final C()LM8/T;
    .locals 2

    .line 1
    new-instance v0, LM8/T$x;

    .line 2
    .line 3
    const-string v1, "Billing connection ended"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LM8/T$x;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static synthetic z()LM8/T;
    .locals 1

    .line 1
    invoke-static {}, LM8/i0$r$a;->C()LM8/T;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final A(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$r$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$r$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$r$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, LM8/i0$r$a;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0$r$a;->w:LM8/i0;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LM8/i0$r$a;-><init>(LM8/i0;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LM8/i0$r$a;->v:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, LM8/i0$r$a;->v:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lxc/N;

    .line 4
    .line 5
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iget v0, p0, LM8/i0$r$a;->u:I

    .line 9
    .line 10
    if-nez v0, :cond_5

    .line 11
    .line 12
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LM8/i0$r$a;->w:LM8/i0;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v1, 0x1

    .line 19
    :try_start_0
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 20
    .line 21
    invoke-static {p1}, LM8/i0;->Y(LM8/i0;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    :try_start_1
    invoke-static {p1}, LM8/i0;->X(LM8/i0;)J

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    const-wide/16 v5, 0x1

    .line 31
    .line 32
    add-long/2addr v3, v5

    .line 33
    invoke-static {p1, v3, v4}, LM8/i0;->r0(LM8/i0;J)V

    .line 34
    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-static {p1, v3}, LM8/i0;->p0(LM8/i0;Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-static {p1}, LM8/i0;->W(LM8/i0;)LM8/i0$c;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-static {p1, v3}, LM8/i0;->q0(LM8/i0;LM8/i0$c;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1}, LM8/i0;->d0(LM8/i0;)Ljava/util/Set;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-interface {v6}, Ljava/util/Set;->clear()V

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, LM8/i0;->e0(LM8/i0;)LM8/i0$f;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-static {p1}, LM8/i0;->M(LM8/i0;)V

    .line 60
    .line 61
    .line 62
    new-instance v7, LM8/i0$d;

    .line 63
    .line 64
    invoke-static {p1}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    new-instance v9, LM8/t0;

    .line 69
    .line 70
    invoke-direct {v9}, LM8/t0;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-static {v8, v3, v9, v1, v3}, LN8/h;->j(LN8/h;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    invoke-direct {v7, v4, v5, v6, v8}, LM8/i0$d;-><init>(Lcom/android/billingclient/api/a;LM8/i0$c;LM8/i0$f;Ljava/util/List;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 78
    .line 79
    .line 80
    :try_start_2
    monitor-exit v2

    .line 81
    invoke-virtual {v7}, LM8/i0$d;->c()Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_0

    .line 94
    .line 95
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    check-cast v4, Lab/a;

    .line 100
    .line 101
    invoke-interface {v4}, Lab/a;->invoke()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :catchall_0
    move-exception p1

    .line 106
    goto :goto_1

    .line 107
    :cond_0
    invoke-virtual {v7}, LM8/i0$d;->b()LM8/i0$c;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    if-eqz v2, :cond_1

    .line 112
    .line 113
    invoke-virtual {v2}, LM8/i0$c;->a()Lxc/w;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    if-eqz v2, :cond_1

    .line 118
    .line 119
    invoke-static {v0}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-interface {v2, v4}, Lxc/w;->Y(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    invoke-static {v2}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 128
    .line 129
    .line 130
    :cond_1
    new-instance v2, LM8/T$x;

    .line 131
    .line 132
    const-string v4, "Billing connection ended while a purchase request was in progress"

    .line 133
    .line 134
    invoke-direct {v2, v4}, LM8/T$x;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v7}, LM8/i0$d;->d()LM8/i0$f;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    if-eqz v4, :cond_2

    .line 142
    .line 143
    invoke-virtual {v7}, LM8/i0$d;->d()LM8/i0$f;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v4}, LM8/i0$f;->h()Ljava/util/Set;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    check-cast v4, Ljava/lang/Iterable;

    .line 152
    .line 153
    invoke-static {v4}, LNa/u;->J0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    check-cast v4, Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v2, v4}, LM8/T;->i(Ljava/lang/String;)LM8/T;

    .line 160
    .line 161
    .line 162
    invoke-static {p1, v2}, LM8/i0;->P(LM8/i0;LM8/T;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v7}, LM8/i0$d;->d()LM8/i0$f;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-virtual {p1}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    sget-object v4, LMa/q;->r:LMa/q$a;

    .line 174
    .line 175
    invoke-static {v2}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-static {v2}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-static {v2}, LMa/q;->a(Ljava/lang/Object;)LMa/q;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    :cond_2
    invoke-virtual {v7}, LM8/i0$d;->a()Lcom/android/billingclient/api/a;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    if-eqz p1, :cond_3

    .line 195
    .line 196
    invoke-virtual {p1}, Lcom/android/billingclient/api/a;->c()V

    .line 197
    .line 198
    .line 199
    sget-object v3, LMa/D;->a:LMa/D;

    .line 200
    .line 201
    :cond_3
    invoke-static {v3}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    goto :goto_2

    .line 206
    :catchall_1
    move-exception p1

    .line 207
    monitor-exit v2

    .line 208
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 209
    :goto_1
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 210
    .line 211
    invoke-static {p1}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    :goto_2
    invoke-static {p1}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    if-nez v2, :cond_4

    .line 224
    .line 225
    check-cast p1, LMa/D;

    .line 226
    .line 227
    invoke-static {v1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    goto :goto_3

    .line 232
    :cond_4
    invoke-static {v0}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    :goto_3
    return-object p1

    .line 237
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 238
    .line 239
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 240
    .line 241
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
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
    invoke-virtual {p0, p1, p2}, LM8/i0$r$a;->A(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
