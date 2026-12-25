.class final Lu9/j$o;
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

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Ljava/util/Map;

.field final synthetic x:LL9/s;

.field final synthetic y:Lu9/j;


# direct methods
.method constructor <init>(Ljava/util/Map;LL9/s;Lu9/j;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$o;->w:Ljava/util/Map;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$o;->x:LL9/s;

    .line 4
    .line 5
    iput-object p3, p0, Lu9/j$o;->y:Lu9/j;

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


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 4

    .line 1
    new-instance v0, Lu9/j$o;

    .line 2
    .line 3
    iget-object v1, p0, Lu9/j$o;->w:Ljava/util/Map;

    .line 4
    .line 5
    iget-object v2, p0, Lu9/j$o;->x:LL9/s;

    .line 6
    .line 7
    iget-object v3, p0, Lu9/j$o;->y:Lu9/j;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Lu9/j$o;-><init>(Ljava/util/Map;LL9/s;Lu9/j;LQa/e;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lu9/j$o;->v:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lu9/j$o;->u:I

    .line 6
    .line 7
    const-string v2, "showBillingProgramInformationDialogAndroid"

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
    goto/16 :goto_2

    .line 18
    .line 19
    :catch_0
    move-exception p1

    .line 20
    goto/16 :goto_4

    .line 21
    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lu9/j$o;->v:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lxc/N;

    .line 36
    .line 37
    :try_start_1
    iget-object p1, p0, Lu9/j$o;->y:Lu9/j;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 38
    .line 39
    :try_start_2
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 40
    .line 41
    invoke-static {p1}, Lu9/j;->r(Lu9/j;)Landroid/app/Activity;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    :try_start_3
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 52
    .line 53
    invoke-static {p1}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :goto_0
    invoke-static {p1}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_2

    .line 66
    .line 67
    sget-object v4, Lu9/g;->a:Lu9/g;

    .line 68
    .line 69
    const-string v5, "showBillingProgramInformationDialogAndroid activity"

    .line 70
    .line 71
    invoke-virtual {v4, v5, v1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-static {p1}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    const/4 v4, 0x0

    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    move-object p1, v4

    .line 82
    :cond_3
    check-cast p1, Landroid/app/Activity;

    .line 83
    .line 84
    if-nez p1, :cond_4

    .line 85
    .line 86
    iget-object p1, p0, Lu9/j$o;->x:LL9/s;

    .line 87
    .line 88
    sget-object v0, LM8/T$z;->z:LM8/T$z$a;

    .line 89
    .line 90
    invoke-virtual {v0}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-string v1, "Activity not available"

    .line 95
    .line 96
    invoke-interface {p1, v0, v1, v4}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    sget-object p1, LMa/D;->a:LMa/D;

    .line 100
    .line 101
    return-object p1

    .line 102
    :cond_4
    iget-object v1, p0, Lu9/j$o;->w:Ljava/util/Map;

    .line 103
    .line 104
    const-string v5, "externalTransactionToken"

    .line 105
    .line 106
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    instance-of v5, v1, Ljava/lang/String;

    .line 111
    .line 112
    if-eqz v5, :cond_5

    .line 113
    .line 114
    check-cast v1, Ljava/lang/String;

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    move-object v1, v4

    .line 118
    :goto_1
    if-eqz v1, :cond_a

    .line 119
    .line 120
    invoke-static {v1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-eqz v5, :cond_6

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_6
    iget-object v5, p0, Lu9/j$o;->y:Lu9/j;

    .line 128
    .line 129
    invoke-static {v5}, Lu9/j;->v(Lu9/j;)LO8/g;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    new-instance v6, LM8/k;

    .line 134
    .line 135
    iget-object v7, p0, Lu9/j$o;->y:Lu9/j;

    .line 136
    .line 137
    iget-object v8, p0, Lu9/j$o;->w:Ljava/util/Map;

    .line 138
    .line 139
    const-string v9, "billingProgram"

    .line 140
    .line 141
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v8

    .line 145
    instance-of v9, v8, Ljava/lang/String;

    .line 146
    .line 147
    if-eqz v9, :cond_7

    .line 148
    .line 149
    move-object v4, v8

    .line 150
    check-cast v4, Ljava/lang/String;

    .line 151
    .line 152
    :cond_7
    if-nez v4, :cond_8

    .line 153
    .line 154
    const-string v4, "billing-choice"

    .line 155
    .line 156
    :cond_8
    invoke-static {v7, v4}, Lu9/j;->z(Lu9/j;Ljava/lang/String;)LM8/i;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-direct {v6, v4, v1}, LM8/k;-><init>(LM8/i;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    iput v3, p0, Lu9/j$o;->u:I

    .line 164
    .line 165
    invoke-virtual {v5, p1, v6, p0}, LO8/g;->F(Landroid/app/Activity;LM8/k;LQa/e;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    if-ne p1, v0, :cond_9

    .line 170
    .line 171
    return-object v0

    .line 172
    :cond_9
    :goto_2
    check-cast p1, LM8/m;

    .line 173
    .line 174
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 175
    .line 176
    invoke-virtual {p1}, LM8/m;->a()Ljava/util/Map;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v0, v2, v1}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    iget-object v0, p0, Lu9/j$o;->x:LL9/s;

    .line 184
    .line 185
    invoke-virtual {p1}, LM8/m;->a()Ljava/util/Map;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-interface {v0, p1}, LL9/s;->f(Ljava/util/Map;)V

    .line 190
    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_a
    :goto_3
    iget-object p1, p0, Lu9/j$o;->x:LL9/s;

    .line 194
    .line 195
    sget-object v0, LM8/T$d;->z:LM8/T$d$a;

    .line 196
    .line 197
    invoke-virtual {v0}, LM8/T$d$a;->a()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    const-string v1, "`externalTransactionToken` is a required parameter."

    .line 202
    .line 203
    invoke-interface {p1, v0, v1, v4}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 204
    .line 205
    .line 206
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 207
    .line 208
    return-object p1

    .line 209
    :goto_4
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 210
    .line 211
    invoke-virtual {v0, v2, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 212
    .line 213
    .line 214
    iget-object v0, p0, Lu9/j$o;->x:LL9/s;

    .line 215
    .line 216
    sget-object v1, LM8/T$z;->z:LM8/T$z$a;

    .line 217
    .line 218
    invoke-virtual {v1}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-interface {v0, v1, v2, p1}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 227
    .line 228
    .line 229
    :goto_5
    sget-object p1, LMa/D;->a:LMa/D;

    .line 230
    .line 231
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
    invoke-virtual {p0, p1, p2}, Lu9/j$o;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lu9/j$o;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$o;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$o;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
