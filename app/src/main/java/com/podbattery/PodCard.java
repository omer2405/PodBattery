package com.podbattery;
import android.content.Context;import android.graphics.*;import android.graphics.drawable.GradientDrawable;import android.view.*;import android.widget.*;
final class PodCard {
 static int dp(Context c,float n){return (int)(n*c.getResources().getDisplayMetrics().density+.5f);}
 static GradientDrawable bg(int color,float r,Context c){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(c,r));return d;}
 static TextView label(Context c,String s,int size,int color){TextView t=new TextView(c);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.CENTER);return t;}
 static View create(Context c,Packet p,boolean demo,Runnable dismiss){
 LinearLayout outer=new LinearLayout(c);outer.setOrientation(1);outer.setPadding(dp(c,12),0,dp(c,12),dp(c,18));
 LinearLayout box=new LinearLayout(c);box.setOrientation(1);box.setGravity(Gravity.CENTER_HORIZONTAL);box.setPadding(dp(c,18),dp(c,14),dp(c,18),dp(c,18));box.setBackground(bg(0xfffafafa,30,c));outer.addView(box,new LinearLayout.LayoutParams(-1,-2));
 View handle=new View(c);handle.setBackground(bg(0xffd1d1d6,3,c));box.addView(handle,new LinearLayout.LayoutParams(dp(c,36),dp(c,4)));
 TextView title=label(c,demo?"AirPods - preview":"AirPods",23,0xff151518);title.setTypeface(null,Typeface.BOLD);title.setPadding(0,dp(c,14),0,dp(c,5));box.addView(title);
 LinearLayout row=new LinearLayout(c);row.setGravity(Gravity.CENTER);box.addView(row,new LinearLayout.LayoutParams(-1,-2));
 int[] levels={p.left,p.right,p.caseLevel};String[] names={"Left","Right","Case"};
 for(int i=0;i<3;i++){LinearLayout col=new LinearLayout(c);col.setGravity(Gravity.CENTER);col.setOrientation(1);row.addView(col,new LinearLayout.LayoutParams(0,-2,1));col.addView(new Bud(c,i),new LinearLayout.LayoutParams(dp(c,76),dp(c,92)));TextView pct=label(c,Packet.display(levels[i])+((p.charging&(1<<i))!=0?" ⚡":""),21,0xff171719);pct.setTypeface(null,Typeface.BOLD);col.addView(pct);col.addView(label(c,names[i],13,0xff66666d));}
 TextView note=label(c,demo?"Sample data only":"Nearby BLE signal · approximate levels",12,0xff77777e);note.setPadding(0,dp(c,12),0,dp(c,10));box.addView(note);
 TextView done=label(c,"Done",17,0xffffffff);done.setBackground(bg(0xff007aff,16,c));done.setOnClickListener(v->dismiss.run());box.addView(done,new LinearLayout.LayoutParams(-1,dp(c,48)));return outer;}
 static final class Bud extends View{final Paint p=new Paint(3);final int type;Bud(Context c,int type){super(c);this.type=type;}void round(Canvas c,float l,float t,float r,float b,float rad,int color){p.setColor(color);c.drawRoundRect(l,t,r,b,rad,rad,p);}
 @Override protected void onDraw(Canvas c){super.onDraw(c);c.save();c.scale(getWidth()/80f,getHeight()/96f);if(type==2){round(c,6,31,74,78,15,0xffdbdde0);round(c,8,29,72,75,14,0xfff0f1f3);round(c,8,29,72,49,12,0xffffffff);p.setColor(0xffc5c6ca);p.setStrokeWidth(1);c.drawLine(9,50,71,50,p);p.setColor(0xff34c759);c.drawCircle(40,60,2,p);}else{if(type==1){c.translate(80,0);c.scale(-1,1);}round(c,37,29,49,83,6,0xffd9dade);round(c,38,28,47,80,5,0xfff4f4f6);round(c,20,13,57,49,17,0xffdbdce0);round(c,21,12,56,46,17,0xffffffff);round(c,16,21,29,35,6,0xffd2d3d6);round(c,25,22,32,35,3,0xff333439);}c.restore();}}
}