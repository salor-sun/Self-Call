.class public final synthetic Lm3/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Le3/r;


# direct methods
.method public synthetic constructor <init>(Le3/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm3/k;->q:Le3/r;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lm3/k;->q:Le3/r;

    invoke-static {v0}, Lm3/m$a;->c(Le3/r;)Lg3/a;

    move-result-object v0

    return-object v0
.end method
