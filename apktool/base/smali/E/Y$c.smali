.class public final LE/Y$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/Y;->i(Ljava/lang/Object;Ls/i;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Ljava/lang/Object;

.field final synthetic r:LE/Y;

.field final synthetic s:Ls/i;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LE/Y;Ls/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/Y$c;->q:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LE/Y$c;->r:LE/Y;

    .line 4
    .line 5
    iput-object p3, p0, LE/Y$c;->s:Ls/i;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LE/Y$c$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LE/Y$c$a;

    .line 7
    .line 8
    iget v1, v0, LE/Y$c$a;->u:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LE/Y$c$a;->u:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LE/Y$c$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LE/Y$c$a;-><init>(LE/Y$c;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LE/Y$c$a;->t:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LE/Y$c$a;->u:I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/high16 v4, 0x3f000000    # 0.5f

    .line 35
    .line 36
    const/4 v5, 0x1

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    if-ne v2, v5, :cond_1

    .line 40
    .line 41
    iget-object p1, v0, LE/Y$c$a;->x:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Ljava/util/Map;

    .line 44
    .line 45
    iget-object v0, v0, LE/Y$c$a;->w:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, LE/Y$c;

    .line 48
    .line 49
    :try_start_0
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception p2

    .line 54
    goto/16 :goto_4

    .line 55
    .line 56
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p1

    .line 64
    :cond_2
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    check-cast p1, Ljava/util/Map;

    .line 68
    .line 69
    :try_start_1
    iget-object p2, p0, LE/Y$c;->q:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-static {p1, p2}, LE/X;->b(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    if-eqz p2, :cond_8

    .line 76
    .line 77
    iget-object v2, p0, LE/Y$c;->r:LE/Y;

    .line 78
    .line 79
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    iget-object v6, p0, LE/Y$c;->s:Ls/i;

    .line 84
    .line 85
    iput-object p0, v0, LE/Y$c$a;->w:Ljava/lang/Object;

    .line 86
    .line 87
    iput-object p1, v0, LE/Y$c$a;->x:Ljava/lang/Object;

    .line 88
    .line 89
    iput v5, v0, LE/Y$c$a;->u:I

    .line 90
    .line 91
    invoke-static {v2, p2, v6, v0}, LE/Y;->a(LE/Y;FLs/i;LQa/e;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 95
    if-ne p2, v1, :cond_3

    .line 96
    .line 97
    return-object v1

    .line 98
    :cond_3
    move-object v0, p0

    .line 99
    :goto_1
    iget-object p2, v0, LE/Y$c;->r:LE/Y;

    .line 100
    .line 101
    invoke-static {p2}, LE/Y;->b(LE/Y;)LG/z0;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-interface {p2}, LG/z0;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    check-cast p2, Ljava/lang/Number;

    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 112
    .line 113
    .line 114
    move-result p2

    .line 115
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 116
    .line 117
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    :cond_4
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-eqz v2, :cond_6

    .line 133
    .line 134
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v2, Ljava/util/Map$Entry;

    .line 139
    .line 140
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    check-cast v6, Ljava/lang/Number;

    .line 145
    .line 146
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    sub-float/2addr v6, p2

    .line 151
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    cmpg-float v6, v6, v4

    .line 156
    .line 157
    if-gez v6, :cond_5

    .line 158
    .line 159
    move v6, v5

    .line 160
    goto :goto_3

    .line 161
    :cond_5
    move v6, v3

    .line 162
    :goto_3
    invoke-static {v6}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    if-eqz v6, :cond_4

    .line 171
    .line 172
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v6

    .line 176
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-virtual {v1, v6, v2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_6
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    check-cast p1, Ljava/lang/Iterable;

    .line 189
    .line 190
    invoke-static {p1}, LNa/u;->k0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    if-nez p1, :cond_7

    .line 195
    .line 196
    iget-object p1, v0, LE/Y$c;->r:LE/Y;

    .line 197
    .line 198
    invoke-virtual {p1}, LE/Y;->o()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    :cond_7
    iget-object p2, v0, LE/Y$c;->r:LE/Y;

    .line 203
    .line 204
    invoke-static {p2, p1}, LE/Y;->g(LE/Y;Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    sget-object p1, LMa/D;->a:LMa/D;

    .line 208
    .line 209
    return-object p1

    .line 210
    :catchall_1
    move-exception p2

    .line 211
    move-object v0, p0

    .line 212
    goto :goto_4

    .line 213
    :cond_8
    :try_start_2
    const-string p2, "The target value must have an associated anchor."

    .line 214
    .line 215
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 216
    .line 217
    invoke-direct {v0, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 221
    :goto_4
    iget-object v1, v0, LE/Y$c;->r:LE/Y;

    .line 222
    .line 223
    invoke-static {v1}, LE/Y;->b(LE/Y;)LG/z0;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-interface {v1}, LG/z0;->getValue()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    check-cast v1, Ljava/lang/Number;

    .line 232
    .line 233
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 238
    .line 239
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 240
    .line 241
    .line 242
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    :cond_9
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    if-eqz v6, :cond_b

    .line 255
    .line 256
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v6

    .line 260
    check-cast v6, Ljava/util/Map$Entry;

    .line 261
    .line 262
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v7

    .line 266
    check-cast v7, Ljava/lang/Number;

    .line 267
    .line 268
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 269
    .line 270
    .line 271
    move-result v7

    .line 272
    sub-float/2addr v7, v1

    .line 273
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 274
    .line 275
    .line 276
    move-result v7

    .line 277
    cmpg-float v7, v7, v4

    .line 278
    .line 279
    if-gez v7, :cond_a

    .line 280
    .line 281
    move v7, v5

    .line 282
    goto :goto_6

    .line 283
    :cond_a
    move v7, v3

    .line 284
    :goto_6
    invoke-static {v7}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 285
    .line 286
    .line 287
    move-result-object v7

    .line 288
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 289
    .line 290
    .line 291
    move-result v7

    .line 292
    if-eqz v7, :cond_9

    .line 293
    .line 294
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v7

    .line 298
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    invoke-virtual {v2, v7, v6}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    goto :goto_5

    .line 306
    :cond_b
    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    check-cast p1, Ljava/lang/Iterable;

    .line 311
    .line 312
    invoke-static {p1}, LNa/u;->k0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    if-nez p1, :cond_c

    .line 317
    .line 318
    iget-object p1, v0, LE/Y$c;->r:LE/Y;

    .line 319
    .line 320
    invoke-virtual {p1}, LE/Y;->o()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    :cond_c
    iget-object v0, v0, LE/Y$c;->r:LE/Y;

    .line 325
    .line 326
    invoke-static {v0, p1}, LE/Y;->g(LE/Y;Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    throw p2
.end method
