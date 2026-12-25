.class public abstract Landroidx/compose/ui/layout/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lkotlin/jvm/functions/Function1;

.field private static final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    sget-object v0, Landroidx/compose/ui/layout/n$a;->r:Landroidx/compose/ui/layout/n$a;

    .line 2
    .line 3
    sput-object v0, Landroidx/compose/ui/layout/n;->a:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    const/16 v5, 0xf

    .line 6
    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static/range {v1 .. v6}, LK0/c;->b(IIIIILjava/lang/Object;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    sput-wide v0, Landroidx/compose/ui/layout/n;->b:J

    .line 17
    .line 18
    return-void
.end method

.method public static final a(Lo0/S;)Landroidx/compose/ui/layout/m$a;
    .locals 1

    .line 1
    new-instance v0, Landroidx/compose/ui/layout/i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/layout/i;-><init>(Lo0/S;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final b(Lo0/n0;)Landroidx/compose/ui/layout/m$a;
    .locals 1

    .line 1
    new-instance v0, Landroidx/compose/ui/layout/l;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/layout/l;-><init>(Lo0/n0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final synthetic c()J
    .locals 2

    .line 1
    sget-wide v0, Landroidx/compose/ui/layout/n;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic d()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/ui/layout/n;->a:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method
