package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

import javax.swing.border.LineBorder;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;

/**
 * <p>[概 要] ウィザード画面汎用ステップ</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p></p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/09 胡 佳平 初版
 */
public class StepPanel extends BasePanel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StepPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 現在のステップ
     */
    public static final int ICON_TYPE_NOW = 0;
    /**
     * 未設定ステップ
     */
    public static final int ICON_TYPE_BEFORE = 1;
    /**
     * 設定済みステップ
     */
    public static final int ICON_TYPE_AFTER = 2;
    /**
     * 設定不可ステップ
     */
    public static final int ICON_TYPE_DISABLE = 9;
    /**
     * 不必須のステップ
     */
    public static final int ICON_TYPE_UNNECESSARY = 3;

    /**
     * IconPanel
     */
    private IconPanel[] stepIcon = null;
    /**
     * 設定の種別です。
     */
    private int[] panelType = null;
    /***
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param r ステップパネルsize
     * @param stepPanelTitle Title
     * @param stepName 名前
     * @param panelType 種別
     */
    public StepPanel(Rectangle r, String stepPanelTitle, String[] stepName, int[] panelType) {
        super();

        this.panelType = panelType;

        this.setBounds(r);
        this.setBackground(ScreenColorConstants.BACK_STEP);
        this.setLayout(null);

        BaseLabel stepTitle = new BaseLabel();
        stepTitle.setText(stepPanelTitle);
        stepTitle.setBounds(5, 10, 200, 15);
        this.add(stepTitle, null);

        IconPanel misetteiPanel = new IconPanel(ICON_TYPE_BEFORE);
        misetteiPanel.setBounds(5, r.height - 20, 17, 17);
        BaseLabel misetteiLabel = new BaseLabel();
        misetteiLabel.setBounds(24, r.height - 20, 50, 15);
        misetteiLabel.setText("未設定");

        IconPanel setteizumiPanel = new IconPanel(ICON_TYPE_AFTER);
        setteizumiPanel.setBounds(75, r.height - 20, 17, 17);
        BaseLabel setteizumiLabel = new BaseLabel();
        setteizumiLabel.setBounds(95, r.height - 20, 100, 15);
        setteizumiLabel.setText("設定済み");

        this.add(misetteiPanel, null);
        this.add(setteizumiPanel, null);
        this.add(misetteiLabel, null);
        this.add(setteizumiLabel, null);

        setStepName(stepName, panelType);
    }

    /**
     * <p>[概 要] パネル具体内容を設定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param stepName 名前
     * @param newPanelType 種別
     */
    private void setStepName(String[] stepName, int[] newPanelType) {
        BaseLabel[] stepNameLabel = new BaseLabel[stepName.length];
        stepIcon = new IconPanel[stepName.length];

        for (int i = 0; i < stepName.length; i++) {
            stepNameLabel[i] = new BaseLabel();
            stepIcon[i] = new IconPanel(panelType[i]);
            stepNameLabel[i].setBounds(37, 37 + 40 * i, 170, 15);
            stepNameLabel[i].setText(stepName[i]);

            stepIcon[i].setType(panelType[i]);
            stepIcon[i].setBounds(10, 35 + 40 * i, 20, 20);

            this.add(stepNameLabel[i], null);
            this.add(stepIcon[i], null);
        }

        BasePanel[] temp = new BasePanel[stepName.length - 1];
        for (int i = 0; i < stepName.length - 1; i++) {
            temp[i] = new BasePanel();
            temp[i].setBounds(20, 55 + 40 * i, 1, 20);
            temp[i].setBackground(new Color(0, 0, 0));
            this.add(temp[i], null);
        }
    }

    /**
     * <p>[概 要] Iconの種別を設定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param step  対象番号
     * @param index　種別
     */
    public void setIconType(int step, int index) {
        stepIcon[step].setType(index);
    }
    /**
     * Icon
     * @author maria
     *
     * TODO この生成された型コメントのテンプレートを変更するには次へジャンプ:
     * ウィンドウ - 設定 - Java - コード・スタイル - コード・テンプレート
     */
    private class IconPanel extends BasePanel {

        /**
         * icon種別
         */
        int iconType = ICON_TYPE_BEFORE;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param type icon種別
         */
        IconPanel(int type) {
            iconType = type;
            this.setBorder(new LineBorder(Color.BLACK));
            setBkColor(type);
        }
        /**
         * <p>[概 要] Xicon作成。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param g the <code>Graphics</code> context in which to paint
         */
        public void paint(Graphics g) {
            super.paint(g);
            if (iconType == ICON_TYPE_DISABLE) {
                g.drawLine(0, 0, 20, 20);
                g.drawLine(20, 0, 0, 20);
            }
        }
        /**
         * <p>[概 要] icon種別設定する。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param type icon種別
         */
        public void setType(int type) {
            iconType = type;
            setBkColor(type);
            repaint();
        }
        /**
         * <p>[概 要] icon種別から、色を設定する。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param type icon種別
         */
        private void setBkColor(int type) {
            if (type == ICON_TYPE_NOW) {
                this.setBackground(ScreenColorConstants.BACK_CURRENT_STEP);
            } else if (type == ICON_TYPE_BEFORE) {
                this.setBackground(ScreenColorConstants.BACK_NOSETUP_STEP);
            } else if (type == ICON_TYPE_AFTER) {
                this.setBackground(ScreenColorConstants.BACK_SETUP_STEP);
            } else if (type == ICON_TYPE_DISABLE) {
                this.setBackground(ScreenColorConstants.BACK_NOSETUP_STEP);
            } else if (type == ICON_TYPE_UNNECESSARY) {
                this.setBackground(ScreenColorConstants.BACK_SETUP_STEP);
            }
        }

    }

}

/*
 * $Log: StepPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
