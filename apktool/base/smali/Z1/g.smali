.class public final synthetic LZ1/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ1/D$c;


# instance fields
.field public final synthetic a:LZ1/h;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LZ1/h;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ1/g;->a:LZ1/h;

    iput-object p2, p0, LZ1/g;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(LZ1/D;LD1/V;)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/g;->a:LZ1/h;

    iget-object v1, p0, LZ1/g;->b:Ljava/lang/Object;

    invoke-static {v0, v1, p1, p2}, LZ1/h;->H(LZ1/h;Ljava/lang/Object;LZ1/D;LD1/V;)V

    return-void
.end method
