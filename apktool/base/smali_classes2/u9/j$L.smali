.class public final Lu9/j$L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu9/j;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lu9/j;


# direct methods
.method public constructor <init>(Lu9/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$L;->q:Lu9/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;LL9/s;)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "<destruct>"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "promise"

    .line 13
    .line 14
    invoke-static {v2, v3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aget-object v1, v1, v3

    .line 19
    .line 20
    check-cast v1, Ljava/util/Map;

    .line 21
    .line 22
    sget-object v3, Lu9/g;->a:Lu9/g;

    .line 23
    .line 24
    const-string v4, "requestPurchase"

    .line 25
    .line 26
    invoke-virtual {v3, v4, v1}, Lu9/g;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object v3, Lu9/f;->a:Lu9/f;

    .line 30
    .line 31
    invoke-virtual {v3, v1}, Lu9/f;->j(Ljava/util/Map;)Lu9/f$b;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lu9/f$b;->l()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, Lu9/f;->i(Ljava/lang/String;)LM8/a1;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    sget-object v4, Lu9/j$b;->a:[I

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    aget v3, v4, v3

    .line 50
    .line 51
    const/4 v4, 0x1

    .line 52
    if-ne v3, v4, :cond_0

    .line 53
    .line 54
    sget-object v3, LM8/a1;->t:LM8/a1;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    sget-object v3, LM8/a1;->s:LM8/a1;

    .line 58
    .line 59
    :goto_0
    invoke-virtual {v1}, Lu9/f$b;->b()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    const/4 v6, 0x0

    .line 68
    if-eqz v5, :cond_3

    .line 69
    .line 70
    invoke-virtual {v1}, Lu9/f$b;->f()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_3

    .line 79
    .line 80
    invoke-virtual {v1}, Lu9/f$b;->j()Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v1}, Lu9/f$b;->f()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    invoke-static {v5, v7}, LNa/u;->c1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    new-instance v7, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    :cond_1
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    if-eqz v8, :cond_4

    .line 106
    .line 107
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    check-cast v8, Lkotlin/Pair;

    .line 112
    .line 113
    invoke-virtual {v8}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    check-cast v9, Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v8}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    check-cast v8, Ljava/lang/String;

    .line 124
    .line 125
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 126
    .line 127
    .line 128
    move-result v10

    .line 129
    if-lez v10, :cond_2

    .line 130
    .line 131
    new-instance v10, LM8/e;

    .line 132
    .line 133
    invoke-direct {v10, v8, v9}, LM8/e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_2
    move-object v10, v6

    .line 138
    :goto_2
    if-eqz v10, :cond_1

    .line 139
    .line 140
    invoke-interface {v7, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_3
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    :cond_4
    invoke-virtual {v1}, Lu9/f$b;->b()Ljava/util/List;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    if-eqz v8, :cond_5

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_5
    move-object v7, v5

    .line 160
    :goto_3
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    if-nez v5, :cond_6

    .line 165
    .line 166
    move-object/from16 v17, v7

    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_6
    move-object/from16 v17, v6

    .line 170
    .line 171
    :goto_4
    sget-object v5, Lu9/j$b;->a:[I

    .line 172
    .line 173
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    aget v3, v5, v3

    .line 178
    .line 179
    if-ne v3, v4, :cond_8

    .line 180
    .line 181
    invoke-virtual {v1}, Lu9/f$b;->m()Z

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    invoke-virtual {v1}, Lu9/f$b;->c()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    invoke-virtual {v1}, Lu9/f$b;->d()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v12

    .line 193
    invoke-virtual {v1}, Lu9/f$b;->a()LM8/p;

    .line 194
    .line 195
    .line 196
    move-result-object v9

    .line 197
    invoke-virtual {v1}, Lu9/f$b;->g()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v13

    .line 201
    invoke-virtual {v1}, Lu9/f$b;->h()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v14

    .line 205
    invoke-virtual {v1}, Lu9/f$b;->i()Ljava/lang/Number;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    if-eqz v4, :cond_7

    .line 210
    .line 211
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    move-object v15, v4

    .line 220
    goto :goto_5

    .line 221
    :cond_7
    move-object v15, v6

    .line 222
    :goto_5
    invoke-virtual {v1}, Lu9/f$b;->j()Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v16

    .line 226
    invoke-virtual {v1}, Lu9/f$b;->k()LM8/L1;

    .line 227
    .line 228
    .line 229
    move-result-object v18

    .line 230
    new-instance v22, LM8/y1;

    .line 231
    .line 232
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 233
    .line 234
    .line 235
    move-result-object v10

    .line 236
    move-object/from16 v8, v22

    .line 237
    .line 238
    invoke-direct/range {v8 .. v18}, LM8/y1;-><init>(LM8/p;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;LM8/L1;)V

    .line 239
    .line 240
    .line 241
    new-instance v7, LM8/u1;

    .line 242
    .line 243
    new-instance v8, LM8/u1$b$b;

    .line 244
    .line 245
    new-instance v19, LM8/A1;

    .line 246
    .line 247
    const/16 v24, 0xb

    .line 248
    .line 249
    const/16 v25, 0x0

    .line 250
    .line 251
    const/16 v20, 0x0

    .line 252
    .line 253
    const/16 v21, 0x0

    .line 254
    .line 255
    const/16 v23, 0x0

    .line 256
    .line 257
    invoke-direct/range {v19 .. v25}, LM8/A1;-><init>(LM8/y1;LM8/z1;LM8/y1;LM8/z1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 258
    .line 259
    .line 260
    move-object/from16 v1, v19

    .line 261
    .line 262
    invoke-direct {v8, v1}, LM8/u1$b$b;-><init>(LM8/A1;)V

    .line 263
    .line 264
    .line 265
    sget-object v9, LM8/a1;->t:LM8/a1;

    .line 266
    .line 267
    const/4 v11, 0x4

    .line 268
    const/4 v12, 0x0

    .line 269
    const/4 v10, 0x0

    .line 270
    invoke-direct/range {v7 .. v12}, LM8/u1;-><init>(LM8/u1$b;LM8/a1;Ljava/lang/Boolean;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 271
    .line 272
    .line 273
    goto :goto_6

    .line 274
    :cond_8
    invoke-virtual {v1}, Lu9/f$b;->m()Z

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    invoke-virtual {v1}, Lu9/f$b;->c()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v10

    .line 282
    invoke-virtual {v1}, Lu9/f$b;->d()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v11

    .line 286
    invoke-virtual {v1}, Lu9/f$b;->a()LM8/p;

    .line 287
    .line 288
    .line 289
    move-result-object v8

    .line 290
    invoke-virtual {v1}, Lu9/f$b;->e()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v12

    .line 294
    invoke-virtual {v1}, Lu9/f$b;->j()Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v13

    .line 298
    new-instance v17, LM8/s1;

    .line 299
    .line 300
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 301
    .line 302
    .line 303
    move-result-object v9

    .line 304
    move-object/from16 v7, v17

    .line 305
    .line 306
    invoke-direct/range {v7 .. v13}, LM8/s1;-><init>(LM8/p;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 307
    .line 308
    .line 309
    new-instance v7, LM8/u1;

    .line 310
    .line 311
    new-instance v8, LM8/u1$b$a;

    .line 312
    .line 313
    new-instance v14, LM8/v1;

    .line 314
    .line 315
    const/16 v19, 0xb

    .line 316
    .line 317
    const/16 v20, 0x0

    .line 318
    .line 319
    const/4 v15, 0x0

    .line 320
    const/16 v16, 0x0

    .line 321
    .line 322
    const/16 v18, 0x0

    .line 323
    .line 324
    invoke-direct/range {v14 .. v20}, LM8/v1;-><init>(LM8/s1;LM8/t1;LM8/s1;LM8/t1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 325
    .line 326
    .line 327
    invoke-direct {v8, v14}, LM8/u1$b$a;-><init>(LM8/v1;)V

    .line 328
    .line 329
    .line 330
    sget-object v9, LM8/a1;->s:LM8/a1;

    .line 331
    .line 332
    const/4 v11, 0x4

    .line 333
    const/4 v12, 0x0

    .line 334
    const/4 v10, 0x0

    .line 335
    invoke-direct/range {v7 .. v12}, LM8/u1;-><init>(LM8/u1$b;LM8/a1;Ljava/lang/Boolean;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 336
    .line 337
    .line 338
    :goto_6
    sget-object v1, Lu9/f;->a:Lu9/f;

    .line 339
    .line 340
    invoke-virtual {v1, v2}, Lu9/f;->f(LL9/s;)V

    .line 341
    .line 342
    .line 343
    iget-object v1, v0, Lu9/j$L;->q:Lu9/j;

    .line 344
    .line 345
    invoke-static {v1}, Lu9/j;->x(Lu9/j;)Lxc/N;

    .line 346
    .line 347
    .line 348
    move-result-object v8

    .line 349
    new-instance v11, Lu9/j$w;

    .line 350
    .line 351
    iget-object v1, v0, Lu9/j$L;->q:Lu9/j;

    .line 352
    .line 353
    invoke-direct {v11, v1, v7, v6}, Lu9/j$w;-><init>(Lu9/j;LM8/u1;LQa/e;)V

    .line 354
    .line 355
    .line 356
    const/4 v12, 0x3

    .line 357
    const/4 v13, 0x0

    .line 358
    const/4 v9, 0x0

    .line 359
    const/4 v10, 0x0

    .line 360
    invoke-static/range {v8 .. v13}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 361
    .line 362
    .line 363
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, LL9/s;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lu9/j$L;->a([Ljava/lang/Object;LL9/s;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
