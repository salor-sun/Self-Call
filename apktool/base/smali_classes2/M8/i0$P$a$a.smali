.class final LM8/i0$P$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx3/z;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$P$a;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final synthetic b:LM8/i0;

.field final synthetic c:Lxc/m;

.field final synthetic d:LN8/i;

.field final synthetic e:Ljava/util/List;

.field final synthetic f:Ljava/lang/String;

.field final synthetic g:Lcom/android/billingclient/api/a;

.field final synthetic h:Lkotlin/jvm/functions/Function1;

.field final synthetic i:Landroid/app/Activity;

.field final synthetic j:Lxc/N;


# direct methods
.method constructor <init>(Ljava/util/concurrent/atomic/AtomicBoolean;LM8/i0;Lxc/m;LN8/i;Ljava/util/List;Ljava/lang/String;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Lxc/N;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$P$a$a;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$P$a$a;->b:LM8/i0;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$P$a$a;->c:Lxc/m;

    .line 6
    .line 7
    iput-object p4, p0, LM8/i0$P$a$a;->d:LN8/i;

    .line 8
    .line 9
    iput-object p5, p0, LM8/i0$P$a$a;->e:Ljava/util/List;

    .line 10
    .line 11
    iput-object p6, p0, LM8/i0$P$a$a;->f:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, LM8/i0$P$a$a;->g:Lcom/android/billingclient/api/a;

    .line 14
    .line 15
    iput-object p8, p0, LM8/i0$P$a$a;->h:Lkotlin/jvm/functions/Function1;

    .line 16
    .line 17
    iput-object p9, p0, LM8/i0$P$a$a;->i:Landroid/app/Activity;

    .line 18
    .line 19
    iput-object p10, p0, LM8/i0$P$a$a;->j:Lxc/N;

    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V
    .locals 13

    .line 1
    const-string v0, "billingResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "result"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LM8/i0$P$a$a;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto/16 :goto_3

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p2}, Lcom/android/billingclient/api/k;->a()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    const-string v0, "getProductDetailsList(...)"

    .line 28
    .line 29
    invoke-static {p2, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, LM8/i0$P$a$a;->b:LM8/i0;

    .line 33
    .line 34
    invoke-static {v0}, LM8/i0;->Y(LM8/i0;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    iget-object v0, p0, LM8/i0$P$a$a;->b:LM8/i0;

    .line 39
    .line 40
    iget-object v4, p0, LM8/i0$P$a$a;->g:Lcom/android/billingclient/api/a;

    .line 41
    .line 42
    iget-object v5, p0, LM8/i0$P$a$a;->h:Lkotlin/jvm/functions/Function1;

    .line 43
    .line 44
    monitor-enter v3

    .line 45
    :try_start_0
    invoke-static {v0}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    if-ne v6, v4, :cond_1

    .line 50
    .line 51
    invoke-static {v0}, LM8/i0;->e0(LM8/i0;)LM8/i0$f;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    if-eqz v6, :cond_1

    .line 56
    .line 57
    invoke-virtual {v6}, LM8/i0$f;->d()Lcom/android/billingclient/api/a;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    if-ne v7, v4, :cond_1

    .line 62
    .line 63
    invoke-virtual {v6}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    if-ne v4, v5, :cond_1

    .line 68
    .line 69
    move v1, v2

    .line 70
    goto :goto_0

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    move-object p1, v0

    .line 73
    goto/16 :goto_4

    .line 74
    .line 75
    :cond_1
    :goto_0
    if-eqz v1, :cond_2

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-nez v2, :cond_2

    .line 82
    .line 83
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-nez v2, :cond_2

    .line 88
    .line 89
    invoke-static {v0}, LM8/i0;->f0(LM8/i0;)LN8/v;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0, p2}, LN8/v;->l(Ljava/util/Collection;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    :cond_2
    monitor-exit v3

    .line 97
    iget-object v0, p0, LM8/i0$P$a$a;->c:Lxc/m;

    .line 98
    .line 99
    invoke-interface {v0}, Lxc/m;->b()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_f

    .line 104
    .line 105
    if-nez v1, :cond_3

    .line 106
    .line 107
    goto/16 :goto_3

    .line 108
    .line 109
    :cond_3
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-nez v0, :cond_e

    .line 114
    .line 115
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_e

    .line 120
    .line 121
    const/16 p1, 0xa

    .line 122
    .line 123
    invoke-static {p2, p1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    invoke-static {p1}, LNa/O;->e(I)I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    const/16 v0, 0x10

    .line 132
    .line 133
    invoke-static {p1, v0}, Lhb/g;->e(II)I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 138
    .line 139
    invoke-direct {v0, p1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 140
    .line 141
    .line 142
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 147
    .line 148
    .line 149
    move-result p2

    .line 150
    if-eqz p2, :cond_4

    .line 151
    .line 152
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    move-object v1, p2

    .line 157
    check-cast v1, Lcom/android/billingclient/api/i;

    .line 158
    .line 159
    invoke-virtual {v1}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-interface {v0, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_4
    iget-object p1, p0, LM8/i0$P$a$a;->d:LN8/i;

    .line 168
    .line 169
    invoke-virtual {p1}, LN8/i;->h()Ljava/util/List;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    new-instance v9, Ljava/util/ArrayList;

    .line 174
    .line 175
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 176
    .line 177
    .line 178
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    :cond_5
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    if-eqz p2, :cond_6

    .line 187
    .line 188
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    check-cast p2, Ljava/lang/String;

    .line 193
    .line 194
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    check-cast p2, Lcom/android/billingclient/api/i;

    .line 199
    .line 200
    if-eqz p2, :cond_5

    .line 201
    .line 202
    invoke-interface {v9, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_6
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    iget-object p2, p0, LM8/i0$P$a$a;->d:LN8/i;

    .line 211
    .line 212
    invoke-virtual {p2}, LN8/i;->h()Ljava/util/List;

    .line 213
    .line 214
    .line 215
    move-result-object p2

    .line 216
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 217
    .line 218
    .line 219
    move-result p2

    .line 220
    const/4 v10, 0x0

    .line 221
    if-eq p1, p2, :cond_a

    .line 222
    .line 223
    iget-object p1, p0, LM8/i0$P$a$a;->d:LN8/i;

    .line 224
    .line 225
    invoke-virtual {p1}, LN8/i;->h()Ljava/util/List;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    :cond_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result p2

    .line 237
    if-eqz p2, :cond_8

    .line 238
    .line 239
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p2

    .line 243
    move-object v1, p2

    .line 244
    check-cast v1, Ljava/lang/String;

    .line 245
    .line 246
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-nez v1, :cond_7

    .line 251
    .line 252
    move-object v10, p2

    .line 253
    :cond_8
    check-cast v10, Ljava/lang/String;

    .line 254
    .line 255
    new-instance v3, LM8/T$A;

    .line 256
    .line 257
    if-nez v10, :cond_9

    .line 258
    .line 259
    const-string v10, ""

    .line 260
    .line 261
    :cond_9
    invoke-direct {v3, v10}, LM8/T$A;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    iget-object v0, p0, LM8/i0$P$a$a;->b:LM8/i0;

    .line 265
    .line 266
    iget-object v1, p0, LM8/i0$P$a$a;->g:Lcom/android/billingclient/api/a;

    .line 267
    .line 268
    iget-object v2, p0, LM8/i0$P$a$a;->h:Lkotlin/jvm/functions/Function1;

    .line 269
    .line 270
    const/16 v5, 0x10

    .line 271
    .line 272
    const/4 v6, 0x0

    .line 273
    const/4 v4, 0x0

    .line 274
    invoke-static/range {v0 .. v6}, LM8/i0$P$a;->F(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;ZILjava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    return-void

    .line 278
    :cond_a
    :try_start_1
    iget-object v1, p0, LM8/i0$P$a$a;->c:Lxc/m;

    .line 279
    .line 280
    iget-object v2, p0, LM8/i0$P$a$a;->b:LM8/i0;

    .line 281
    .line 282
    iget-object v3, p0, LM8/i0$P$a$a;->g:Lcom/android/billingclient/api/a;

    .line 283
    .line 284
    iget-object v4, p0, LM8/i0$P$a$a;->h:Lkotlin/jvm/functions/Function1;

    .line 285
    .line 286
    iget-object v5, p0, LM8/i0$P$a$a;->d:LN8/i;

    .line 287
    .line 288
    iget-object v6, p0, LM8/i0$P$a$a;->i:Landroid/app/Activity;

    .line 289
    .line 290
    iget-object v7, p0, LM8/i0$P$a$a;->f:Ljava/lang/String;

    .line 291
    .line 292
    iget-object v8, p0, LM8/i0$P$a$a;->j:Lxc/N;

    .line 293
    .line 294
    invoke-static/range {v1 .. v9}, LM8/i0$P$a;->z(Lxc/m;LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LN8/i;Landroid/app/Activity;Ljava/lang/String;Lxc/N;Ljava/util/List;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 295
    .line 296
    .line 297
    return-void

    .line 298
    :catchall_1
    move-exception v0

    .line 299
    move-object p1, v0

    .line 300
    instance-of p2, p1, LM8/T;

    .line 301
    .line 302
    if-eqz p2, :cond_b

    .line 303
    .line 304
    move-object v10, p1

    .line 305
    check-cast v10, LM8/T;

    .line 306
    .line 307
    :cond_b
    if-nez v10, :cond_d

    .line 308
    .line 309
    new-instance v10, LM8/T$d;

    .line 310
    .line 311
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object p2

    .line 315
    if-nez p2, :cond_c

    .line 316
    .line 317
    const-string p2, "Invalid billing flow parameters"

    .line 318
    .line 319
    :cond_c
    invoke-direct {v10, p2}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    :cond_d
    move-object v3, v10

    .line 323
    sget-object p2, LM8/V;->a:LM8/V;

    .line 324
    .line 325
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    new-instance v1, Ljava/lang/StringBuilder;

    .line 330
    .line 331
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 332
    .line 333
    .line 334
    const-string v2, "Failed to build billing flow: "

    .line 335
    .line 336
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    const-string v1, "OpenIapModule"

    .line 347
    .line 348
    invoke-virtual {p2, v0, p1, v1}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    iget-object v0, p0, LM8/i0$P$a$a;->b:LM8/i0;

    .line 352
    .line 353
    iget-object v1, p0, LM8/i0$P$a$a;->g:Lcom/android/billingclient/api/a;

    .line 354
    .line 355
    iget-object v2, p0, LM8/i0$P$a$a;->h:Lkotlin/jvm/functions/Function1;

    .line 356
    .line 357
    const/16 v5, 0x10

    .line 358
    .line 359
    const/4 v6, 0x0

    .line 360
    const/4 v4, 0x0

    .line 361
    invoke-static/range {v0 .. v6}, LM8/i0$P$a;->F(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;ZILjava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    return-void

    .line 365
    :cond_e
    sget-object v7, LM8/T$v;->D:LM8/T$v$a;

    .line 366
    .line 367
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 372
    .line 373
    .line 374
    move-result-object v8

    .line 375
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v9

    .line 379
    iget-object v10, p0, LM8/i0$P$a$a;->e:Ljava/util/List;

    .line 380
    .line 381
    iget-object v11, p0, LM8/i0$P$a$a;->f:Ljava/lang/String;

    .line 382
    .line 383
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 384
    .line 385
    .line 386
    move-result p1

    .line 387
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 388
    .line 389
    .line 390
    move-result-object v12

    .line 391
    invoke-virtual/range {v7 .. v12}, LM8/T$v$a;->q(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)LM8/T$v;

    .line 392
    .line 393
    .line 394
    move-result-object v3

    .line 395
    iget-object v0, p0, LM8/i0$P$a$a;->b:LM8/i0;

    .line 396
    .line 397
    iget-object v1, p0, LM8/i0$P$a$a;->g:Lcom/android/billingclient/api/a;

    .line 398
    .line 399
    iget-object v2, p0, LM8/i0$P$a$a;->h:Lkotlin/jvm/functions/Function1;

    .line 400
    .line 401
    const/16 v5, 0x10

    .line 402
    .line 403
    const/4 v6, 0x0

    .line 404
    const/4 v4, 0x0

    .line 405
    invoke-static/range {v0 .. v6}, LM8/i0$P$a;->F(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;ZILjava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    :cond_f
    :goto_3
    return-void

    .line 409
    :goto_4
    monitor-exit v3

    .line 410
    throw p1
.end method
