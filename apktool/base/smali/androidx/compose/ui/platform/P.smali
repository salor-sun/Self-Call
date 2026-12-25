.class public final Landroidx/compose/ui/platform/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/platform/Y0;


# instance fields
.field private final a:Landroid/view/View;

.field private b:Landroid/view/ActionMode;

.field private final c:Lq0/a;

.field private d:Landroidx/compose/ui/platform/Z0;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/P;->a:Landroid/view/View;

    .line 5
    .line 6
    new-instance v0, Lq0/a;

    .line 7
    .line 8
    new-instance v1, Landroidx/compose/ui/platform/P$a;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/P$a;-><init>(Landroidx/compose/ui/platform/P;)V

    .line 11
    .line 12
    .line 13
    const/16 v8, 0x7e

    .line 14
    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    invoke-direct/range {v0 .. v9}, Lq0/a;-><init>(Lab/a;LZ/g;Lab/a;Lab/a;Lab/a;Lab/a;Lab/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Landroidx/compose/ui/platform/P;->c:Lq0/a;

    .line 26
    .line 27
    sget-object p1, Landroidx/compose/ui/platform/Z0;->r:Landroidx/compose/ui/platform/Z0;

    .line 28
    .line 29
    iput-object p1, p0, Landroidx/compose/ui/platform/P;->d:Landroidx/compose/ui/platform/Z0;

    .line 30
    .line 31
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/platform/P;Landroid/view/ActionMode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/P;->b:Landroid/view/ActionMode;

    .line 2
    .line 3
    return-void
.end method
