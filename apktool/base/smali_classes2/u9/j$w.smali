.class final Lu9/j$w;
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

.field final synthetic w:Lu9/j;

.field final synthetic x:LM8/u1;


# direct methods
.method constructor <init>(Lu9/j;LM8/u1;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$w;->w:Lu9/j;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$w;->x:LM8/u1;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance v0, Lu9/j$w;

    .line 2
    .line 3
    iget-object v1, p0, Lu9/j$w;->w:Lu9/j;

    .line 4
    .line 5
    iget-object v2, p0, Lu9/j$w;->x:LM8/u1;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lu9/j$w;-><init>(Lu9/j;LM8/u1;LQa/e;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lu9/j$w;->v:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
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
    iget v1, p0, Lu9/j$w;->u:I

    .line 6
    .line 7
    const-string v2, "requestPurchase"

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
    iget-object v0, p0, Lu9/j$w;->v:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lxc/N;

    .line 17
    .line 18
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    move-object p1, v0

    .line 24
    goto/16 :goto_4

    .line 25
    .line 26
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lu9/j$w;->v:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, Lxc/N;

    .line 40
    .line 41
    :try_start_1
    iget-object v1, p0, Lu9/j$w;->w:Lu9/j;

    .line 42
    .line 43
    invoke-static {v1}, Lu9/j;->r(Lu9/j;)Landroid/app/Activity;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v4, p0, Lu9/j$w;->w:Lu9/j;

    .line 48
    .line 49
    invoke-static {v4}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v4, v1}, LM8/i0;->J1(Landroid/app/Activity;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lu9/j$w;->w:Lu9/j;

    .line 57
    .line 58
    invoke-static {v1}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, LM8/i0;->l1()Lkotlin/jvm/functions/Function2;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iget-object v4, p0, Lu9/j$w;->x:LM8/u1;

    .line 67
    .line 68
    iput-object p1, p0, Lu9/j$w;->v:Ljava/lang/Object;

    .line 69
    .line 70
    iput v3, p0, Lu9/j$w;->u:I

    .line 71
    .line 72
    invoke-interface {v1, v4, p0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-ne p1, v0, :cond_2

    .line 77
    .line 78
    return-object v0

    .line 79
    :cond_2
    :goto_0
    check-cast p1, LM8/w1;

    .line 80
    .line 81
    instance-of v0, p1, LM8/x1;

    .line 82
    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    check-cast p1, LM8/x1;

    .line 86
    .line 87
    invoke-virtual {p1}, LM8/x1;->a()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-nez p1, :cond_4

    .line 92
    .line 93
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    :cond_4
    :goto_1
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 103
    .line 104
    new-instance v1, Ljava/util/ArrayList;

    .line 105
    .line 106
    const/16 v3, 0xa

    .line 107
    .line 108
    invoke-static {p1, v3}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eqz v5, :cond_5

    .line 124
    .line 125
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    check-cast v5, LM8/h1;

    .line 130
    .line 131
    invoke-interface {v5}, LM8/h1;->a()Ljava/util/Map;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_5
    invoke-virtual {v0, v2, v1}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    sget-object v0, Lu9/f;->a:Lu9/f;

    .line 143
    .line 144
    new-instance v1, Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-static {p1, v3}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 151
    .line 152
    .line 153
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    if-eqz v3, :cond_6

    .line 162
    .line 163
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    check-cast v3, LM8/h1;

    .line 168
    .line 169
    invoke-interface {v3}, LM8/h1;->a()Ljava/util/Map;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_6
    invoke-virtual {v0, v1}, Lu9/f;->m(Ljava/util/List;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 178
    .line 179
    .line 180
    goto/16 :goto_9

    .line 181
    .line 182
    :goto_4
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 183
    .line 184
    invoke-virtual {v0, v2, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 185
    .line 186
    .line 187
    instance-of v0, p1, LM8/T;

    .line 188
    .line 189
    const-string v1, "code"

    .line 190
    .line 191
    if-eqz v0, :cond_7

    .line 192
    .line 193
    sget-object v0, Lu9/f;->a:Lu9/f;

    .line 194
    .line 195
    check-cast p1, LM8/T;

    .line 196
    .line 197
    invoke-virtual {v0, p1}, Lu9/f;->p(LM8/T;)Ljava/util/Map;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    :goto_5
    move-object v8, p1

    .line 202
    goto :goto_6

    .line 203
    :cond_7
    sget-object v0, LM8/T$t;->z:LM8/T$t$a;

    .line 204
    .line 205
    invoke-virtual {v0}, LM8/T$t$a;->a()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-static {v1, v0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    if-nez p1, :cond_8

    .line 218
    .line 219
    const-string p1, "Purchase failed"

    .line 220
    .line 221
    :cond_8
    const-string v2, "message"

    .line 222
    .line 223
    invoke-static {v2, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    const-string v2, "platform"

    .line 228
    .line 229
    const-string v3, "android"

    .line 230
    .line 231
    invoke-static {v2, v3}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    filled-new-array {v0, p1, v2}, [Lkotlin/Pair;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    invoke-static {p1}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    goto :goto_5

    .line 244
    :goto_6
    invoke-interface {v8, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    instance-of v0, p1, Ljava/lang/String;

    .line 249
    .line 250
    const/4 v1, 0x0

    .line 251
    if-eqz v0, :cond_9

    .line 252
    .line 253
    check-cast p1, Ljava/lang/String;

    .line 254
    .line 255
    goto :goto_7

    .line 256
    :cond_9
    move-object p1, v1

    .line 257
    :goto_7
    if-nez p1, :cond_a

    .line 258
    .line 259
    sget-object p1, LM8/T$t;->z:LM8/T$t$a;

    .line 260
    .line 261
    invoke-virtual {p1}, LM8/T$t$a;->a()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    :cond_a
    iget-object v3, p0, Lu9/j$w;->w:Lu9/j;

    .line 266
    .line 267
    :try_start_2
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 268
    .line 269
    sget-object v2, Lu9/f;->a:Lu9/f;

    .line 270
    .line 271
    invoke-static {v3}, Lu9/j;->x(Lu9/j;)Lxc/N;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    invoke-static {v3}, Lu9/j;->q(Lu9/j;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 276
    .line 277
    .line 278
    move-result-object v5

    .line 279
    invoke-static {v3}, Lu9/j;->w(Lu9/j;)Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 280
    .line 281
    .line 282
    move-result-object v6

    .line 283
    const-string v7, "purchase-error"

    .line 284
    .line 285
    invoke-virtual/range {v2 .. v8}, Lu9/f;->h(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;)V

    .line 286
    .line 287
    .line 288
    sget-object v0, LMa/D;->a:LMa/D;

    .line 289
    .line 290
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 294
    goto :goto_8

    .line 295
    :catchall_0
    move-exception v0

    .line 296
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 297
    .line 298
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    :goto_8
    invoke-static {v0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    if-eqz v0, :cond_b

    .line 311
    .line 312
    sget-object v2, Lu9/g;->a:Lu9/g;

    .line 313
    .line 314
    const-string v3, "send PURCHASE_ERROR event requestPurchase"

    .line 315
    .line 316
    invoke-virtual {v2, v3, v0}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 317
    .line 318
    .line 319
    :cond_b
    sget-object v0, Lu9/f;->a:Lu9/f;

    .line 320
    .line 321
    invoke-virtual {v0, v8}, Lu9/f;->o(Ljava/util/Map;)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    invoke-virtual {v0, p1, v2, v1}, Lu9/f;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 326
    .line 327
    .line 328
    :goto_9
    sget-object p1, LMa/D;->a:LMa/D;

    .line 329
    .line 330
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
    invoke-virtual {p0, p1, p2}, Lu9/j$w;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lu9/j$w;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$w;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$w;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
