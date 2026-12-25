.class public final Landroidx/compose/ui/platform/t0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP/e;


# instance fields
.field private final synthetic a:LP/e;

.field private final b:Lab/a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(LP/e;Lab/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/t0;->a:LP/e;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/compose/ui/platform/t0;->b:Lab/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t0;->a:LP/e;

    invoke-interface {v0, p1}, LP/e;->a(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public b()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t0;->a:LP/e;

    invoke-interface {v0}, LP/e;->b()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public c(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t0;->a:LP/e;

    invoke-interface {v0, p1}, LP/e;->c(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public d(Ljava/lang/String;Lab/a;)LP/e$a;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t0;->a:LP/e;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LP/e;->d(Ljava/lang/String;Lab/a;)LP/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t0;->b:Lab/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
