.class public final synthetic LR2/K5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LD1/b;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(LD1/b;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/K5;->a:LD1/b;

    iput-boolean p2, p0, LR2/K5;->b:Z

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/K5;->a:LD1/b;

    iget-boolean v1, p0, LR2/K5;->b:Z

    check-cast p1, LR2/I6;

    invoke-static {v0, v1, p1}, LR2/D6;->A3(LD1/b;ZLR2/I6;)V

    return-void
.end method
