package com.podbattery;
import android.content.*;
final class Store {
 static SharedPreferences prefs(Context c){return c.getSharedPreferences("pods",0);}
 static String data(Context c){SharedPreferences p=prefs(c);long t=p.getLong("time",0); if(t==0)return "No reading yet"; return p.getString("data","")+"\nLast seen: "+new java.text.SimpleDateFormat("HH:mm:ss",java.util.Locale.getDefault()).format(new java.util.Date(t));}
}