.class final LE/I$d;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/I;->a(Landroidx/compose/ui/e;LE/K;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lab/o;Lkotlin/jvm/functions/Function2;IZLab/o;ZLa0/x0;FJJJJJLab/o;LG/m;III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:I

.field final synthetic B:Lab/o;

.field final synthetic C:LE/K;

.field final synthetic r:J

.field final synthetic s:J

.field final synthetic t:I

.field final synthetic u:Z

.field final synthetic v:I

.field final synthetic w:Lkotlin/jvm/functions/Function2;

.field final synthetic x:Lab/o;

.field final synthetic y:Lkotlin/jvm/functions/Function2;

.field final synthetic z:Lkotlin/jvm/functions/Function2;


# direct methods
.method constructor <init>(JJIZILkotlin/jvm/functions/Function2;Lab/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILab/o;LE/K;)V
    .locals 0

    .line 1
    iput-wide p1, p0, LE/I$d;->r:J

    .line 2
    .line 3
    iput-wide p3, p0, LE/I$d;->s:J

    .line 4
    .line 5
    iput p5, p0, LE/I$d;->t:I

    .line 6
    .line 7
    iput-boolean p6, p0, LE/I$d;->u:Z

    .line 8
    .line 9
    iput p7, p0, LE/I$d;->v:I

    .line 10
    .line 11
    iput-object p8, p0, LE/I$d;->w:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    iput-object p9, p0, LE/I$d;->x:Lab/o;

    .line 14
    .line 15
    iput-object p10, p0, LE/I$d;->y:Lkotlin/jvm/functions/Function2;

    .line 16
    .line 17
    iput-object p11, p0, LE/I$d;->z:Lkotlin/jvm/functions/Function2;

    .line 18
    .line 19
    iput p12, p0, LE/I$d;->A:I

    .line 20
    .line 21
    iput-object p13, p0, LE/I$d;->B:Lab/o;

    .line 22
    .line 23
    iput-object p14, p0, LE/I$d;->C:LE/K;

    .line 24
    .line 25
    const/4 p1, 0x3

    .line 26
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/e;LG/m;I)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v10, p2

    .line 6
    .line 7
    const-string v2, "childModifier"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    and-int/lit8 v2, p3, 0xe

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    invoke-interface {v10, v1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    const/4 v2, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v2, 0x2

    .line 25
    :goto_0
    or-int v2, p3, v2

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move/from16 v2, p3

    .line 29
    .line 30
    :goto_1
    and-int/lit8 v3, v2, 0x5b

    .line 31
    .line 32
    xor-int/lit8 v3, v3, 0x12

    .line 33
    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    invoke-interface {v10}, LG/m;->k()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-interface {v10}, LG/m;->M()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_3
    :goto_2
    iget-wide v3, v0, LE/I$d;->r:J

    .line 48
    .line 49
    iget-wide v5, v0, LE/I$d;->s:J

    .line 50
    .line 51
    new-instance v11, LE/I$d$a;

    .line 52
    .line 53
    iget-boolean v12, v0, LE/I$d;->u:Z

    .line 54
    .line 55
    iget v13, v0, LE/I$d;->v:I

    .line 56
    .line 57
    iget-object v14, v0, LE/I$d;->w:Lkotlin/jvm/functions/Function2;

    .line 58
    .line 59
    iget-object v15, v0, LE/I$d;->x:Lab/o;

    .line 60
    .line 61
    iget-object v7, v0, LE/I$d;->y:Lkotlin/jvm/functions/Function2;

    .line 62
    .line 63
    iget-object v8, v0, LE/I$d;->z:Lkotlin/jvm/functions/Function2;

    .line 64
    .line 65
    iget v9, v0, LE/I$d;->A:I

    .line 66
    .line 67
    iget v1, v0, LE/I$d;->t:I

    .line 68
    .line 69
    move/from16 v19, v1

    .line 70
    .line 71
    iget-object v1, v0, LE/I$d;->B:Lab/o;

    .line 72
    .line 73
    move-object/from16 v20, v1

    .line 74
    .line 75
    iget-object v1, v0, LE/I$d;->C:LE/K;

    .line 76
    .line 77
    move-object/from16 v21, v1

    .line 78
    .line 79
    move-object/from16 v16, v7

    .line 80
    .line 81
    move-object/from16 v17, v8

    .line 82
    .line 83
    move/from16 v18, v9

    .line 84
    .line 85
    invoke-direct/range {v11 .. v21}, LE/I$d$a;-><init>(ZILkotlin/jvm/functions/Function2;Lab/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILab/o;LE/K;)V

    .line 86
    .line 87
    .line 88
    const v1, -0x30de86b0

    .line 89
    .line 90
    .line 91
    const/4 v7, 0x1

    .line 92
    invoke-static {v10, v1, v7, v11}, LO/g;->b(LG/m;IZLjava/lang/Object;)LO/b;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    const/high16 v1, 0x180000

    .line 97
    .line 98
    and-int/lit8 v2, v2, 0xe

    .line 99
    .line 100
    or-int/2addr v1, v2

    .line 101
    iget v2, v0, LE/I$d;->t:I

    .line 102
    .line 103
    shr-int/lit8 v7, v2, 0x9

    .line 104
    .line 105
    and-int/lit16 v7, v7, 0x380

    .line 106
    .line 107
    or-int/2addr v1, v7

    .line 108
    shr-int/lit8 v2, v2, 0x9

    .line 109
    .line 110
    and-int/lit16 v2, v2, 0x1c00

    .line 111
    .line 112
    or-int v11, v1, v2

    .line 113
    .line 114
    const/16 v12, 0x32

    .line 115
    .line 116
    const/4 v2, 0x0

    .line 117
    const/4 v7, 0x0

    .line 118
    const/4 v8, 0x0

    .line 119
    move-object/from16 v1, p1

    .line 120
    .line 121
    invoke-static/range {v1 .. v12}, LE/V;->c(Landroidx/compose/ui/e;La0/x0;JJLu/c;FLkotlin/jvm/functions/Function2;LG/m;II)V

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/e;

    .line 2
    .line 3
    check-cast p2, LG/m;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, LE/I$d;->a(Landroidx/compose/ui/e;LG/m;I)V

    .line 12
    .line 13
    .line 14
    sget-object p1, LMa/D;->a:LMa/D;

    .line 15
    .line 16
    return-object p1
.end method
