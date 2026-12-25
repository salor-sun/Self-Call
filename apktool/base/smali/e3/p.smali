.class public final synthetic Le3/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Le3/r$a;


# direct methods
.method public synthetic constructor <init>(Le3/r$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/p;->q:Le3/r$a;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/p;->q:Le3/r$a;

    invoke-static {v0}, Le3/r$a;->a(Le3/r$a;)Ll3/d;

    move-result-object v0

    return-object v0
.end method
