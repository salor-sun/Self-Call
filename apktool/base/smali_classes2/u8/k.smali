.class public final synthetic Lu8/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lu8/m;


# direct methods
.method public synthetic constructor <init>(Lu8/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu8/k;->q:Lu8/m;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lu8/k;->q:Lu8/m;

    invoke-static {v0}, Lu8/m;->b(Lu8/m;)LMa/D;

    move-result-object v0

    return-object v0
.end method
