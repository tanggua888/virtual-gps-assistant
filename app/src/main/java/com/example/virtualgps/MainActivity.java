package com.example.virtualgps;
import android.app.*; import android.os.*; import android.Manifest; import android.content.*; import android.content.pm.PackageManager; import android.location.*; import android.view.*; import android.widget.*; import java.util.*;
public class MainActivity extends Activity {
 EditText lat,lon,acc; TextView status; Button start,stop; LocationManager lm; Handler h=new Handler(Looper.getMainLooper()); boolean active=false;
 Runnable tick=new Runnable(){public void run(){if(!active)return; try{send(Double.parseDouble(lat.getText().toString()),Double.parseDouble(lon.getText().toString()),Float.parseFloat(acc.getText().toString())); status.setText("模拟运行中\\n纬度："+lat.getText()+"\\n经度："+lon.getText()+"\\n精度："+acc.getText()+" 米"); h.postDelayed(this,1000);}catch(Exception e){halt();status.setText("坐标格式错误或系统拒绝模拟位置。");}}};
 public void onCreate(Bundle b){super.onCreate(b);lm=(LocationManager)getSystemService(LOCATION_SERVICE); LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(32,24,32,24);
 TextView title=new TextView(this);title.setText("虚拟 GPS 助手");title.setTextSize(25);root.addView(title);
 TextView desc=new TextView(this);desc.setText("Android 官方模拟位置测试工具。输入经纬度后开始模拟。");root.addView(desc);
 lat=field("纬度","39.9042");lon=field("经度","116.4074");acc=field("精度（米）","10");
 root.addView(label("纬度"));root.addView(lat);root.addView(label("经度"));root.addView(lon);root.addView(label("水平精度（米）"));root.addView(acc);
 TextView hint=new TextView(this);hint.setText("示例为北京坐标。本原型采用手动输入，不含地图选点。请在开发者选项中将本应用设为模拟位置信息应用。");root.addView(hint);
 start=new Button(this);start.setText("开始模拟");root.addView(start);stop=new Button(this);stop.setText("停止模拟");stop.setEnabled(false);root.addView(stop);
 status=new TextView(this);status.setText("尚未启动");root.addView(status);
 TextView warning=new TextView(this);warning.setText("仅用于自有或获授权设备测试。第三方应用可能识别或拒绝模拟位置；本工具不隐藏模拟标记或绕过真实性校验。");root.addView(warning);
 start.setOnClickListener(v->begin());stop.setOnClickListener(v->halt());setContentView(root);
 if(checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION},1);
 }
 EditText field(String hint,String value){EditText e=new EditText(this);e.setSingleLine(true);e.setHint(hint);e.setText(value);e.setInputType(8194|4096);return e;}
 TextView label(String s){TextView t=new TextView(this);t.setText(s);return t;}
 void begin(){try{double a=Double.parseDouble(lat.getText().toString()),o=Double.parseDouble(lon.getText().toString());float r=Float.parseFloat(acc.getText().toString());if(a< -90||a>90||o< -180||o>180||r<=0)throw new Exception();
 if(checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)!=PackageManager.PERMISSION_GRANTED){requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION},1);status.setText("请授予精确位置权限");return;}
 try{lm.removeTestProvider("gps");}catch(Exception ignored){}
 lm.addTestProvider("gps",false,false,false,false,true,true,true,Criteria.POWER_LOW,Criteria.ACCURACY_FINE);lm.setTestProviderEnabled("gps",true);active=true;start.setEnabled(false);stop.setEnabled(true);tick.run();
 }catch(SecurityException e){status.setText("系统拒绝操作。请在开发者选项中选择“虚拟 GPS 助手”作为模拟位置信息应用。");}catch(Exception e){status.setText("输入无效：请检查经纬度和精度。");}}
 void send(double a,double o,float r){Location x=new Location("gps");x.setLatitude(a);x.setLongitude(o);x.setAccuracy(r);x.setTime(System.currentTimeMillis());x.setElapsedRealtimeNanos(SystemClock.elapsedRealtimeNanos());lm.setTestProviderLocation("gps",x);}
 void halt(){active=false;h.removeCallbacks(tick);try{lm.setTestProviderEnabled("gps",false);lm.removeTestProvider("gps");}catch(Exception ignored){} if(start!=null)start.setEnabled(true);if(stop!=null)stop.setEnabled(false);if(status!=null)status.setText("模拟已停止");}
 protected void onDestroy(){halt();super.onDestroy();}
}
