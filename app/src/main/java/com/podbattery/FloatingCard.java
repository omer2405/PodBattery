package com.podbattery;
import android.content.Context;import android.graphics.PixelFormat;import android.os.*;import android.provider.Settings;import android.view.*;import android.widget.FrameLayout;
final class FloatingCard {
 final Context context;final WindowManager manager;final Handler main=new Handler(Looper.getMainLooper());FrameLayout window;
 final Runnable timeout=()->dismiss();
 FloatingCard(Context c){context=c;manager=c.getSystemService(WindowManager.class);}
 boolean isVisible(){return window!=null;}
 void show(Packet p){if(window!=null||!Settings.canDrawOverlays(context)||manager==null)return;try{window=new FrameLayout(context);window.addView(PodCard.create(context,p,false,()->dismiss()));WindowManager.LayoutParams params=new WindowManager.LayoutParams(-1,-2,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,PixelFormat.TRANSLUCENT);params.gravity=Gravity.BOTTOM|Gravity.CENTER_HORIZONTAL;manager.addView(window,params);window.setTranslationY(100);window.setAlpha(0);window.animate().translationY(0).alpha(1).setDuration(220).start();main.postDelayed(timeout,8000);}catch(RuntimeException e){dismiss();}}
 void update(Packet p){if(window==null)return;window.removeAllViews();window.addView(PodCard.create(context,p,false,()->dismiss()));}
 void dismiss(){main.removeCallbacks(timeout);if(window!=null){try{manager.removeView(window);}catch(RuntimeException ignored){}window=null;}}
}