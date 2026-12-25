.class final Landroidx/compose/ui/layout/y$a$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/y$a;->c([Landroidx/compose/ui/layout/y;)Landroidx/compose/ui/layout/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:[Landroidx/compose/ui/layout/y;


# direct methods
.method constructor <init>([Landroidx/compose/ui/layout/y;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/layout/y$a$b;->r:[Landroidx/compose/ui/layout/y;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/m$a;F)Ljava/lang/Float;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Landroidx/compose/ui/layout/y$a$b;->r:[Landroidx/compose/ui/layout/y;

    .line 3
    .line 4
    invoke-static {p1, v0, v1, p2}, Landroidx/compose/ui/layout/t;->a(Landroidx/compose/ui/layout/m$a;Z[Landroidx/compose/ui/layout/s;F)F

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/layout/m$a;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/y$a$b;->a(Landroidx/compose/ui/layout/m$a;F)Ljava/lang/Float;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
