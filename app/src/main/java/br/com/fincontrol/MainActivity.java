package br.com.fincontrol;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebChromeClient;
import android.view.WindowInsets;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b) { super.onCreate(b); WebView w=new WebView(this); w.setBackgroundColor(0xff101820); w.getSettings().setJavaScriptEnabled(true); w.getSettings().setDomStorageEnabled(true); w.setWebChromeClient(new WebChromeClient()); setContentView(w); if(android.os.Build.VERSION.SDK_INT>=35) w.setOnApplyWindowInsetsListener((v,i)->{android.graphics.Insets s=i.getInsets(WindowInsets.Type.systemBars());v.setPadding(s.left,s.top,s.right,s.bottom);return i;}); w.loadUrl("file:///android_asset/index.html"); }
}