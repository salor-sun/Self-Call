.class public final synthetic Lu9/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lu9/j;


# direct methods
.method public synthetic constructor <init>(Lu9/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu9/i;->q:Lu9/j;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lu9/i;->q:Lu9/j;

    invoke-static {v0}, Lu9/j;->n(Lu9/j;)LO8/g;

    move-result-object v0

    return-object v0
.end method
