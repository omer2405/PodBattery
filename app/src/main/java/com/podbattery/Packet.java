package com.podbattery;
final class Packet {
 final int model,left,right,caseLevel,charging;
 Packet(int m,int l,int r,int c,int f){model=m;left=l;right=r;caseLevel=c;charging=f;}
 static int level(int n){return n<=10?n*10:-1;}
 static Packet parse(byte[] b){
  if(b==null||b.length!=27||b[0]!=7||b[1]!=25||b[2]!=1)return null;
  int m=(b[3]&255)<<8|(b[4]&255); if((m&255)!=0x20)return null;
  int l=b[6]&15,r=(b[6]&255)>>4,f=(b[7]&255)>>4;
  if((b[5]&32)==0){int t=l;l=r;r=t;f=(f&~3)|((f&1)<<1)|((f&2)>>1);}
  return new Packet(m,level(l),level(r),level(b[7]&15),f);
 }
 static String display(int n){return n<0?"--":(n==100?"100%":"~"+n+"%");}
}