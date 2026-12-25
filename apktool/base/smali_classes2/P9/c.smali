.class public final LP9/c;
.super LX9/g;
.source "SourceFile"


# instance fields
.field private final k:LL9/c;

.field private final l:Ljava/lang/String;

.field private final m:Lib/d;

.field private final n:Lca/b;

.field private o:LU9/r;

.field private final p:Ljava/util/List;


# direct methods
.method public constructor <init>(LL9/c;Ljava/lang/String;Lib/d;Lca/b;Lca/a0;)V
    .locals 1

    .line 1
    const-string v0, "appContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "ownerClass"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "ownerType"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p5}, LX9/g;-><init>(Lca/a0;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LP9/c;->k:LL9/c;

    .line 25
    .line 26
    iput-object p2, p0, LP9/c;->l:Ljava/lang/String;

    .line 27
    .line 28
    iput-object p3, p0, LP9/c;->m:Lib/d;

    .line 29
    .line 30
    iput-object p4, p0, LP9/c;->n:Lca/b;

    .line 31
    .line 32
    new-instance p1, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LP9/c;->p:Ljava/util/List;

    .line 38
    .line 39
    return-void
.end method

.method public static synthetic u([Ljava/lang/Object;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, LP9/c;->y([Ljava/lang/Object;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic v(Lib/g;[Ljava/lang/Object;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LP9/c;->x(Lib/g;[Ljava/lang/Object;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final x(Lib/g;[Ljava/lang/Object;)LMa/D;
    .locals 2

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object v0, p1, v0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    aget-object p1, p1, v1

    .line 11
    .line 12
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 13
    .line 14
    invoke-interface {p0, v0, p1}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    sget-object p0, LMa/D;->a:LMa/D;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final y([Ljava/lang/Object;)LMa/D;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p0
.end method


# virtual methods
.method public final A(LU9/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP9/c;->o:LU9/r;

    .line 2
    .line 3
    return-void
.end method

.method public final w()LP9/d;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LP9/c;->m:Lib/d;

    .line 4
    .line 5
    const-class v2, LMa/D;

    .line 6
    .line 7
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v4, 0x0

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    iget-object v5, v0, LP9/c;->m:Lib/d;

    .line 19
    .line 20
    invoke-static {v5}, Laa/d;->a(Lib/d;)Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    const/4 v5, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v5, v4

    .line 29
    :goto_0
    if-nez v1, :cond_1

    .line 30
    .line 31
    iget-object v6, v0, LP9/c;->m:Lib/d;

    .line 32
    .line 33
    invoke-static {v6}, Laa/g;->a(Lib/d;)Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_1

    .line 38
    .line 39
    const/4 v6, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v6, v4

    .line 42
    :goto_1
    invoke-virtual {v0}, LX9/g;->q()LS9/g;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    const/4 v8, 0x0

    .line 47
    if-eqz v7, :cond_4

    .line 48
    .line 49
    if-eqz v5, :cond_4

    .line 50
    .line 51
    const-string v5, "__expo_onStartListeningToEvent"

    .line 52
    .line 53
    sget-object v7, LP9/c$a;->z:LP9/c$a;

    .line 54
    .line 55
    invoke-static {v5, v7}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    const-string v7, "__expo_onStopListeningToEvent"

    .line 60
    .line 61
    sget-object v9, LP9/c$b;->z:LP9/c$b;

    .line 62
    .line 63
    invoke-static {v7, v9}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    filled-new-array {v5, v7}, [Lkotlin/Pair;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-static {v5}, LNa/u;->o([Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    if-eqz v7, :cond_4

    .line 84
    .line 85
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    check-cast v7, Lkotlin/Pair;

    .line 90
    .line 91
    invoke-virtual {v7}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    check-cast v9, Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v7}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    check-cast v7, Lib/g;

    .line 102
    .line 103
    new-instance v10, LU9/r;

    .line 104
    .line 105
    iget-object v11, v0, LP9/c;->n:Lca/b;

    .line 106
    .line 107
    sget-object v12, Lca/d;->a:Lca/d;

    .line 108
    .line 109
    new-instance v13, Lkotlin/Pair;

    .line 110
    .line 111
    const-class v14, Ljava/lang/String;

    .line 112
    .line 113
    invoke-static {v14}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 114
    .line 115
    .line 116
    move-result-object v15

    .line 117
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 118
    .line 119
    invoke-direct {v13, v15, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v12}, Lca/d;->a()Ljava/util/Map;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-interface {v3, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    check-cast v3, Lca/b;

    .line 131
    .line 132
    if-nez v3, :cond_2

    .line 133
    .line 134
    sget-object v3, LP9/c$c;->q:LP9/c$c;

    .line 135
    .line 136
    new-instance v12, Lca/b;

    .line 137
    .line 138
    new-instance v13, Lca/P;

    .line 139
    .line 140
    invoke-static {v14}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 141
    .line 142
    .line 143
    move-result-object v14

    .line 144
    invoke-direct {v13, v14, v4, v3}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 145
    .line 146
    .line 147
    invoke-direct {v12, v13, v8}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 148
    .line 149
    .line 150
    move-object v3, v12

    .line 151
    :cond_2
    filled-new-array {v11, v3}, [Lca/b;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    sget-object v11, Lca/Y;->a:Lca/Y;

    .line 156
    .line 157
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 158
    .line 159
    .line 160
    move-result-object v12

    .line 161
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 162
    .line 163
    .line 164
    move-result-object v13

    .line 165
    invoke-interface {v12, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v12

    .line 169
    check-cast v12, Lca/X;

    .line 170
    .line 171
    if-nez v12, :cond_3

    .line 172
    .line 173
    new-instance v12, Lca/X;

    .line 174
    .line 175
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 176
    .line 177
    .line 178
    move-result-object v13

    .line 179
    invoke-direct {v12, v13}, Lca/X;-><init>(Lib/d;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 183
    .line 184
    .line 185
    move-result-object v11

    .line 186
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 187
    .line 188
    .line 189
    move-result-object v13

    .line 190
    invoke-interface {v11, v13, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    :cond_3
    new-instance v11, LP9/a;

    .line 194
    .line 195
    invoke-direct {v11, v7}, LP9/a;-><init>(Lib/g;)V

    .line 196
    .line 197
    .line 198
    invoke-direct {v10, v9, v3, v12, v11}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v10, v4}, LU9/a;->d(Z)LU9/a;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v0}, LX9/g;->s()Ljava/util/Map;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-interface {v3, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    goto/16 :goto_2

    .line 212
    .line 213
    :cond_4
    invoke-virtual {v0}, LX9/g;->m()LX9/i;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    iget-object v5, v0, LP9/c;->p:Ljava/util/List;

    .line 218
    .line 219
    new-instance v7, Ljava/util/ArrayList;

    .line 220
    .line 221
    const/16 v9, 0xa

    .line 222
    .line 223
    invoke-static {v5, v9}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 224
    .line 225
    .line 226
    move-result v9

    .line 227
    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 228
    .line 229
    .line 230
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 235
    .line 236
    .line 237
    move-result v9

    .line 238
    if-nez v9, :cond_c

    .line 239
    .line 240
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    if-nez v7, :cond_5

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_5
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    move-object v8, v7

    .line 256
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 257
    .line 258
    .line 259
    move-result v7

    .line 260
    if-eqz v7, :cond_6

    .line 261
    .line 262
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v7

    .line 266
    check-cast v7, LX9/i;

    .line 267
    .line 268
    check-cast v8, LX9/i;

    .line 269
    .line 270
    invoke-virtual {v8, v7}, LX9/i;->i(LX9/i;)LX9/i;

    .line 271
    .line 272
    .line 273
    move-result-object v8

    .line 274
    goto :goto_3

    .line 275
    :cond_6
    :goto_4
    check-cast v8, LX9/i;

    .line 276
    .line 277
    invoke-virtual {v3, v8}, LX9/i;->i(LX9/i;)LX9/i;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    invoke-virtual {v3}, LX9/i;->e()LL9/d;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 286
    .line 287
    .line 288
    move-result v7

    .line 289
    if-eqz v7, :cond_7

    .line 290
    .line 291
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v7

    .line 295
    check-cast v7, LU9/a;

    .line 296
    .line 297
    iget-object v8, v0, LP9/c;->n:Lca/b;

    .line 298
    .line 299
    invoke-virtual {v8}, Lca/b;->g()Lib/n;

    .line 300
    .line 301
    .line 302
    move-result-object v8

    .line 303
    invoke-virtual {v7, v8}, LU9/a;->l(Lib/n;)V

    .line 304
    .line 305
    .line 306
    const/4 v8, 0x1

    .line 307
    invoke-virtual {v7, v8}, LU9/a;->k(Z)V

    .line 308
    .line 309
    .line 310
    goto :goto_5

    .line 311
    :cond_7
    if-nez v1, :cond_9

    .line 312
    .line 313
    iget-object v1, v0, LP9/c;->o:LU9/r;

    .line 314
    .line 315
    if-nez v1, :cond_9

    .line 316
    .line 317
    if-eqz v6, :cond_8

    .line 318
    .line 319
    goto :goto_6

    .line 320
    :cond_8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 321
    .line 322
    const-string v2, "constructor cannot be null"

    .line 323
    .line 324
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    throw v1

    .line 328
    :cond_9
    :goto_6
    iget-object v1, v0, LP9/c;->o:LU9/r;

    .line 329
    .line 330
    if-nez v1, :cond_b

    .line 331
    .line 332
    new-instance v1, LU9/r;

    .line 333
    .line 334
    new-array v4, v4, [Lca/b;

    .line 335
    .line 336
    sget-object v5, Lca/Y;->a:Lca/Y;

    .line 337
    .line 338
    invoke-virtual {v5}, Lca/Y;->a()Ljava/util/Map;

    .line 339
    .line 340
    .line 341
    move-result-object v7

    .line 342
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 343
    .line 344
    .line 345
    move-result-object v8

    .line 346
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v7

    .line 350
    check-cast v7, Lca/X;

    .line 351
    .line 352
    if-nez v7, :cond_a

    .line 353
    .line 354
    new-instance v7, Lca/X;

    .line 355
    .line 356
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 357
    .line 358
    .line 359
    move-result-object v8

    .line 360
    invoke-direct {v7, v8}, Lca/X;-><init>(Lib/d;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v5}, Lca/Y;->a()Ljava/util/Map;

    .line 364
    .line 365
    .line 366
    move-result-object v5

    .line 367
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-interface {v5, v2, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    :cond_a
    new-instance v2, LP9/b;

    .line 375
    .line 376
    invoke-direct {v2}, LP9/b;-><init>()V

    .line 377
    .line 378
    .line 379
    const-string v5, "constructor"

    .line 380
    .line 381
    invoke-direct {v1, v5, v4, v7, v2}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 382
    .line 383
    .line 384
    :cond_b
    const/4 v8, 0x1

    .line 385
    invoke-virtual {v1, v8}, LU9/a;->k(Z)V

    .line 386
    .line 387
    .line 388
    iget-object v2, v0, LP9/c;->n:Lca/b;

    .line 389
    .line 390
    invoke-virtual {v2}, Lca/b;->g()Lib/n;

    .line 391
    .line 392
    .line 393
    move-result-object v2

    .line 394
    invoke-virtual {v1, v2}, LU9/a;->l(Lib/n;)V

    .line 395
    .line 396
    .line 397
    new-instance v2, LP9/d;

    .line 398
    .line 399
    iget-object v4, v0, LP9/c;->l:Ljava/lang/String;

    .line 400
    .line 401
    invoke-direct {v2, v4, v1, v3, v6}, LP9/d;-><init>(Ljava/lang/String;LU9/r;LX9/i;Z)V

    .line 402
    .line 403
    .line 404
    return-object v2

    .line 405
    :cond_c
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v1

    .line 409
    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    throw v8
.end method

.method public final z()Lca/b;
    .locals 1

    .line 1
    iget-object v0, p0, LP9/c;->n:Lca/b;

    .line 2
    .line 3
    return-object v0
.end method
