.class final Landroidx/compose/ui/platform/x$g;
.super LSa/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/x;->N(LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field t:Ljava/lang/Object;

.field u:Ljava/lang/Object;

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:Landroidx/compose/ui/platform/x;

.field x:I


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/x;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/x$g;->w:Landroidx/compose/ui/platform/x;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LSa/d;-><init>(LQa/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/x$g;->v:Ljava/lang/Object;

    iget p1, p0, Landroidx/compose/ui/platform/x$g;->x:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Landroidx/compose/ui/platform/x$g;->x:I

    iget-object p1, p0, Landroidx/compose/ui/platform/x$g;->w:Landroidx/compose/ui/platform/x;

    invoke-virtual {p1, p0}, Landroidx/compose/ui/platform/x;->N(LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
