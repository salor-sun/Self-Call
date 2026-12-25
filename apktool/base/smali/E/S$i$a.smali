.class final LE/S$i$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/S$i;->d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:I

.field final synthetic s:Landroidx/compose/ui/layout/m;


# direct methods
.method constructor <init>(ILandroidx/compose/ui/layout/m;)V
    .locals 0

    .line 1
    iput p1, p0, LE/S$i$a;->r:I

    .line 2
    .line 3
    iput-object p2, p0, LE/S$i$a;->s:Landroidx/compose/ui/layout/m;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 7
    .line 8
    .line 9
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
    iget v0, p0, LE/S$i$a;->r:I

    .line 7
    .line 8
    iget-object v1, p0, LE/S$i$a;->s:Landroidx/compose/ui/layout/m;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroidx/compose/ui/layout/m;->t0()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    div-int/lit8 v4, v0, 0x2

    .line 16
    .line 17
    iget-object v2, p0, LE/S$i$a;->s:Landroidx/compose/ui/layout/m;

    .line 18
    .line 19
    const/4 v6, 0x4

    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    move-object v1, p1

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
    invoke-virtual {p0, p1}, LE/S$i$a;->a(Landroidx/compose/ui/layout/m$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
