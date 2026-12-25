.class final LE/V$f;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/V;->b(Landroidx/compose/ui/e;La0/x0;JJLu/c;FLandroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/e;

.field final synthetic s:La0/x0;

.field final synthetic t:J

.field final synthetic u:J

.field final synthetic v:F

.field final synthetic w:Landroidx/compose/ui/e;

.field final synthetic x:Lkotlin/jvm/functions/Function2;

.field final synthetic y:I


# direct methods
.method constructor <init>(Landroidx/compose/ui/e;La0/x0;JJLu/c;FLandroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/V$f;->r:Landroidx/compose/ui/e;

    .line 2
    .line 3
    iput-object p2, p0, LE/V$f;->s:La0/x0;

    .line 4
    .line 5
    iput-wide p3, p0, LE/V$f;->t:J

    .line 6
    .line 7
    iput-wide p5, p0, LE/V$f;->u:J

    .line 8
    .line 9
    iput p8, p0, LE/V$f;->v:F

    .line 10
    .line 11
    iput-object p9, p0, LE/V$f;->w:Landroidx/compose/ui/e;

    .line 12
    .line 13
    iput-object p10, p0, LE/V$f;->x:Lkotlin/jvm/functions/Function2;

    .line 14
    .line 15
    iput p11, p0, LE/V$f;->y:I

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
.method public final a(LG/m;I)V
    .locals 12

    .line 1
    iget-object v0, p0, LE/V$f;->r:Landroidx/compose/ui/e;

    .line 2
    .line 3
    iget-object v1, p0, LE/V$f;->s:La0/x0;

    .line 4
    .line 5
    iget-wide v2, p0, LE/V$f;->t:J

    .line 6
    .line 7
    iget-wide v4, p0, LE/V$f;->u:J

    .line 8
    .line 9
    iget v7, p0, LE/V$f;->v:F

    .line 10
    .line 11
    iget-object v8, p0, LE/V$f;->w:Landroidx/compose/ui/e;

    .line 12
    .line 13
    iget-object v9, p0, LE/V$f;->x:Lkotlin/jvm/functions/Function2;

    .line 14
    .line 15
    iget p2, p0, LE/V$f;->y:I

    .line 16
    .line 17
    or-int/lit8 v11, p2, 0x1

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    move-object v10, p1

    .line 21
    invoke-static/range {v0 .. v11}, LE/V;->d(Landroidx/compose/ui/e;La0/x0;JJLu/c;FLandroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 22
    .line 23
    .line 24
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
    invoke-virtual {p0, p1, p2}, LE/V$f;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
