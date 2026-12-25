.class final LE/P$e;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/P;->b(LE/Q;Landroidx/compose/ui/e;Lab/o;LG/m;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:LE/Q;

.field final synthetic s:Landroidx/compose/ui/e;

.field final synthetic t:Lab/o;

.field final synthetic u:I

.field final synthetic v:I


# direct methods
.method constructor <init>(LE/Q;Landroidx/compose/ui/e;Lab/o;II)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/P$e;->r:LE/Q;

    .line 2
    .line 3
    iput-object p2, p0, LE/P$e;->s:Landroidx/compose/ui/e;

    .line 4
    .line 5
    iput-object p3, p0, LE/P$e;->t:Lab/o;

    .line 6
    .line 7
    iput p4, p0, LE/P$e;->u:I

    .line 8
    .line 9
    iput p5, p0, LE/P$e;->v:I

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 6

    .line 1
    iget-object v0, p0, LE/P$e;->r:LE/Q;

    .line 2
    .line 3
    iget-object v1, p0, LE/P$e;->s:Landroidx/compose/ui/e;

    .line 4
    .line 5
    iget-object v2, p0, LE/P$e;->t:Lab/o;

    .line 6
    .line 7
    iget p2, p0, LE/P$e;->u:I

    .line 8
    .line 9
    or-int/lit8 v4, p2, 0x1

    .line 10
    .line 11
    iget v5, p0, LE/P$e;->v:I

    .line 12
    .line 13
    move-object v3, p1

    .line 14
    invoke-static/range {v0 .. v5}, LE/P;->b(LE/Q;Landroidx/compose/ui/e;Lab/o;LG/m;II)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, LE/P$e;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
