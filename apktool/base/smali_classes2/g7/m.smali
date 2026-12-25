.class public final synthetic Lg7/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg7/M$b;


# instance fields
.field public final synthetic a:Lg7/M;

.field public final synthetic b:LY6/o;


# direct methods
.method public synthetic constructor <init>(Lg7/M;LY6/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg7/m;->a:Lg7/M;

    iput-object p2, p0, Lg7/m;->b:LY6/o;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lg7/m;->a:Lg7/M;

    iget-object v1, p0, Lg7/m;->b:LY6/o;

    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    invoke-static {v0, v1, p1}, Lg7/M;->J(Lg7/M;LY6/o;Landroid/database/sqlite/SQLiteDatabase;)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
