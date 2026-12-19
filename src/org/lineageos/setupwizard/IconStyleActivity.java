/*
 * SPDX-FileCopyrightText: The PenguinOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.setupwizard;

import android.os.Bundle;
import android.provider.Settings;
import android.widget.CompoundButton;
import android.widget.RadioGroup;

public class IconStyleActivity extends BaseSetupWizardActivity {

    private CompoundButton mDock;
    private RadioGroup mQsStyle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setNextText(R.string.next);
        getGlifLayout().setDescriptionText(getString(R.string.nos_icons_description));
        mDock = findViewById(R.id.nos_icons_checkbox);
        findViewById(R.id.nos_icons).setOnClickListener(v -> mDock.toggle());
        mQsStyle = findViewById(R.id.qs_style_radio_group);
        if (savedInstanceState == null) {
            mDock.setChecked(Settings.System.getInt(getContentResolver(),
                    "coloros_dock_enabled", 1) != 0);
            boolean color = Settings.System.getInt(getContentResolver(),
                    Settings.System.QS_PANEL_STYLE, 2) == 2;
            mQsStyle.check(color ? R.id.radio_qs_style_coloros : R.id.radio_qs_style_stock);
        }
    }

    @Override
    protected void onNextPressed() {
        boolean color = mQsStyle.getCheckedRadioButtonId() == R.id.radio_qs_style_coloros;
        Settings.System.putInt(getContentResolver(), "coloros_dock_enabled", mDock.isChecked() ? 1 : 0);
        Settings.System.putInt(getContentResolver(), "infinity_revamped_qs", color ? 4 : 0);
        Settings.System.putInt(getContentResolver(), Settings.System.QS_DUAL_SHADE, color ? 1 : 0);
        Settings.System.putInt(getContentResolver(), Settings.System.QS_PANEL_STYLE, color ? 2 : 0);
        super.onNextPressed();
    }

    @Override
    protected int getLayoutResId() {
        return R.layout.setup_nos_icons;
    }

    @Override
    protected int getTitleResId() {
        return R.string.setup_nos_icons;
    }

    @Override
    protected int getIconResId() {
        return R.drawable.ic_nos_icons;
    }
}
