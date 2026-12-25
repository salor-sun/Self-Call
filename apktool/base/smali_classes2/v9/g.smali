.class public final Lv9/g;
.super LW9/c;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lv9/g;",
        "LW9/c;",
        "<init>",
        "()V",
        "LW9/e;",
        "d",
        "()LW9/e;",
        "expo-image_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LW9/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic n(Lv9/g;Lexpo/modules/kotlin/types/Either;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lv9/g;->o(Lv9/g;Lexpo/modules/kotlin/types/Either;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final o(Lv9/g;Lexpo/modules/kotlin/types/Either;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    instance-of v2, v1, Lv9/g$v;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lv9/g$v;

    .line 11
    .line 12
    iget v3, v2, Lv9/g$v;->v:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lv9/g$v;->v:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lv9/g$v;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Lv9/g$v;-><init>(LQa/e;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lv9/g$v;->u:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    iget v4, v2, Lv9/g$v;->v:I

    .line 36
    .line 37
    const/4 v5, 0x2

    .line 38
    const/4 v6, 0x1

    .line 39
    const/4 v7, 0x0

    .line 40
    if-eqz v4, :cond_3

    .line 41
    .line 42
    if-eq v4, v6, :cond_2

    .line 43
    .line 44
    if-ne v4, v5, :cond_1

    .line 45
    .line 46
    invoke-static {v1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0

    .line 58
    :cond_2
    iget-object v0, v2, Lv9/g$v;->t:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 61
    .line 62
    invoke-static {v1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    invoke-static {v1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const-class v1, Lexpo/modules/image/Image;

    .line 70
    .line 71
    invoke-static {v1}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v0, v4}, Lexpo/modules/kotlin/types/Either;->f(Lib/d;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-eqz v4, :cond_4

    .line 80
    .line 81
    invoke-static {v1}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Lexpo/modules/kotlin/types/Either;->c(Lib/d;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lexpo/modules/image/Image;

    .line 90
    .line 91
    move-object v1, v0

    .line 92
    move-object/from16 v0, p2

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    new-instance v1, Lv9/p;

    .line 96
    .line 97
    invoke-virtual/range {p0 .. p0}, LW9/c;->a()LL9/c;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    new-instance v8, Lexpo/modules/image/records/SourceMap;

    .line 102
    .line 103
    const-class v9, Ljava/net/URL;

    .line 104
    .line 105
    invoke-static {v9}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    invoke-virtual {v0, v9}, Lexpo/modules/kotlin/types/Either;->b(Lib/d;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Ljava/net/URL;

    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    const/16 v16, 0x3e

    .line 120
    .line 121
    const/16 v17, 0x0

    .line 122
    .line 123
    const/4 v10, 0x0

    .line 124
    const/4 v11, 0x0

    .line 125
    const-wide/16 v12, 0x0

    .line 126
    .line 127
    const/4 v14, 0x0

    .line 128
    const/4 v15, 0x0

    .line 129
    invoke-direct/range {v8 .. v17}, Lexpo/modules/image/records/SourceMap;-><init>(Ljava/lang/String;IIDLjava/util/Map;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 130
    .line 131
    .line 132
    new-instance v0, Lexpo/modules/image/records/ImageLoadOptions;

    .line 133
    .line 134
    const/4 v9, 0x3

    .line 135
    invoke-direct {v0, v10, v10, v9, v7}, Lexpo/modules/image/records/ImageLoadOptions;-><init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 136
    .line 137
    .line 138
    invoke-direct {v1, v4, v8, v0}, Lv9/p;-><init>(LL9/c;Lexpo/modules/image/records/SourceMap;Lexpo/modules/image/records/ImageLoadOptions;)V

    .line 139
    .line 140
    .line 141
    move-object/from16 v0, p2

    .line 142
    .line 143
    iput-object v0, v2, Lv9/g$v;->t:Ljava/lang/Object;

    .line 144
    .line 145
    iput v6, v2, Lv9/g$v;->v:I

    .line 146
    .line 147
    invoke-virtual {v1, v2}, Lv9/p;->b(LQa/e;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    if-ne v1, v3, :cond_5

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_5
    :goto_1
    check-cast v1, Lexpo/modules/image/Image;

    .line 155
    .line 156
    :goto_2
    invoke-static {}, Lxc/c0;->a()Lxc/J;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    new-instance v6, Lv9/g$w;

    .line 161
    .line 162
    invoke-direct {v6, v0, v1, v7}, Lv9/g$w;-><init>(Lkotlin/jvm/functions/Function1;Lexpo/modules/image/Image;LQa/e;)V

    .line 163
    .line 164
    .line 165
    iput-object v7, v2, Lv9/g$v;->t:Ljava/lang/Object;

    .line 166
    .line 167
    iput v5, v2, Lv9/g$v;->v:I

    .line 168
    .line 169
    invoke-static {v4, v6, v2}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    if-ne v0, v3, :cond_6

    .line 174
    .line 175
    :goto_3
    return-object v3

    .line 176
    :cond_6
    return-object v0
.end method


# virtual methods
.method public d()LW9/e;
    .locals 34

    move-object/from16 v1, p0

    .line 1
    const-class v0, Lexpo/modules/image/records/SourceMap;

    const-class v2, Ljava/util/Map;

    const-class v3, Ljava/lang/Object;

    const-class v4, Ljava/lang/Float;

    const-class v5, Lexpo/modules/image/Image;

    const-class v6, Lexpo/modules/image/enums/ContentFit;

    const-class v7, Lexpo/modules/kotlin/types/Either;

    const-class v8, Lexpo/modules/image/records/CachePolicy;

    const-class v9, Ljava/util/List;

    const-class v10, LMa/D;

    const-string v11, "get"

    const-class v12, Ljava/lang/Integer;

    const-class v13, Lexpo/modules/image/ExpoImageViewWrapper;

    const-class v14, Ljava/lang/Boolean;

    .line 2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v15

    move-object/from16 v16, v2

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v15, ".ModuleDefinition"

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 3
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v17, v3

    const-string v3, "["

    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "ExpoModulesCore"

    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "] "

    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 4
    invoke-static {v2}, Lb3/a;->c(Ljava/lang/String;)V

    .line 5
    :try_start_0
    new-instance v2, LW9/d;

    invoke-direct {v2, v1}, LW9/d;-><init>(LW9/c;)V

    .line 6
    const-string v3, "ExpoImage"

    invoke-virtual {v2, v3}, LW9/a;->u(Ljava/lang/String;)V

    .line 7
    invoke-virtual {v2}, LW9/a;->y()Ljava/util/Map;

    move-result-object v3

    sget-object v15, LS9/f;->q:LS9/f;

    move-object/from16 v18, v4

    new-instance v4, LS9/a;

    move-object/from16 v19, v5

    new-instance v5, Lv9/g$P;

    invoke-direct {v5, v1}, Lv9/g$P;-><init>(Lv9/g;)V

    invoke-direct {v4, v15, v5}, LS9/a;-><init>(LS9/f;Lab/a;)V

    invoke-interface {v3, v15, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    invoke-virtual {v2}, LW9/a;->y()Ljava/util/Map;

    move-result-object v3

    sget-object v4, LS9/f;->r:LS9/f;

    new-instance v5, LS9/a;

    new-instance v15, Lv9/g$Q;

    invoke-direct {v15, v1}, Lv9/g$Q;-><init>(Lv9/g;)V

    invoke-direct {v5, v4, v15}, LS9/a;-><init>(LS9/f;Lab/a;)V

    invoke-interface {v3, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    const-string v3, "prefetch"

    .line 10
    new-instance v4, LU9/f;

    invoke-virtual {v2}, LX9/g;->p()Lca/a0;

    move-result-object v5

    .line 11
    sget-object v15, Lca/d;->a:Lca/d;

    move-object/from16 v20, v6

    .line 12
    new-instance v6, Lkotlin/Pair;

    move-object/from16 v21, v7

    invoke-static {v9}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v7

    move-object/from16 v22, v8

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    invoke-virtual {v15}, Lca/d;->a()Ljava/util/Map;

    move-result-object v7

    invoke-interface {v7, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lca/b;

    if-nez v6, :cond_0

    .line 14
    sget-object v6, Lv9/g$B;->q:Lv9/g$B;

    .line 15
    new-instance v7, Lca/b;

    move-object/from16 v23, v9

    .line 16
    new-instance v9, Lca/P;

    move-object/from16 v24, v12

    invoke-static/range {v23 .. v23}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    move-object/from16 v25, v13

    const/4 v13, 0x0

    invoke-direct {v9, v12, v13, v6}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 17
    invoke-direct {v7, v9, v5}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v6, v7

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :cond_0
    move-object/from16 v23, v9

    move-object/from16 v24, v12

    move-object/from16 v25, v13

    .line 18
    :goto_0
    new-instance v7, Lkotlin/Pair;

    invoke-static/range {v22 .. v22}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    invoke-direct {v7, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    invoke-virtual {v15}, Lca/d;->a()Ljava/util/Map;

    move-result-object v9

    invoke-interface {v9, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lca/b;

    if-nez v7, :cond_1

    .line 20
    sget-object v7, Lv9/g$C;->q:Lv9/g$C;

    .line 21
    new-instance v9, Lca/b;

    .line 22
    new-instance v12, Lca/P;

    invoke-static/range {v22 .. v22}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v13

    move-object/from16 v26, v15

    const/4 v15, 0x0

    invoke-direct {v12, v13, v15, v7}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 23
    invoke-direct {v9, v12, v5}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v7, v9

    goto :goto_1

    :cond_1
    move-object/from16 v26, v15

    .line 24
    :goto_1
    new-instance v9, Lkotlin/Pair;

    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v9, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v12

    invoke-interface {v12, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lca/b;

    if-nez v9, :cond_2

    .line 26
    sget-object v9, Lv9/g$D;->q:Lv9/g$D;

    .line 27
    new-instance v15, Lca/b;

    .line 28
    new-instance v12, Lca/P;

    move-object/from16 v27, v10

    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v10

    move-object/from16 v16, v14

    const/4 v14, 0x1

    invoke-direct {v12, v10, v14, v9}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 29
    invoke-direct {v15, v12, v5}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v9, v15

    goto :goto_2

    :cond_2
    move-object/from16 v27, v10

    move-object/from16 v16, v14

    .line 30
    :goto_2
    filled-new-array {v6, v7, v9}, [Lca/b;

    move-result-object v5

    .line 31
    new-instance v6, Lv9/g$E;

    invoke-direct {v6, v1}, Lv9/g$E;-><init>(Lv9/g;)V

    .line 32
    invoke-direct {v4, v3, v5, v6}, LU9/f;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function2;)V

    .line 33
    invoke-virtual {v2}, LX9/g;->n()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    const-string v3, "loadAsync"

    invoke-virtual {v2, v3}, LX9/g;->c(Ljava/lang/String;)LU9/b;

    move-result-object v3

    .line 35
    new-instance v4, LU9/p;

    invoke-virtual {v3}, LU9/b;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3}, LU9/b;->b()Lca/a0;

    move-result-object v6

    .line 36
    new-instance v7, Lkotlin/Pair;

    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    invoke-direct {v7, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v9

    invoke-interface {v9, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lca/b;

    if-nez v7, :cond_3

    .line 38
    sget-object v7, Lv9/g$H;->q:Lv9/g$H;

    .line 39
    new-instance v9, Lca/b;

    .line 40
    new-instance v10, Lca/P;

    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v0

    const/4 v15, 0x0

    invoke-direct {v10, v0, v15, v7}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 41
    invoke-direct {v9, v10, v6}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v7, v9

    .line 42
    :cond_3
    new-instance v0, Lkotlin/Pair;

    const-class v9, Lexpo/modules/image/records/ImageLoadOptions;

    invoke-static {v9}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    invoke-direct {v0, v9, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v9

    invoke-interface {v9, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lca/b;

    if-nez v0, :cond_4

    .line 44
    sget-object v0, Lv9/g$I;->q:Lv9/g$I;

    .line 45
    new-instance v9, Lca/b;

    .line 46
    new-instance v10, Lca/P;

    const-class v12, Lexpo/modules/image/records/ImageLoadOptions;

    invoke-static {v12}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    const/4 v14, 0x1

    invoke-direct {v10, v12, v14, v0}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 47
    invoke-direct {v9, v10, v6}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v0, v9

    .line 48
    :cond_4
    filled-new-array {v7, v0}, [Lca/b;

    move-result-object v0

    .line 49
    new-instance v6, Lv9/g$J;

    const/4 v7, 0x0

    invoke-direct {v6, v7, v1}, Lv9/g$J;-><init>(LQa/e;Lv9/g;)V

    .line 50
    invoke-direct {v4, v5, v0, v6}, LU9/p;-><init>(Ljava/lang/String;[Lca/b;Lab/o;)V

    .line 51
    invoke-virtual {v3, v4}, LU9/b;->d(LU9/g;)V

    .line 52
    const-string v0, "generateBlurhashAsync"

    invoke-virtual {v2, v0}, LX9/g;->c(Ljava/lang/String;)LU9/b;

    move-result-object v0

    .line 53
    new-instance v3, LU9/p;

    invoke-virtual {v0}, LU9/b;->c()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, LU9/b;->b()Lca/a0;

    move-result-object v5

    .line 54
    new-instance v6, Lkotlin/Pair;

    invoke-static/range {v21 .. v21}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    invoke-direct {v6, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v9

    invoke-interface {v9, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lca/b;

    if-nez v6, :cond_5

    .line 56
    sget-object v6, Lv9/g$K;->q:Lv9/g$K;

    .line 57
    new-instance v9, Lca/b;

    .line 58
    new-instance v10, Lca/P;

    invoke-static/range {v21 .. v21}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    const/4 v15, 0x0

    invoke-direct {v10, v12, v15, v6}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 59
    invoke-direct {v9, v10, v5}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v6, v9

    .line 60
    :cond_5
    new-instance v9, Lkotlin/Pair;

    const-class v10, Lkotlin/Pair;

    invoke-static {v10}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v10

    invoke-direct {v9, v10, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 61
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v10

    invoke-interface {v10, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lca/b;

    if-nez v9, :cond_6

    .line 62
    sget-object v9, Lv9/g$L;->q:Lv9/g$L;

    .line 63
    new-instance v10, Lca/b;

    .line 64
    new-instance v12, Lca/P;

    const-class v14, Lkotlin/Pair;

    invoke-static {v14}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v14

    const/4 v15, 0x0

    invoke-direct {v12, v14, v15, v9}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 65
    invoke-direct {v10, v12, v5}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v9, v10

    .line 66
    :cond_6
    filled-new-array {v6, v9}, [Lca/b;

    move-result-object v5

    .line 67
    new-instance v6, Lv9/g$M;

    invoke-direct {v6, v7, v1}, Lv9/g$M;-><init>(LQa/e;Lv9/g;)V

    .line 68
    invoke-direct {v3, v4, v5, v6}, LU9/p;-><init>(Ljava/lang/String;[Lca/b;Lab/o;)V

    .line 69
    invoke-virtual {v0, v3}, LU9/b;->d(LU9/g;)V

    .line 70
    const-string v0, "generateThumbhashAsync"

    invoke-virtual {v2, v0}, LX9/g;->c(Ljava/lang/String;)LU9/b;

    move-result-object v0

    .line 71
    new-instance v3, LU9/p;

    invoke-virtual {v0}, LU9/b;->c()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, LU9/b;->b()Lca/a0;

    move-result-object v5

    .line 72
    new-instance v6, Lkotlin/Pair;

    invoke-static/range {v21 .. v21}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    invoke-direct {v6, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 73
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v9

    invoke-interface {v9, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lca/b;

    if-nez v6, :cond_7

    .line 74
    sget-object v6, Lv9/g$N;->q:Lv9/g$N;

    .line 75
    new-instance v9, Lca/b;

    .line 76
    new-instance v10, Lca/P;

    invoke-static/range {v21 .. v21}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    const/4 v15, 0x0

    invoke-direct {v10, v12, v15, v6}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 77
    invoke-direct {v9, v10, v5}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v6, v9

    .line 78
    :cond_7
    filled-new-array {v6}, [Lca/b;

    move-result-object v5

    .line 79
    new-instance v6, Lv9/g$O;

    invoke-direct {v6, v7, v1}, Lv9/g$O;-><init>(LQa/e;Lv9/g;)V

    .line 80
    invoke-direct {v3, v4, v5, v6}, LU9/p;-><init>(Ljava/lang/String;[Lca/b;Lab/o;)V

    .line 81
    invoke-virtual {v0, v3}, LU9/b;->d(LU9/g;)V

    .line 82
    invoke-static/range {v19 .. v19}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v31

    .line 83
    new-instance v28, LP9/c;

    .line 84
    invoke-virtual {v2}, LW9/a;->z()LW9/c;

    move-result-object v0

    if-eqz v0, :cond_44

    invoke-virtual {v0}, LW9/c;->a()LL9/c;

    move-result-object v29

    .line 85
    invoke-static/range {v31 .. v31}, LZa/a;->b(Lib/d;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v3, "getSimpleName(...)"

    invoke-static {v0, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    new-instance v3, Lkotlin/Pair;

    invoke-static/range {v19 .. v19}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v4

    invoke-direct {v3, v4, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lca/b;

    if-nez v3, :cond_8

    .line 88
    sget-object v3, Lv9/g$G;->q:Lv9/g$G;

    .line 89
    new-instance v4, Lca/b;

    .line 90
    new-instance v5, Lca/P;

    invoke-static/range {v19 .. v19}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    const/4 v15, 0x0

    invoke-direct {v5, v6, v15, v3}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 91
    invoke-direct {v4, v5, v7}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object/from16 v32, v4

    goto :goto_3

    :cond_8
    move-object/from16 v32, v3

    .line 92
    :goto_3
    invoke-virtual {v2}, LX9/g;->p()Lca/a0;

    move-result-object v33

    move-object/from16 v30, v0

    .line 93
    invoke-direct/range {v28 .. v33}, LP9/c;-><init>(LL9/c;Ljava/lang/String;Lib/d;Lca/b;Lca/a0;)V

    .line 94
    const-string v0, "width"

    .line 95
    new-instance v3, LX9/n;

    invoke-virtual/range {v28 .. v28}, LP9/c;->z()Lca/b;

    move-result-object v4

    invoke-virtual {v4}, Lca/b;->g()Lib/n;

    move-result-object v4

    invoke-direct {v3, v4, v0}, LX9/n;-><init>(Lib/n;Ljava/lang/String;)V

    .line 96
    new-instance v4, LU9/r;

    new-instance v5, Lca/b;

    invoke-virtual {v3}, LX9/n;->d()Lib/n;

    move-result-object v6

    const/4 v9, 0x2

    invoke-direct {v5, v6, v7, v9, v7}, Lca/b;-><init>(Lib/n;Lca/a0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    filled-new-array {v5}, [Lca/b;

    move-result-object v5

    .line 97
    sget-object v6, Lca/Y;->a:Lca/Y;

    .line 98
    invoke-virtual {v6}, Lca/Y;->a()Ljava/util/Map;

    move-result-object v10

    invoke-static/range {v24 .. v24}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    invoke-interface {v10, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lca/X;

    if-nez v10, :cond_9

    new-instance v10, Lca/X;

    invoke-static/range {v24 .. v24}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    invoke-direct {v10, v12}, Lca/X;-><init>(Lib/d;)V

    .line 99
    invoke-virtual {v6}, Lca/Y;->a()Ljava/util/Map;

    move-result-object v12

    invoke-static/range {v24 .. v24}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v14

    invoke-interface {v12, v14, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    :cond_9
    new-instance v12, Lv9/g$S;

    invoke-direct {v12}, Lv9/g$S;-><init>()V

    .line 101
    invoke-direct {v4, v11, v5, v10, v12}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 102
    invoke-virtual {v3}, LX9/n;->d()Lib/n;

    move-result-object v5

    invoke-virtual {v4, v5}, LU9/a;->l(Lib/n;)V

    const/4 v14, 0x1

    .line 103
    invoke-virtual {v4, v14}, LU9/a;->k(Z)V

    .line 104
    invoke-virtual {v3, v4}, LX9/m;->b(LU9/r;)V

    .line 105
    invoke-virtual/range {v28 .. v28}, LX9/g;->r()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    const-string v0, "height"

    .line 107
    new-instance v3, LX9/n;

    invoke-virtual/range {v28 .. v28}, LP9/c;->z()Lca/b;

    move-result-object v4

    invoke-virtual {v4}, Lca/b;->g()Lib/n;

    move-result-object v4

    invoke-direct {v3, v4, v0}, LX9/n;-><init>(Lib/n;Ljava/lang/String;)V

    .line 108
    new-instance v4, LU9/r;

    new-instance v5, Lca/b;

    invoke-virtual {v3}, LX9/n;->d()Lib/n;

    move-result-object v10

    invoke-direct {v5, v10, v7, v9, v7}, Lca/b;-><init>(Lib/n;Lca/a0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    filled-new-array {v5}, [Lca/b;

    move-result-object v5

    .line 109
    invoke-virtual {v6}, Lca/Y;->a()Ljava/util/Map;

    move-result-object v10

    invoke-static/range {v24 .. v24}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    invoke-interface {v10, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lca/X;

    if-nez v10, :cond_a

    new-instance v10, Lca/X;

    invoke-static/range {v24 .. v24}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    invoke-direct {v10, v12}, Lca/X;-><init>(Lib/d;)V

    .line 110
    invoke-virtual {v6}, Lca/Y;->a()Ljava/util/Map;

    move-result-object v12

    invoke-static/range {v24 .. v24}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v14

    invoke-interface {v12, v14, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    :cond_a
    new-instance v12, Lv9/g$T;

    invoke-direct {v12}, Lv9/g$T;-><init>()V

    .line 112
    invoke-direct {v4, v11, v5, v10, v12}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 113
    invoke-virtual {v3}, LX9/n;->d()Lib/n;

    move-result-object v5

    invoke-virtual {v4, v5}, LU9/a;->l(Lib/n;)V

    const/4 v14, 0x1

    .line 114
    invoke-virtual {v4, v14}, LU9/a;->k(Z)V

    .line 115
    invoke-virtual {v3, v4}, LX9/m;->b(LU9/r;)V

    .line 116
    invoke-virtual/range {v28 .. v28}, LX9/g;->r()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    const-string v0, "scale"

    .line 118
    new-instance v3, LX9/n;

    invoke-virtual/range {v28 .. v28}, LP9/c;->z()Lca/b;

    move-result-object v4

    invoke-virtual {v4}, Lca/b;->g()Lib/n;

    move-result-object v4

    invoke-direct {v3, v4, v0}, LX9/n;-><init>(Lib/n;Ljava/lang/String;)V

    .line 119
    new-instance v4, LU9/r;

    new-instance v5, Lca/b;

    invoke-virtual {v3}, LX9/n;->d()Lib/n;

    move-result-object v10

    invoke-direct {v5, v10, v7, v9, v7}, Lca/b;-><init>(Lib/n;Lca/a0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    filled-new-array {v5}, [Lca/b;

    move-result-object v5

    .line 120
    invoke-virtual {v6}, Lca/Y;->a()Ljava/util/Map;

    move-result-object v10

    invoke-static/range {v18 .. v18}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    invoke-interface {v10, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lca/X;

    if-nez v10, :cond_b

    new-instance v10, Lca/X;

    invoke-static/range {v18 .. v18}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    invoke-direct {v10, v12}, Lca/X;-><init>(Lib/d;)V

    .line 121
    invoke-virtual {v6}, Lca/Y;->a()Ljava/util/Map;

    move-result-object v12

    invoke-static/range {v18 .. v18}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v14

    invoke-interface {v12, v14, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    :cond_b
    new-instance v12, Lv9/g$U;

    invoke-direct {v12, v1}, Lv9/g$U;-><init>(Lv9/g;)V

    .line 123
    invoke-direct {v4, v11, v5, v10, v12}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 124
    invoke-virtual {v3}, LX9/n;->d()Lib/n;

    move-result-object v5

    invoke-virtual {v4, v5}, LU9/a;->l(Lib/n;)V

    const/4 v14, 0x1

    .line 125
    invoke-virtual {v4, v14}, LU9/a;->k(Z)V

    .line 126
    invoke-virtual {v3, v4}, LX9/m;->b(LU9/r;)V

    .line 127
    invoke-virtual/range {v28 .. v28}, LX9/g;->r()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    const-string v0, "isAnimated"

    .line 129
    new-instance v3, LX9/n;

    invoke-virtual/range {v28 .. v28}, LP9/c;->z()Lca/b;

    move-result-object v4

    invoke-virtual {v4}, Lca/b;->g()Lib/n;

    move-result-object v4

    invoke-direct {v3, v4, v0}, LX9/n;-><init>(Lib/n;Ljava/lang/String;)V

    .line 130
    new-instance v4, LU9/r;

    new-instance v5, Lca/b;

    invoke-virtual {v3}, LX9/n;->d()Lib/n;

    move-result-object v10

    invoke-direct {v5, v10, v7, v9, v7}, Lca/b;-><init>(Lib/n;Lca/a0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    filled-new-array {v5}, [Lca/b;

    move-result-object v5

    .line 131
    invoke-virtual {v6}, Lca/Y;->a()Ljava/util/Map;

    move-result-object v9

    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v10

    invoke-interface {v9, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lca/X;

    if-nez v9, :cond_c

    new-instance v9, Lca/X;

    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v10

    invoke-direct {v9, v10}, Lca/X;-><init>(Lib/d;)V

    .line 132
    invoke-virtual {v6}, Lca/Y;->a()Ljava/util/Map;

    move-result-object v10

    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v12

    invoke-interface {v10, v12, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    :cond_c
    new-instance v10, Lv9/g$V;

    invoke-direct {v10}, Lv9/g$V;-><init>()V

    .line 134
    invoke-direct {v4, v11, v5, v9, v10}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 135
    invoke-virtual {v3}, LX9/n;->d()Lib/n;

    move-result-object v5

    invoke-virtual {v4, v5}, LU9/a;->l(Lib/n;)V

    const/4 v14, 0x1

    .line 136
    invoke-virtual {v4, v14}, LU9/a;->k(Z)V

    .line 137
    invoke-virtual {v3, v4}, LX9/m;->b(LU9/r;)V

    .line 138
    invoke-virtual/range {v28 .. v28}, LX9/g;->r()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    const-string v0, "mediaType"

    .line 140
    new-instance v3, LX9/m;

    invoke-direct {v3, v0}, LX9/m;-><init>(Ljava/lang/String;)V

    .line 141
    new-instance v4, LU9/r;

    const/4 v15, 0x0

    new-array v5, v15, [Lca/b;

    .line 142
    invoke-virtual {v6}, Lca/Y;->a()Ljava/util/Map;

    move-result-object v9

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v10

    invoke-interface {v9, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lca/X;

    if-nez v9, :cond_d

    new-instance v9, Lca/X;

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v10

    invoke-direct {v9, v10}, Lca/X;-><init>(Lib/d;)V

    .line 143
    invoke-virtual {v6}, Lca/Y;->a()Ljava/util/Map;

    move-result-object v6

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v10

    invoke-interface {v6, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    :cond_d
    new-instance v6, Lv9/g$W;

    invoke-direct {v6}, Lv9/g$W;-><init>()V

    invoke-direct {v4, v11, v5, v9, v6}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v3, v4}, LX9/m;->b(LU9/r;)V

    .line 145
    invoke-virtual/range {v28 .. v28}, LX9/g;->r()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    invoke-virtual {v2}, LW9/a;->x()Ljava/util/List;

    move-result-object v0

    invoke-virtual/range {v28 .. v28}, LP9/c;->w()LP9/d;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 147
    const-string v0, "clearMemoryCache"

    const/4 v15, 0x0

    .line 148
    new-array v3, v15, [Lca/b;

    new-instance v4, Lv9/g$F;

    invoke-direct {v4, v1}, Lv9/g$F;-><init>(Lv9/g;)V

    .line 149
    new-instance v5, LU9/s;

    invoke-direct {v5, v0, v3, v4}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 150
    invoke-virtual {v2}, LX9/g;->n()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    sget-object v0, LU9/m;->q:LU9/m;

    invoke-virtual {v5, v0}, LU9/g;->n(LU9/m;)LU9/g;

    .line 152
    const-string v0, "clearDiskCache"

    const/4 v15, 0x0

    .line 153
    new-array v3, v15, [Lca/b;

    new-instance v4, Lv9/g$x;

    invoke-direct {v4, v1}, Lv9/g$x;-><init>(Lv9/g;)V

    .line 154
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    move-object/from16 v6, v16

    invoke-static {v6, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v10, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v11, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    sget-object v12, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const-class v14, Ljava/lang/String;

    if-eqz v9, :cond_e

    .line 155
    :try_start_1
    new-instance v9, LU9/l;

    invoke-direct {v9, v0, v3, v4}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_4

    .line 156
    :cond_e
    invoke-static {v6, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_f

    .line 157
    new-instance v9, LU9/h;

    invoke-direct {v9, v0, v3, v4}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_4

    .line 158
    :cond_f
    invoke-static {v6, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_10

    .line 159
    new-instance v9, LU9/i;

    invoke-direct {v9, v0, v3, v4}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_4

    .line 160
    :cond_10
    invoke-static {v6, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_11

    .line 161
    new-instance v9, LU9/j;

    invoke-direct {v9, v0, v3, v4}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_4

    .line 162
    :cond_11
    invoke-static {v6, v14}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_12

    .line 163
    new-instance v9, LU9/n;

    invoke-direct {v9, v0, v3, v4}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_4

    .line 164
    :cond_12
    new-instance v9, LU9/s;

    invoke-direct {v9, v0, v3, v4}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 165
    :goto_4
    invoke-virtual {v2}, LX9/g;->n()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3, v0, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    const-string v0, "getCachePathAsync"

    .line 167
    const-class v3, LL9/s;

    invoke-static {v14, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_13

    .line 168
    new-instance v3, LU9/f;

    const/4 v15, 0x0

    new-array v4, v15, [Lca/b;

    .line 169
    new-instance v9, Lv9/g$y;

    invoke-direct {v9, v1}, Lv9/g$y;-><init>(Lv9/g;)V

    .line 170
    invoke-direct {v3, v0, v4, v9}, LU9/f;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v17, v6

    goto :goto_6

    .line 171
    :cond_13
    invoke-virtual {v2}, LX9/g;->p()Lca/a0;

    move-result-object v3

    .line 172
    new-instance v4, Lkotlin/Pair;

    invoke-static {v14}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    invoke-direct {v4, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 173
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v9

    invoke-interface {v9, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_14

    .line 174
    sget-object v4, Lv9/g$z;->q:Lv9/g$z;

    .line 175
    new-instance v9, Lca/b;

    .line 176
    new-instance v15, Lca/P;

    invoke-static {v14}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v7

    move-object/from16 v17, v6

    const/4 v6, 0x0

    invoke-direct {v15, v7, v6, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 177
    invoke-direct {v9, v15, v3}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v9

    goto :goto_5

    :cond_14
    move-object/from16 v17, v6

    .line 178
    :goto_5
    filled-new-array {v4}, [Lca/b;

    move-result-object v3

    .line 179
    new-instance v4, Lv9/g$A;

    invoke-direct {v4, v1}, Lv9/g$A;-><init>(Lv9/g;)V

    .line 180
    new-instance v6, LU9/s;

    invoke-direct {v6, v0, v3, v4}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    move-object v3, v6

    .line 181
    :goto_6
    invoke-virtual {v2}, LX9/g;->n()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v0

    .line 183
    new-instance v3, Lexpo/modules/kotlin/views/p;

    .line 184
    new-instance v28, Lca/P;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v29

    .line 185
    sget-object v31, Lv9/g$R;->q:Lv9/g$R;

    const/16 v32, 0x2

    const/16 v33, 0x0

    const/16 v30, 0x0

    .line 186
    invoke-direct/range {v28 .. v33}, Lca/P;-><init>(Lib/d;ZLab/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v4, v28

    .line 187
    invoke-virtual {v2}, LX9/g;->p()Lca/a0;

    move-result-object v6

    .line 188
    invoke-direct {v3, v0, v4, v6}, Lexpo/modules/kotlin/views/p;-><init>(Lib/d;Lib/n;Lca/a0;)V

    .line 189
    invoke-static {v3}, Lia/b;->g(Lexpo/modules/kotlin/views/p;)V

    .line 190
    const-string v0, "onLoadStart"

    .line 191
    const-string v4, "onProgress"

    .line 192
    const-string v6, "onError"

    .line 193
    const-string v7, "onLoad"

    .line 194
    const-string v9, "onDisplay"

    filled-new-array {v0, v4, v6, v7, v9}, [Ljava/lang/String;

    move-result-object v0

    .line 195
    invoke-virtual {v3, v0}, Lexpo/modules/kotlin/views/p;->b([Ljava/lang/String;)V

    .line 196
    const-string v0, "source"

    new-instance v4, Lv9/g$i;

    invoke-direct {v4, v1}, Lv9/g$i;-><init>(Lv9/g;)V

    .line 197
    invoke-virtual {v3}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v6

    new-instance v7, Lexpo/modules/kotlin/views/c;

    .line 198
    new-instance v9, Lkotlin/Pair;

    const-class v15, Lexpo/modules/kotlin/types/EitherOfThree;

    invoke-static {v15}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v15

    invoke-direct {v9, v15, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 199
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v15

    invoke-interface {v15, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lca/b;

    if-nez v9, :cond_15

    .line 200
    sget-object v9, Lv9/g$r0;->q:Lv9/g$r0;

    .line 201
    new-instance v15, Lca/b;

    .line 202
    new-instance v1, Lca/P;

    const-class v18, Lexpo/modules/kotlin/types/EitherOfThree;

    move-object/from16 v19, v2

    invoke-static/range {v18 .. v18}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v2

    move-object/from16 v18, v3

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v9}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v2, 0x0

    .line 203
    invoke-direct {v15, v1, v2}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v9, v15

    goto :goto_7

    :cond_15
    move-object/from16 v19, v2

    move-object/from16 v18, v3

    .line 204
    :goto_7
    invoke-direct {v7, v0, v9, v4}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v6, v0, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    const-string v0, "contentFit"

    sget-object v1, Lv9/g$j;->q:Lv9/g$j;

    .line 206
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 207
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v20 .. v20}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 208
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_16

    .line 209
    sget-object v4, Lv9/g$s0;->q:Lv9/g$s0;

    .line 210
    new-instance v6, Lca/b;

    .line 211
    new-instance v7, Lca/P;

    invoke-static/range {v20 .. v20}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 212
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 213
    :cond_16
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    const-string v0, "placeholderContentFit"

    sget-object v1, Lv9/g$k;->q:Lv9/g$k;

    .line 215
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 216
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v20 .. v20}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 217
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_17

    .line 218
    sget-object v4, Lv9/g$t0;->q:Lv9/g$t0;

    .line 219
    new-instance v6, Lca/b;

    .line 220
    new-instance v7, Lca/P;

    invoke-static/range {v20 .. v20}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 221
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 222
    :cond_17
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    const-string v0, "contentPosition"

    sget-object v1, Lv9/g$l;->q:Lv9/g$l;

    .line 224
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 225
    new-instance v4, Lkotlin/Pair;

    const-class v6, Lexpo/modules/image/records/ContentPosition;

    invoke-static {v6}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 226
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_18

    .line 227
    sget-object v4, Lv9/g$u0;->q:Lv9/g$u0;

    .line 228
    new-instance v6, Lca/b;

    .line 229
    new-instance v7, Lca/P;

    const-class v9, Lexpo/modules/image/records/ContentPosition;

    invoke-static {v9}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 230
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 231
    :cond_18
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    const-string v0, "blurRadius"

    sget-object v1, Lv9/g$m;->q:Lv9/g$m;

    .line 233
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 234
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v24 .. v24}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 235
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_19

    .line 236
    sget-object v4, Lv9/g$v0;->q:Lv9/g$v0;

    .line 237
    new-instance v6, Lca/b;

    .line 238
    new-instance v7, Lca/P;

    invoke-static/range {v24 .. v24}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 239
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 240
    :cond_19
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 241
    const-string v0, "transition"

    sget-object v1, Lv9/g$n;->q:Lv9/g$n;

    .line 242
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 243
    new-instance v4, Lkotlin/Pair;

    const-class v6, Lexpo/modules/image/records/ImageTransition;

    invoke-static {v6}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 244
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_1a

    .line 245
    sget-object v4, Lv9/g$w0;->q:Lv9/g$w0;

    .line 246
    new-instance v6, Lca/b;

    .line 247
    new-instance v7, Lca/P;

    const-class v9, Lexpo/modules/image/records/ImageTransition;

    invoke-static {v9}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 248
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 249
    :cond_1a
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    const-string v0, "tintColor"

    sget-object v1, Lv9/g$o;->q:Lv9/g$o;

    .line 251
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 252
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v24 .. v24}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 253
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_1b

    .line 254
    sget-object v4, Lv9/g$x0;->q:Lv9/g$x0;

    .line 255
    new-instance v6, Lca/b;

    .line 256
    new-instance v7, Lca/P;

    invoke-static/range {v24 .. v24}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 257
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 258
    :cond_1b
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    const-string v0, "placeholder"

    sget-object v1, Lv9/g$p;->q:Lv9/g$p;

    .line 260
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 261
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v23 .. v23}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 262
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_1c

    .line 263
    sget-object v4, Lv9/g$y0;->q:Lv9/g$y0;

    .line 264
    new-instance v6, Lca/b;

    .line 265
    new-instance v7, Lca/P;

    invoke-static/range {v23 .. v23}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 266
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 267
    :cond_1c
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    const-string v0, "accessible"

    sget-object v1, Lv9/g$q;->q:Lv9/g$q;

    .line 269
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 270
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 271
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_1d

    .line 272
    sget-object v4, Lv9/g$z0;->q:Lv9/g$z0;

    .line 273
    new-instance v6, Lca/b;

    .line 274
    new-instance v7, Lca/P;

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 275
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 276
    :cond_1d
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    const-string v0, "accessibilityLabel"

    sget-object v1, Lv9/g$a;->q:Lv9/g$a;

    .line 278
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 279
    new-instance v4, Lkotlin/Pair;

    invoke-static {v14}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 280
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_1e

    .line 281
    sget-object v4, Lv9/g$j0;->q:Lv9/g$j0;

    .line 282
    new-instance v6, Lca/b;

    .line 283
    new-instance v7, Lca/P;

    invoke-static {v14}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 284
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 285
    :cond_1e
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 286
    const-string v0, "focusable"

    sget-object v1, Lv9/g$b;->q:Lv9/g$b;

    .line 287
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 288
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 289
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_1f

    .line 290
    sget-object v4, Lv9/g$k0;->q:Lv9/g$k0;

    .line 291
    new-instance v6, Lca/b;

    .line 292
    new-instance v7, Lca/P;

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 293
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 294
    :cond_1f
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    const-string v0, "priority"

    sget-object v1, Lv9/g$c;->q:Lv9/g$c;

    .line 296
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 297
    new-instance v4, Lkotlin/Pair;

    const-class v6, Lexpo/modules/image/enums/Priority;

    invoke-static {v6}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 298
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_20

    .line 299
    sget-object v4, Lv9/g$l0;->q:Lv9/g$l0;

    .line 300
    new-instance v6, Lca/b;

    .line 301
    new-instance v7, Lca/P;

    const-class v9, Lexpo/modules/image/enums/Priority;

    invoke-static {v9}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 302
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 303
    :cond_20
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    const-string v0, "cachePolicy"

    sget-object v1, Lv9/g$d;->q:Lv9/g$d;

    .line 305
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 306
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v22 .. v22}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 307
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_21

    .line 308
    sget-object v4, Lv9/g$m0;->q:Lv9/g$m0;

    .line 309
    new-instance v6, Lca/b;

    .line 310
    new-instance v7, Lca/P;

    invoke-static/range {v22 .. v22}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 311
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 312
    :cond_21
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    const-string v0, "recyclingKey"

    sget-object v1, Lv9/g$e;->q:Lv9/g$e;

    .line 314
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 315
    new-instance v4, Lkotlin/Pair;

    invoke-static {v14}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 316
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_22

    .line 317
    sget-object v4, Lv9/g$n0;->q:Lv9/g$n0;

    .line 318
    new-instance v6, Lca/b;

    .line 319
    new-instance v7, Lca/P;

    invoke-static {v14}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 320
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 321
    :cond_22
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    const-string v0, "allowDownscaling"

    sget-object v1, Lv9/g$f;->q:Lv9/g$f;

    .line 323
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 324
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 325
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_23

    .line 326
    sget-object v4, Lv9/g$o0;->q:Lv9/g$o0;

    .line 327
    new-instance v6, Lca/b;

    .line 328
    new-instance v7, Lca/P;

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 329
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 330
    :cond_23
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 331
    const-string v0, "autoplay"

    sget-object v1, Lv9/g$g;->q:Lv9/g$g;

    .line 332
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 333
    new-instance v4, Lkotlin/Pair;

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 334
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_24

    .line 335
    sget-object v4, Lv9/g$p0;->q:Lv9/g$p0;

    .line 336
    new-instance v6, Lca/b;

    .line 337
    new-instance v7, Lca/P;

    invoke-static/range {v17 .. v17}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 338
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 339
    :cond_24
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 340
    const-string v0, "decodeFormat"

    sget-object v1, Lv9/g$h;->q:Lv9/g$h;

    .line 341
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->g()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lexpo/modules/kotlin/views/c;

    .line 342
    new-instance v4, Lkotlin/Pair;

    const-class v6, Lexpo/modules/image/records/DecodeFormat;

    invoke-static {v6}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    invoke-direct {v4, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 343
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lca/b;

    if-nez v4, :cond_25

    .line 344
    sget-object v4, Lv9/g$q0;->q:Lv9/g$q0;

    .line 345
    new-instance v6, Lca/b;

    .line 346
    new-instance v7, Lca/P;

    const-class v9, Lexpo/modules/image/records/DecodeFormat;

    invoke-static {v9}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v7, v9, v15, v4}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 347
    invoke-direct {v6, v7, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v4, v6

    .line 348
    :cond_25
    invoke-direct {v3, v0, v4, v1}, Lexpo/modules/kotlin/views/c;-><init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 349
    const-string v0, "startAnimating"

    .line 350
    new-instance v1, Lkotlin/Pair;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v2

    invoke-direct {v1, v2, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 351
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lca/b;

    if-nez v1, :cond_26

    .line 352
    sget-object v1, Lv9/g$b0;->q:Lv9/g$b0;

    .line 353
    new-instance v2, Lca/b;

    .line 354
    new-instance v3, Lca/P;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v4

    const/4 v15, 0x0

    invoke-direct {v3, v4, v15, v1}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v4, 0x0

    .line 355
    invoke-direct {v2, v3, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v1, v2

    .line 356
    :cond_26
    filled-new-array {v1}, [Lca/b;

    move-result-object v1

    .line 357
    new-instance v2, Lv9/g$c0;

    invoke-direct {v2}, Lv9/g$c0;-><init>()V

    move-object/from16 v3, v27

    .line 358
    invoke-static {v3, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_27

    .line 359
    new-instance v4, LU9/l;

    invoke-direct {v4, v0, v1, v2}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_8

    .line 360
    :cond_27
    invoke-static {v3, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_28

    .line 361
    new-instance v4, LU9/h;

    invoke-direct {v4, v0, v1, v2}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_8

    .line 362
    :cond_28
    invoke-static {v3, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_29

    .line 363
    new-instance v4, LU9/i;

    invoke-direct {v4, v0, v1, v2}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_8

    .line 364
    :cond_29
    invoke-static {v3, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2a

    .line 365
    new-instance v4, LU9/j;

    invoke-direct {v4, v0, v1, v2}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_8

    .line 366
    :cond_2a
    invoke-static {v3, v14}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2b

    .line 367
    new-instance v4, LU9/n;

    invoke-direct {v4, v0, v1, v2}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_8

    .line 368
    :cond_2b
    new-instance v4, LU9/s;

    invoke-direct {v4, v0, v1, v2}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 369
    :goto_8
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->f()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 370
    const-string v0, "stopAnimating"

    .line 371
    new-instance v1, Lkotlin/Pair;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v2

    invoke-direct {v1, v2, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 372
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lca/b;

    if-nez v1, :cond_2c

    .line 373
    sget-object v1, Lv9/g$d0;->q:Lv9/g$d0;

    .line 374
    new-instance v2, Lca/b;

    .line 375
    new-instance v4, Lca/P;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    const/4 v15, 0x0

    invoke-direct {v4, v6, v15, v1}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v1, 0x0

    .line 376
    invoke-direct {v2, v4, v1}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v1, v2

    .line 377
    :cond_2c
    filled-new-array {v1}, [Lca/b;

    move-result-object v1

    .line 378
    new-instance v2, Lv9/g$e0;

    invoke-direct {v2}, Lv9/g$e0;-><init>()V

    .line 379
    invoke-static {v3, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2d

    .line 380
    new-instance v4, LU9/l;

    invoke-direct {v4, v0, v1, v2}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_9

    .line 381
    :cond_2d
    invoke-static {v3, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2e

    .line 382
    new-instance v4, LU9/h;

    invoke-direct {v4, v0, v1, v2}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_9

    .line 383
    :cond_2e
    invoke-static {v3, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2f

    .line 384
    new-instance v4, LU9/i;

    invoke-direct {v4, v0, v1, v2}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_9

    .line 385
    :cond_2f
    invoke-static {v3, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_30

    .line 386
    new-instance v4, LU9/j;

    invoke-direct {v4, v0, v1, v2}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_9

    .line 387
    :cond_30
    invoke-static {v3, v14}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_31

    .line 388
    new-instance v4, LU9/n;

    invoke-direct {v4, v0, v1, v2}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_9

    .line 389
    :cond_31
    new-instance v4, LU9/s;

    invoke-direct {v4, v0, v1, v2}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 390
    :goto_9
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->f()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 391
    const-string v0, "lockResourceAsync"

    .line 392
    new-instance v1, Lkotlin/Pair;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v2

    invoke-direct {v1, v2, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 393
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lca/b;

    if-nez v1, :cond_32

    .line 394
    sget-object v1, Lv9/g$f0;->q:Lv9/g$f0;

    .line 395
    new-instance v2, Lca/b;

    .line 396
    new-instance v4, Lca/P;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    const/4 v15, 0x0

    invoke-direct {v4, v6, v15, v1}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v1, 0x0

    .line 397
    invoke-direct {v2, v4, v1}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v1, v2

    .line 398
    :cond_32
    filled-new-array {v1}, [Lca/b;

    move-result-object v1

    .line 399
    new-instance v2, Lv9/g$g0;

    invoke-direct {v2}, Lv9/g$g0;-><init>()V

    .line 400
    invoke-static {v3, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_33

    .line 401
    new-instance v4, LU9/l;

    invoke-direct {v4, v0, v1, v2}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    .line 402
    :cond_33
    invoke-static {v3, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_34

    .line 403
    new-instance v4, LU9/h;

    invoke-direct {v4, v0, v1, v2}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    .line 404
    :cond_34
    invoke-static {v3, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_35

    .line 405
    new-instance v4, LU9/i;

    invoke-direct {v4, v0, v1, v2}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    .line 406
    :cond_35
    invoke-static {v3, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_36

    .line 407
    new-instance v4, LU9/j;

    invoke-direct {v4, v0, v1, v2}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    .line 408
    :cond_36
    invoke-static {v3, v14}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_37

    .line 409
    new-instance v4, LU9/n;

    invoke-direct {v4, v0, v1, v2}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    .line 410
    :cond_37
    new-instance v4, LU9/s;

    invoke-direct {v4, v0, v1, v2}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 411
    :goto_a
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->f()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 412
    const-string v0, "unlockResourceAsync"

    .line 413
    new-instance v1, Lkotlin/Pair;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v2

    invoke-direct {v1, v2, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 414
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lca/b;

    if-nez v1, :cond_38

    .line 415
    sget-object v1, Lv9/g$X;->q:Lv9/g$X;

    .line 416
    new-instance v2, Lca/b;

    .line 417
    new-instance v4, Lca/P;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    const/4 v15, 0x0

    invoke-direct {v4, v6, v15, v1}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v1, 0x0

    .line 418
    invoke-direct {v2, v4, v1}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v1, v2

    .line 419
    :cond_38
    filled-new-array {v1}, [Lca/b;

    move-result-object v1

    .line 420
    new-instance v2, Lv9/g$Y;

    invoke-direct {v2}, Lv9/g$Y;-><init>()V

    .line 421
    invoke-static {v3, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_39

    .line 422
    new-instance v4, LU9/l;

    invoke-direct {v4, v0, v1, v2}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_b

    .line 423
    :cond_39
    invoke-static {v3, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3a

    .line 424
    new-instance v4, LU9/h;

    invoke-direct {v4, v0, v1, v2}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_b

    .line 425
    :cond_3a
    invoke-static {v3, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3b

    .line 426
    new-instance v4, LU9/i;

    invoke-direct {v4, v0, v1, v2}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_b

    .line 427
    :cond_3b
    invoke-static {v3, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3c

    .line 428
    new-instance v4, LU9/j;

    invoke-direct {v4, v0, v1, v2}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_b

    .line 429
    :cond_3c
    invoke-static {v3, v14}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3d

    .line 430
    new-instance v4, LU9/n;

    invoke-direct {v4, v0, v1, v2}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_b

    .line 431
    :cond_3d
    new-instance v4, LU9/s;

    invoke-direct {v4, v0, v1, v2}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 432
    :goto_b
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->f()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 433
    const-string v0, "reloadAsync"

    .line 434
    new-instance v1, Lkotlin/Pair;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v2

    invoke-direct {v1, v2, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 435
    invoke-virtual/range {v26 .. v26}, Lca/d;->a()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lca/b;

    if-nez v1, :cond_3e

    .line 436
    sget-object v1, Lv9/g$Z;->q:Lv9/g$Z;

    .line 437
    new-instance v2, Lca/b;

    .line 438
    new-instance v4, Lca/P;

    invoke-static/range {v25 .. v25}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    move-result-object v6

    const/4 v15, 0x0

    invoke-direct {v4, v6, v15, v1}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    const/4 v1, 0x0

    .line 439
    invoke-direct {v2, v4, v1}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    move-object v1, v2

    .line 440
    :cond_3e
    filled-new-array {v1}, [Lca/b;

    move-result-object v1

    .line 441
    new-instance v2, Lv9/g$a0;

    invoke-direct {v2}, Lv9/g$a0;-><init>()V

    .line 442
    invoke-static {v3, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3f

    .line 443
    new-instance v3, LU9/l;

    invoke-direct {v3, v0, v1, v2}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_c

    .line 444
    :cond_3f
    invoke-static {v3, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_40

    .line 445
    new-instance v3, LU9/h;

    invoke-direct {v3, v0, v1, v2}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_c

    .line 446
    :cond_40
    invoke-static {v3, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_41

    .line 447
    new-instance v3, LU9/i;

    invoke-direct {v3, v0, v1, v2}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_c

    .line 448
    :cond_41
    invoke-static {v3, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_42

    .line 449
    new-instance v3, LU9/j;

    invoke-direct {v3, v0, v1, v2}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_c

    .line 450
    :cond_42
    invoke-static {v3, v14}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_43

    .line 451
    new-instance v3, LU9/n;

    invoke-direct {v3, v0, v1, v2}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    goto :goto_c

    .line 452
    :cond_43
    new-instance v3, LU9/s;

    invoke-direct {v3, v0, v1, v2}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 453
    :goto_c
    invoke-virtual/range {v18 .. v18}, Lexpo/modules/kotlin/views/p;->f()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 454
    new-instance v0, Lv9/g$i0;

    invoke-direct {v0}, Lv9/g$i0;-><init>()V

    move-object/from16 v1, v18

    invoke-virtual {v1, v0}, Lexpo/modules/kotlin/views/p;->j(Lkotlin/jvm/functions/Function1;)V

    .line 455
    new-instance v0, Lv9/g$h0;

    invoke-direct {v0}, Lv9/g$h0;-><init>()V

    invoke-virtual {v1, v0}, Lexpo/modules/kotlin/views/p;->i(Lkotlin/jvm/functions/Function1;)V

    .line 456
    invoke-virtual {v1}, Lexpo/modules/kotlin/views/p;->c()Lexpo/modules/kotlin/views/r;

    move-result-object v0

    move-object/from16 v1, v19

    invoke-virtual {v1, v0}, LW9/a;->A(Lexpo/modules/kotlin/views/r;)V

    .line 457
    invoke-virtual {v1}, LW9/a;->w()LW9/e;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 458
    invoke-static {}, Lb3/a;->f()V

    return-object v0

    .line 459
    :cond_44
    :try_start_2
    const-string v0, "Required value was null."

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 460
    :goto_d
    invoke-static {}, Lb3/a;->f()V

    throw v0
.end method
