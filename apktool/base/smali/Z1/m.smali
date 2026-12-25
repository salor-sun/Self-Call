.class public final synthetic LZ1/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La8/q;


# instance fields
.field public final synthetic q:Ljava/lang/Class;

.field public final synthetic r:LI1/f$a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;LI1/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ1/m;->q:Ljava/lang/Class;

    iput-object p2, p0, LZ1/m;->r:LI1/f$a;

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/m;->q:Ljava/lang/Class;

    iget-object v1, p0, LZ1/m;->r:LI1/f$a;

    invoke-static {v0, v1}, LZ1/r$a;->a(Ljava/lang/Class;LI1/f$a;)LZ1/D$a;

    move-result-object v0

    return-object v0
.end method
