.class public final Landroidx/compose/ui/layout/h$d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/h$d;->d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private final synthetic a:Lm0/t;

.field final synthetic b:Landroidx/compose/ui/layout/h;

.field final synthetic c:I

.field final synthetic d:Lm0/t;


# direct methods
.method public constructor <init>(Lm0/t;Landroidx/compose/ui/layout/h;ILm0/t;)V
    .locals 0

    .line 1
    iput-object p2, p0, Landroidx/compose/ui/layout/h$d$b;->b:Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    iput p3, p0, Landroidx/compose/ui/layout/h$d$b;->c:I

    .line 4
    .line 5
    iput-object p4, p0, Landroidx/compose/ui/layout/h$d$b;->d:Lm0/t;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Landroidx/compose/ui/layout/h$d$b;->a:Lm0/t;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public A()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$d$b;->a:Lm0/t;

    invoke-interface {v0}, Lm0/t;->A()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    return-object v0
.end method

.method public getHeight()I
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/layout/h$d$b;->a:Lm0/t;

    invoke-interface {v0}, Lm0/t;->getHeight()I

    move-result v0

    return v0
.end method

.method public getWidth()I
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/layout/h$d$b;->a:Lm0/t;

    invoke-interface {v0}, Lm0/t;->getWidth()I

    move-result v0

    return v0
.end method

.method public y()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$d$b;->a:Lm0/t;

    invoke-interface {v0}, Lm0/t;->y()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public z()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$d$b;->b:Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    iget v1, p0, Landroidx/compose/ui/layout/h$d$b;->c:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/layout/h;->n(Landroidx/compose/ui/layout/h;I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Landroidx/compose/ui/layout/h$d$b;->d:Lm0/t;

    .line 9
    .line 10
    invoke-interface {v0}, Lm0/t;->z()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Landroidx/compose/ui/layout/h$d$b;->b:Landroidx/compose/ui/layout/h;

    .line 14
    .line 15
    invoke-static {v0}, Landroidx/compose/ui/layout/h;->i(Landroidx/compose/ui/layout/h;)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {v0, v1}, Landroidx/compose/ui/layout/h;->x(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
