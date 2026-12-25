.class public final synthetic LBa/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LBa/e;


# direct methods
.method public synthetic constructor <init>(LBa/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/d;->q:LBa/e;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LBa/d;->q:LBa/e;

    invoke-static {v0}, LBa/e;->b(LBa/e;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
