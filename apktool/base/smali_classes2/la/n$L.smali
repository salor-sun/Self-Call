.class public final Lla/n$L;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/n;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:Lla/n;

.field x:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LQa/e;Lla/n;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lla/n$L;->w:Lla/n;

    .line 2
    .line 3
    const/4 p2, 0x3

    .line 4
    invoke-direct {p0, p2, p1}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, [Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, LQa/e;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lla/n$L;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lla/n$L;->u:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v4, :cond_1

    .line 13
    .line 14
    if-ne v1, v3, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    move-object v9, p0

    .line 20
    goto/16 :goto_5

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
    iget-object v1, p0, Lla/n$L;->x:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Ljava/io/File;

    .line 33
    .line 34
    iget-object v4, p0, Lla/n$L;->v:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v4, Ljava/util/List;

    .line 37
    .line 38
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    move-object v9, p0

    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lla/n$L;->v:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, [Ljava/lang/Object;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    aget-object p1, p1, v1

    .line 53
    .line 54
    check-cast p1, Ljava/lang/String;

    .line 55
    .line 56
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 57
    .line 58
    const/16 v6, 0x1e

    .line 59
    .line 60
    if-ge v5, v6, :cond_3

    .line 61
    .line 62
    sget-object p1, LMa/D;->a:LMa/D;

    .line 63
    .line 64
    return-object p1

    .line 65
    :cond_3
    iget-object v5, p0, Lla/n$L;->w:Lla/n;

    .line 66
    .line 67
    invoke-static {v5}, Lla/n;->q(Lla/n;)Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    filled-new-array {p1}, [Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {v5, p1}, Lma/d;->d(Landroid/content/Context;[Ljava/lang/String;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    new-instance v5, Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    :cond_4
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_5

    .line 93
    .line 94
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    move-object v7, v6

    .line 99
    check-cast v7, Ljava/lang/String;

    .line 100
    .line 101
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-lez v7, :cond_4

    .line 106
    .line 107
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_5
    new-array p1, v1, [Ljava/lang/String;

    .line 112
    .line 113
    invoke-interface {v5, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, [Ljava/lang/String;

    .line 118
    .line 119
    array-length v5, p1

    .line 120
    if-nez v5, :cond_6

    .line 121
    .line 122
    sget-object p1, LMa/D;->a:LMa/D;

    .line 123
    .line 124
    return-object p1

    .line 125
    :cond_6
    sget-object v5, Lla/p;->a:Lla/p;

    .line 126
    .line 127
    iget-object v6, p0, Lla/n$L;->w:Lla/n;

    .line 128
    .line 129
    invoke-static {v6}, Lla/n;->q(Lla/n;)Landroid/content/Context;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    new-instance v7, Lbb/H;

    .line 134
    .line 135
    invoke-direct {v7, v3}, Lbb/H;-><init>(I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v7, v2}, Lbb/H;->a(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v7, p1}, Lbb/H;->b(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v7}, Lbb/H;->c()I

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    new-array p1, p1, [Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v7, p1}, Lbb/H;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    check-cast p1, [Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v5, v6, p1}, Lla/p;->b(Landroid/content/Context;[Ljava/lang/String;)Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 161
    .line 162
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    if-eqz v7, :cond_8

    .line 174
    .line 175
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    move-object v8, v7

    .line 180
    check-cast v8, Lla/p$a;

    .line 181
    .line 182
    invoke-virtual {v8}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 183
    .line 184
    .line 185
    move-result-object v8

    .line 186
    invoke-interface {v5, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v9

    .line 190
    if-nez v9, :cond_7

    .line 191
    .line 192
    new-instance v9, Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-interface {v5, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    :cond_7
    check-cast v9, Ljava/util/List;

    .line 201
    .line 202
    invoke-interface {v9, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_8
    invoke-interface {v5}, Ljava/util/Map;->size()I

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    if-ne v5, v4, :cond_e

    .line 211
    .line 212
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    check-cast v5, Lla/p$a;

    .line 217
    .line 218
    invoke-virtual {v5}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    if-eqz v5, :cond_d

    .line 223
    .line 224
    invoke-virtual {v5}, Ljava/io/File;->canWrite()Z

    .line 225
    .line 226
    .line 227
    move-result v6

    .line 228
    if-eqz v6, :cond_9

    .line 229
    .line 230
    sget-object p1, LMa/D;->a:LMa/D;

    .line 231
    .line 232
    return-object p1

    .line 233
    :cond_9
    new-instance v6, Ljava/util/ArrayList;

    .line 234
    .line 235
    const/16 v7, 0xa

    .line 236
    .line 237
    invoke-static {p1, v7}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 238
    .line 239
    .line 240
    move-result v7

    .line 241
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 242
    .line 243
    .line 244
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 245
    .line 246
    .line 247
    move-result-object v7

    .line 248
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 249
    .line 250
    .line 251
    move-result v8

    .line 252
    if-eqz v8, :cond_a

    .line 253
    .line 254
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v8

    .line 258
    check-cast v8, Lla/p$a;

    .line 259
    .line 260
    invoke-virtual {v8}, Lla/p$a;->a()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v8

    .line 264
    invoke-interface {v6, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    goto :goto_2

    .line 268
    :cond_a
    new-array v1, v1, [Ljava/lang/String;

    .line 269
    .line 270
    invoke-interface {v6, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    move-object v7, v1

    .line 275
    check-cast v7, [Ljava/lang/String;

    .line 276
    .line 277
    iget-object v6, p0, Lla/n$L;->w:Lla/n;

    .line 278
    .line 279
    iput-object p1, p0, Lla/n$L;->v:Ljava/lang/Object;

    .line 280
    .line 281
    iput-object v5, p0, Lla/n$L;->x:Ljava/lang/Object;

    .line 282
    .line 283
    iput v4, p0, Lla/n$L;->u:I

    .line 284
    .line 285
    const/4 v8, 0x0

    .line 286
    const/4 v10, 0x2

    .line 287
    const/4 v11, 0x0

    .line 288
    move-object v9, p0

    .line 289
    invoke-static/range {v6 .. v11}, Lla/n;->R(Lla/n;[Ljava/lang/String;ZLQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    if-ne v1, v0, :cond_b

    .line 294
    .line 295
    goto :goto_4

    .line 296
    :cond_b
    move-object v4, p1

    .line 297
    move-object v1, v5

    .line 298
    :goto_3
    iget-object p1, v9, Lla/n$L;->w:Lla/n;

    .line 299
    .line 300
    invoke-static {p1}, Lla/n;->q(Lla/n;)Landroid/content/Context;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    const-string v5, "getName(...)"

    .line 309
    .line 310
    invoke-static {v1, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    iput-object v2, v9, Lla/n$L;->v:Ljava/lang/Object;

    .line 314
    .line 315
    iput-object v2, v9, Lla/n$L;->x:Ljava/lang/Object;

    .line 316
    .line 317
    iput v3, v9, Lla/n$L;->u:I

    .line 318
    .line 319
    invoke-static {p1, v4, v1, p0}, Lna/c;->a(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    if-ne p1, v0, :cond_c

    .line 324
    .line 325
    :goto_4
    return-object v0

    .line 326
    :cond_c
    :goto_5
    sget-object p1, LMa/D;->a:LMa/D;

    .line 327
    .line 328
    return-object p1

    .line 329
    :cond_d
    move-object v9, p0

    .line 330
    new-instance p1, Lla/d;

    .line 331
    .line 332
    invoke-direct {p1}, Lla/d;-><init>()V

    .line 333
    .line 334
    .line 335
    throw p1

    .line 336
    :cond_e
    move-object v9, p0

    .line 337
    new-instance p1, Lla/i;

    .line 338
    .line 339
    invoke-direct {p1}, Lla/i;-><init>()V

    .line 340
    .line 341
    .line 342
    throw p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lla/n$L;

    .line 2
    .line 3
    iget-object v0, p0, Lla/n$L;->w:Lla/n;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lla/n$L;-><init>(LQa/e;Lla/n;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lla/n$L;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lla/n$L;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
