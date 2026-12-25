.class final LV/b$f;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV/b;->z(Lv0/s;Landroidx/compose/ui/platform/T0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/platform/T0;

.field final synthetic s:LV/b;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/T0;LV/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV/b$f;->r:Landroidx/compose/ui/platform/T0;

    .line 2
    .line 3
    iput-object p2, p0, LV/b$f;->s:LV/b;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(ILv0/s;)V
    .locals 2

    .line 1
    iget-object v0, p0, LV/b$f;->r:Landroidx/compose/ui/platform/T0;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/T0;->a()Lq/G;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p2}, Lv0/s;->q()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Lq/p;->a(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LV/b$f;->s:LV/b;

    .line 18
    .line 19
    invoke-static {v0, p1, p2}, LV/b;->c(LV/b;ILv0/s;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, LV/b$f;->s:LV/b;

    .line 23
    .line 24
    invoke-static {p1}, LV/b;->b(LV/b;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Lv0/s;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, LV/b$f;->a(ILv0/s;)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
