package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class SupportTipsActivity extends AppCompatActivity {

    LinearLayout tipsContainer, faqsContainer;
    Button btnCall, btnEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_support_tips);

        tipsContainer = findViewById(R.id.tipsContainer);
        faqsContainer = findViewById(R.id.faqsContainer);
        btnCall = findViewById(R.id.btnCall);
        btnEmail = findViewById(R.id.btnEmail);

        // --- Create and add Maintenance Tips cards programmatically ---
        List<Tip> tips = new ArrayList<>();
        tips.add(new Tip("Clean Your Device Regularly", "Dust and debris can cause overheating and performance issues. Use a soft, lint-free cloth to clean your device\'s exterior, and compressed air to clear out ports and vents."));
        tips.add(new Tip("Update Your Software", "Software updates often include security patches and performance improvements. Always keep your operating system and applications up to date."));
        tips.add(new Tip("Manage Your Storage", "A nearly full storage drive can slow down your device. Regularly delete unnecessary files and apps, and consider using cloud storage for photos and documents."));

        for (Tip tip : tips) {
            addTipCardToLayout(tipsContainer, tip);
        }

        // --- Create and add FAQs cards programmatically ---
        List<Tip> faqs = new ArrayList<>();
        faqs.add(new Tip("How long will my repair take?", "Most common repairs, such as screen or battery replacements, are completed within 1-2 business days. More complex issues may take longer, but we will always provide an estimated timeframe."));
        faqs.add(new Tip("Is there a warranty on repairs?", "Yes, all our repairs come with a 90-day warranty that covers the parts we replaced and the labor performed."));

        for (Tip faq : faqs) {
            addTipCardToLayout(faqsContainer, faq);
        }

        // --- Setup Contact Buttons ---
        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:1234567890")); // Example phone number
            startActivity(intent);
        });

        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:support@techcare.com")); // Example email
            startActivity(intent);
        });
    }

    // Helper method to create and add a tip/faq card to a layout
    private void addTipCardToLayout(LinearLayout container, final Tip tip) {
        LayoutInflater inflater = LayoutInflater.from(this);
        View cardView = inflater.inflate(R.layout.list_item_tip, container, false);

        TextView txtTipTitle = cardView.findViewById(R.id.txtTipTitle);
        TextView txtTipDescription = cardView.findViewById(R.id.txtTipDescription);
        LinearLayout expandableLayout = cardView.findViewById(R.id.expandableLayout);
        RelativeLayout titleLayout = cardView.findViewById(R.id.titleLayout);
        ImageView imgArrow = cardView.findViewById(R.id.imgArrow);

        txtTipTitle.setText(tip.getTitle());
        txtTipDescription.setText(tip.getDescription());

        // Set initial state
        boolean isExpanded = tip.isExpanded();
        expandableLayout.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
        imgArrow.setRotation(isExpanded ? 180 : 0);

        titleLayout.setOnClickListener(v -> {
            tip.setExpanded(!tip.isExpanded());
            if (tip.isExpanded()) {
                expandableLayout.setVisibility(View.VISIBLE);
                imgArrow.animate().rotation(180).setDuration(300).start();
            } else {
                expandableLayout.setVisibility(View.GONE);
                imgArrow.animate().rotation(0).setDuration(300).start();
            }
        });

        container.addView(cardView);
    }
}
