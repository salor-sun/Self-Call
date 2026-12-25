.class final Lu9/j$p;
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

.field final synthetic x:Lu9/j;

.field final synthetic y:LL9/s;


# direct methods
.method constructor <init>(Ljava/util/Map;Lu9/j;LL9/s;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$p;->w:Ljava/util/Map;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$p;->x:Lu9/j;

    .line 4
    .line 5
    iput-object p3, p0, Lu9/j$p;->y:LL9/s;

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
    new-instance v0, Lu9/j$p;

    .line 2
    .line 3
    iget-object v1, p0, Lu9/j$p;->w:Ljava/util/Map;

    .line 4
    .line 5
    iget-object v2, p0, Lu9/j$p;->x:Lu9/j;

    .line 6
    .line 7
    iget-object v3, p0, Lu9/j$p;->y:LL9/s;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Lu9/j$p;-><init>(Ljava/util/Map;Lu9/j;LL9/s;LQa/e;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lu9/j$p;->v:Ljava/lang/Object;

    .line 13
    .line 14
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
    iget v1, p0, Lu9/j$p;->u:I

    .line 6
    .line 7
    const-string v2, "showInAppMessagesAndroid"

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
    goto/16 :goto_5

    .line 18
    .line 19
    :catch_0
    move-exception p1

    .line 20
    goto/16 :goto_6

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
    iget-object p1, p0, Lu9/j$p;->v:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lxc/N;

    .line 36
    .line 37
    :try_start_1
    iget-object p1, p0, Lu9/j$p;->x:Lu9/j;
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
    const-string v5, "showInAppMessagesAndroid activity"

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
    iget-object p1, p0, Lu9/j$p;->y:LL9/s;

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
    iget-object v1, p0, Lu9/j$p;->w:Ljava/util/Map;

    .line 103
    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    const-string v5, "categories"

    .line 107
    .line 108
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    goto :goto_1

    .line 113
    :cond_5
    move-object v1, v4

    .line 114
    :goto_1
    instance-of v5, v1, Ljava/util/List;

    .line 115
    .line 116
    if-eqz v5, :cond_6

    .line 117
    .line 118
    check-cast v1, Ljava/util/List;

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_6
    move-object v1, v4

    .line 122
    :goto_2
    if-eqz v1, :cond_b

    .line 123
    .line 124
    iget-object v5, p0, Lu9/j$p;->x:Lu9/j;

    .line 125
    .line 126
    new-instance v6, Ljava/util/ArrayList;

    .line 127
    .line 128
    const/16 v7, 0xa

    .line 129
    .line 130
    invoke-static {v1, v7}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 135
    .line 136
    .line 137
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    if-eqz v7, :cond_a

    .line 146
    .line 147
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    instance-of v8, v7, Ljava/lang/String;

    .line 152
    .line 153
    if-eqz v8, :cond_7

    .line 154
    .line 155
    move-object v8, v7

    .line 156
    check-cast v8, Ljava/lang/String;

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_7
    move-object v8, v4

    .line 160
    :goto_4
    if-eqz v8, :cond_9

    .line 161
    .line 162
    invoke-static {v5, v8}, Lu9/j;->D(Lu9/j;Ljava/lang/String;)LM8/I;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    if-eqz v7, :cond_8

    .line 167
    .line 168
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 173
    .line 174
    new-instance v0, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v1, "Unknown in-app message category: "

    .line 180
    .line 181
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    throw p1

    .line 195
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 196
    .line 197
    new-instance v0, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 200
    .line 201
    .line 202
    const-string v1, "In-app message category must be a string: "

    .line 203
    .line 204
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw p1

    .line 218
    :cond_a
    move-object v4, v6

    .line 219
    :cond_b
    iget-object v1, p0, Lu9/j$p;->x:Lu9/j;

    .line 220
    .line 221
    invoke-static {v1}, Lu9/j;->v(Lu9/j;)LO8/g;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    new-instance v5, LM8/J;

    .line 226
    .line 227
    invoke-direct {v5, v4}, LM8/J;-><init>(Ljava/util/List;)V

    .line 228
    .line 229
    .line 230
    iput v3, p0, Lu9/j$p;->u:I

    .line 231
    .line 232
    invoke-virtual {v1, p1, v5, p0}, LO8/g;->G(Landroid/app/Activity;LM8/J;LQa/e;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    if-ne p1, v0, :cond_c

    .line 237
    .line 238
    return-object v0

    .line 239
    :cond_c
    :goto_5
    check-cast p1, LM8/L;

    .line 240
    .line 241
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 242
    .line 243
    invoke-virtual {p1}, LM8/L;->a()Ljava/util/Map;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {v0, v2, v1}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    iget-object v0, p0, Lu9/j$p;->y:LL9/s;

    .line 251
    .line 252
    invoke-virtual {p1}, LM8/L;->a()Ljava/util/Map;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    invoke-interface {v0, p1}, LL9/s;->f(Ljava/util/Map;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 257
    .line 258
    .line 259
    goto :goto_7

    .line 260
    :goto_6
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 261
    .line 262
    invoke-virtual {v0, v2, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 263
    .line 264
    .line 265
    iget-object v0, p0, Lu9/j$p;->y:LL9/s;

    .line 266
    .line 267
    sget-object v1, LM8/T$z;->z:LM8/T$z$a;

    .line 268
    .line 269
    invoke-virtual {v1}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-interface {v0, v1, v2, p1}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 278
    .line 279
    .line 280
    :goto_7
    sget-object p1, LMa/D;->a:LMa/D;

    .line 281
    .line 282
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
    invoke-virtual {p0, p1, p2}, Lu9/j$p;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lu9/j$p;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$p;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$p;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
