.class public final synthetic LZ1/Y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ1/Q$a;


# instance fields
.field public final synthetic a:Lh2/u;


# direct methods
.method public synthetic constructor <init>(Lh2/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ1/Y;->a:Lh2/u;

    return-void
.end method


# virtual methods
.method public final a(LM1/K1;)LZ1/Q;
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/Y;->a:Lh2/u;

    invoke-static {v0, p1}, LZ1/X$b;->g(Lh2/u;LM1/K1;)LZ1/Q;

    move-result-object p1

    return-object p1
.end method
