.class public final Landroidx/compose/foundation/p$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/p;->d(Landroidx/compose/ui/e;Lw/i;Lu/m;)Landroidx/compose/ui/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic r:Lw/i;

.field final synthetic s:Lu/m;


# direct methods
.method public constructor <init>(Lw/i;Lu/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/p$a;->r:Lw/i;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/p$a;->s:Lu/m;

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
.method public final a(Landroidx/compose/ui/platform/J0;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    throw p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/p$a;->a(Landroidx/compose/ui/platform/J0;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
