.class Ld5/c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh5/n$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld5/c;-><init>(Ld4/d;Lh5/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ld5/c;


# direct methods
.method constructor <init>(Ld5/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld5/c$a;->a:Ld5/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Z)V
    .locals 0

    .line 1
    check-cast p1, Ld4/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Ld5/c$a;->b(Ld4/d;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Ld4/d;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ld5/c$a;->a:Ld5/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ld5/c;->f(Ld4/d;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
