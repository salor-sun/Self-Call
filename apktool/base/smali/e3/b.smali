.class public final synthetic Le3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Le3/h;


# direct methods
.method public synthetic constructor <init>(Le3/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/b;->q:Le3/h;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/b;->q:Le3/h;

    invoke-static {v0}, Le3/h;->b(Le3/h;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
