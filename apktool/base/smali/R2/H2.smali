.class public final synthetic LR2/H2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/S2$a;


# instance fields
.field public final synthetic a:LR2/H6;

.field public final synthetic b:LR2/H6$c;


# direct methods
.method public synthetic constructor <init>(LR2/H6;LR2/H6$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/H2;->a:LR2/H6;

    iput-object p2, p0, LR2/H2;->b:LR2/H6$c;

    return-void
.end method


# virtual methods
.method public final a(LR2/N1;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/H2;->a:LR2/H6;

    iget-object v1, p0, LR2/H2;->b:LR2/H6$c;

    invoke-static {v0, v1, p1}, LR2/S2;->z(LR2/H6;LR2/H6$c;LR2/N1;)V

    return-void
.end method
