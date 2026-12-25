.class public final synthetic LR2/M2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/S2$a;


# instance fields
.field public final synthetic a:LR2/P6;

.field public final synthetic b:LD1/N$b;


# direct methods
.method public synthetic constructor <init>(LR2/P6;LD1/N$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/M2;->a:LR2/P6;

    iput-object p2, p0, LR2/M2;->b:LD1/N$b;

    return-void
.end method


# virtual methods
.method public final a(LR2/N1;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/M2;->a:LR2/P6;

    iget-object v1, p0, LR2/M2;->b:LD1/N$b;

    invoke-static {v0, v1, p1}, LR2/S2;->y2(LR2/P6;LD1/N$b;LR2/N1;)V

    return-void
.end method
