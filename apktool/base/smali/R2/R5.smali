.class public final synthetic LR2/R5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:F


# direct methods
.method public synthetic constructor <init>(F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LR2/R5;->a:F

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LR2/R5;->a:F

    check-cast p1, LR2/I6;

    invoke-static {v0, p1}, LR2/D6;->i3(FLR2/I6;)V

    return-void
.end method
