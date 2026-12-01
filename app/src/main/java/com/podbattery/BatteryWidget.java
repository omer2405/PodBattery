package com.podbattery;
import android.app.*;import android.appwidget.*;import android.content.*;import android.widget.*;
public class BatteryWidget extends AppWidgetProvider {
 static void update(Context c){AppWidgetManager m=AppWidgetManager.getInstance(c);for(int id:m.getAppWidgetIds(new ComponentName(c,BatteryWidget.class))){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);v.setTextViewText(R.id.widget_data,Store.data(c));v.setOnClickPendingIntent(R.id.widget_data,PendingIntent.getActivity(c,0,new Intent(c,MainActivity.class),PendingIntent.FLAG_IMMUTABLE));m.updateAppWidget(id,v);}}
 @Override public void onUpdate(Context c,AppWidgetManager m,int[] ids){update(c);}
}