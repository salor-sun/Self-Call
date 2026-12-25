.class public final synthetic LZ1/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh2/u;


# instance fields
.field public final synthetic b:LZ1/r;

.field public final synthetic c:LD1/v;


# direct methods
.method public synthetic constructor <init>(LZ1/r;LD1/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ1/l;->b:LZ1/r;

    iput-object p2, p0, LZ1/l;->c:LD1/v;

    return-void
.end method


# virtual methods
.method public final f()[Lh2/p;
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/l;->b:LZ1/r;

    iget-object v1, p0, LZ1/l;->c:LD1/v;

    invoke-static {v0, v1}, LZ1/r;->g(LZ1/r;LD1/v;)[Lh2/p;

    move-result-object v0

    return-object v0
.end method
