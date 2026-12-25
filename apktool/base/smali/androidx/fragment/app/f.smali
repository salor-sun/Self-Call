.class public final Landroidx/fragment/app/f;
.super Landroidx/fragment/app/F;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/f$a;,
        Landroidx/fragment/app/f$b;,
        Landroidx/fragment/app/f$c;
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/fragment/app/F;-><init>(Landroid/view/ViewGroup;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic A(Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/fragment/app/f;->N(Ljava/util/ArrayList;)V

    return-void
.end method

.method public static synthetic B(Landroidx/fragment/app/f$c;Landroidx/fragment/app/F$c;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/fragment/app/f;->O(Landroidx/fragment/app/f$c;Landroidx/fragment/app/F$c;)V

    return-void
.end method

.method public static synthetic C(Landroidx/fragment/app/A;Landroid/view/View;Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Landroidx/fragment/app/f;->M(Landroidx/fragment/app/A;Landroid/view/View;Landroid/graphics/Rect;)V

    return-void
.end method

.method private final D(Landroidx/fragment/app/F$c;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Landroidx/fragment/app/i;->Y:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroidx/fragment/app/F$c;->g()Landroidx/fragment/app/F$c$b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v1, "view"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroidx/fragment/app/F$c$b;->f(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private final E(Ljava/util/ArrayList;Landroid/view/View;)V
    .locals 4

    .line 1
    instance-of v0, p2, Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    .line 8
    invoke-static {v0}, Landroidx/core/view/f0;->c(Landroid/view/ViewGroup;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_3

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    const/4 v1, 0x0

    .line 29
    :goto_0
    if-ge v1, p2, :cond_3

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_1

    .line 40
    .line 41
    const-string v3, "child"

    .line 42
    .line 43
    invoke-static {v2, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0, p1, v2}, Landroidx/fragment/app/f;->E(Ljava/util/ArrayList;Landroid/view/View;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_3

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    :cond_3
    return-void
.end method

.method private static final F(Ljava/util/List;Landroidx/fragment/app/F$c;Landroidx/fragment/app/f;)V
    .locals 1

    .line 1
    const-string v0, "$awaitingContainerChanges"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$operation"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "this$0"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {p0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-direct {p2, p1}, Landroidx/fragment/app/f;->D(Landroidx/fragment/app/F$c;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private final G(Ljava/util/Map;Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-static {p2}, Landroidx/core/view/a0;->I(Landroid/view/View;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    :cond_0
    instance-of v0, p2, Landroid/view/ViewGroup;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    check-cast p2, Landroid/view/ViewGroup;

    .line 15
    .line 16
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    if-ge v1, v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-nez v3, :cond_1

    .line 32
    .line 33
    const-string v3, "child"

    .line 34
    .line 35
    invoke-static {v2, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-direct {p0, p1, v2}, Landroidx/fragment/app/f;->G(Ljava/util/Map;Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-void
.end method

.method private final H(Lq/a;Ljava/util/Collection;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lq/a;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "entries"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Iterable;

    .line 11
    .line 12
    new-instance v0, Landroidx/fragment/app/f$d;

    .line 13
    .line 14
    invoke-direct {v0, p2}, Landroidx/fragment/app/f$d;-><init>(Ljava/util/Collection;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p1, v0}, LNa/u;->M(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private final I(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V
    .locals 16

    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    new-instance v7, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v8

    .line 18
    const/4 v9, 0x0

    .line 19
    move v0, v9

    .line 20
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const-string v10, " has started."

    .line 25
    .line 26
    const-string v2, "context"

    .line 27
    .line 28
    const-string v11, "FragmentManager"

    .line 29
    .line 30
    const/4 v12, 0x2

    .line 31
    if-eqz v1, :cond_8

    .line 32
    .line 33
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    move-object v5, v1

    .line 38
    check-cast v5, Landroidx/fragment/app/f$a;

    .line 39
    .line 40
    invoke-virtual {v5}, Landroidx/fragment/app/f$b;->d()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    invoke-virtual {v5}, Landroidx/fragment/app/f$b;->a()V

    .line 47
    .line 48
    .line 49
    :goto_1
    move-object/from16 v14, p4

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-static {v6, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v5, v6}, Landroidx/fragment/app/f$a;->e(Landroid/content/Context;)Landroidx/fragment/app/k$a;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-nez v1, :cond_1

    .line 60
    .line 61
    invoke-virtual {v5}, Landroidx/fragment/app/f$b;->a()V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    iget-object v13, v1, Landroidx/fragment/app/k$a;->b:Landroid/animation/Animator;

    .line 66
    .line 67
    if-nez v13, :cond_2

    .line 68
    .line 69
    invoke-interface {v7, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    invoke-virtual {v5}, Landroidx/fragment/app/f$b;->b()Landroidx/fragment/app/F$c;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    move-object/from16 v14, p4

    .line 82
    .line 83
    invoke-interface {v14, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-static {v2, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_4

    .line 94
    .line 95
    invoke-static {v12}, Landroidx/fragment/app/q;->H0(I)Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_3

    .line 100
    .line 101
    new-instance v2, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v3, "Ignoring Animator set on "

    .line 107
    .line 108
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v1, " as this Fragment was involved in a Transition."

    .line 115
    .line 116
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-static {v11, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    :cond_3
    invoke-virtual {v5}, Landroidx/fragment/app/f$b;->a()V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_4
    invoke-virtual {v4}, Landroidx/fragment/app/F$c;->g()Landroidx/fragment/app/F$c$b;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    sget-object v2, Landroidx/fragment/app/F$c$b;->t:Landroidx/fragment/app/F$c$b;

    .line 135
    .line 136
    const/4 v15, 0x1

    .line 137
    if-ne v0, v2, :cond_5

    .line 138
    .line 139
    move v3, v15

    .line 140
    goto :goto_2

    .line 141
    :cond_5
    move v3, v9

    .line 142
    :goto_2
    move-object/from16 v0, p2

    .line 143
    .line 144
    if-eqz v3, :cond_6

    .line 145
    .line 146
    invoke-interface {v0, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    :cond_6
    iget-object v2, v1, Landroidx/fragment/app/i;->Y:Landroid/view/View;

    .line 150
    .line 151
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    .line 156
    .line 157
    .line 158
    new-instance v0, Landroidx/fragment/app/f$e;

    .line 159
    .line 160
    move-object/from16 v1, p0

    .line 161
    .line 162
    invoke-direct/range {v0 .. v5}, Landroidx/fragment/app/f$e;-><init>(Landroidx/fragment/app/f;Landroid/view/View;ZLandroidx/fragment/app/F$c;Landroidx/fragment/app/f$a;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v13, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v13, v2}, Landroid/animation/Animator;->setTarget(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v13}, Landroid/animation/Animator;->start()V

    .line 172
    .line 173
    .line 174
    invoke-static {v12}, Landroidx/fragment/app/q;->H0(I)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_7

    .line 179
    .line 180
    new-instance v0, Ljava/lang/StringBuilder;

    .line 181
    .line 182
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 183
    .line 184
    .line 185
    const-string v2, "Animator from operation "

    .line 186
    .line 187
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-static {v11, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 201
    .line 202
    .line 203
    :cond_7
    invoke-virtual {v5}, Landroidx/fragment/app/f$b;->c()Lb1/d;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    new-instance v2, Lu1/b;

    .line 208
    .line 209
    invoke-direct {v2, v13, v4}, Lu1/b;-><init>(Landroid/animation/Animator;Landroidx/fragment/app/F$c;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v2}, Lb1/d;->b(Lb1/d$a;)V

    .line 213
    .line 214
    .line 215
    move v0, v15

    .line 216
    goto/16 :goto_0

    .line 217
    .line 218
    :cond_8
    move-object/from16 v1, p0

    .line 219
    .line 220
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    if-eqz v4, :cond_11

    .line 229
    .line 230
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    check-cast v4, Landroidx/fragment/app/f$a;

    .line 235
    .line 236
    invoke-virtual {v4}, Landroidx/fragment/app/f$b;->b()Landroidx/fragment/app/F$c;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    invoke-virtual {v5}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 241
    .line 242
    .line 243
    move-result-object v7

    .line 244
    const-string v8, "Ignoring Animation set on "

    .line 245
    .line 246
    if-eqz p3, :cond_a

    .line 247
    .line 248
    invoke-static {v12}, Landroidx/fragment/app/q;->H0(I)Z

    .line 249
    .line 250
    .line 251
    move-result v5

    .line 252
    if-eqz v5, :cond_9

    .line 253
    .line 254
    new-instance v5, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    const-string v7, " as Animations cannot run alongside Transitions."

    .line 266
    .line 267
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    invoke-static {v11, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 275
    .line 276
    .line 277
    :cond_9
    invoke-virtual {v4}, Landroidx/fragment/app/f$b;->a()V

    .line 278
    .line 279
    .line 280
    goto :goto_3

    .line 281
    :cond_a
    if-eqz v0, :cond_c

    .line 282
    .line 283
    invoke-static {v12}, Landroidx/fragment/app/q;->H0(I)Z

    .line 284
    .line 285
    .line 286
    move-result v5

    .line 287
    if-eqz v5, :cond_b

    .line 288
    .line 289
    new-instance v5, Ljava/lang/StringBuilder;

    .line 290
    .line 291
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    const-string v7, " as Animations cannot run alongside Animators."

    .line 301
    .line 302
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    invoke-static {v11, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 310
    .line 311
    .line 312
    :cond_b
    invoke-virtual {v4}, Landroidx/fragment/app/f$b;->a()V

    .line 313
    .line 314
    .line 315
    goto :goto_3

    .line 316
    :cond_c
    iget-object v7, v7, Landroidx/fragment/app/i;->Y:Landroid/view/View;

    .line 317
    .line 318
    invoke-static {v6, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v4, v6}, Landroidx/fragment/app/f$a;->e(Landroid/content/Context;)Landroidx/fragment/app/k$a;

    .line 322
    .line 323
    .line 324
    move-result-object v8

    .line 325
    const-string v9, "Required value was null."

    .line 326
    .line 327
    if-eqz v8, :cond_10

    .line 328
    .line 329
    iget-object v8, v8, Landroidx/fragment/app/k$a;->a:Landroid/view/animation/Animation;

    .line 330
    .line 331
    if-eqz v8, :cond_f

    .line 332
    .line 333
    invoke-virtual {v5}, Landroidx/fragment/app/F$c;->g()Landroidx/fragment/app/F$c$b;

    .line 334
    .line 335
    .line 336
    move-result-object v9

    .line 337
    sget-object v13, Landroidx/fragment/app/F$c$b;->r:Landroidx/fragment/app/F$c$b;

    .line 338
    .line 339
    if-eq v9, v13, :cond_d

    .line 340
    .line 341
    invoke-virtual {v7, v8}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v4}, Landroidx/fragment/app/f$b;->a()V

    .line 345
    .line 346
    .line 347
    goto :goto_4

    .line 348
    :cond_d
    invoke-virtual {v1}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 349
    .line 350
    .line 351
    move-result-object v9

    .line 352
    invoke-virtual {v9, v7}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    .line 353
    .line 354
    .line 355
    new-instance v9, Landroidx/fragment/app/k$b;

    .line 356
    .line 357
    invoke-virtual {v1}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 358
    .line 359
    .line 360
    move-result-object v13

    .line 361
    invoke-direct {v9, v8, v13, v7}, Landroidx/fragment/app/k$b;-><init>(Landroid/view/animation/Animation;Landroid/view/ViewGroup;Landroid/view/View;)V

    .line 362
    .line 363
    .line 364
    new-instance v8, Landroidx/fragment/app/f$f;

    .line 365
    .line 366
    invoke-direct {v8, v5, v1, v7, v4}, Landroidx/fragment/app/f$f;-><init>(Landroidx/fragment/app/F$c;Landroidx/fragment/app/f;Landroid/view/View;Landroidx/fragment/app/f$a;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v9, v8}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v7, v9}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 373
    .line 374
    .line 375
    invoke-static {v12}, Landroidx/fragment/app/q;->H0(I)Z

    .line 376
    .line 377
    .line 378
    move-result v8

    .line 379
    if-eqz v8, :cond_e

    .line 380
    .line 381
    new-instance v8, Ljava/lang/StringBuilder;

    .line 382
    .line 383
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 384
    .line 385
    .line 386
    const-string v9, "Animation from operation "

    .line 387
    .line 388
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v8

    .line 401
    invoke-static {v11, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 402
    .line 403
    .line 404
    :cond_e
    :goto_4
    invoke-virtual {v4}, Landroidx/fragment/app/f$b;->c()Lb1/d;

    .line 405
    .line 406
    .line 407
    move-result-object v8

    .line 408
    new-instance v9, Landroidx/fragment/app/d;

    .line 409
    .line 410
    invoke-direct {v9, v7, v1, v4, v5}, Landroidx/fragment/app/d;-><init>(Landroid/view/View;Landroidx/fragment/app/f;Landroidx/fragment/app/f$a;Landroidx/fragment/app/F$c;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v8, v9}, Lb1/d;->b(Lb1/d$a;)V

    .line 414
    .line 415
    .line 416
    goto/16 :goto_3

    .line 417
    .line 418
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 419
    .line 420
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    throw v0

    .line 424
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 425
    .line 426
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    throw v0

    .line 430
    :cond_11
    return-void
.end method

.method private static final J(Landroid/animation/Animator;Landroidx/fragment/app/F$c;)V
    .locals 1

    .line 1
    const-string v0, "$operation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/animation/Animator;->end()V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x2

    .line 10
    invoke-static {p0}, Landroidx/fragment/app/q;->H0(I)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    new-instance p0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v0, "Animator from operation "

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string p1, " has been canceled."

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string p1, "FragmentManager"

    .line 39
    .line 40
    invoke-static {p1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method private static final K(Landroid/view/View;Landroidx/fragment/app/f;Landroidx/fragment/app/f$a;Landroidx/fragment/app/F$c;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$animationInfo"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$operation"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->clearAnimation()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2}, Landroidx/fragment/app/f$b;->a()V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x2

    .line 30
    invoke-static {p0}, Landroidx/fragment/app/q;->H0(I)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    new-instance p0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string p1, "Animation from operation "

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p1, " has been cancelled."

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    const-string p1, "FragmentManager"

    .line 59
    .line 60
    invoke-static {p1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    :cond_0
    return-void
.end method

.method private final L(Ljava/util/List;Ljava/util/List;ZLandroidx/fragment/app/F$c;Landroidx/fragment/app/F$c;)Ljava/util/Map;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 10
    .line 11
    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v5, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    :cond_0
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    if-eqz v7, :cond_1

    .line 28
    .line 29
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    move-object v8, v7

    .line 34
    check-cast v8, Landroidx/fragment/app/f$c;

    .line 35
    .line 36
    invoke-virtual {v8}, Landroidx/fragment/app/f$b;->d()Z

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    if-nez v8, :cond_0

    .line 41
    .line 42
    invoke-interface {v5, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance v6, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    :cond_2
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_3

    .line 60
    .line 61
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    move-object v8, v7

    .line 66
    check-cast v8, Landroidx/fragment/app/f$c;

    .line 67
    .line 68
    invoke-virtual {v8}, Landroidx/fragment/app/f$c;->e()Landroidx/fragment/app/A;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    if-eqz v8, :cond_2

    .line 73
    .line 74
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    const/4 v7, 0x0

    .line 83
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-eqz v8, :cond_6

    .line 88
    .line 89
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    check-cast v8, Landroidx/fragment/app/f$c;

    .line 94
    .line 95
    invoke-virtual {v8}, Landroidx/fragment/app/f$c;->e()Landroidx/fragment/app/A;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    if-eqz v7, :cond_5

    .line 100
    .line 101
    if-ne v9, v7, :cond_4

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    const-string v2, "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "

    .line 110
    .line 111
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v8}, Landroidx/fragment/app/f$b;->b()Landroidx/fragment/app/F$c;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {v2}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string v2, " returned Transition "

    .line 126
    .line 127
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v8}, Landroidx/fragment/app/f$c;->h()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v2, " which uses a different Transition type than other Fragments."

    .line 138
    .line 139
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw v2

    .line 156
    :cond_5
    :goto_3
    move-object v7, v9

    .line 157
    goto :goto_2

    .line 158
    :cond_6
    if-nez v7, :cond_8

    .line 159
    .line 160
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    if-eqz v2, :cond_7

    .line 169
    .line 170
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    check-cast v2, Landroidx/fragment/app/f$c;

    .line 175
    .line 176
    invoke-virtual {v2}, Landroidx/fragment/app/f$b;->b()Landroidx/fragment/app/F$c;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 181
    .line 182
    invoke-interface {v4, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2}, Landroidx/fragment/app/f$b;->a()V

    .line 186
    .line 187
    .line 188
    goto :goto_4

    .line 189
    :cond_7
    move-object v0, v4

    .line 190
    goto/16 :goto_19

    .line 191
    .line 192
    :cond_8
    new-instance v5, Landroid/view/View;

    .line 193
    .line 194
    invoke-virtual {v0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    invoke-direct {v5, v8}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 203
    .line 204
    .line 205
    new-instance v15, Landroid/graphics/Rect;

    .line 206
    .line 207
    invoke-direct {v15}, Landroid/graphics/Rect;-><init>()V

    .line 208
    .line 209
    .line 210
    new-instance v8, Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 213
    .line 214
    .line 215
    new-instance v10, Ljava/util/ArrayList;

    .line 216
    .line 217
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 218
    .line 219
    .line 220
    new-instance v9, Lq/a;

    .line 221
    .line 222
    invoke-direct {v9}, Lq/a;-><init>()V

    .line 223
    .line 224
    .line 225
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 226
    .line 227
    .line 228
    move-result-object v16

    .line 229
    const/4 v12, 0x0

    .line 230
    const/4 v13, 0x0

    .line 231
    const/16 v17, 0x0

    .line 232
    .line 233
    :goto_5
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v14

    .line 237
    const/16 v18, 0x2

    .line 238
    .line 239
    move-object/from16 v19, v12

    .line 240
    .line 241
    move-object/from16 v20, v13

    .line 242
    .line 243
    const-string v13, "FragmentManager"

    .line 244
    .line 245
    if-eqz v14, :cond_13

    .line 246
    .line 247
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v14

    .line 251
    check-cast v14, Landroidx/fragment/app/f$c;

    .line 252
    .line 253
    invoke-virtual {v14}, Landroidx/fragment/app/f$c;->i()Z

    .line 254
    .line 255
    .line 256
    move-result v21

    .line 257
    if-eqz v21, :cond_12

    .line 258
    .line 259
    if-eqz v2, :cond_12

    .line 260
    .line 261
    if-eqz v3, :cond_12

    .line 262
    .line 263
    invoke-virtual {v14}, Landroidx/fragment/app/f$c;->g()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v14

    .line 267
    invoke-virtual {v7, v14}, Landroidx/fragment/app/A;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v14

    .line 271
    invoke-virtual {v7, v14}, Landroidx/fragment/app/A;->u(Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v14

    .line 275
    invoke-virtual {v3}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 276
    .line 277
    .line 278
    move-result-object v19

    .line 279
    invoke-virtual/range {v19 .. v19}, Landroidx/fragment/app/i;->f0()Ljava/util/ArrayList;

    .line 280
    .line 281
    .line 282
    move-result-object v11

    .line 283
    const-string v12, "lastIn.fragment.sharedElementSourceNames"

    .line 284
    .line 285
    invoke-static {v11, v12}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v2}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 289
    .line 290
    .line 291
    move-result-object v12

    .line 292
    invoke-virtual {v12}, Landroidx/fragment/app/i;->f0()Ljava/util/ArrayList;

    .line 293
    .line 294
    .line 295
    move-result-object v12

    .line 296
    const-string v6, "firstOut.fragment.sharedElementSourceNames"

    .line 297
    .line 298
    invoke-static {v12, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v2}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    invoke-virtual {v6}, Landroidx/fragment/app/i;->g0()Ljava/util/ArrayList;

    .line 306
    .line 307
    .line 308
    move-result-object v6

    .line 309
    move-object/from16 v23, v4

    .line 310
    .line 311
    const-string v4, "firstOut.fragment.sharedElementTargetNames"

    .line 312
    .line 313
    invoke-static {v6, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 317
    .line 318
    .line 319
    move-result v4

    .line 320
    move-object/from16 v24, v5

    .line 321
    .line 322
    const/4 v5, 0x0

    .line 323
    :goto_6
    if-ge v5, v4, :cond_a

    .line 324
    .line 325
    move/from16 v19, v4

    .line 326
    .line 327
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 332
    .line 333
    .line 334
    move-result v4

    .line 335
    move-object/from16 v25, v6

    .line 336
    .line 337
    const/4 v6, -0x1

    .line 338
    if-eq v4, v6, :cond_9

    .line 339
    .line 340
    invoke-virtual {v12, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v6

    .line 344
    invoke-virtual {v11, v4, v6}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    :cond_9
    add-int/lit8 v5, v5, 0x1

    .line 348
    .line 349
    move/from16 v4, v19

    .line 350
    .line 351
    move-object/from16 v6, v25

    .line 352
    .line 353
    goto :goto_6

    .line 354
    :cond_a
    invoke-virtual {v3}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    invoke-virtual {v4}, Landroidx/fragment/app/i;->g0()Ljava/util/ArrayList;

    .line 359
    .line 360
    .line 361
    move-result-object v4

    .line 362
    const-string v5, "lastIn.fragment.sharedElementTargetNames"

    .line 363
    .line 364
    invoke-static {v4, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    if-nez v1, :cond_b

    .line 368
    .line 369
    invoke-virtual {v2}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 370
    .line 371
    .line 372
    move-result-object v5

    .line 373
    invoke-virtual {v5}, Landroidx/fragment/app/i;->N()LU0/x;

    .line 374
    .line 375
    .line 376
    invoke-virtual {v3}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 377
    .line 378
    .line 379
    move-result-object v5

    .line 380
    invoke-virtual {v5}, Landroidx/fragment/app/i;->K()LU0/x;

    .line 381
    .line 382
    .line 383
    const/4 v5, 0x0

    .line 384
    invoke-static {v5, v5}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 385
    .line 386
    .line 387
    move-result-object v6

    .line 388
    goto :goto_7

    .line 389
    :cond_b
    const/4 v5, 0x0

    .line 390
    invoke-virtual {v2}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 391
    .line 392
    .line 393
    move-result-object v6

    .line 394
    invoke-virtual {v6}, Landroidx/fragment/app/i;->K()LU0/x;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v3}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 398
    .line 399
    .line 400
    move-result-object v6

    .line 401
    invoke-virtual {v6}, Landroidx/fragment/app/i;->N()LU0/x;

    .line 402
    .line 403
    .line 404
    invoke-static {v5, v5}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 405
    .line 406
    .line 407
    move-result-object v6

    .line 408
    :goto_7
    invoke-virtual {v6}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v5

    .line 412
    invoke-static {v5}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v6}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v5

    .line 419
    invoke-static {v5}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 423
    .line 424
    .line 425
    move-result v5

    .line 426
    const/4 v6, 0x0

    .line 427
    :goto_8
    if-ge v6, v5, :cond_c

    .line 428
    .line 429
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v12

    .line 433
    check-cast v12, Ljava/lang/String;

    .line 434
    .line 435
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v19

    .line 439
    move/from16 v25, v5

    .line 440
    .line 441
    move-object/from16 v5, v19

    .line 442
    .line 443
    check-cast v5, Ljava/lang/String;

    .line 444
    .line 445
    invoke-interface {v9, v12, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    add-int/lit8 v6, v6, 0x1

    .line 449
    .line 450
    move/from16 v5, v25

    .line 451
    .line 452
    goto :goto_8

    .line 453
    :cond_c
    invoke-static/range {v18 .. v18}, Landroidx/fragment/app/q;->H0(I)Z

    .line 454
    .line 455
    .line 456
    move-result v5

    .line 457
    if-eqz v5, :cond_e

    .line 458
    .line 459
    const-string v5, ">>> entering view names <<<"

    .line 460
    .line 461
    invoke-static {v13, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 462
    .line 463
    .line 464
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 465
    .line 466
    .line 467
    move-result-object v5

    .line 468
    :goto_9
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 469
    .line 470
    .line 471
    move-result v6

    .line 472
    const-string v12, "Name: "

    .line 473
    .line 474
    if-eqz v6, :cond_d

    .line 475
    .line 476
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v6

    .line 480
    check-cast v6, Ljava/lang/String;

    .line 481
    .line 482
    move-object/from16 v18, v5

    .line 483
    .line 484
    new-instance v5, Ljava/lang/StringBuilder;

    .line 485
    .line 486
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 493
    .line 494
    .line 495
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v5

    .line 499
    invoke-static {v13, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 500
    .line 501
    .line 502
    move-object/from16 v5, v18

    .line 503
    .line 504
    goto :goto_9

    .line 505
    :cond_d
    const-string v5, ">>> exiting view names <<<"

    .line 506
    .line 507
    invoke-static {v13, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 508
    .line 509
    .line 510
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 511
    .line 512
    .line 513
    move-result-object v5

    .line 514
    :goto_a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 515
    .line 516
    .line 517
    move-result v6

    .line 518
    if-eqz v6, :cond_e

    .line 519
    .line 520
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v6

    .line 524
    check-cast v6, Ljava/lang/String;

    .line 525
    .line 526
    move-object/from16 v18, v5

    .line 527
    .line 528
    new-instance v5, Ljava/lang/StringBuilder;

    .line 529
    .line 530
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 534
    .line 535
    .line 536
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 537
    .line 538
    .line 539
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v5

    .line 543
    invoke-static {v13, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 544
    .line 545
    .line 546
    move-object/from16 v5, v18

    .line 547
    .line 548
    goto :goto_a

    .line 549
    :cond_e
    new-instance v5, Lq/a;

    .line 550
    .line 551
    invoke-direct {v5}, Lq/a;-><init>()V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v2}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 555
    .line 556
    .line 557
    move-result-object v6

    .line 558
    iget-object v6, v6, Landroidx/fragment/app/i;->Y:Landroid/view/View;

    .line 559
    .line 560
    const-string v12, "firstOut.fragment.mView"

    .line 561
    .line 562
    invoke-static {v6, v12}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 563
    .line 564
    .line 565
    invoke-direct {v0, v5, v6}, Landroidx/fragment/app/f;->G(Ljava/util/Map;Landroid/view/View;)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v5, v11}, Lq/a;->p(Ljava/util/Collection;)Z

    .line 569
    .line 570
    .line 571
    invoke-virtual {v5}, Lq/a;->keySet()Ljava/util/Set;

    .line 572
    .line 573
    .line 574
    move-result-object v6

    .line 575
    check-cast v6, Ljava/util/Collection;

    .line 576
    .line 577
    invoke-virtual {v9, v6}, Lq/a;->p(Ljava/util/Collection;)Z

    .line 578
    .line 579
    .line 580
    new-instance v6, Lq/a;

    .line 581
    .line 582
    invoke-direct {v6}, Lq/a;-><init>()V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v3}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 586
    .line 587
    .line 588
    move-result-object v12

    .line 589
    iget-object v12, v12, Landroidx/fragment/app/i;->Y:Landroid/view/View;

    .line 590
    .line 591
    const-string v13, "lastIn.fragment.mView"

    .line 592
    .line 593
    invoke-static {v12, v13}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    invoke-direct {v0, v6, v12}, Landroidx/fragment/app/f;->G(Ljava/util/Map;Landroid/view/View;)V

    .line 597
    .line 598
    .line 599
    invoke-virtual {v6, v4}, Lq/a;->p(Ljava/util/Collection;)Z

    .line 600
    .line 601
    .line 602
    invoke-virtual {v9}, Lq/a;->values()Ljava/util/Collection;

    .line 603
    .line 604
    .line 605
    move-result-object v12

    .line 606
    invoke-virtual {v6, v12}, Lq/a;->p(Ljava/util/Collection;)Z

    .line 607
    .line 608
    .line 609
    invoke-static {v9, v6}, Landroidx/fragment/app/y;->c(Lq/a;Lq/a;)V

    .line 610
    .line 611
    .line 612
    invoke-virtual {v9}, Lq/a;->keySet()Ljava/util/Set;

    .line 613
    .line 614
    .line 615
    move-result-object v12

    .line 616
    const-string v13, "sharedElementNameMapping.keys"

    .line 617
    .line 618
    invoke-static {v12, v13}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    check-cast v12, Ljava/util/Collection;

    .line 622
    .line 623
    invoke-direct {v0, v5, v12}, Landroidx/fragment/app/f;->H(Lq/a;Ljava/util/Collection;)V

    .line 624
    .line 625
    .line 626
    invoke-virtual {v9}, Lq/a;->values()Ljava/util/Collection;

    .line 627
    .line 628
    .line 629
    move-result-object v12

    .line 630
    const-string v13, "sharedElementNameMapping.values"

    .line 631
    .line 632
    invoke-static {v12, v13}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 633
    .line 634
    .line 635
    invoke-direct {v0, v6, v12}, Landroidx/fragment/app/f;->H(Lq/a;Ljava/util/Collection;)V

    .line 636
    .line 637
    .line 638
    invoke-virtual {v9}, Lq/f0;->isEmpty()Z

    .line 639
    .line 640
    .line 641
    move-result v12

    .line 642
    if-eqz v12, :cond_f

    .line 643
    .line 644
    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    .line 645
    .line 646
    .line 647
    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    .line 648
    .line 649
    .line 650
    move-object/from16 v13, v20

    .line 651
    .line 652
    move-object/from16 v4, v23

    .line 653
    .line 654
    move-object/from16 v5, v24

    .line 655
    .line 656
    const/4 v12, 0x0

    .line 657
    goto/16 :goto_5

    .line 658
    .line 659
    :cond_f
    invoke-virtual {v3}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 660
    .line 661
    .line 662
    move-result-object v12

    .line 663
    invoke-virtual {v2}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 664
    .line 665
    .line 666
    move-result-object v13

    .line 667
    move-object/from16 v25, v9

    .line 668
    .line 669
    const/4 v9, 0x1

    .line 670
    invoke-static {v12, v13, v1, v5, v9}, Landroidx/fragment/app/y;->a(Landroidx/fragment/app/i;Landroidx/fragment/app/i;ZLq/a;Z)V

    .line 671
    .line 672
    .line 673
    invoke-virtual {v0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 674
    .line 675
    .line 676
    move-result-object v12

    .line 677
    new-instance v13, Lu1/c;

    .line 678
    .line 679
    invoke-direct {v13, v3, v2, v1, v6}, Lu1/c;-><init>(Landroidx/fragment/app/F$c;Landroidx/fragment/app/F$c;ZLq/a;)V

    .line 680
    .line 681
    .line 682
    invoke-static {v12, v13}, Landroidx/core/view/K;->a(Landroid/view/View;Ljava/lang/Runnable;)Landroidx/core/view/K;

    .line 683
    .line 684
    .line 685
    invoke-virtual {v5}, Lq/a;->values()Ljava/util/Collection;

    .line 686
    .line 687
    .line 688
    move-result-object v12

    .line 689
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 690
    .line 691
    .line 692
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    .line 693
    .line 694
    .line 695
    move-result v12

    .line 696
    if-nez v12, :cond_10

    .line 697
    .line 698
    const/4 v12, 0x0

    .line 699
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 700
    .line 701
    .line 702
    move-result-object v11

    .line 703
    check-cast v11, Ljava/lang/String;

    .line 704
    .line 705
    invoke-virtual {v5, v11}, Lq/a;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 706
    .line 707
    .line 708
    move-result-object v5

    .line 709
    check-cast v5, Landroid/view/View;

    .line 710
    .line 711
    invoke-virtual {v7, v14, v5}, Landroidx/fragment/app/A;->p(Ljava/lang/Object;Landroid/view/View;)V

    .line 712
    .line 713
    .line 714
    move-object/from16 v20, v5

    .line 715
    .line 716
    goto :goto_b

    .line 717
    :cond_10
    const/4 v12, 0x0

    .line 718
    :goto_b
    invoke-virtual {v6}, Lq/a;->values()Ljava/util/Collection;

    .line 719
    .line 720
    .line 721
    move-result-object v5

    .line 722
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 723
    .line 724
    .line 725
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 726
    .line 727
    .line 728
    move-result v5

    .line 729
    if-nez v5, :cond_11

    .line 730
    .line 731
    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 732
    .line 733
    .line 734
    move-result-object v4

    .line 735
    check-cast v4, Ljava/lang/String;

    .line 736
    .line 737
    invoke-virtual {v6, v4}, Lq/a;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 738
    .line 739
    .line 740
    move-result-object v4

    .line 741
    check-cast v4, Landroid/view/View;

    .line 742
    .line 743
    if-eqz v4, :cond_11

    .line 744
    .line 745
    invoke-virtual {v0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 746
    .line 747
    .line 748
    move-result-object v5

    .line 749
    new-instance v6, Lu1/d;

    .line 750
    .line 751
    invoke-direct {v6, v7, v4, v15}, Lu1/d;-><init>(Landroidx/fragment/app/A;Landroid/view/View;Landroid/graphics/Rect;)V

    .line 752
    .line 753
    .line 754
    invoke-static {v5, v6}, Landroidx/core/view/K;->a(Landroid/view/View;Ljava/lang/Runnable;)Landroidx/core/view/K;

    .line 755
    .line 756
    .line 757
    move/from16 v17, v9

    .line 758
    .line 759
    :cond_11
    move-object/from16 v4, v24

    .line 760
    .line 761
    invoke-virtual {v7, v14, v4, v8}, Landroidx/fragment/app/A;->s(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V

    .line 762
    .line 763
    .line 764
    const/4 v11, 0x0

    .line 765
    move/from16 v21, v12

    .line 766
    .line 767
    const/4 v12, 0x0

    .line 768
    const/4 v9, 0x0

    .line 769
    move-object v5, v8

    .line 770
    move-object v8, v14

    .line 771
    move-object v14, v10

    .line 772
    const/4 v10, 0x0

    .line 773
    move-object v13, v8

    .line 774
    move-object v6, v5

    .line 775
    move/from16 v5, v21

    .line 776
    .line 777
    invoke-virtual/range {v7 .. v14}, Landroidx/fragment/app/A;->n(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 778
    .line 779
    .line 780
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 781
    .line 782
    move-object/from16 v10, v23

    .line 783
    .line 784
    invoke-interface {v10, v2, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    invoke-interface {v10, v3, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 788
    .line 789
    .line 790
    move-object v5, v4

    .line 791
    move-object v12, v8

    .line 792
    move-object v4, v10

    .line 793
    move-object v10, v14

    .line 794
    move-object/from16 v13, v20

    .line 795
    .line 796
    move-object/from16 v9, v25

    .line 797
    .line 798
    move-object v8, v6

    .line 799
    goto/16 :goto_5

    .line 800
    .line 801
    :cond_12
    move-object v6, v8

    .line 802
    move-object/from16 v25, v9

    .line 803
    .line 804
    move-object v14, v10

    .line 805
    move-object v10, v4

    .line 806
    move-object v4, v5

    .line 807
    const/4 v5, 0x0

    .line 808
    move-object v5, v4

    .line 809
    move-object v8, v6

    .line 810
    move-object v4, v10

    .line 811
    move-object v10, v14

    .line 812
    move-object/from16 v12, v19

    .line 813
    .line 814
    move-object/from16 v13, v20

    .line 815
    .line 816
    move-object/from16 v9, v25

    .line 817
    .line 818
    goto/16 :goto_5

    .line 819
    .line 820
    :cond_13
    move-object v6, v8

    .line 821
    move-object/from16 v25, v9

    .line 822
    .line 823
    move-object v14, v10

    .line 824
    const/4 v9, 0x1

    .line 825
    move-object v10, v4

    .line 826
    move-object v4, v5

    .line 827
    const/4 v5, 0x0

    .line 828
    new-instance v1, Ljava/util/ArrayList;

    .line 829
    .line 830
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 831
    .line 832
    .line 833
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 834
    .line 835
    .line 836
    move-result-object v16

    .line 837
    const/4 v8, 0x0

    .line 838
    const/4 v11, 0x0

    .line 839
    :goto_c
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 840
    .line 841
    .line 842
    move-result v12

    .line 843
    if-eqz v12, :cond_20

    .line 844
    .line 845
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 846
    .line 847
    .line 848
    move-result-object v12

    .line 849
    move-object/from16 v21, v12

    .line 850
    .line 851
    check-cast v21, Landroidx/fragment/app/f$c;

    .line 852
    .line 853
    invoke-virtual/range {v21 .. v21}, Landroidx/fragment/app/f$b;->d()Z

    .line 854
    .line 855
    .line 856
    move-result v12

    .line 857
    if-eqz v12, :cond_14

    .line 858
    .line 859
    invoke-virtual/range {v21 .. v21}, Landroidx/fragment/app/f$b;->b()Landroidx/fragment/app/F$c;

    .line 860
    .line 861
    .line 862
    move-result-object v12

    .line 863
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 864
    .line 865
    invoke-interface {v10, v12, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    invoke-virtual/range {v21 .. v21}, Landroidx/fragment/app/f$b;->a()V

    .line 869
    .line 870
    .line 871
    goto :goto_e

    .line 872
    :cond_14
    invoke-virtual/range {v21 .. v21}, Landroidx/fragment/app/f$c;->h()Ljava/lang/Object;

    .line 873
    .line 874
    .line 875
    move-result-object v9

    .line 876
    invoke-virtual {v7, v9}, Landroidx/fragment/app/A;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 877
    .line 878
    .line 879
    move-result-object v9

    .line 880
    invoke-virtual/range {v21 .. v21}, Landroidx/fragment/app/f$b;->b()Landroidx/fragment/app/F$c;

    .line 881
    .line 882
    .line 883
    move-result-object v12

    .line 884
    if-eqz v19, :cond_16

    .line 885
    .line 886
    if-eq v12, v2, :cond_15

    .line 887
    .line 888
    if-ne v12, v3, :cond_16

    .line 889
    .line 890
    :cond_15
    const/16 v23, 0x1

    .line 891
    .line 892
    goto :goto_d

    .line 893
    :cond_16
    move/from16 v23, v5

    .line 894
    .line 895
    :goto_d
    if-nez v9, :cond_18

    .line 896
    .line 897
    if-nez v23, :cond_17

    .line 898
    .line 899
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 900
    .line 901
    invoke-interface {v10, v12, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 902
    .line 903
    .line 904
    invoke-virtual/range {v21 .. v21}, Landroidx/fragment/app/f$b;->a()V

    .line 905
    .line 906
    .line 907
    :cond_17
    :goto_e
    const/4 v9, 0x1

    .line 908
    goto :goto_c

    .line 909
    :cond_18
    move-object/from16 v24, v10

    .line 910
    .line 911
    new-instance v10, Ljava/util/ArrayList;

    .line 912
    .line 913
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 914
    .line 915
    .line 916
    invoke-virtual {v12}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 917
    .line 918
    .line 919
    move-result-object v5

    .line 920
    iget-object v5, v5, Landroidx/fragment/app/i;->Y:Landroid/view/View;

    .line 921
    .line 922
    move-object/from16 v26, v6

    .line 923
    .line 924
    const-string v6, "operation.fragment.mView"

    .line 925
    .line 926
    invoke-static {v5, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 927
    .line 928
    .line 929
    invoke-direct {v0, v10, v5}, Landroidx/fragment/app/f;->E(Ljava/util/ArrayList;Landroid/view/View;)V

    .line 930
    .line 931
    .line 932
    if-eqz v23, :cond_1a

    .line 933
    .line 934
    if-ne v12, v2, :cond_19

    .line 935
    .line 936
    invoke-static/range {v26 .. v26}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 937
    .line 938
    .line 939
    move-result-object v5

    .line 940
    check-cast v5, Ljava/util/Collection;

    .line 941
    .line 942
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 943
    .line 944
    .line 945
    goto :goto_f

    .line 946
    :cond_19
    invoke-static {v14}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 947
    .line 948
    .line 949
    move-result-object v5

    .line 950
    check-cast v5, Ljava/util/Collection;

    .line 951
    .line 952
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 953
    .line 954
    .line 955
    :cond_1a
    :goto_f
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 956
    .line 957
    .line 958
    move-result v5

    .line 959
    if-eqz v5, :cond_1b

    .line 960
    .line 961
    invoke-virtual {v7, v9, v4}, Landroidx/fragment/app/A;->a(Ljava/lang/Object;Landroid/view/View;)V

    .line 962
    .line 963
    .line 964
    move-object v5, v8

    .line 965
    move-object v8, v9

    .line 966
    move-object v6, v11

    .line 967
    move-object v11, v12

    .line 968
    move-object/from16 v29, v13

    .line 969
    .line 970
    move-object/from16 v3, v20

    .line 971
    .line 972
    move-object/from16 v0, v24

    .line 973
    .line 974
    const/16 v22, 0x1

    .line 975
    .line 976
    move-object/from16 v9, p2

    .line 977
    .line 978
    move-object/from16 v24, v4

    .line 979
    .line 980
    move-object/from16 v4, v19

    .line 981
    .line 982
    move-object/from16 v19, v14

    .line 983
    .line 984
    goto :goto_10

    .line 985
    :cond_1b
    invoke-virtual {v7, v9, v10}, Landroidx/fragment/app/A;->b(Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 986
    .line 987
    .line 988
    move-object v5, v13

    .line 989
    const/4 v13, 0x0

    .line 990
    move-object v6, v14

    .line 991
    const/4 v14, 0x0

    .line 992
    move-object/from16 v23, v11

    .line 993
    .line 994
    const/4 v11, 0x0

    .line 995
    move-object/from16 v27, v12

    .line 996
    .line 997
    const/4 v12, 0x0

    .line 998
    move-object/from16 v28, v8

    .line 999
    .line 1000
    move-object v8, v9

    .line 1001
    move-object/from16 v29, v5

    .line 1002
    .line 1003
    move-object/from16 v3, v20

    .line 1004
    .line 1005
    move-object/from16 v0, v24

    .line 1006
    .line 1007
    move-object/from16 v5, v28

    .line 1008
    .line 1009
    const/16 v22, 0x1

    .line 1010
    .line 1011
    move-object/from16 v24, v4

    .line 1012
    .line 1013
    move-object/from16 v4, v19

    .line 1014
    .line 1015
    move-object/from16 v19, v6

    .line 1016
    .line 1017
    move-object/from16 v6, v23

    .line 1018
    .line 1019
    invoke-virtual/range {v7 .. v14}, Landroidx/fragment/app/A;->n(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 1020
    .line 1021
    .line 1022
    invoke-virtual/range {v27 .. v27}, Landroidx/fragment/app/F$c;->g()Landroidx/fragment/app/F$c$b;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v9

    .line 1026
    sget-object v11, Landroidx/fragment/app/F$c$b;->t:Landroidx/fragment/app/F$c$b;

    .line 1027
    .line 1028
    if-ne v9, v11, :cond_1c

    .line 1029
    .line 1030
    move-object/from16 v9, p2

    .line 1031
    .line 1032
    move-object/from16 v11, v27

    .line 1033
    .line 1034
    invoke-interface {v9, v11}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 1035
    .line 1036
    .line 1037
    new-instance v12, Ljava/util/ArrayList;

    .line 1038
    .line 1039
    invoke-direct {v12, v10}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v11}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v13

    .line 1046
    iget-object v13, v13, Landroidx/fragment/app/i;->Y:Landroid/view/View;

    .line 1047
    .line 1048
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 1049
    .line 1050
    .line 1051
    invoke-virtual {v11}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v13

    .line 1055
    iget-object v13, v13, Landroidx/fragment/app/i;->Y:Landroid/view/View;

    .line 1056
    .line 1057
    invoke-virtual {v7, v8, v13, v12}, Landroidx/fragment/app/A;->m(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V

    .line 1058
    .line 1059
    .line 1060
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v12

    .line 1064
    new-instance v13, Lu1/e;

    .line 1065
    .line 1066
    invoke-direct {v13, v10}, Lu1/e;-><init>(Ljava/util/ArrayList;)V

    .line 1067
    .line 1068
    .line 1069
    invoke-static {v12, v13}, Landroidx/core/view/K;->a(Landroid/view/View;Ljava/lang/Runnable;)Landroidx/core/view/K;

    .line 1070
    .line 1071
    .line 1072
    goto :goto_10

    .line 1073
    :cond_1c
    move-object/from16 v9, p2

    .line 1074
    .line 1075
    move-object/from16 v11, v27

    .line 1076
    .line 1077
    :goto_10
    invoke-virtual {v11}, Landroidx/fragment/app/F$c;->g()Landroidx/fragment/app/F$c$b;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v12

    .line 1081
    sget-object v13, Landroidx/fragment/app/F$c$b;->s:Landroidx/fragment/app/F$c$b;

    .line 1082
    .line 1083
    if-ne v12, v13, :cond_1d

    .line 1084
    .line 1085
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1086
    .line 1087
    .line 1088
    if-eqz v17, :cond_1e

    .line 1089
    .line 1090
    invoke-virtual {v7, v8, v15}, Landroidx/fragment/app/A;->o(Ljava/lang/Object;Landroid/graphics/Rect;)V

    .line 1091
    .line 1092
    .line 1093
    goto :goto_11

    .line 1094
    :cond_1d
    invoke-virtual {v7, v8, v3}, Landroidx/fragment/app/A;->p(Ljava/lang/Object;Landroid/view/View;)V

    .line 1095
    .line 1096
    .line 1097
    :cond_1e
    :goto_11
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1098
    .line 1099
    invoke-interface {v0, v11, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1100
    .line 1101
    .line 1102
    invoke-virtual/range {v21 .. v21}, Landroidx/fragment/app/f$c;->j()Z

    .line 1103
    .line 1104
    .line 1105
    move-result v10

    .line 1106
    if-eqz v10, :cond_1f

    .line 1107
    .line 1108
    const/4 v10, 0x0

    .line 1109
    invoke-virtual {v7, v5, v8, v10}, Landroidx/fragment/app/A;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v8

    .line 1113
    move-object v10, v0

    .line 1114
    move-object/from16 v20, v3

    .line 1115
    .line 1116
    move-object v11, v6

    .line 1117
    :goto_12
    move-object/from16 v14, v19

    .line 1118
    .line 1119
    move/from16 v9, v22

    .line 1120
    .line 1121
    move-object/from16 v6, v26

    .line 1122
    .line 1123
    move-object/from16 v13, v29

    .line 1124
    .line 1125
    const/4 v5, 0x0

    .line 1126
    move-object/from16 v0, p0

    .line 1127
    .line 1128
    move-object/from16 v3, p5

    .line 1129
    .line 1130
    move-object/from16 v19, v4

    .line 1131
    .line 1132
    move-object/from16 v4, v24

    .line 1133
    .line 1134
    goto/16 :goto_c

    .line 1135
    .line 1136
    :cond_1f
    const/4 v10, 0x0

    .line 1137
    invoke-virtual {v7, v6, v8, v10}, Landroidx/fragment/app/A;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v11

    .line 1141
    move-object v10, v0

    .line 1142
    move-object/from16 v20, v3

    .line 1143
    .line 1144
    move-object v8, v5

    .line 1145
    goto :goto_12

    .line 1146
    :cond_20
    move-object/from16 v26, v6

    .line 1147
    .line 1148
    move-object v5, v8

    .line 1149
    move/from16 v22, v9

    .line 1150
    .line 1151
    move-object v0, v10

    .line 1152
    move-object v6, v11

    .line 1153
    move-object/from16 v29, v13

    .line 1154
    .line 1155
    move-object/from16 v4, v19

    .line 1156
    .line 1157
    move-object/from16 v19, v14

    .line 1158
    .line 1159
    invoke-virtual {v7, v5, v6, v4}, Landroidx/fragment/app/A;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v3

    .line 1163
    if-nez v3, :cond_21

    .line 1164
    .line 1165
    goto/16 :goto_19

    .line 1166
    .line 1167
    :cond_21
    new-instance v5, Ljava/util/ArrayList;

    .line 1168
    .line 1169
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 1170
    .line 1171
    .line 1172
    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v6

    .line 1176
    :cond_22
    :goto_13
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1177
    .line 1178
    .line 1179
    move-result v8

    .line 1180
    if-eqz v8, :cond_23

    .line 1181
    .line 1182
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v8

    .line 1186
    move-object v9, v8

    .line 1187
    check-cast v9, Landroidx/fragment/app/f$c;

    .line 1188
    .line 1189
    invoke-virtual {v9}, Landroidx/fragment/app/f$b;->d()Z

    .line 1190
    .line 1191
    .line 1192
    move-result v9

    .line 1193
    if-nez v9, :cond_22

    .line 1194
    .line 1195
    invoke-interface {v5, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1196
    .line 1197
    .line 1198
    goto :goto_13

    .line 1199
    :cond_23
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v5

    .line 1203
    :goto_14
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1204
    .line 1205
    .line 1206
    move-result v6

    .line 1207
    if-eqz v6, :cond_2a

    .line 1208
    .line 1209
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v6

    .line 1213
    check-cast v6, Landroidx/fragment/app/f$c;

    .line 1214
    .line 1215
    invoke-virtual {v6}, Landroidx/fragment/app/f$c;->h()Ljava/lang/Object;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v8

    .line 1219
    invoke-virtual {v6}, Landroidx/fragment/app/f$b;->b()Landroidx/fragment/app/F$c;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v9

    .line 1223
    move-object/from16 v10, p5

    .line 1224
    .line 1225
    if-eqz v4, :cond_25

    .line 1226
    .line 1227
    if-eq v9, v2, :cond_24

    .line 1228
    .line 1229
    if-ne v9, v10, :cond_25

    .line 1230
    .line 1231
    :cond_24
    move/from16 v11, v22

    .line 1232
    .line 1233
    goto :goto_15

    .line 1234
    :cond_25
    const/4 v11, 0x0

    .line 1235
    :goto_15
    if-nez v8, :cond_27

    .line 1236
    .line 1237
    if-eqz v11, :cond_26

    .line 1238
    .line 1239
    goto :goto_16

    .line 1240
    :cond_26
    move-object/from16 v11, v29

    .line 1241
    .line 1242
    goto :goto_18

    .line 1243
    :cond_27
    :goto_16
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v8

    .line 1247
    invoke-static {v8}, Landroidx/core/view/a0;->R(Landroid/view/View;)Z

    .line 1248
    .line 1249
    .line 1250
    move-result v8

    .line 1251
    if-nez v8, :cond_29

    .line 1252
    .line 1253
    invoke-static/range {v18 .. v18}, Landroidx/fragment/app/q;->H0(I)Z

    .line 1254
    .line 1255
    .line 1256
    move-result v8

    .line 1257
    if-eqz v8, :cond_28

    .line 1258
    .line 1259
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1260
    .line 1261
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 1262
    .line 1263
    .line 1264
    const-string v11, "SpecialEffectsController: Container "

    .line 1265
    .line 1266
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1267
    .line 1268
    .line 1269
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v11

    .line 1273
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1274
    .line 1275
    .line 1276
    const-string v11, " has not been laid out. Completing operation "

    .line 1277
    .line 1278
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1279
    .line 1280
    .line 1281
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1282
    .line 1283
    .line 1284
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v8

    .line 1288
    move-object/from16 v11, v29

    .line 1289
    .line 1290
    invoke-static {v11, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1291
    .line 1292
    .line 1293
    goto :goto_17

    .line 1294
    :cond_28
    move-object/from16 v11, v29

    .line 1295
    .line 1296
    :goto_17
    invoke-virtual {v6}, Landroidx/fragment/app/f$b;->a()V

    .line 1297
    .line 1298
    .line 1299
    goto :goto_18

    .line 1300
    :cond_29
    move-object/from16 v11, v29

    .line 1301
    .line 1302
    invoke-virtual {v6}, Landroidx/fragment/app/f$b;->b()Landroidx/fragment/app/F$c;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v8

    .line 1306
    invoke-virtual {v8}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v8

    .line 1310
    invoke-virtual {v6}, Landroidx/fragment/app/f$b;->c()Lb1/d;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v12

    .line 1314
    new-instance v13, Landroidx/fragment/app/e;

    .line 1315
    .line 1316
    invoke-direct {v13, v6, v9}, Landroidx/fragment/app/e;-><init>(Landroidx/fragment/app/f$c;Landroidx/fragment/app/F$c;)V

    .line 1317
    .line 1318
    .line 1319
    invoke-virtual {v7, v8, v3, v12, v13}, Landroidx/fragment/app/A;->q(Landroidx/fragment/app/i;Ljava/lang/Object;Lb1/d;Ljava/lang/Runnable;)V

    .line 1320
    .line 1321
    .line 1322
    :goto_18
    move-object/from16 v29, v11

    .line 1323
    .line 1324
    goto :goto_14

    .line 1325
    :cond_2a
    move-object/from16 v11, v29

    .line 1326
    .line 1327
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v2

    .line 1331
    invoke-static {v2}, Landroidx/core/view/a0;->R(Landroid/view/View;)Z

    .line 1332
    .line 1333
    .line 1334
    move-result v2

    .line 1335
    if-nez v2, :cond_2b

    .line 1336
    .line 1337
    :goto_19
    return-object v0

    .line 1338
    :cond_2b
    const/4 v2, 0x4

    .line 1339
    invoke-static {v1, v2}, Landroidx/fragment/app/y;->d(Ljava/util/List;I)V

    .line 1340
    .line 1341
    .line 1342
    move-object/from16 v14, v19

    .line 1343
    .line 1344
    invoke-virtual {v7, v14}, Landroidx/fragment/app/A;->l(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v2

    .line 1348
    invoke-static/range {v18 .. v18}, Landroidx/fragment/app/q;->H0(I)Z

    .line 1349
    .line 1350
    .line 1351
    move-result v5

    .line 1352
    if-eqz v5, :cond_2d

    .line 1353
    .line 1354
    const-string v5, ">>>>> Beginning transition <<<<<"

    .line 1355
    .line 1356
    invoke-static {v11, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1357
    .line 1358
    .line 1359
    const-string v5, ">>>>> SharedElementFirstOutViews <<<<<"

    .line 1360
    .line 1361
    invoke-static {v11, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1362
    .line 1363
    .line 1364
    invoke-virtual/range {v26 .. v26}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v5

    .line 1368
    :goto_1a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1369
    .line 1370
    .line 1371
    move-result v6

    .line 1372
    const-string v8, " Name: "

    .line 1373
    .line 1374
    const-string v9, "View: "

    .line 1375
    .line 1376
    if-eqz v6, :cond_2c

    .line 1377
    .line 1378
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v6

    .line 1382
    const-string v10, "sharedElementFirstOutViews"

    .line 1383
    .line 1384
    invoke-static {v6, v10}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1385
    .line 1386
    .line 1387
    check-cast v6, Landroid/view/View;

    .line 1388
    .line 1389
    new-instance v10, Ljava/lang/StringBuilder;

    .line 1390
    .line 1391
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 1392
    .line 1393
    .line 1394
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1395
    .line 1396
    .line 1397
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1398
    .line 1399
    .line 1400
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1401
    .line 1402
    .line 1403
    invoke-static {v6}, Landroidx/core/view/a0;->I(Landroid/view/View;)Ljava/lang/String;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v6

    .line 1407
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1408
    .line 1409
    .line 1410
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1411
    .line 1412
    .line 1413
    move-result-object v6

    .line 1414
    invoke-static {v11, v6}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1415
    .line 1416
    .line 1417
    goto :goto_1a

    .line 1418
    :cond_2c
    const-string v5, ">>>>> SharedElementLastInViews <<<<<"

    .line 1419
    .line 1420
    invoke-static {v11, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1421
    .line 1422
    .line 1423
    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v5

    .line 1427
    :goto_1b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1428
    .line 1429
    .line 1430
    move-result v6

    .line 1431
    if-eqz v6, :cond_2d

    .line 1432
    .line 1433
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1434
    .line 1435
    .line 1436
    move-result-object v6

    .line 1437
    const-string v10, "sharedElementLastInViews"

    .line 1438
    .line 1439
    invoke-static {v6, v10}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1440
    .line 1441
    .line 1442
    check-cast v6, Landroid/view/View;

    .line 1443
    .line 1444
    new-instance v10, Ljava/lang/StringBuilder;

    .line 1445
    .line 1446
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 1447
    .line 1448
    .line 1449
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1450
    .line 1451
    .line 1452
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1453
    .line 1454
    .line 1455
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1456
    .line 1457
    .line 1458
    invoke-static {v6}, Landroidx/core/view/a0;->I(Landroid/view/View;)Ljava/lang/String;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v6

    .line 1462
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1463
    .line 1464
    .line 1465
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1466
    .line 1467
    .line 1468
    move-result-object v6

    .line 1469
    invoke-static {v11, v6}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1470
    .line 1471
    .line 1472
    goto :goto_1b

    .line 1473
    :cond_2d
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 1474
    .line 1475
    .line 1476
    move-result-object v5

    .line 1477
    invoke-virtual {v7, v5, v3}, Landroidx/fragment/app/A;->c(Landroid/view/ViewGroup;Ljava/lang/Object;)V

    .line 1478
    .line 1479
    .line 1480
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/F;->q()Landroid/view/ViewGroup;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v8

    .line 1484
    move-object v11, v2

    .line 1485
    move-object v10, v14

    .line 1486
    move-object/from16 v12, v25

    .line 1487
    .line 1488
    move-object/from16 v9, v26

    .line 1489
    .line 1490
    invoke-virtual/range {v7 .. v12}, Landroidx/fragment/app/A;->r(Landroid/view/View;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/Map;)V

    .line 1491
    .line 1492
    .line 1493
    move-object v5, v9

    .line 1494
    const/4 v12, 0x0

    .line 1495
    invoke-static {v1, v12}, Landroidx/fragment/app/y;->d(Ljava/util/List;I)V

    .line 1496
    .line 1497
    .line 1498
    invoke-virtual {v7, v4, v5, v14}, Landroidx/fragment/app/A;->t(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 1499
    .line 1500
    .line 1501
    return-object v0
.end method

.method private static final M(Landroidx/fragment/app/A;Landroid/view/View;Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    const-string v0, "$impl"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$lastInEpicenterRect"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/A;->h(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static final N(Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    const-string v0, "$transitioningViews"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    invoke-static {p0, v0}, Landroidx/fragment/app/y;->d(Ljava/util/List;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final O(Landroidx/fragment/app/f$c;Landroidx/fragment/app/F$c;)V
    .locals 1

    .line 1
    const-string v0, "$transitionInfo"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$operation"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/f$b;->a()V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    invoke-static {p0}, Landroidx/fragment/app/q;->H0(I)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    new-instance p0, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v0, "Transition for operation "

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string p1, " has completed"

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const-string p1, "FragmentManager"

    .line 44
    .line 45
    invoke-static {p1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method

.method private static final P(Landroidx/fragment/app/F$c;Landroidx/fragment/app/F$c;ZLq/a;)V
    .locals 1

    .line 1
    const-string v0, "$lastInViews"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p1}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-static {p0, p1, p2, p3, v0}, Landroidx/fragment/app/y;->a(Landroidx/fragment/app/i;Landroidx/fragment/app/i;ZLq/a;Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private final Q(Ljava/util/List;)V
    .locals 4

    .line 1
    invoke-static {p1}, LNa/u;->v0(Ljava/util/List;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/fragment/app/F$c;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroidx/fragment/app/F$c;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v2, v2, Landroidx/fragment/app/i;->b0:Landroidx/fragment/app/i$g;

    .line 32
    .line 33
    iget-object v3, v0, Landroidx/fragment/app/i;->b0:Landroidx/fragment/app/i$g;

    .line 34
    .line 35
    iget v3, v3, Landroidx/fragment/app/i$g;->c:I

    .line 36
    .line 37
    iput v3, v2, Landroidx/fragment/app/i$g;->c:I

    .line 38
    .line 39
    invoke-virtual {v1}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget-object v2, v2, Landroidx/fragment/app/i;->b0:Landroidx/fragment/app/i$g;

    .line 44
    .line 45
    iget-object v3, v0, Landroidx/fragment/app/i;->b0:Landroidx/fragment/app/i$g;

    .line 46
    .line 47
    iget v3, v3, Landroidx/fragment/app/i$g;->d:I

    .line 48
    .line 49
    iput v3, v2, Landroidx/fragment/app/i$g;->d:I

    .line 50
    .line 51
    invoke-virtual {v1}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget-object v2, v2, Landroidx/fragment/app/i;->b0:Landroidx/fragment/app/i$g;

    .line 56
    .line 57
    iget-object v3, v0, Landroidx/fragment/app/i;->b0:Landroidx/fragment/app/i$g;

    .line 58
    .line 59
    iget v3, v3, Landroidx/fragment/app/i$g;->e:I

    .line 60
    .line 61
    iput v3, v2, Landroidx/fragment/app/i$g;->e:I

    .line 62
    .line 63
    invoke-virtual {v1}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget-object v1, v1, Landroidx/fragment/app/i;->b0:Landroidx/fragment/app/i$g;

    .line 68
    .line 69
    iget-object v2, v0, Landroidx/fragment/app/i;->b0:Landroidx/fragment/app/i$g;

    .line 70
    .line 71
    iget v2, v2, Landroidx/fragment/app/i$g;->f:I

    .line 72
    .line 73
    iput v2, v1, Landroidx/fragment/app/i$g;->f:I

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    return-void
.end method

.method public static synthetic w(Ljava/util/List;Landroidx/fragment/app/F$c;Landroidx/fragment/app/f;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Landroidx/fragment/app/f;->F(Ljava/util/List;Landroidx/fragment/app/F$c;Landroidx/fragment/app/f;)V

    return-void
.end method

.method public static synthetic x(Landroidx/fragment/app/F$c;Landroidx/fragment/app/F$c;ZLq/a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/fragment/app/f;->P(Landroidx/fragment/app/F$c;Landroidx/fragment/app/F$c;ZLq/a;)V

    return-void
.end method

.method public static synthetic y(Landroid/animation/Animator;Landroidx/fragment/app/F$c;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/fragment/app/f;->J(Landroid/animation/Animator;Landroidx/fragment/app/F$c;)V

    return-void
.end method

.method public static synthetic z(Landroid/view/View;Landroidx/fragment/app/f;Landroidx/fragment/app/f$a;Landroidx/fragment/app/F$c;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/fragment/app/f;->K(Landroid/view/View;Landroidx/fragment/app/f;Landroidx/fragment/app/f$a;Landroidx/fragment/app/F$c;)V

    return-void
.end method


# virtual methods
.method public j(Ljava/util/List;Z)V
    .locals 13

    .line 1
    const-string v0, "operations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const-string v3, "operation.fragment.mView"

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    move-object v4, v1

    .line 24
    check-cast v4, Landroidx/fragment/app/F$c;

    .line 25
    .line 26
    sget-object v5, Landroidx/fragment/app/F$c$b;->q:Landroidx/fragment/app/F$c$b$a;

    .line 27
    .line 28
    invoke-virtual {v4}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    iget-object v6, v6, Landroidx/fragment/app/i;->Y:Landroid/view/View;

    .line 33
    .line 34
    invoke-static {v6, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v5, v6}, Landroidx/fragment/app/F$c$b$a;->a(Landroid/view/View;)Landroidx/fragment/app/F$c$b;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    sget-object v6, Landroidx/fragment/app/F$c$b;->s:Landroidx/fragment/app/F$c$b;

    .line 42
    .line 43
    if-ne v5, v6, :cond_0

    .line 44
    .line 45
    invoke-virtual {v4}, Landroidx/fragment/app/F$c;->g()Landroidx/fragment/app/F$c$b;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    if-eq v4, v6, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    move-object v1, v2

    .line 53
    :goto_0
    move-object v8, v1

    .line 54
    check-cast v8, Landroidx/fragment/app/F$c;

    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-interface {p1, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    :cond_2
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_3

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    move-object v4, v1

    .line 75
    check-cast v4, Landroidx/fragment/app/F$c;

    .line 76
    .line 77
    sget-object v5, Landroidx/fragment/app/F$c$b;->q:Landroidx/fragment/app/F$c$b$a;

    .line 78
    .line 79
    invoke-virtual {v4}, Landroidx/fragment/app/F$c;->h()Landroidx/fragment/app/i;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    iget-object v6, v6, Landroidx/fragment/app/i;->Y:Landroid/view/View;

    .line 84
    .line 85
    invoke-static {v6, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v5, v6}, Landroidx/fragment/app/F$c$b$a;->a(Landroid/view/View;)Landroidx/fragment/app/F$c$b;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    sget-object v6, Landroidx/fragment/app/F$c$b;->s:Landroidx/fragment/app/F$c$b;

    .line 93
    .line 94
    if-eq v5, v6, :cond_2

    .line 95
    .line 96
    invoke-virtual {v4}, Landroidx/fragment/app/F$c;->g()Landroidx/fragment/app/F$c$b;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    if-ne v4, v6, :cond_2

    .line 101
    .line 102
    move-object v2, v1

    .line 103
    :cond_3
    move-object v9, v2

    .line 104
    check-cast v9, Landroidx/fragment/app/F$c;

    .line 105
    .line 106
    const/4 v0, 0x2

    .line 107
    invoke-static {v0}, Landroidx/fragment/app/q;->H0(I)Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    const-string v2, " to "

    .line 112
    .line 113
    const-string v3, "FragmentManager"

    .line 114
    .line 115
    if-eqz v1, :cond_4

    .line 116
    .line 117
    new-instance v1, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    const-string v4, "Executing operations from "

    .line 123
    .line 124
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-static {v3, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 141
    .line 142
    .line 143
    :cond_4
    new-instance v1, Ljava/util/ArrayList;

    .line 144
    .line 145
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 146
    .line 147
    .line 148
    new-instance v5, Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 151
    .line 152
    .line 153
    invoke-static {p1}, LNa/u;->W0(Ljava/util/Collection;)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    invoke-direct {p0, p1}, Landroidx/fragment/app/f;->Q(Ljava/util/List;)V

    .line 158
    .line 159
    .line 160
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    if-eqz v4, :cond_7

    .line 169
    .line 170
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    check-cast v4, Landroidx/fragment/app/F$c;

    .line 175
    .line 176
    new-instance v7, Lb1/d;

    .line 177
    .line 178
    invoke-direct {v7}, Lb1/d;-><init>()V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v4, v7}, Landroidx/fragment/app/F$c;->l(Lb1/d;)V

    .line 182
    .line 183
    .line 184
    new-instance v10, Landroidx/fragment/app/f$a;

    .line 185
    .line 186
    invoke-direct {v10, v4, v7, p2}, Landroidx/fragment/app/f$a;-><init>(Landroidx/fragment/app/F$c;Lb1/d;Z)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v1, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    new-instance v7, Lb1/d;

    .line 193
    .line 194
    invoke-direct {v7}, Lb1/d;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v4, v7}, Landroidx/fragment/app/F$c;->l(Lb1/d;)V

    .line 198
    .line 199
    .line 200
    new-instance v10, Landroidx/fragment/app/f$c;

    .line 201
    .line 202
    const/4 v11, 0x0

    .line 203
    const/4 v12, 0x1

    .line 204
    if-eqz p2, :cond_5

    .line 205
    .line 206
    if-ne v4, v8, :cond_6

    .line 207
    .line 208
    :goto_2
    move v11, v12

    .line 209
    goto :goto_3

    .line 210
    :cond_5
    if-ne v4, v9, :cond_6

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_6
    :goto_3
    invoke-direct {v10, v4, v7, p2, v11}, Landroidx/fragment/app/f$c;-><init>(Landroidx/fragment/app/F$c;Lb1/d;ZZ)V

    .line 214
    .line 215
    .line 216
    invoke-interface {v5, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    new-instance v7, Lu1/a;

    .line 220
    .line 221
    invoke-direct {v7, v6, v4, p0}, Lu1/a;-><init>(Ljava/util/List;Landroidx/fragment/app/F$c;Landroidx/fragment/app/f;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v4, v7}, Landroidx/fragment/app/F$c;->c(Ljava/lang/Runnable;)V

    .line 225
    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_7
    move-object v4, p0

    .line 229
    move v7, p2

    .line 230
    invoke-direct/range {v4 .. v9}, Landroidx/fragment/app/f;->L(Ljava/util/List;Ljava/util/List;ZLandroidx/fragment/app/F$c;Landroidx/fragment/app/F$c;)Ljava/util/Map;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 235
    .line 236
    invoke-interface {p1, p2}, Ljava/util/Map;->containsValue(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result p2

    .line 240
    invoke-direct {p0, v1, v6, p2, p1}, Landroidx/fragment/app/f;->I(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V

    .line 241
    .line 242
    .line 243
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 248
    .line 249
    .line 250
    move-result p2

    .line 251
    if-eqz p2, :cond_8

    .line 252
    .line 253
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object p2

    .line 257
    check-cast p2, Landroidx/fragment/app/F$c;

    .line 258
    .line 259
    invoke-direct {p0, p2}, Landroidx/fragment/app/f;->D(Landroidx/fragment/app/F$c;)V

    .line 260
    .line 261
    .line 262
    goto :goto_4

    .line 263
    :cond_8
    invoke-interface {v6}, Ljava/util/List;->clear()V

    .line 264
    .line 265
    .line 266
    invoke-static {v0}, Landroidx/fragment/app/q;->H0(I)Z

    .line 267
    .line 268
    .line 269
    move-result p1

    .line 270
    if-eqz p1, :cond_9

    .line 271
    .line 272
    new-instance p1, Ljava/lang/StringBuilder;

    .line 273
    .line 274
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 275
    .line 276
    .line 277
    const-string p2, "Completed executing operations from "

    .line 278
    .line 279
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {p1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    invoke-static {v3, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 296
    .line 297
    .line 298
    :cond_9
    return-void
.end method
