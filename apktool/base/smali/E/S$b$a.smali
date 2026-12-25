.class final LE/S$b$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/S$b;->d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/layout/m;

.field final synthetic s:I

.field final synthetic t:Landroidx/compose/ui/layout/m;

.field final synthetic u:I

.field final synthetic v:I


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/m;ILandroidx/compose/ui/layout/m;II)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/S$b$a;->r:Landroidx/compose/ui/layout/m;

    .line 2
    .line 3
    iput p2, p0, LE/S$b$a;->s:I

    .line 4
    .line 5
    iput-object p3, p0, LE/S$b$a;->t:Landroidx/compose/ui/layout/m;

    .line 6
    .line 7
    iput p4, p0, LE/S$b$a;->u:I

    .line 8
    .line 9
    iput p5, p0, LE/S$b$a;->v:I

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/m$a;)V
    .locals 8

    .line 1
    const-string v0, "$this$layout"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, LE/S$b$a;->r:Landroidx/compose/ui/layout/m;

    .line 7
    .line 8
    iget v4, p0, LE/S$b$a;->s:I

    .line 9
    .line 10
    const/4 v6, 0x4

    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    move-object v1, p1

    .line 15
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/m$a;->S(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, LE/S$b$a;->t:Landroidx/compose/ui/layout/m;

    .line 19
    .line 20
    iget v3, p0, LE/S$b$a;->u:I

    .line 21
    .line 22
    iget v4, p0, LE/S$b$a;->v:I

    .line 23
    .line 24
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/m$a;->S(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/layout/m$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/S$b$a;->a(Landroidx/compose/ui/layout/m$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
