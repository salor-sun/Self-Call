.class final Landroidx/compose/ui/platform/p0$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/p0;->a(LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/platform/p0;

.field final synthetic s:I


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/p0;I)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/platform/p0$a;->r:Landroidx/compose/ui/platform/p0;

    iput p2, p0, Landroidx/compose/ui/platform/p0$a;->s:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Landroidx/compose/ui/platform/p0$a;->r:Landroidx/compose/ui/platform/p0;

    .line 2
    .line 3
    iget v0, p0, Landroidx/compose/ui/platform/p0$a;->s:I

    .line 4
    .line 5
    or-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    invoke-static {v0}, LG/b1;->a(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p2, p1, v0}, Landroidx/compose/ui/platform/p0;->a(LG/m;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/m;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/platform/p0$a;->a(LG/m;I)V

    sget-object p1, LMa/D;->a:LMa/D;

    return-object p1
.end method
