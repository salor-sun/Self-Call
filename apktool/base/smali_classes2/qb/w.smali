.class public final Lqb/w;
.super Lec/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqb/w$a;
    }
.end annotation


# static fields
.field public static final f:Lqb/w$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lqb/w$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lqb/w$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lqb/w;->f:Lqb/w$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lhc/n;LJb/v;Lrb/H;Lrb/M;Ltb/a;Ltb/c;Lec/o;Ljc/p;Lac/a;)V
    .locals 23

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v12, p4

    .line 8
    .line 9
    const-string v0, "storageManager"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "finder"

    .line 15
    .line 16
    move-object/from16 v3, p2

    .line 17
    .line 18
    invoke-static {v3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "moduleDescriptor"

    .line 22
    .line 23
    invoke-static {v2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "notFoundClasses"

    .line 27
    .line 28
    invoke-static {v12, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "additionalClassPartsProvider"

    .line 32
    .line 33
    move-object/from16 v14, p5

    .line 34
    .line 35
    invoke-static {v14, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "platformDependentDeclarationFilter"

    .line 39
    .line 40
    move-object/from16 v15, p6

    .line 41
    .line 42
    invoke-static {v15, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v0, "deserializationConfiguration"

    .line 46
    .line 47
    move-object/from16 v7, p7

    .line 48
    .line 49
    invoke-static {v7, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string v0, "kotlinTypeChecker"

    .line 53
    .line 54
    move-object/from16 v8, p8

    .line 55
    .line 56
    invoke-static {v8, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v0, "samConversionResolver"

    .line 60
    .line 61
    move-object/from16 v9, p9

    .line 62
    .line 63
    invoke-static {v9, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-direct/range {p0 .. p3}, Lec/c;-><init>(Lhc/n;Lec/A;Lrb/H;)V

    .line 67
    .line 68
    .line 69
    new-instance v10, Lec/n;

    .line 70
    .line 71
    new-instance v11, Lec/q;

    .line 72
    .line 73
    invoke-direct {v11, v6}, Lec/q;-><init>(Lrb/O;)V

    .line 74
    .line 75
    .line 76
    new-instance v13, Lec/f;

    .line 77
    .line 78
    sget-object v0, Lfc/a;->r:Lfc/a;

    .line 79
    .line 80
    invoke-direct {v13, v2, v12, v0}, Lec/f;-><init>(Lrb/H;Lrb/M;Ldc/a;)V

    .line 81
    .line 82
    .line 83
    sget-object v7, Lec/B$a;->a:Lec/B$a;

    .line 84
    .line 85
    sget-object v8, Lec/w;->a:Lec/w;

    .line 86
    .line 87
    const-string v3, "DO_NOTHING"

    .line 88
    .line 89
    invoke-static {v8, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    sget-object v9, Lzb/c$a;->a:Lzb/c$a;

    .line 93
    .line 94
    move-object/from16 v16, v10

    .line 95
    .line 96
    sget-object v10, Lec/x$a;->a:Lec/x$a;

    .line 97
    .line 98
    new-instance v3, Lpb/a;

    .line 99
    .line 100
    invoke-direct {v3, v1, v2}, Lpb/a;-><init>(Lhc/n;Lrb/H;)V

    .line 101
    .line 102
    .line 103
    move-object v4, v0

    .line 104
    new-instance v0, Lqb/g;

    .line 105
    .line 106
    move-object v5, v4

    .line 107
    const/4 v4, 0x4

    .line 108
    move-object/from16 v17, v5

    .line 109
    .line 110
    const/4 v5, 0x0

    .line 111
    move-object/from16 v18, v3

    .line 112
    .line 113
    const/4 v3, 0x0

    .line 114
    invoke-direct/range {v0 .. v5}, Lqb/g;-><init>(Lhc/n;Lrb/H;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 115
    .line 116
    .line 117
    const/4 v1, 0x2

    .line 118
    new-array v1, v1, [Ltb/b;

    .line 119
    .line 120
    const/4 v2, 0x0

    .line 121
    aput-object v18, v1, v2

    .line 122
    .line 123
    const/4 v2, 0x1

    .line 124
    aput-object v0, v1, v2

    .line 125
    .line 126
    invoke-static {v1}, LNa/u;->o([Ljava/lang/Object;)Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    sget-object v1, Lec/m;->a:Lec/m$a;

    .line 131
    .line 132
    invoke-virtual {v1}, Lec/m$a;->a()Lec/m;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual/range {v17 .. v17}, Ldc/a;->e()LSb/g;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    sget-object v20, Lec/z;->a:Lec/z;

    .line 141
    .line 142
    const/high16 v21, 0x40000

    .line 143
    .line 144
    const/16 v22, 0x0

    .line 145
    .line 146
    const/16 v19, 0x0

    .line 147
    .line 148
    move-object/from16 v3, p7

    .line 149
    .line 150
    move-object/from16 v17, p8

    .line 151
    .line 152
    move-object/from16 v18, p9

    .line 153
    .line 154
    move-object v4, v11

    .line 155
    move-object v5, v13

    .line 156
    move-object v11, v0

    .line 157
    move-object v13, v1

    .line 158
    move-object/from16 v0, v16

    .line 159
    .line 160
    move-object/from16 v1, p1

    .line 161
    .line 162
    move-object/from16 v16, v2

    .line 163
    .line 164
    move-object/from16 v2, p3

    .line 165
    .line 166
    invoke-direct/range {v0 .. v22}, Lec/n;-><init>(Lhc/n;Lrb/H;Lec/o;Lec/j;Lec/e;Lrb/O;Lec/B;Lec/w;Lzb/c;Lec/x;Ljava/lang/Iterable;Lrb/M;Lec/m;Ltb/a;Ltb/c;LSb/g;Ljc/p;Lac/a;Ljava/util/List;Lec/v;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v6, v0}, Lec/c;->k(Lec/n;)V

    .line 170
    .line 171
    .line 172
    return-void
.end method


# virtual methods
.method protected e(LQb/c;)Lec/r;
    .locals 7

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lec/c;->h()Lec/A;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Lec/A;->c(LQb/c;)Ljava/io/InputStream;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    if-eqz v5, :cond_0

    .line 15
    .line 16
    sget-object v1, Lfc/c;->E:Lfc/c$a;

    .line 17
    .line 18
    invoke-virtual {p0}, Lec/c;->j()Lhc/n;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lec/c;->i()Lrb/H;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const/4 v6, 0x0

    .line 27
    move-object v2, p1

    .line 28
    invoke-virtual/range {v1 .. v6}, Lfc/c$a;->a(LQb/c;Lhc/n;Lrb/H;Ljava/io/InputStream;Z)Lfc/c;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    return-object p1
.end method
