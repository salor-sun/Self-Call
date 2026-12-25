.class final LM8/i0$P$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$P$a;->D(Lxc/m;LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LN8/i;Landroid/app/Activity;Ljava/lang/String;Lxc/N;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:Lxc/N;

.field final synthetic q:Lxc/m;

.field final synthetic r:LM8/i0;

.field final synthetic s:Lcom/android/billingclient/api/a;

.field final synthetic t:Lkotlin/jvm/functions/Function1;

.field final synthetic u:Ljava/util/Map;

.field final synthetic v:LN8/i;

.field final synthetic w:Ljava/lang/String;

.field final synthetic x:Ljava/util/List;

.field final synthetic y:Landroid/app/Activity;

.field final synthetic z:Lcom/android/billingclient/api/d;


# direct methods
.method constructor <init>(Lxc/m;LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/util/Map;LN8/i;Ljava/lang/String;Ljava/util/List;Landroid/app/Activity;Lcom/android/billingclient/api/d;Lxc/N;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$P$a$b;->q:Lxc/m;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$P$a$b;->r:LM8/i0;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$P$a$b;->s:Lcom/android/billingclient/api/a;

    .line 6
    .line 7
    iput-object p4, p0, LM8/i0$P$a$b;->t:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, LM8/i0$P$a$b;->u:Ljava/util/Map;

    .line 10
    .line 11
    iput-object p6, p0, LM8/i0$P$a$b;->v:LN8/i;

    .line 12
    .line 13
    iput-object p7, p0, LM8/i0$P$a$b;->w:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p8, p0, LM8/i0$P$a$b;->x:Ljava/util/List;

    .line 16
    .line 17
    iput-object p9, p0, LM8/i0$P$a$b;->y:Landroid/app/Activity;

    .line 18
    .line 19
    iput-object p10, p0, LM8/i0$P$a$b;->z:Lcom/android/billingclient/api/d;

    .line 20
    .line 21
    iput-object p11, p0, LM8/i0$P$a$b;->A:Lxc/N;

    .line 22
    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget-object v0, p0, LM8/i0$P$a$b;->q:Lxc/m;

    .line 2
    .line 3
    invoke-interface {v0}, Lxc/m;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_4

    .line 10
    .line 11
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    long-to-double v5, v0

    .line 16
    iget-object v2, p0, LM8/i0$P$a$b;->r:LM8/i0;

    .line 17
    .line 18
    iget-object v3, p0, LM8/i0$P$a$b;->s:Lcom/android/billingclient/api/a;

    .line 19
    .line 20
    iget-object v4, p0, LM8/i0$P$a$b;->t:Lkotlin/jvm/functions/Function1;

    .line 21
    .line 22
    iget-object v7, p0, LM8/i0$P$a$b;->u:Ljava/util/Map;

    .line 23
    .line 24
    new-instance v8, LM8/i0$P$a$b$b;

    .line 25
    .line 26
    iget-object v0, p0, LM8/i0$P$a$b;->y:Landroid/app/Activity;

    .line 27
    .line 28
    iget-object v1, p0, LM8/i0$P$a$b;->z:Lcom/android/billingclient/api/d;

    .line 29
    .line 30
    invoke-direct {v8, v3, v0, v1}, LM8/i0$P$a$b$b;-><init>(Lcom/android/billingclient/api/a;Landroid/app/Activity;Lcom/android/billingclient/api/d;)V

    .line 31
    .line 32
    .line 33
    invoke-static/range {v2 .. v8}, LM8/i0;->k0(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;DLjava/util/Map;Lab/a;)LMa/q;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_d

    .line 38
    .line 39
    invoke-virtual {v0}, LMa/q;->i()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const/4 v2, 0x1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, LM8/i0$P$a$b;->r:LM8/i0;

    .line 51
    .line 52
    iget-object v3, p0, LM8/i0$P$a$b;->s:Lcom/android/billingclient/api/a;

    .line 53
    .line 54
    iget-object v4, p0, LM8/i0$P$a$b;->t:Lkotlin/jvm/functions/Function1;

    .line 55
    .line 56
    new-instance v5, LM8/T$t;

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-nez v1, :cond_1

    .line 63
    .line 64
    const-string v1, "Failed to launch billing flow"

    .line 65
    .line 66
    :cond_1
    invoke-direct {v5, v1}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v0, v3, v4, v5, v2}, LM8/i0$P$a;->A(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;Z)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    invoke-static {v0}, LMa/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    check-cast v0, Lcom/android/billingclient/api/e;

    .line 77
    .line 78
    sget-object v1, LM8/V;->a:LM8/V;

    .line 79
    .line 80
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->c()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    new-instance v5, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v6, "launchBillingFlow result: "

    .line 94
    .line 95
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v3, " - "

    .line 102
    .line 103
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    const-string v4, "OpenIapModule"

    .line 114
    .line 115
    invoke-virtual {v1, v3, v4}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->c()I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-eqz v3, :cond_d

    .line 123
    .line 124
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->c()I

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    const/4 v5, 0x7

    .line 129
    if-ne v3, v5, :cond_a

    .line 130
    .line 131
    sget-object v2, LM8/T;->t:LM8/T$c;

    .line 132
    .line 133
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->c()I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {v2, v3, v0}, LM8/U;->a(LM8/T$c;ILjava/lang/String;)LM8/T;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    iget-object v0, p0, LM8/i0$P$a$b;->v:LN8/i;

    .line 146
    .line 147
    invoke-virtual {v0}, LN8/i;->h()Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    new-instance v2, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    const-string v3, "ITEM_ALREADY_OWNED received; querying owned purchases for "

    .line 157
    .line 158
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v1, v0, v4}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    iget-object v0, p0, LM8/i0$P$a$b;->w:Ljava/lang/String;

    .line 172
    .line 173
    const-string v1, "subs"

    .line 174
    .line 175
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_8

    .line 180
    .line 181
    iget-object v0, p0, LM8/i0$P$a$b;->x:Ljava/util/List;

    .line 182
    .line 183
    iget-object v1, p0, LM8/i0$P$a$b;->v:LN8/i;

    .line 184
    .line 185
    const/16 v2, 0xa

    .line 186
    .line 187
    invoke-static {v0, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    invoke-static {v3}, LNa/O;->e(I)I

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    const/16 v4, 0x10

    .line 196
    .line 197
    invoke-static {v3, v4}, Lhb/g;->e(II)I

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 202
    .line 203
    invoke-direct {v4, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 204
    .line 205
    .line 206
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-eqz v3, :cond_9

    .line 215
    .line 216
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    check-cast v3, Lcom/android/billingclient/api/i;

    .line 221
    .line 222
    invoke-virtual {v1}, LN8/i;->i()Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    const/4 v6, 0x0

    .line 227
    if-eqz v5, :cond_5

    .line 228
    .line 229
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    :cond_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v7

    .line 237
    if-eqz v7, :cond_4

    .line 238
    .line 239
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v7

    .line 243
    move-object v8, v7

    .line 244
    check-cast v8, LM8/e;

    .line 245
    .line 246
    invoke-virtual {v8}, LM8/e;->b()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v8

    .line 250
    invoke-virtual {v3}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    invoke-static {v8, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v8

    .line 258
    if-eqz v8, :cond_3

    .line 259
    .line 260
    goto :goto_1

    .line 261
    :cond_4
    move-object v7, v6

    .line 262
    :goto_1
    check-cast v7, LM8/e;

    .line 263
    .line 264
    if-eqz v7, :cond_5

    .line 265
    .line 266
    invoke-virtual {v7}, LM8/e;->a()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    :cond_5
    invoke-virtual {v3}, Lcom/android/billingclient/api/i;->g()Ljava/util/List;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    if-nez v5, :cond_6

    .line 275
    .line 276
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 277
    .line 278
    .line 279
    move-result-object v5

    .line 280
    :cond_6
    new-instance v7, Ljava/util/ArrayList;

    .line 281
    .line 282
    invoke-static {v5, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 283
    .line 284
    .line 285
    move-result v8

    .line 286
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 287
    .line 288
    .line 289
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 290
    .line 291
    .line 292
    move-result-object v5

    .line 293
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 294
    .line 295
    .line 296
    move-result v8

    .line 297
    if-eqz v8, :cond_7

    .line 298
    .line 299
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v8

    .line 303
    check-cast v8, Lcom/android/billingclient/api/i$e;

    .line 304
    .line 305
    new-instance v9, LN8/x;

    .line 306
    .line 307
    invoke-virtual {v8}, Lcom/android/billingclient/api/i$e;->e()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v11

    .line 311
    invoke-virtual {v8}, Lcom/android/billingclient/api/i$e;->a()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v8

    .line 315
    invoke-direct {v9, v11, v8}, LN8/x;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    invoke-interface {v7, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    goto :goto_2

    .line 322
    :cond_7
    invoke-virtual {v3}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    invoke-static {v7, v6}, LN8/r;->l(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v5

    .line 330
    invoke-static {v3, v5}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    invoke-virtual {v3}, Lkotlin/Pair;->c()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v5

    .line 338
    invoke-virtual {v3}, Lkotlin/Pair;->d()Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    goto/16 :goto_0

    .line 346
    .line 347
    :cond_8
    invoke-static {}, LNa/O;->i()Ljava/util/Map;

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    :cond_9
    iget-object v0, p0, LM8/i0$P$a$b;->s:Lcom/android/billingclient/api/a;

    .line 352
    .line 353
    iget-object v1, p0, LM8/i0$P$a$b;->w:Ljava/lang/String;

    .line 354
    .line 355
    iget-object v2, p0, LM8/i0$P$a$b;->v:LN8/i;

    .line 356
    .line 357
    invoke-virtual {v2}, LN8/i;->h()Ljava/util/List;

    .line 358
    .line 359
    .line 360
    move-result-object v2

    .line 361
    new-instance v5, LM8/i0$P$a$b$a;

    .line 362
    .line 363
    iget-object v6, p0, LM8/i0$P$a$b;->r:LM8/i0;

    .line 364
    .line 365
    iget-object v7, p0, LM8/i0$P$a$b;->s:Lcom/android/billingclient/api/a;

    .line 366
    .line 367
    iget-object v8, p0, LM8/i0$P$a$b;->t:Lkotlin/jvm/functions/Function1;

    .line 368
    .line 369
    iget-object v9, p0, LM8/i0$P$a$b;->A:Lxc/N;

    .line 370
    .line 371
    invoke-direct/range {v5 .. v10}, LM8/i0$P$a$b$a;-><init>(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Lxc/N;LM8/T;)V

    .line 372
    .line 373
    .line 374
    invoke-static {v0, v1, v2, v4, v5}, LN8/r;->d(Lcom/android/billingclient/api/a;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V

    .line 375
    .line 376
    .line 377
    return-void

    .line 378
    :cond_a
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->c()I

    .line 379
    .line 380
    .line 381
    move-result v3

    .line 382
    const/4 v5, 0x5

    .line 383
    if-ne v3, v5, :cond_b

    .line 384
    .line 385
    const-string v3, "DEVELOPER_ERROR: Invalid arguments. Check if subscriptions are in the same group."

    .line 386
    .line 387
    invoke-virtual {v1, v3, v4}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    :cond_b
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->c()I

    .line 391
    .line 392
    .line 393
    move-result v1

    .line 394
    const/4 v3, 0x6

    .line 395
    if-ne v1, v3, :cond_c

    .line 396
    .line 397
    new-instance v1, LM8/T$t;

    .line 398
    .line 399
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    invoke-direct {v1, v0}, LM8/T$t;-><init>(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    goto :goto_3

    .line 407
    :cond_c
    sget-object v1, LM8/T;->t:LM8/T$c;

    .line 408
    .line 409
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->c()I

    .line 410
    .line 411
    .line 412
    move-result v3

    .line 413
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    invoke-static {v1, v3, v0}, LM8/U;->a(LM8/T$c;ILjava/lang/String;)LM8/T;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    :goto_3
    iget-object v0, p0, LM8/i0$P$a$b;->r:LM8/i0;

    .line 422
    .line 423
    iget-object v3, p0, LM8/i0$P$a$b;->s:Lcom/android/billingclient/api/a;

    .line 424
    .line 425
    iget-object v4, p0, LM8/i0$P$a$b;->t:Lkotlin/jvm/functions/Function1;

    .line 426
    .line 427
    invoke-static {v0, v3, v4, v1, v2}, LM8/i0$P$a;->A(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;Z)V

    .line 428
    .line 429
    .line 430
    :cond_d
    :goto_4
    return-void
.end method
