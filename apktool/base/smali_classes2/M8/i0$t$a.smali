.class final LM8/i0$t$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$t;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:Ljava/lang/Boolean;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:I

.field final synthetic y:LM8/i0;

.field final synthetic z:LM8/h1;


# direct methods
.method constructor <init>(LM8/i0;LM8/h1;Ljava/lang/Boolean;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$t$a;->y:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$t$a;->z:LM8/h1;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$t$a;->A:Ljava/lang/Boolean;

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

.method public static synthetic A(LN8/f;Lcom/android/billingclient/api/e;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM8/i0$t$a;->G(LN8/f;Lcom/android/billingclient/api/e;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic C(Lcom/android/billingclient/api/a;Lx3/b;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM8/i0$t$a;->J(Lcom/android/billingclient/api/a;Lx3/b;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic D(Lcom/android/billingclient/api/a;Lx3/p;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM8/i0$t$a;->F(Lcom/android/billingclient/api/a;Lx3/p;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final F(Lcom/android/billingclient/api/a;Lx3/p;LN8/f;)LMa/D;
    .locals 1

    .line 1
    new-instance v0, LM8/x0;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LM8/x0;-><init>(LN8/f;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/android/billingclient/api/a;->b(Lx3/p;Lx3/q;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, LMa/D;->a:LMa/D;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final G(LN8/f;Lcom/android/billingclient/api/e;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    const/4 v0, 0x2

    .line 6
    invoke-static {p0, p1, p2, v0, p2}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final J(Lcom/android/billingclient/api/a;Lx3/b;LN8/f;)LMa/D;
    .locals 1

    .line 1
    new-instance v0, LM8/w0;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LM8/w0;-><init>(LN8/f;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/android/billingclient/api/a;->a(Lx3/b;Lx3/c;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, LMa/D;->a:LMa/D;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final M(LN8/f;Lcom/android/billingclient/api/e;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-static {p0, p1, v0, v1, v0}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic z(LN8/f;Lcom/android/billingclient/api/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LM8/i0$t$a;->M(LN8/f;Lcom/android/billingclient/api/e;)V

    return-void
.end method


# virtual methods
.method public final E(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$t$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$t$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$t$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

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
    new-instance p1, LM8/i0$t$a;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$t$a;->y:LM8/i0;

    .line 4
    .line 5
    iget-object v1, p0, LM8/i0$t$a;->z:LM8/h1;

    .line 6
    .line 7
    iget-object v2, p0, LM8/i0$t$a;->A:Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, LM8/i0$t$a;-><init>(LM8/i0;LM8/h1;Ljava/lang/Boolean;LQa/e;)V

    .line 10
    .line 11
    .line 12
    return-object p1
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
    iget v1, p0, LM8/i0$t$a;->x:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LM8/i0$t$a;->w:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lx3/b;

    .line 18
    .line 19
    iget-object v0, p0, LM8/i0$t$a;->v:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    iget-object v0, p0, LM8/i0$t$a;->u:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 26
    .line 27
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 35
    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_1
    iget-object v0, p0, LM8/i0$t$a;->w:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Lx3/p;

    .line 43
    .line 44
    iget-object v0, p0, LM8/i0$t$a;->v:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Ljava/lang/String;

    .line 47
    .line 48
    iget-object v0, p0, LM8/i0$t$a;->u:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 51
    .line 52
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, LM8/i0$t$a;->y:LM8/i0;

    .line 60
    .line 61
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_a

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/android/billingclient/api/a;->e()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_9

    .line 72
    .line 73
    iget-object v1, p0, LM8/i0$t$a;->z:LM8/h1;

    .line 74
    .line 75
    invoke-interface {v1}, LM8/j1;->c()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-nez v1, :cond_3

    .line 80
    .line 81
    const-string v1, ""

    .line 82
    .line 83
    :cond_3
    invoke-static {v1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-nez v4, :cond_8

    .line 88
    .line 89
    iget-object v4, p0, LM8/i0$t$a;->A:Ljava/lang/Boolean;

    .line 90
    .line 91
    invoke-static {v3}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    invoke-static {v4, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    const-string v5, "build(...)"

    .line 100
    .line 101
    if-eqz v4, :cond_5

    .line 102
    .line 103
    invoke-static {}, Lx3/p;->b()Lx3/p$a;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v2, v1}, Lx3/p$a;->b(Ljava/lang/String;)Lx3/p$a;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v2}, Lx3/p$a;->a()Lx3/p;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-static {v2, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iget-object v4, p0, LM8/i0$t$a;->y:LM8/i0;

    .line 119
    .line 120
    invoke-static {v4}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    new-instance v5, LM8/u0;

    .line 125
    .line 126
    invoke-direct {v5, p1, v2}, LM8/u0;-><init>(Lcom/android/billingclient/api/a;Lx3/p;)V

    .line 127
    .line 128
    .line 129
    invoke-static {p1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    iput-object v6, p0, LM8/i0$t$a;->u:Ljava/lang/Object;

    .line 134
    .line 135
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    iput-object v1, p0, LM8/i0$t$a;->v:Ljava/lang/Object;

    .line 140
    .line 141
    invoke-static {v2}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    iput-object v1, p0, LM8/i0$t$a;->w:Ljava/lang/Object;

    .line 146
    .line 147
    iput v3, p0, LM8/i0$t$a;->x:I

    .line 148
    .line 149
    invoke-virtual {v4, p1, v5, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    if-ne p1, v0, :cond_4

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_4
    :goto_0
    check-cast p1, Lcom/android/billingclient/api/e;

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_5
    invoke-static {}, Lx3/b;->b()Lx3/b$a;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-virtual {v3, v1}, Lx3/b$a;->b(Ljava/lang/String;)Lx3/b$a;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    invoke-virtual {v3}, Lx3/b$a;->a()Lx3/b;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-static {v3, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    iget-object v4, p0, LM8/i0$t$a;->y:LM8/i0;

    .line 175
    .line 176
    invoke-static {v4}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    new-instance v5, LM8/v0;

    .line 181
    .line 182
    invoke-direct {v5, p1, v3}, LM8/v0;-><init>(Lcom/android/billingclient/api/a;Lx3/b;)V

    .line 183
    .line 184
    .line 185
    invoke-static {p1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v6

    .line 189
    iput-object v6, p0, LM8/i0$t$a;->u:Ljava/lang/Object;

    .line 190
    .line 191
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    iput-object v1, p0, LM8/i0$t$a;->v:Ljava/lang/Object;

    .line 196
    .line 197
    invoke-static {v3}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    iput-object v1, p0, LM8/i0$t$a;->w:Ljava/lang/Object;

    .line 202
    .line 203
    iput v2, p0, LM8/i0$t$a;->x:I

    .line 204
    .line 205
    invoke-virtual {v4, p1, v5, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    if-ne p1, v0, :cond_6

    .line 210
    .line 211
    :goto_1
    return-object v0

    .line 212
    :cond_6
    :goto_2
    check-cast p1, Lcom/android/billingclient/api/e;

    .line 213
    .line 214
    :goto_3
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-nez v0, :cond_7

    .line 222
    .line 223
    sget-object p1, LMa/D;->a:LMa/D;

    .line 224
    .line 225
    return-object p1

    .line 226
    :cond_7
    sget-object v0, LM8/T;->t:LM8/T$c;

    .line 227
    .line 228
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    invoke-static {v0, v1, p1}, LM8/U;->a(LM8/T$c;ILjava/lang/String;)LM8/T;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    throw p1

    .line 241
    :cond_8
    new-instance p1, LM8/T$t;

    .line 242
    .line 243
    const-string v0, "Missing purchase token on purchase"

    .line 244
    .line 245
    invoke-direct {p1, v0}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    throw p1

    .line 249
    :cond_9
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 250
    .line 251
    throw p1

    .line 252
    :cond_a
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 253
    .line 254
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
    invoke-virtual {p0, p1, p2}, LM8/i0$t$a;->E(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
