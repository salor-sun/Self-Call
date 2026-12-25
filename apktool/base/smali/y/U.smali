.class public final synthetic Ly/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:LT/d;


# direct methods
.method public synthetic constructor <init>(LT/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/U;->q:LT/d;

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/U;->q:LT/d;

    check-cast p1, LK0/r;

    check-cast p2, LK0/t;

    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/layout/WrapContentElement$a;->c(LT/d;LK0/r;LK0/t;)LK0/n;

    move-result-object p1

    return-object p1
.end method
