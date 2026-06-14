// 1. Go to "Java N-IDE" or "Dcoder" from your phone's browser (or install the app).
// 2. Create a new Android Project.
// 3. Replace MainActivity.java with this code:

package com.example.popupbuilder;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Create a simple button to trigger the popup
        Button btn = new Button(this);
        btn.setText("Show Custom Popup");
        btn.setOnClickListener(v -> showModPopup());
        setContentView(btn);
    }

    private void showModPopup() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        
        // --- Custom Title (Like in your Aadil popup) ---
        TextView titleView = new TextView(this);
        titleView.setText(Html.fromHtml("<b><font color='#00FF00'><u>⚡ Mod Test</u></font></b>"));
        titleView.setPadding(40, 40, 40, 40);
        titleView.setGravity(1); // Center
        titleView.setTextSize(20);
        
        // --- Custom Message (Like in your Aadil popup) ---
        TextView messageView = new TextView(this);
        messageView.setText(Html.fromHtml(
            "<font color='#FFFF00'>✅ Popup Builder Works!</font><br/><br/>" +
            "<i><font color='#00FFFF'>This is a test of the custom alert dialog.</font></i><br/><br/>" +
            "<a href='https://www.google.com'>👉 Clickable Link Test 👈</a>"
        ));
        messageView.setPadding(40, 40, 40, 40);
        messageView.setGravity(1);
        messageView.setTextSize(16);
        messageView.setMovementMethod(LinkMovementMethod.getInstance()); // Makes links clickable
        
        // --- Button Text (Like in your Aadil popup) ---
        builder.setCustomTitle(titleView);
        builder.setView(messageView);
        builder.setPositiveButton(Html.fromHtml("<b><font color='#FF0000'>Start Mod</font></b>"), null);
        builder.setCancelable(false); // User must press button
        
        builder.show();
    }
}
