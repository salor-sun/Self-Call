.class public final synthetic LP/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LP/d;


# direct methods
.method public synthetic constructor <init>(LP/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP/c;->q:LP/d;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LP/c;->q:LP/d;

    invoke-static {v0}, LP/d;->b(LP/d;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
