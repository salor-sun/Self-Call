.class public final Landroidx/compose/ui/platform/S0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/o0;


# instance fields
.field private final q:I

.field private final r:Ljava/util/List;

.field private s:Ljava/lang/Float;

.field private t:Ljava/lang/Float;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(ILjava/util/List;Ljava/lang/Float;Ljava/lang/Float;Lv0/i;Lv0/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Landroidx/compose/ui/platform/S0;->q:I

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/compose/ui/platform/S0;->r:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/compose/ui/platform/S0;->s:Ljava/lang/Float;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/compose/ui/platform/S0;->t:Ljava/lang/Float;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Lv0/i;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final b()Ljava/lang/Float;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/S0;->s:Ljava/lang/Float;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ljava/lang/Float;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/S0;->t:Ljava/lang/Float;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/S0;->q:I

    .line 2
    .line 3
    return v0
.end method

.method public final e()Lv0/i;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final f(Lv0/i;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final g(Lv0/i;)V
    .locals 0

    .line 1
    return-void
.end method

.method public y0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/S0;->r:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
