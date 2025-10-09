package com.example.lab6;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.*;
import android.widget.Button;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FirstFragment extends Fragment {

    private ImageView ivUitLogo;

    private Button btnFadeInXml, btnFadeOutXml, btnBlinkXml;
    private Button btnZoomInXml, btnZoomOutXml, btnRotateXml, btnMoveXml, btnSlideUpXml, btnBounceXml, btnCombineXml;
    private Button btnFadeInCode, btnFadeOutCode, btnBlinkCode, btnZoomInCode, btnZoomOutCode, btnRotateCode, btnMoveCode, btnSlideUpCode, btnBounceCode, btnCombineCode;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_first, container, false);

        // ánh xạ view
        ivUitLogo = root.findViewById(R.id.iv_uit_logo);
        btnFadeInXml = root.findViewById(R.id.btn_fade_in_xml);
        btnFadeOutXml = root.findViewById(R.id.btn_fade_out_xml);
        btnBlinkXml = root.findViewById(R.id.btn_blink_xml);
        // ... ánh xạ các nút còn lại như MainActivity

        // thêm logic animation giống MainActivity
        btnFadeInXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_fade_in));
        btnFadeOutXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_amin_fade_out));
        btnBlinkXml.setOnClickListener(v -> startXmlAnim(R.anim.activity_anim_blink));
        // ... copy toàn bộ xử lý code anim y hệt MainActivity

        return root;
    }

    private void startXmlAnim(int animRes) {
        Animation anim = AnimationUtils.loadAnimation(getContext(), animRes);
        ivUitLogo.startAnimation(anim);
    }
}
