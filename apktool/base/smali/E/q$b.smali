.class final LE/q$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/q;->a(Lab/o;Landroidx/compose/ui/e;LE/r;ZLa0/x0;FJJJLkotlin/jvm/functions/Function2;LG/m;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:Lkotlin/jvm/functions/Function2;

.field final synthetic B:I

.field final synthetic C:I

.field final synthetic r:Lab/o;

.field final synthetic s:Landroidx/compose/ui/e;

.field final synthetic t:LE/r;

.field final synthetic u:Z

.field final synthetic v:La0/x0;

.field final synthetic w:F

.field final synthetic x:J

.field final synthetic y:J

.field final synthetic z:J


# direct methods
.method constructor <init>(Lab/o;Landroidx/compose/ui/e;LE/r;ZLa0/x0;FJJJLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/q$b;->r:Lab/o;

    .line 2
    .line 3
    iput-object p2, p0, LE/q$b;->s:Landroidx/compose/ui/e;

    .line 4
    .line 5
    iput-object p3, p0, LE/q$b;->t:LE/r;

    .line 6
    .line 7
    iput-boolean p4, p0, LE/q$b;->u:Z

    .line 8
    .line 9
    iput-object p5, p0, LE/q$b;->v:La0/x0;

    .line 10
    .line 11
    iput p6, p0, LE/q$b;->w:F

    .line 12
    .line 13
    iput-wide p7, p0, LE/q$b;->x:J

    .line 14
    .line 15
    iput-wide p9, p0, LE/q$b;->y:J

    .line 16
    .line 17
    iput-wide p11, p0, LE/q$b;->z:J

    .line 18
    .line 19
    iput-object p13, p0, LE/q$b;->A:Lkotlin/jvm/functions/Function2;

    .line 20
    .line 21
    iput p14, p0, LE/q$b;->B:I

    .line 22
    .line 23
    iput p15, p0, LE/q$b;->C:I

    .line 24
    .line 25
    const/4 p1, 0x2

    .line 26
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LE/q$b;->r:Lab/o;

    .line 4
    .line 5
    iget-object v2, v0, LE/q$b;->s:Landroidx/compose/ui/e;

    .line 6
    .line 7
    iget-object v3, v0, LE/q$b;->t:LE/r;

    .line 8
    .line 9
    iget-boolean v4, v0, LE/q$b;->u:Z

    .line 10
    .line 11
    iget-object v5, v0, LE/q$b;->v:La0/x0;

    .line 12
    .line 13
    iget v6, v0, LE/q$b;->w:F

    .line 14
    .line 15
    iget-wide v7, v0, LE/q$b;->x:J

    .line 16
    .line 17
    iget-wide v9, v0, LE/q$b;->y:J

    .line 18
    .line 19
    iget-wide v11, v0, LE/q$b;->z:J

    .line 20
    .line 21
    iget-object v13, v0, LE/q$b;->A:Lkotlin/jvm/functions/Function2;

    .line 22
    .line 23
    iget v14, v0, LE/q$b;->B:I

    .line 24
    .line 25
    or-int/lit8 v15, v14, 0x1

    .line 26
    .line 27
    iget v14, v0, LE/q$b;->C:I

    .line 28
    .line 29
    move/from16 v16, v14

    .line 30
    .line 31
    move-object/from16 v14, p1

    .line 32
    .line 33
    invoke-static/range {v1 .. v16}, LE/q;->a(Lab/o;Landroidx/compose/ui/e;LE/r;ZLa0/x0;FJJJLkotlin/jvm/functions/Function2;LG/m;II)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/m;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, LE/q$b;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
