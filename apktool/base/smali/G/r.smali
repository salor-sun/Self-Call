.class public final synthetic LG/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LG/s;


# direct methods
.method public synthetic constructor <init>(LG/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/r;->q:LG/s;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LG/r;->q:LG/s;

    invoke-static {v0}, LG/s;->b0(LG/s;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
