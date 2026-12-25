.class public final Lo0/S$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo0/S;->V0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm0/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:I

.field final synthetic c:Ljava/util/Map;

.field final synthetic d:Lkotlin/jvm/functions/Function1;

.field final synthetic e:Lkotlin/jvm/functions/Function1;

.field final synthetic f:Lo0/S;


# direct methods
.method constructor <init>(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lo0/S;)V
    .locals 0

    .line 1
    iput p1, p0, Lo0/S$e;->a:I

    .line 2
    .line 3
    iput p2, p0, Lo0/S$e;->b:I

    .line 4
    .line 5
    iput-object p3, p0, Lo0/S$e;->c:Ljava/util/Map;

    .line 6
    .line 7
    iput-object p4, p0, Lo0/S$e;->d:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, Lo0/S$e;->e:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    iput-object p6, p0, Lo0/S$e;->f:Lo0/S;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public A()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/S$e;->d:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lo0/S$e;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public getWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lo0/S$e;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public y()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/S$e;->c:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public z()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/S$e;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iget-object v1, p0, Lo0/S$e;->f:Lo0/S;

    .line 4
    .line 5
    invoke-virtual {v1}, Lo0/S;->s1()Landroidx/compose/ui/layout/m$a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method
