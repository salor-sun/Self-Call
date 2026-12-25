.class final LO8/g$d;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO8/g;-><init>(LM8/P0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:LO8/g;


# direct methods
.method constructor <init>(LO8/g;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/g$d;->w:LO8/g;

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

.method public static synthetic A(LO8/d;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, LO8/g$d;->D(LO8/d;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final D(LO8/d;)LMa/D;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LO8/d;->f(Z)V

    .line 3
    .line 4
    .line 5
    sget-object p0, LMa/D;->a:LMa/D;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final E(LO8/d;)LMa/D;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO8/d;->f(Z)V

    .line 3
    .line 4
    .line 5
    sget-object p0, LMa/D;->a:LMa/D;

    .line 6
    .line 7
    return-object p0
.end method

.method public static synthetic z(LO8/d;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, LO8/g$d;->E(LO8/d;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(LM8/l1;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LO8/g$d;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LO8/g$d;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LO8/g$d;->t(Ljava/lang/Object;)Ljava/lang/Object;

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
    new-instance v0, LO8/g$d;

    .line 2
    .line 3
    iget-object v1, p0, LO8/g$d;->w:LO8/g;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LO8/g$d;-><init>(LO8/g;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LO8/g$d;->v:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LO8/g$d;->v:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LM8/l1;

    .line 4
    .line 5
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, p0, LO8/g$d;->u:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    const-string v4, "OpenIapStore"

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    if-ne v2, v3, :cond_0

    .line 17
    .line 18
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto/16 :goto_2

    .line 24
    .line 25
    :catch_0
    move-exception p1

    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    sget-object p1, LM8/V;->a:LM8/V;

    .line 40
    .line 41
    iget-object v2, p0, LO8/g$d;->w:LO8/g;

    .line 42
    .line 43
    invoke-static {v2}, LO8/g;->d(LO8/g;)LM8/P0;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    new-instance v5, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v6, "getAvailablePurchases called, module type: "

    .line 61
    .line 62
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {p1, v2, v4}, LM8/V;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, LO8/g$d;->w:LO8/g;

    .line 76
    .line 77
    new-instance v5, LO8/j;

    .line 78
    .line 79
    invoke-direct {v5}, LO8/j;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-static {v2, v5}, LO8/g;->n(LO8/g;Lkotlin/jvm/functions/Function1;)V

    .line 83
    .line 84
    .line 85
    :try_start_1
    const-string v2, "Calling module.getAvailablePurchases(options)"

    .line 86
    .line 87
    invoke-virtual {p1, v2, v4}, LM8/V;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, LO8/g$d;->w:LO8/g;

    .line 91
    .line 92
    invoke-static {p1}, LO8/g;->d(LO8/g;)LM8/P0;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-interface {p1}, LM8/P0;->d()Lkotlin/jvm/functions/Function2;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-static {v0}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    iput-object v2, p0, LO8/g$d;->v:Ljava/lang/Object;

    .line 105
    .line 106
    iput v3, p0, LO8/g$d;->u:I

    .line 107
    .line 108
    invoke-interface {p1, v0, p0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-ne p1, v1, :cond_2

    .line 113
    .line 114
    return-object v1

    .line 115
    :cond_2
    :goto_0
    check-cast p1, Ljava/util/List;

    .line 116
    .line 117
    sget-object v0, LM8/V;->a:LM8/V;

    .line 118
    .line 119
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    new-instance v2, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v3, "module.getAvailablePurchases returned "

    .line 129
    .line 130
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v1, " purchases"

    .line 137
    .line 138
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v0, v1, v4}, LM8/V;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    iget-object v0, p0, LO8/g$d;->w:LO8/g;

    .line 149
    .line 150
    invoke-static {v0}, LO8/g;->h(LO8/g;)LAc/t;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-interface {v0, p1}, LAc/t;->setValue(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, LO8/g$d;->w:LO8/g;

    .line 158
    .line 159
    new-instance v1, LO8/k;

    .line 160
    .line 161
    invoke-direct {v1}, LO8/k;-><init>()V

    .line 162
    .line 163
    .line 164
    invoke-static {v0, v1}, LO8/g;->n(LO8/g;Lkotlin/jvm/functions/Function1;)V

    .line 165
    .line 166
    .line 167
    return-object p1

    .line 168
    :goto_1
    :try_start_2
    sget-object v0, LM8/V;->a:LM8/V;

    .line 169
    .line 170
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    new-instance v2, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v3, "getAvailablePurchases exception: "

    .line 180
    .line 181
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {v0, v1, p1, v4}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    iget-object v0, p0, LO8/g$d;->w:LO8/g;

    .line 195
    .line 196
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-static {v0, v1}, LO8/g;->m(LO8/g;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 204
    :goto_2
    iget-object v0, p0, LO8/g$d;->w:LO8/g;

    .line 205
    .line 206
    new-instance v1, LO8/k;

    .line 207
    .line 208
    invoke-direct {v1}, LO8/k;-><init>()V

    .line 209
    .line 210
    .line 211
    invoke-static {v0, v1}, LO8/g;->n(LO8/g;Lkotlin/jvm/functions/Function1;)V

    .line 212
    .line 213
    .line 214
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM8/l1;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LO8/g$d;->C(LM8/l1;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
