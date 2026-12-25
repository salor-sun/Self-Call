.class public final synthetic LR2/Y5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LD1/G;


# direct methods
.method public synthetic constructor <init>(LD1/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/Y5;->a:LD1/G;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/Y5;->a:LD1/G;

    check-cast p1, LR2/I6;

    invoke-static {v0, p1}, LR2/D6;->o2(LD1/G;LR2/I6;)V

    return-void
.end method
