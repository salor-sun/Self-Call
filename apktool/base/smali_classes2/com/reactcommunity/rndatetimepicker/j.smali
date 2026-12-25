.class public final synthetic Lcom/reactcommunity/rndatetimepicker/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/DatePicker$OnDateChangedListener;


# instance fields
.field public final synthetic q:Landroid/os/Bundle;

.field public final synthetic r:J

.field public final synthetic s:J

.field public final synthetic t:Landroid/widget/DatePicker;


# direct methods
.method public synthetic constructor <init>(Landroid/os/Bundle;JJLandroid/widget/DatePicker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/reactcommunity/rndatetimepicker/j;->q:Landroid/os/Bundle;

    iput-wide p2, p0, Lcom/reactcommunity/rndatetimepicker/j;->r:J

    iput-wide p4, p0, Lcom/reactcommunity/rndatetimepicker/j;->s:J

    iput-object p6, p0, Lcom/reactcommunity/rndatetimepicker/j;->t:Landroid/widget/DatePicker;

    return-void
.end method


# virtual methods
.method public final onDateChanged(Landroid/widget/DatePicker;III)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/j;->q:Landroid/os/Bundle;

    iget-wide v1, p0, Lcom/reactcommunity/rndatetimepicker/j;->r:J

    iget-wide v3, p0, Lcom/reactcommunity/rndatetimepicker/j;->s:J

    iget-object v5, p0, Lcom/reactcommunity/rndatetimepicker/j;->t:Landroid/widget/DatePicker;

    move-object v6, p1

    move v7, p2

    move v8, p3

    move v9, p4

    invoke-static/range {v0 .. v9}, Lcom/reactcommunity/rndatetimepicker/k;->n2(Landroid/os/Bundle;JJLandroid/widget/DatePicker;Landroid/widget/DatePicker;III)V

    return-void
.end method
