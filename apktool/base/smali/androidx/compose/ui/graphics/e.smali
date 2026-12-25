.class public abstract Landroidx/compose/ui/graphics/e;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;
    .locals 1

    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/BlockGraphicsLayerElement;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/ui/graphics/BlockGraphicsLayerElement;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/e;->c(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/e;FFFFFFFFFFJLa0/x0;ZLa0/u0;JJIILa0/a0;)Landroidx/compose/ui/e;
    .locals 24

    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/GraphicsLayerElement;

    .line 2
    .line 3
    const/16 v23, 0x0

    .line 4
    .line 5
    move/from16 v1, p1

    .line 6
    .line 7
    move/from16 v2, p2

    .line 8
    .line 9
    move/from16 v3, p3

    .line 10
    .line 11
    move/from16 v4, p4

    .line 12
    .line 13
    move/from16 v5, p5

    .line 14
    .line 15
    move/from16 v6, p6

    .line 16
    .line 17
    move/from16 v7, p7

    .line 18
    .line 19
    move/from16 v8, p8

    .line 20
    .line 21
    move/from16 v9, p9

    .line 22
    .line 23
    move/from16 v10, p10

    .line 24
    .line 25
    move-wide/from16 v11, p11

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-wide/from16 v16, p16

    .line 34
    .line 35
    move-wide/from16 v18, p18

    .line 36
    .line 37
    move/from16 v20, p20

    .line 38
    .line 39
    move/from16 v21, p21

    .line 40
    .line 41
    move-object/from16 v22, p22

    .line 42
    .line 43
    invoke-direct/range {v0 .. v23}, Landroidx/compose/ui/graphics/GraphicsLayerElement;-><init>(FFFFFFFFFFJLa0/x0;ZLa0/u0;JJIILa0/a0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 44
    .line 45
    .line 46
    move-object v1, v0

    .line 47
    move-object/from16 v0, p0

    .line 48
    .line 49
    invoke-interface {v0, v1}, Landroidx/compose/ui/e;->c(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    return-object v0
.end method

.method public static synthetic c(Landroidx/compose/ui/e;FFFFFFFFFFJLa0/x0;ZLa0/u0;JJIILa0/a0;ILjava/lang/Object;)Landroidx/compose/ui/e;
    .locals 23

    move/from16 v0, p23

    and-int/lit8 v1, v0, 0x1

    const/high16 v2, 0x3f800000    # 1.0f

    if-eqz v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    move/from16 v1, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    if-eqz v3, :cond_1

    move v3, v2

    goto :goto_1

    :cond_1
    move/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v0, 0x4

    if-eqz v4, :cond_2

    goto :goto_2

    :cond_2
    move/from16 v2, p3

    :goto_2
    and-int/lit8 v4, v0, 0x8

    const/4 v5, 0x0

    if-eqz v4, :cond_3

    move v4, v5

    goto :goto_3

    :cond_3
    move/from16 v4, p4

    :goto_3
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_4

    move v6, v5

    goto :goto_4

    :cond_4
    move/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_5

    move v7, v5

    goto :goto_5

    :cond_5
    move/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v0, 0x40

    if-eqz v8, :cond_6

    move v8, v5

    goto :goto_6

    :cond_6
    move/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v0, 0x80

    if-eqz v9, :cond_7

    move v9, v5

    goto :goto_7

    :cond_7
    move/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v0, 0x100

    if-eqz v10, :cond_8

    goto :goto_8

    :cond_8
    move/from16 v5, p9

    :goto_8
    and-int/lit16 v10, v0, 0x200

    if-eqz v10, :cond_9

    const/high16 v10, 0x41000000    # 8.0f

    goto :goto_9

    :cond_9
    move/from16 v10, p10

    :goto_9
    and-int/lit16 v11, v0, 0x400

    if-eqz v11, :cond_a

    .line 1
    sget-object v11, Landroidx/compose/ui/graphics/i;->a:Landroidx/compose/ui/graphics/i$a;

    invoke-virtual {v11}, Landroidx/compose/ui/graphics/i$a;->a()J

    move-result-wide v11

    goto :goto_a

    :cond_a
    move-wide/from16 v11, p11

    :goto_a
    and-int/lit16 v13, v0, 0x800

    if-eqz v13, :cond_b

    .line 2
    invoke-static {}, La0/t0;->a()La0/x0;

    move-result-object v13

    goto :goto_b

    :cond_b
    move-object/from16 v13, p13

    :goto_b
    and-int/lit16 v14, v0, 0x1000

    if-eqz v14, :cond_c

    const/4 v14, 0x0

    goto :goto_c

    :cond_c
    move/from16 v14, p14

    :goto_c
    and-int/lit16 v15, v0, 0x2000

    const/16 v16, 0x0

    if-eqz v15, :cond_d

    move-object/from16 v15, v16

    goto :goto_d

    :cond_d
    move-object/from16 v15, p15

    :goto_d
    move/from16 p1, v1

    and-int/lit16 v1, v0, 0x4000

    if-eqz v1, :cond_e

    .line 3
    invoke-static {}, La0/g0;->a()J

    move-result-wide v17

    goto :goto_e

    :cond_e
    move-wide/from16 v17, p16

    :goto_e
    const v1, 0x8000

    and-int/2addr v1, v0

    if-eqz v1, :cond_f

    .line 4
    invoke-static {}, La0/g0;->a()J

    move-result-wide v19

    goto :goto_f

    :cond_f
    move-wide/from16 v19, p18

    :goto_f
    const/high16 v1, 0x10000

    and-int/2addr v1, v0

    if-eqz v1, :cond_10

    .line 5
    sget-object v1, Landroidx/compose/ui/graphics/d;->a:Landroidx/compose/ui/graphics/d$a;

    invoke-virtual {v1}, Landroidx/compose/ui/graphics/d$a;->a()I

    move-result v1

    goto :goto_10

    :cond_10
    move/from16 v1, p20

    :goto_10
    const/high16 v21, 0x20000

    and-int v21, v0, v21

    if-eqz v21, :cond_11

    .line 6
    sget-object v21, Landroidx/compose/ui/graphics/c;->a:Landroidx/compose/ui/graphics/c$a;

    invoke-virtual/range {v21 .. v21}, Landroidx/compose/ui/graphics/c$a;->B()I

    move-result v21

    goto :goto_11

    :cond_11
    move/from16 v21, p21

    :goto_11
    const/high16 v22, 0x40000

    and-int v0, v0, v22

    if-eqz v0, :cond_12

    move-object/from16 p23, v16

    :goto_12
    move/from16 p2, p1

    move/from16 p21, v1

    move/from16 p4, v2

    move/from16 p3, v3

    move/from16 p5, v4

    move/from16 p10, v5

    move/from16 p6, v6

    move/from16 p7, v7

    move/from16 p8, v8

    move/from16 p9, v9

    move/from16 p11, v10

    move-wide/from16 p12, v11

    move-object/from16 p14, v13

    move/from16 p15, v14

    move-object/from16 p16, v15

    move-wide/from16 p17, v17

    move-wide/from16 p19, v19

    move/from16 p22, v21

    move-object/from16 p1, p0

    goto :goto_13

    :cond_12
    move-object/from16 p23, p22

    goto :goto_12

    .line 7
    :goto_13
    invoke-static/range {p1 .. p23}, Landroidx/compose/ui/graphics/e;->b(Landroidx/compose/ui/e;FFFFFFFFFFJLa0/x0;ZLa0/u0;JJIILa0/a0;)Landroidx/compose/ui/e;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic d(Landroidx/compose/ui/e;FFFFFFFFFFJLa0/x0;Z)Landroidx/compose/ui/e;
    .locals 26

    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/c;->a:Landroidx/compose/ui/graphics/c$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/c$a;->B()I

    .line 4
    .line 5
    .line 6
    move-result v22

    .line 7
    const v24, 0x1c000

    .line 8
    .line 9
    .line 10
    const/16 v25, 0x0

    .line 11
    .line 12
    const/16 v16, 0x0

    .line 13
    .line 14
    const-wide/16 v17, 0x0

    .line 15
    .line 16
    const-wide/16 v19, 0x0

    .line 17
    .line 18
    const/16 v21, 0x0

    .line 19
    .line 20
    const/16 v23, 0x0

    .line 21
    .line 22
    move-object/from16 v1, p0

    .line 23
    .line 24
    move/from16 v2, p1

    .line 25
    .line 26
    move/from16 v3, p2

    .line 27
    .line 28
    move/from16 v4, p3

    .line 29
    .line 30
    move/from16 v5, p4

    .line 31
    .line 32
    move/from16 v6, p5

    .line 33
    .line 34
    move/from16 v7, p6

    .line 35
    .line 36
    move/from16 v8, p7

    .line 37
    .line 38
    move/from16 v9, p8

    .line 39
    .line 40
    move/from16 v10, p9

    .line 41
    .line 42
    move/from16 v11, p10

    .line 43
    .line 44
    move-wide/from16 v12, p11

    .line 45
    .line 46
    move-object/from16 v14, p13

    .line 47
    .line 48
    move/from16 v15, p14

    .line 49
    .line 50
    invoke-static/range {v1 .. v25}, Landroidx/compose/ui/graphics/e;->c(Landroidx/compose/ui/e;FFFFFFFFFFJLa0/x0;ZLa0/u0;JJIILa0/a0;ILjava/lang/Object;)Landroidx/compose/ui/e;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0
.end method

.method public static synthetic e(Landroidx/compose/ui/e;FFFFFFFFFFJLa0/x0;ZILjava/lang/Object;)Landroidx/compose/ui/e;
    .locals 13

    .line 1
    move/from16 v0, p15

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move p1, v2

    .line 10
    :cond_0
    and-int/lit8 v1, v0, 0x2

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    move v1, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move v1, p2

    .line 17
    :goto_0
    and-int/lit8 v3, v0, 0x4

    .line 18
    .line 19
    if-eqz v3, :cond_2

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_2
    move/from16 v2, p3

    .line 23
    .line 24
    :goto_1
    and-int/lit8 v3, v0, 0x8

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_3

    .line 28
    .line 29
    move v3, v4

    .line 30
    goto :goto_2

    .line 31
    :cond_3
    move/from16 v3, p4

    .line 32
    .line 33
    :goto_2
    and-int/lit8 v5, v0, 0x10

    .line 34
    .line 35
    if-eqz v5, :cond_4

    .line 36
    .line 37
    move v5, v4

    .line 38
    goto :goto_3

    .line 39
    :cond_4
    move/from16 v5, p5

    .line 40
    .line 41
    :goto_3
    and-int/lit8 v6, v0, 0x20

    .line 42
    .line 43
    if-eqz v6, :cond_5

    .line 44
    .line 45
    move v6, v4

    .line 46
    goto :goto_4

    .line 47
    :cond_5
    move/from16 v6, p6

    .line 48
    .line 49
    :goto_4
    and-int/lit8 v7, v0, 0x40

    .line 50
    .line 51
    if-eqz v7, :cond_6

    .line 52
    .line 53
    move v7, v4

    .line 54
    goto :goto_5

    .line 55
    :cond_6
    move/from16 v7, p7

    .line 56
    .line 57
    :goto_5
    and-int/lit16 v8, v0, 0x80

    .line 58
    .line 59
    if-eqz v8, :cond_7

    .line 60
    .line 61
    move v8, v4

    .line 62
    goto :goto_6

    .line 63
    :cond_7
    move/from16 v8, p8

    .line 64
    .line 65
    :goto_6
    and-int/lit16 v9, v0, 0x100

    .line 66
    .line 67
    if-eqz v9, :cond_8

    .line 68
    .line 69
    goto :goto_7

    .line 70
    :cond_8
    move/from16 v4, p9

    .line 71
    .line 72
    :goto_7
    and-int/lit16 v9, v0, 0x200

    .line 73
    .line 74
    if-eqz v9, :cond_9

    .line 75
    .line 76
    const/high16 v9, 0x41000000    # 8.0f

    .line 77
    .line 78
    goto :goto_8

    .line 79
    :cond_9
    move/from16 v9, p10

    .line 80
    .line 81
    :goto_8
    and-int/lit16 v10, v0, 0x400

    .line 82
    .line 83
    if-eqz v10, :cond_a

    .line 84
    .line 85
    sget-object v10, Landroidx/compose/ui/graphics/i;->a:Landroidx/compose/ui/graphics/i$a;

    .line 86
    .line 87
    invoke-virtual {v10}, Landroidx/compose/ui/graphics/i$a;->a()J

    .line 88
    .line 89
    .line 90
    move-result-wide v10

    .line 91
    goto :goto_9

    .line 92
    :cond_a
    move-wide/from16 v10, p11

    .line 93
    .line 94
    :goto_9
    and-int/lit16 v12, v0, 0x800

    .line 95
    .line 96
    if-eqz v12, :cond_b

    .line 97
    .line 98
    invoke-static {}, La0/t0;->a()La0/x0;

    .line 99
    .line 100
    .line 101
    move-result-object v12

    .line 102
    goto :goto_a

    .line 103
    :cond_b
    move-object/from16 v12, p13

    .line 104
    .line 105
    :goto_a
    and-int/lit16 v0, v0, 0x1000

    .line 106
    .line 107
    if-eqz v0, :cond_c

    .line 108
    .line 109
    const/4 v0, 0x0

    .line 110
    move/from16 p15, v0

    .line 111
    .line 112
    :goto_b
    move p2, p1

    .line 113
    move/from16 p3, v1

    .line 114
    .line 115
    move/from16 p4, v2

    .line 116
    .line 117
    move/from16 p5, v3

    .line 118
    .line 119
    move/from16 p10, v4

    .line 120
    .line 121
    move/from16 p6, v5

    .line 122
    .line 123
    move/from16 p7, v6

    .line 124
    .line 125
    move/from16 p8, v7

    .line 126
    .line 127
    move/from16 p9, v8

    .line 128
    .line 129
    move/from16 p11, v9

    .line 130
    .line 131
    move-wide/from16 p12, v10

    .line 132
    .line 133
    move-object/from16 p14, v12

    .line 134
    .line 135
    move-object p1, p0

    .line 136
    goto :goto_c

    .line 137
    :cond_c
    move/from16 p15, p14

    .line 138
    .line 139
    goto :goto_b

    .line 140
    :goto_c
    invoke-static/range {p1 .. p15}, Landroidx/compose/ui/graphics/e;->d(Landroidx/compose/ui/e;FFFFFFFFFFJLa0/x0;Z)Landroidx/compose/ui/e;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0
.end method
