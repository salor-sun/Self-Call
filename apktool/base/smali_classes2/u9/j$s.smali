.class final Lu9/j$s;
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

.field final synthetic v:Ljava/lang/String;

.field final synthetic w:[Ljava/lang/String;

.field final synthetic x:Lu9/j;

.field final synthetic y:LL9/s;


# direct methods
.method constructor <init>(Ljava/lang/String;[Ljava/lang/String;Lu9/j;LL9/s;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$s;->v:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$s;->w:[Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lu9/j$s;->x:Lu9/j;

    .line 6
    .line 7
    iput-object p4, p0, Lu9/j$s;->y:LL9/s;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, LSa/m;-><init>(ILQa/e;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 6

    .line 1
    new-instance v0, Lu9/j$s;

    .line 2
    .line 3
    iget-object v1, p0, Lu9/j$s;->v:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lu9/j$s;->w:[Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lu9/j$s;->x:Lu9/j;

    .line 8
    .line 9
    iget-object v4, p0, Lu9/j$s;->y:LL9/s;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lu9/j$s;-><init>(Ljava/lang/String;[Ljava/lang/String;Lu9/j;LL9/s;LQa/e;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lu9/j$s;->u:I

    .line 6
    .line 7
    const-string v2, "fetchProducts"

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
    goto :goto_0

    .line 18
    :catch_0
    move-exception v0

    .line 19
    move-object p1, v0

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
    :try_start_1
    sget-object p1, Lu9/f;->a:Lu9/f;

    .line 34
    .line 35
    iget-object v1, p0, Lu9/j$s;->v:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Lu9/f;->i(Ljava/lang/String;)LM8/a1;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v1, LM8/b1;

    .line 42
    .line 43
    iget-object v4, p0, Lu9/j$s;->w:[Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v4}, LNa/n;->I0([Ljava/lang/Object;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-direct {v1, v4, p1}, LM8/b1;-><init>(Ljava/util/List;LM8/a1;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lu9/j$s;->x:Lu9/j;

    .line 53
    .line 54
    invoke-static {p1}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, LM8/i0;->f()Lkotlin/jvm/functions/Function2;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput v3, p0, Lu9/j$s;->u:I

    .line 63
    .line 64
    invoke-interface {p1, v1, p0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v0, :cond_2

    .line 69
    .line 70
    return-object v0

    .line 71
    :cond_2
    :goto_0
    check-cast p1, LM8/A;

    .line 72
    .line 73
    instance-of v0, p1, LM8/B;

    .line 74
    .line 75
    const/16 v1, 0xa

    .line 76
    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    check-cast p1, LM8/B;

    .line 80
    .line 81
    invoke-virtual {p1}, LM8/B;->a()Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-nez p1, :cond_3

    .line 86
    .line 87
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-static {p1, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 98
    .line 99
    .line 100
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-eqz v1, :cond_8

    .line 109
    .line 110
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, LM8/Z0;

    .line 115
    .line 116
    invoke-interface {v1}, LM8/Z0;->a()Ljava/util/Map;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_4
    instance-of v0, p1, LM8/C;

    .line 125
    .line 126
    if-eqz v0, :cond_6

    .line 127
    .line 128
    check-cast p1, LM8/C;

    .line 129
    .line 130
    invoke-virtual {p1}, LM8/C;->a()Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    if-nez p1, :cond_5

    .line 135
    .line 136
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    :cond_5
    new-instance v0, Ljava/util/ArrayList;

    .line 141
    .line 142
    invoke-static {p1, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 147
    .line 148
    .line 149
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_8

    .line 158
    .line 159
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    check-cast v1, LM8/V0;

    .line 164
    .line 165
    invoke-interface {v1}, LM8/V0;->a()Ljava/util/Map;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_6
    instance-of v0, p1, LM8/D;

    .line 174
    .line 175
    if-eqz v0, :cond_9

    .line 176
    .line 177
    check-cast p1, LM8/D;

    .line 178
    .line 179
    invoke-virtual {p1}, LM8/D;->a()Ljava/util/List;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    if-nez p1, :cond_7

    .line 184
    .line 185
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    :cond_7
    new-instance v0, Ljava/util/ArrayList;

    .line 190
    .line 191
    invoke-static {p1, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 196
    .line 197
    .line 198
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-eqz v1, :cond_8

    .line 207
    .line 208
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    check-cast v1, LM8/d1;

    .line 213
    .line 214
    invoke-interface {v1}, LM8/d1;->a()Ljava/util/Map;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_8
    sget-object p1, Lu9/g;->a:Lu9/g;

    .line 223
    .line 224
    invoke-virtual {p1, v2, v0}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    iget-object p1, p0, Lu9/j$s;->y:LL9/s;

    .line 228
    .line 229
    invoke-interface {p1, v0}, LL9/s;->g(Ljava/util/Collection;)V

    .line 230
    .line 231
    .line 232
    goto/16 :goto_7

    .line 233
    .line 234
    :cond_9
    new-instance p1, LMa/n;

    .line 235
    .line 236
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 237
    .line 238
    .line 239
    throw p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 240
    :goto_4
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 241
    .line 242
    invoke-virtual {v0, v2, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 243
    .line 244
    .line 245
    instance-of v0, p1, LM8/T;

    .line 246
    .line 247
    const-string v1, "code"

    .line 248
    .line 249
    if-eqz v0, :cond_a

    .line 250
    .line 251
    sget-object v0, Lu9/f;->a:Lu9/f;

    .line 252
    .line 253
    check-cast p1, LM8/T;

    .line 254
    .line 255
    invoke-virtual {v0, p1}, Lu9/f;->p(LM8/T;)Ljava/util/Map;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    goto :goto_5

    .line 260
    :cond_a
    sget-object v0, LM8/T$v;->D:LM8/T$v$a;

    .line 261
    .line 262
    invoke-virtual {v0}, LM8/T$v$a;->p()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-static {v1, v0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    const-string v0, "message"

    .line 271
    .line 272
    const-string v3, "Failed to query products"

    .line 273
    .line 274
    invoke-static {v0, v3}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    const-string v0, "debugMessage"

    .line 279
    .line 280
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    invoke-static {v0, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 285
    .line 286
    .line 287
    move-result-object v4

    .line 288
    const-string p1, "platform"

    .line 289
    .line 290
    const-string v0, "android"

    .line 291
    .line 292
    invoke-static {p1, v0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    iget-object p1, p0, Lu9/j$s;->w:[Ljava/lang/String;

    .line 297
    .line 298
    invoke-static {p1}, LNa/n;->I0([Ljava/lang/Object;)Ljava/util/List;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    const-string v0, "productIds"

    .line 303
    .line 304
    invoke-static {v0, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 305
    .line 306
    .line 307
    move-result-object v6

    .line 308
    const-string p1, "productType"

    .line 309
    .line 310
    iget-object v0, p0, Lu9/j$s;->v:Ljava/lang/String;

    .line 311
    .line 312
    invoke-static {p1, v0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 313
    .line 314
    .line 315
    move-result-object v7

    .line 316
    filled-new-array/range {v2 .. v7}, [Lkotlin/Pair;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    invoke-static {p1}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    :goto_5
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    instance-of v1, v0, Ljava/lang/String;

    .line 329
    .line 330
    const/4 v2, 0x0

    .line 331
    if-eqz v1, :cond_b

    .line 332
    .line 333
    check-cast v0, Ljava/lang/String;

    .line 334
    .line 335
    goto :goto_6

    .line 336
    :cond_b
    move-object v0, v2

    .line 337
    :goto_6
    if-nez v0, :cond_c

    .line 338
    .line 339
    sget-object v0, LM8/T$v;->D:LM8/T$v$a;

    .line 340
    .line 341
    invoke-virtual {v0}, LM8/T$v$a;->p()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    :cond_c
    iget-object v1, p0, Lu9/j$s;->y:LL9/s;

    .line 346
    .line 347
    sget-object v3, Lu9/f;->a:Lu9/f;

    .line 348
    .line 349
    invoke-virtual {v3, p1}, Lu9/f;->o(Ljava/util/Map;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object p1

    .line 353
    invoke-interface {v1, v0, p1, v2}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 354
    .line 355
    .line 356
    :goto_7
    sget-object p1, LMa/D;->a:LMa/D;

    .line 357
    .line 358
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
    invoke-virtual {p0, p1, p2}, Lu9/j$s;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lu9/j$s;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$s;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$s;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
