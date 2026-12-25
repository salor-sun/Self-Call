.class final LE/I$e;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/I;->b(ZILkotlin/jvm/functions/Function2;Lab/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lkotlin/jvm/functions/Function2;

.field final synthetic s:Lkotlin/jvm/functions/Function2;

.field final synthetic t:Lkotlin/jvm/functions/Function2;

.field final synthetic u:I

.field final synthetic v:Z

.field final synthetic w:Lkotlin/jvm/functions/Function2;

.field final synthetic x:I

.field final synthetic y:Lab/o;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function2;ILab/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/I$e;->r:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput-object p2, p0, LE/I$e;->s:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iput-object p3, p0, LE/I$e;->t:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    iput p4, p0, LE/I$e;->u:I

    .line 8
    .line 9
    iput-boolean p5, p0, LE/I$e;->v:Z

    .line 10
    .line 11
    iput-object p6, p0, LE/I$e;->w:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    iput p7, p0, LE/I$e;->x:I

    .line 14
    .line 15
    iput-object p8, p0, LE/I$e;->y:Lab/o;

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a(Lm0/z;J)Lm0/t;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "$this$SubcomposeLayout"

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    invoke-static {v2, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static/range {p2 .. p3}, LK0/b;->l(J)I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    invoke-static/range {p2 .. p3}, LK0/b;->k(J)I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    const/16 v11, 0xa

    .line 19
    .line 20
    const/4 v12, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v10, 0x0

    .line 25
    move-wide/from16 v5, p2

    .line 26
    .line 27
    invoke-static/range {v5 .. v12}, LK0/b;->d(JIIIIILjava/lang/Object;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v11

    .line 31
    new-instance v6, LE/I$e$a;

    .line 32
    .line 33
    move v10, v4

    .line 34
    iget-object v4, v0, LE/I$e;->r:Lkotlin/jvm/functions/Function2;

    .line 35
    .line 36
    iget-object v5, v0, LE/I$e;->s:Lkotlin/jvm/functions/Function2;

    .line 37
    .line 38
    move-object v2, v6

    .line 39
    iget-object v6, v0, LE/I$e;->t:Lkotlin/jvm/functions/Function2;

    .line 40
    .line 41
    iget v7, v0, LE/I$e;->u:I

    .line 42
    .line 43
    iget-boolean v9, v0, LE/I$e;->v:Z

    .line 44
    .line 45
    iget-object v13, v0, LE/I$e;->w:Lkotlin/jvm/functions/Function2;

    .line 46
    .line 47
    iget v14, v0, LE/I$e;->x:I

    .line 48
    .line 49
    iget-object v15, v0, LE/I$e;->y:Lab/o;

    .line 50
    .line 51
    move v8, v3

    .line 52
    move-object/from16 v3, p1

    .line 53
    .line 54
    invoke-direct/range {v2 .. v15}, LE/I$e$a;-><init>(Lm0/z;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIZIJLkotlin/jvm/functions/Function2;ILab/o;)V

    .line 55
    .line 56
    .line 57
    move v3, v8

    .line 58
    const/4 v7, 0x4

    .line 59
    const/4 v8, 0x0

    .line 60
    const/4 v5, 0x0

    .line 61
    move-object v6, v2

    .line 62
    move v4, v10

    .line 63
    move-object/from16 v2, p1

    .line 64
    .line 65
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/j$a;->a(Landroidx/compose/ui/layout/j;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lm0/t;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    return-object v1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lm0/z;

    .line 2
    .line 3
    check-cast p2, LK0/b;

    .line 4
    .line 5
    invoke-virtual {p2}, LK0/b;->q()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, p1, v0, v1}, LE/I$e;->a(Lm0/z;J)Lm0/t;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
