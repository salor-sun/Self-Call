.class public final synthetic LZ1/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LZ1/L$a;

.field public final synthetic b:LZ1/D$b;

.field public final synthetic c:LZ1/B;


# direct methods
.method public synthetic constructor <init>(LZ1/L$a;LZ1/D$b;LZ1/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ1/J;->a:LZ1/L$a;

    iput-object p2, p0, LZ1/J;->b:LZ1/D$b;

    iput-object p3, p0, LZ1/J;->c:LZ1/B;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LZ1/J;->a:LZ1/L$a;

    iget-object v1, p0, LZ1/J;->b:LZ1/D$b;

    iget-object v2, p0, LZ1/J;->c:LZ1/B;

    check-cast p1, LZ1/L;

    invoke-static {v0, v1, v2, p1}, LZ1/L$a;->d(LZ1/L$a;LZ1/D$b;LZ1/B;LZ1/L;)V

    return-void
.end method
