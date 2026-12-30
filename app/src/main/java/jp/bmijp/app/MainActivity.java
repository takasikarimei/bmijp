package jp.bmijp.app;
import android.app.Activity; import android.os.Bundle; import android.view.View;
import android.widget.*; import android.graphics.Color;

public class MainActivity extends Activity {

  protected void onCreate(Bundle saved){ super.onCreate(saved);
    LinearLayout l=root(); l.addView(tv("BMI計算JP",28));
    final EditText h=et("身長 cm"); h.setInputType(8194); l.addView(h);
    final EditText w=et("体重 kg"); w.setInputType(8194); l.addView(w);
    final TextView out=tv("",24); Button b=btn("計算"); l.addView(b); l.addView(out); setContentView(l);
    b.setOnClickListener(v->{ double hh=num(h)/100, ww=num(w);
      if(!Double.isFinite(hh)||!Double.isFinite(ww)||hh<=0||ww<=0){ out.setText("数値を入れてね"); return; }
      double bmi=ww/(hh*hh);
      String cat=bmi<18.5?"低体重":bmi<25?"普通体重":bmi<30?"肥満(1度)":bmi<35?"肥満(2度)":bmi<40?"肥満(3度)":"肥満(4度)";
      out.setText(String.format("BMI: %.1f（%s）\n標準体重: %.1f kg",bmi,cat,22*hh*hh)); });
  }

    LinearLayout root(){ LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL);
      l.setPadding(48,64,48,48); l.setBackgroundColor(0xFF121212); return l; }
    TextView tv(String s,float sz){ TextView t=new TextView(this); t.setText(s); t.setTextSize(sz);
      t.setTextColor(0xFFFFFFFF); t.setPadding(0,16,0,16); return t; }
    EditText et(String hint){ EditText e=new EditText(this); e.setHint(hint);
      e.setHintTextColor(0xFF888888); e.setTextColor(0xFFFFFFFF); e.setTextSize(20); return e; }
    Button btn(String s){ Button b=new Button(this); b.setText(s); b.setTextSize(18); return b; }
    double num(EditText e){ try{ return Double.parseDouble(e.getText().toString().trim()); }catch(Exception ex){ return Double.NaN; } }

}
