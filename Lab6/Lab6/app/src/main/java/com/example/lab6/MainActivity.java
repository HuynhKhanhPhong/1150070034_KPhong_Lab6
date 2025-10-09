package com.example.lab6;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.*;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class MainActivity extends AppCompatActivity {

    private ImageView ivUitLogo;

    // Các nút Fade + Blink
    private Button btnFadeInXml, btnFadeOutXml, btnBlinkXml;

    // Các nút Animation XML
    private Button btnZoomInXml, btnZoomOutXml, btnRotateXml, btnMoveXml, btnSlideUpXml, btnBounceXml, btnCombineXml;

    // Các nút Animation Code
    private Button btnFadeInCode, btnFadeOutCode,btnBlinkCode,btnZoomInCode, btnZoomOutCode, btnRotateCode, btnMoveCode, btnSlideUpCode, btnBounceCode, btnCombineCode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewPager2 viewPager = findViewById(R.id.viewPager);
        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);

        // Ánh xạ ImageView
        ivUitLogo = findViewById(R.id.iv_uit_logo);

        // ========== ÁNH XẠ CÁC NÚT ==========
        btnFadeInXml = findViewById(R.id.btn_fade_in_xml);
        btnFadeOutXml = findViewById(R.id.btn_fade_out_xml);
        btnBlinkXml = findViewById(R.id.btn_blink_xml);

        btnZoomInXml = findViewById(R.id.btn_zoom_in_xml);
        btnZoomOutXml = findViewById(R.id.btn_zoom_out_xml);
        btnRotateXml = findViewById(R.id.btn_rotate_xml);
        btnMoveXml = findViewById(R.id.btn_move_xml);
        btnSlideUpXml = findViewById(R.id.btn_slide_up_xml);
        btnBounceXml = findViewById(R.id.btn_bounce_xml);
        btnCombineXml = findViewById(R.id.btn_combine_xml);

        btnBlinkCode = findViewById(R.id.btn_blink_code);
        btnFadeInCode = findViewById(R.id.btn_fade_in_code);
        btnFadeOutCode = findViewById(R.id.btn_fade_out_code);
        btnZoomInCode = findViewById(R.id.btn_zoom_in_code);
        btnZoomOutCode = findViewById(R.id.btn_zoom_out_code);
        btnRotateCode = findViewById(R.id.btn_rotate_code);
        btnMoveCode = findViewById(R.id.btn_move_code);
        btnSlideUpCode = findViewById(R.id.btn_slide_up_code);
        btnBounceCode = findViewById(R.id.btn_bounce_code);
        btnCombineCode = findViewById(R.id.btn_combine_code);

        // ========== XỬ LÝ ANIMATION QUA XML ==========
        btnFadeInXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_fade_in));
        btnFadeOutXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_amin_fade_out));
        btnBlinkXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_blink));

        btnZoomInXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_zoom_in));
        btnZoomOutXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_zoom_out));
        btnRotateXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_rotate));
        btnMoveXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_move));
        btnSlideUpXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_slide_up));
        btnBounceXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_bounce));
        btnCombineXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_combine));

        // ========== XỬ LÝ ANIMATION TẠO TRỰC TIẾP TRONG CODE ==========
        // Blink
        btnBlinkCode.setOnClickListener(v -> {
            AlphaAnimation anim = new AlphaAnimation(0.0f, 1.0f);
            anim.setDuration(200);                  // mỗi lần nhấp nháy 200ms
            anim.setStartOffset(20);                // delay chút xíu
            anim.setRepeatMode(Animation.REVERSE);  // đảo ngược (từ mờ -> sáng -> mờ)
            anim.setRepeatCount(5);                 // số lần nhấp nháy (5 lần)
            ivUitLogo.startAnimation(anim);
        });
        // Fade In (code)
        btnFadeInCode.setOnClickListener(v -> {
            AlphaAnimation anim = new AlphaAnimation(0f, 1f);
            anim.setDuration(800);        // thời gian (ms)
            anim.setFillAfter(true);      // giữ trạng thái sau khi chạy
            ivUitLogo.startAnimation(anim);
        });

        // Fade Out (code)
        btnFadeOutCode.setOnClickListener(v -> {
            AlphaAnimation anim = new AlphaAnimation(1f, 0f);
            anim.setDuration(800);
            anim.setFillAfter(true);
            ivUitLogo.startAnimation(anim);
        });
        btnZoomInCode.setOnClickListener(v -> {
            ScaleAnimation anim = new ScaleAnimation(
                    1.0f, 2.0f, 1.0f, 2.0f,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f);
            anim.setDuration(1000);
            ivUitLogo.startAnimation(anim);
        });

        btnZoomOutCode.setOnClickListener(v -> {
            ScaleAnimation anim = new ScaleAnimation(
                    2.0f, 1.0f, 2.0f, 1.0f,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f);
            anim.setDuration(1000);
            ivUitLogo.startAnimation(anim);
        });

        btnRotateCode.setOnClickListener(v -> {
            RotateAnimation anim = new RotateAnimation(0, 360,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f);
            anim.setDuration(1000);
            ivUitLogo.startAnimation(anim);
        });

        btnMoveCode.setOnClickListener(v -> {
            TranslateAnimation anim = new TranslateAnimation(0, 200, 0, 0);
            anim.setDuration(1000);
            ivUitLogo.startAnimation(anim);
        });

        btnSlideUpCode.setOnClickListener(v -> {
            TranslateAnimation anim = new TranslateAnimation(0, 0, 500, 0);
            anim.setDuration(1000);
            ivUitLogo.startAnimation(anim);
        });

        btnBounceCode.setOnClickListener(v -> {
            TranslateAnimation anim = new TranslateAnimation(0, 0, 0, -300);
            anim.setDuration(500);
            anim.setInterpolator(new BounceInterpolator());
            ivUitLogo.startAnimation(anim);
        });

        btnCombineCode.setOnClickListener(v -> {
            AnimationSet set = new AnimationSet(true);

            RotateAnimation rotate = new RotateAnimation(0, 360,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f);
            rotate.setDuration(1000);

            ScaleAnimation scale = new ScaleAnimation(
                    1f, 1.5f, 1f, 1.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f);
            scale.setDuration(1000);

            set.addAnimation(rotate);
            set.addAnimation(scale);

            ivUitLogo.startAnimation(set);
        });

        // Nếu muốn click logo để mở Activity mới
        ivUitLogo.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(i);
            overridePendingTransition(R.anim.activity_anim_fade_in, R.anim.activity_amin_fade_out);
        });
    }

    private void startXmlAnim(int animRes) {
        Animation anim = AnimationUtils.loadAnimation(getApplicationContext(), animRes);
        ivUitLogo.startAnimation(anim);
    }
}
