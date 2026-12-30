package com.qanouni.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.text.TextWatcher;
import android.text.Editable;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
    private final int navy = Color.rgb(17, 42, 82);
    private final int pale = Color.rgb(242, 246, 252);
    private final List<String[]> sections = new ArrayList<>();
    private LinearLayout list;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(navy);
        sections.add(new String[]{"الدستور والقانون الدستوري", "مبادئ الدستور، السلطات العامة، والحقوق والحريات."});
        sections.add(new String[]{"القانون المدني", "المعاملات المدنية، الالتزامات، العقود، والتعويض."});
        sections.add(new String[]{"القانون الجنائي", "المبادئ العامة، الجرائم، والعقوبات وفق التشريعات."});
        sections.add(new String[]{"القانون التجاري", "الأعمال التجارية، الشركات، والأوراق التجارية."});
        sections.add(new String[]{"قانون العمل", "علاقات العمل، الحقوق، الواجبات، وتسوية النزاعات."});
        sections.add(new String[]{"قانون الإجراءات", "الإجراءات المدنية والجنائية وطرق التقاضي."});
        showHome();
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setGravity(Gravity.RIGHT);
        t.setTextDirection(View.TEXT_DIRECTION_RTL);
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        return l;
    }

    private void showHome() {
        LinearLayout root = column();
        root.setBackgroundColor(Color.WHITE);
        root.setPadding(dp(20), dp(20), dp(20), dp(20));

        TextView brand = text("قانوني", 30, navy, true);
        root.addView(brand);
        TextView subtitle = text("منصة المعرفة القانونية السودانية", 15, Color.DKGRAY, false);
        LinearLayout.LayoutParams sp = params(-1, -2); sp.topMargin = dp(4);
        root.addView(subtitle, sp);

        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setTextSize(16);
        search.setHint("ابحث في الأقسام القانونية...");
        search.setPadding(dp(14), dp(8), dp(14), dp(8));
        search.setBackgroundColor(pale);
        LinearLayout.LayoutParams ep = params(-1, -2); ep.topMargin = dp(22); ep.bottomMargin = dp(18);
        root.addView(search, ep);

        TextView heading = text("الأقسام القانونية", 20, navy, true);
        root.addView(heading);
        list = column();
        LinearLayout.LayoutParams lp = params(-1, -2); lp.topMargin = dp(10);
        root.addView(list, lp);
        for (String[] item : sections) addSection(item);
        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s,int st,int c,int a) {}
            public void onTextChanged(CharSequence s,int st,int before,int count) {
                list.removeAllViews();
                for (String[] item : sections)
                    if (item[0].contains(s.toString()) || item[1].contains(s.toString())) addSection(item);
            }
            public void afterTextChanged(Editable e) {}
        });

        TextView note = text("ملاحظة: هذه نسخة أولية تنظيمية، وسيتم إدراج النصوص والمراجع القانونية الموثقة لاحقاً.", 13, Color.GRAY, false);
        LinearLayout.LayoutParams np = params(-1, -2); np.topMargin = dp(24);
        root.addView(note, np);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(root);
        setContentView(scroll);
    }

    private void addSection(String[] item) {
        LinearLayout card = column();
        card.setBackgroundColor(pale);
        card.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout.LayoutParams cp = params(-1, -2);
        cp.topMargin = dp(9);
        TextView title = text(item[0], 17, navy, true);
        TextView desc = text(item[1], 13, Color.DKGRAY, false);
        LinearLayout.LayoutParams dp1 = params(-1, -2); dp1.topMargin = dp(5);
        card.addView(title); card.addView(desc, dp1);
        card.setOnClickListener(v -> showDetails(item[0], item[1]));
        list.addView(card, cp);
    }

    private void showDetails(String title, String desc) {
        LinearLayout root = column();
        root.setPadding(dp(20), dp(24), dp(20), dp(20));
        root.setBackgroundColor(Color.WHITE);
        TextView back = text("‹  العودة للأقسام", 16, navy, true);
        back.setOnClickListener(v -> showHome());
        root.addView(back);
        TextView h = text(title, 25, navy, true);
        LinearLayout.LayoutParams hp = params(-1,-2); hp.topMargin = dp(28);
        root.addView(h,hp);
        TextView body = text(desc, 17, Color.DKGRAY, false);
        LinearLayout.LayoutParams bp = params(-1,-2); bp.topMargin = dp(14);
        root.addView(body,bp);
        TextView later = text("سيتم إضافة الشروحات والنصوص القانونية والمراجع وملفات PDF في تحديثات لاحقة.", 15, Color.GRAY, false);
        LinearLayout.LayoutParams lp = params(-1,-2); lp.topMargin = dp(24);
        root.addView(later,lp);
        setContentView(root);
    }

    private LinearLayout.LayoutParams params(int w, int h) {
        return new LinearLayout.LayoutParams(w,h);
    }
    private int dp(int n) { return (int)(n * getResources().getDisplayMetrics().density + 0.5f); }
}
