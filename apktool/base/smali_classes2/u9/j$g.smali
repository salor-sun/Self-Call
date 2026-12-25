.class final Lu9/j$g;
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

.field final synthetic v:Ljava/util/Map;

.field final synthetic w:Lu9/j;

.field final synthetic x:LL9/s;


# direct methods
.method constructor <init>(Ljava/util/Map;Lu9/j;LL9/s;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$g;->v:Ljava/util/Map;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$g;->w:Lu9/j;

    .line 4
    .line 5
    iput-object p3, p0, Lu9/j$g;->x:LL9/s;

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
    .locals 3

    .line 1
    new-instance p1, Lu9/j$g;

    .line 2
    .line 3
    iget-object v0, p0, Lu9/j$g;->v:Ljava/util/Map;

    .line 4
    .line 5
    iget-object v1, p0, Lu9/j$g;->w:Lu9/j;

    .line 6
    .line 7
    iget-object v2, p0, Lu9/j$g;->x:LL9/s;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Lu9/j$g;-><init>(Ljava/util/Map;Lu9/j;LL9/s;LQa/e;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lu9/j$g;->u:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1

    .line 21
    :cond_0
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    goto/16 :goto_b

    .line 25
    .line 26
    :catch_0
    move-exception v0

    .line 27
    move-object p1, v0

    .line 28
    goto/16 :goto_c

    .line 29
    .line 30
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :try_start_1
    iget-object p1, p0, Lu9/j$g;->v:Ljava/util/Map;

    .line 34
    .line 35
    const-string v1, "google"

    .line 36
    .line 37
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    instance-of v1, p1, Ljava/util/Map;

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    check-cast p1, Ljava/util/Map;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    move-object p1, v3

    .line 49
    :goto_0
    if-eqz p1, :cond_10

    .line 50
    .line 51
    const-string v1, "sku"

    .line 52
    .line 53
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    instance-of v4, v1, Ljava/lang/String;

    .line 58
    .line 59
    if-eqz v4, :cond_3

    .line 60
    .line 61
    check-cast v1, Ljava/lang/String;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    move-object v1, v3

    .line 65
    :goto_1
    if-eqz v1, :cond_f

    .line 66
    .line 67
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-lez v4, :cond_4

    .line 72
    .line 73
    move-object v10, v1

    .line 74
    goto :goto_2

    .line 75
    :cond_4
    move-object v10, v3

    .line 76
    :goto_2
    if-eqz v10, :cond_f

    .line 77
    .line 78
    const-string v1, "accessToken"

    .line 79
    .line 80
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    instance-of v4, v1, Ljava/lang/String;

    .line 85
    .line 86
    if-eqz v4, :cond_5

    .line 87
    .line 88
    check-cast v1, Ljava/lang/String;

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_5
    move-object v1, v3

    .line 92
    :goto_3
    if-eqz v1, :cond_e

    .line 93
    .line 94
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-lez v4, :cond_6

    .line 99
    .line 100
    move-object v6, v1

    .line 101
    goto :goto_4

    .line 102
    :cond_6
    move-object v6, v3

    .line 103
    :goto_4
    if-eqz v6, :cond_e

    .line 104
    .line 105
    const-string v1, "packageName"

    .line 106
    .line 107
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    instance-of v4, v1, Ljava/lang/String;

    .line 112
    .line 113
    if-eqz v4, :cond_7

    .line 114
    .line 115
    check-cast v1, Ljava/lang/String;

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :cond_7
    move-object v1, v3

    .line 119
    :goto_5
    if-eqz v1, :cond_d

    .line 120
    .line 121
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-lez v4, :cond_8

    .line 126
    .line 127
    move-object v8, v1

    .line 128
    goto :goto_6

    .line 129
    :cond_8
    move-object v8, v3

    .line 130
    :goto_6
    if-eqz v8, :cond_d

    .line 131
    .line 132
    const-string v1, "purchaseToken"

    .line 133
    .line 134
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    instance-of v4, v1, Ljava/lang/String;

    .line 139
    .line 140
    if-eqz v4, :cond_9

    .line 141
    .line 142
    check-cast v1, Ljava/lang/String;

    .line 143
    .line 144
    goto :goto_7

    .line 145
    :cond_9
    move-object v1, v3

    .line 146
    :goto_7
    if-eqz v1, :cond_c

    .line 147
    .line 148
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 149
    .line 150
    .line 151
    move-result v4

    .line 152
    if-lez v4, :cond_a

    .line 153
    .line 154
    move-object v9, v1

    .line 155
    goto :goto_8

    .line 156
    :cond_a
    move-object v9, v3

    .line 157
    :goto_8
    if-eqz v9, :cond_c

    .line 158
    .line 159
    const-string v1, "isSub"

    .line 160
    .line 161
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    instance-of v1, p1, Ljava/lang/Boolean;

    .line 166
    .line 167
    if-eqz v1, :cond_b

    .line 168
    .line 169
    check-cast p1, Ljava/lang/Boolean;

    .line 170
    .line 171
    move-object v7, p1

    .line 172
    goto :goto_9

    .line 173
    :cond_b
    move-object v7, v3

    .line 174
    :goto_9
    new-instance v5, LM8/R1;

    .line 175
    .line 176
    invoke-direct/range {v5 .. v10}, LM8/R1;-><init>(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    move-object v6, v5

    .line 180
    goto :goto_a

    .line 181
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 182
    .line 183
    const-string v0, "Missing or empty required parameter: google.purchaseToken"

    .line 184
    .line 185
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    throw p1

    .line 189
    :cond_d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 190
    .line 191
    const-string v0, "Missing or empty required parameter: google.packageName"

    .line 192
    .line 193
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    throw p1

    .line 197
    :cond_e
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 198
    .line 199
    const-string v0, "Missing or empty required parameter: google.accessToken"

    .line 200
    .line 201
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p1

    .line 205
    :cond_f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 206
    .line 207
    const-string v0, "Missing or empty required parameter: google.sku"

    .line 208
    .line 209
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw p1

    .line 213
    :cond_10
    move-object v6, v3

    .line 214
    :goto_a
    new-instance v4, LM8/T1;

    .line 215
    .line 216
    const/4 v8, 0x5

    .line 217
    const/4 v9, 0x0

    .line 218
    const/4 v5, 0x0

    .line 219
    const/4 v7, 0x0

    .line 220
    invoke-direct/range {v4 .. v9}, LM8/T1;-><init>(LM8/Q1;LM8/R1;LM8/S1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 221
    .line 222
    .line 223
    iget-object p1, p0, Lu9/j$g;->w:Lu9/j;

    .line 224
    .line 225
    invoke-static {p1}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-virtual {p1}, LM8/i0;->p1()Lkotlin/jvm/functions/Function2;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    iput v2, p0, Lu9/j$g;->u:I

    .line 234
    .line 235
    invoke-interface {p1, v4, p0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    if-ne p1, v0, :cond_11

    .line 240
    .line 241
    return-object v0

    .line 242
    :cond_11
    :goto_b
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    throw v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 246
    :goto_c
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 247
    .line 248
    const-string v1, "verifyPurchase"

    .line 249
    .line 250
    invoke-virtual {v0, v1, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 251
    .line 252
    .line 253
    iget-object v0, p0, Lu9/j$g;->x:LL9/s;

    .line 254
    .line 255
    sget-object v1, LM8/T$E;->w:LM8/T$E;

    .line 256
    .line 257
    invoke-virtual {v1}, LM8/T$E;->k()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    invoke-interface {v0, v1, v2, p1}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 266
    .line 267
    .line 268
    sget-object p1, LMa/D;->a:LMa/D;

    .line 269
    .line 270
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
    invoke-virtual {p0, p1, p2}, Lu9/j$g;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lu9/j$g;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$g;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$g;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
