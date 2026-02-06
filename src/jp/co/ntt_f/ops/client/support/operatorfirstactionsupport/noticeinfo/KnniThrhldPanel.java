package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.SpecialtyInfoReqKindCdConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.SpecialtyInfoDispUtil;
// CW32-0392SI 追加開始
import jp.co.ntt_f.ops.common.constants.KanniItsudatsuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KanniKubunConstants;
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
import jp.co.ntt_f.ops.client.common.constants.NoticeInfoKanniKindConstants;
// CW32-0392SI 追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] アラーム通知画面の警報ペイン（簡易しきい値パネル）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2008/01/15 v3_2-35 新規
 *            2008/03/25 CW32-0392SI 修正
 *            2008/03/29 CW32-0413SI 修正</p>
 *            2008/04/10 CW32-0455SI 修正</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/15 方 頴慧  初版
 * @author 2008/03/25 方 頴慧  CW32-0392SI 修正
 * @author 2008/03/29 方 頴慧  CW32-0413SI 修正
 * @author 2008/04/10 方 頴慧  CW32-0455SI 修正
 */

public class KnniThrhldPanel extends BasePanel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KnniThrhldPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 特異情報マークです。
     */
    private static final ImageIcon IMAGE_ICON_UPDATE = new ImageIcon(
            ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR
                    + "tokui_mark_s.gif");
    /**
     * ツールチップに表示させる項目（特異情報有り）です。
     */
    private static final String TOUKUI_INFO = "特異情報有り";

    /**
     * 全角"／"です。
     */
    private static final String  COM_LINE = "／";

    /**
     * 全角スペースです。
     */
    private static final String  ALL_SPACE = "　";

    /**
     * 半角スペースです。
     */
    private static final String  PART_SPACE = " ";

    /**
     * 第一行パネルです。
     */
    private LinePanel firstLinePanel = null;

    /**
     * 第二行パネルです。
     */
    private LinePanel secondLinePanel = null;

    /**
     * 第三行パネルです。
     */
    private LinePanel thirdLinePanel = null;

    /**
     * 第四行パネルです。
     */
    private LinePanel fourthLinePanel = null;

    /**
     * 第五行パネルです。
     */
    private LinePanel fifthLinePanel = null;

    /**
     * 簡易しきい値通知／簡易しきい値終了通知フラグ。
     */
    private int knniFlg = NullValueConstants.INT_NULL;

    /**
     * 東西ＯＰＣ識別ＣＤ。
     */
    private String  recOpcCd = null;

    /**
     * 警報ペイン表示中簡易しきい値情報。
     */
    private KnniThrhldOfAlarm alarmInfo = null;
    // CW32-0455SI 追加開始
    /**
     * 簡易しきい値通知ビルIDです。
     */
    private String billId = null;

    /**
     * 簡易しきい値通知装置IDです。
     */
    private String sotiId = null;
    // CW32-0455SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません。</p>
     * @param mouseAdapter  マウスアダプタ
     */
    public KnniThrhldPanel(NoticeInfoMouseAdapter mouseAdapter) {
        super();
        //デフォルト背景色を設定。
        this.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        // デフォルト前景色を設定。
        this.setForeground(BaseColorConstants.FORE_WIDGETS);
        // ボーダを設定
        this.setBorder(new CompoundBorder(
                BorderFactory.createBevelBorder(BevelBorder.LOWERED),
                new EmptyBorder(2, 3, 1, 1)));
        // Layout設定
        this.setLayout(new BorderLayout());
        BasePanel contentPanel = new BasePanel();
        // デフォルト背景色を設定。
        contentPanel.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        // デフォルト前景色を設定。
        contentPanel.setForeground(BaseColorConstants.FORE_WIDGETS);
        // 内容Layout設定
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        // １行目パネルを設定
        contentPanel.add(getFirstLinePanel());
        // ２行目パネルを設定
        contentPanel.add(getSecondLinePanel());
        // ３行目パネルを設定
        contentPanel.add(getThirdLinePanel());
        // ４行目パネルを設定
        contentPanel.add(getFouthLinePanel());
        // ５行目パネルを設定
        contentPanel.add(getFifthLinePanel());
        this.add(contentPanel, BorderLayout.CENTER);
        // マウスアダプター設定
        this.addMouseListener(mouseAdapter);
    }

    /**
     * <p>[概 要] 簡易しきい値内容更新。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param knniInfoList 簡易しきい値情報リスト
     * @param newKnniFlg 簡易しきい値通知／簡易しきい値終了通知フラグ
     * @param newRecOpcCd 東西ＯＰＣ識別ＣＤ
     */
    public void  updateKnniDispPanel(List knniInfoList, int newKnniFlg, int newRecOpcCd) {
        // 簡易しきい値通知／簡易しきい値終了通知フラグを設定
        this.knniFlg = newKnniFlg;
        // 東西ＯＰＣ識別ＣＤ
        if (newRecOpcCd != NullValueConstants.INT_NULL) {
            recOpcCd = String.valueOf(newRecOpcCd);
        } else {
            recOpcCd = null;
        }

        // 簡易しきい値情報
        alarmInfo = (KnniThrhldOfAlarm) knniInfoList.get(0);
        // １行目データを設定
        getFirstLinePanel().setLabel(alarmInfo);
        // ２行目データを設定
        getSecondLinePanel().setLabel(alarmInfo);
        // ３行目データを設定
        getThirdLinePanel().setLabel(alarmInfo);
        // ４行目データを設定
        getFouthLinePanel().setLabel(alarmInfo);
        // ５行目データを設定
        getFifthLinePanel().setLabel(alarmInfo);
    }
    /**
     * <p>[概 要] 簡易しきい値第一行のパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません</p>
     * @return firstLinePanel 簡易しきい値第一行データ
     */
    public LinePanel getFirstLinePanel() {
        if (firstLinePanel == null) {
            firstLinePanel = new FirstLinePanel();
        }
        return  firstLinePanel;
    }

    /**
     * <p>[概 要] 簡易しきい値第二行ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return secondLinePanel 簡易しきい値第二行ラベル
     */
    private LinePanel getSecondLinePanel() {
        if (secondLinePanel == null) {
            secondLinePanel = new SecondLinePanel();
       }
        return  secondLinePanel;
    }

    /**
     * <p>[概 要] 簡易しきい値第三行パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return thirdLinePanel 簡易しきい値第三行データ
     */
    private LinePanel getThirdLinePanel() {

        //第三行簡易しきい値通知情報内容を設定
        if (thirdLinePanel == null) {
            thirdLinePanel = new ThirdLinePanel();
        }
        return thirdLinePanel;
    }

    /**
     * <p>[概 要] 簡易しきい値第四行ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return fourthLineLabel 簡易しきい値第四行ラベル
     */
    private LinePanel getFouthLinePanel() {
        //第一行値を設定
        if (fourthLinePanel == null) {
            fourthLinePanel = new FourthLinePanel();
       }
        return  fourthLinePanel;
    }

    /**
     * <p>[概 要] 簡易しきい値第五行ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return fifthLineLabel 簡易しきい値第五行ラベル
     */
    private LinePanel getFifthLinePanel() {
        if (fifthLinePanel == null) {
            fifthLinePanel = new FifthLinePanel();
       }
        return  fifthLinePanel;
    }

    /**
     * <p>[概 要] 警報ペインの表示内容の情報を返すです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  警報ペインの表示内容
     */
    public KnniThrhldOfAlarm getKnniThrhldOfAlarm() {
        return alarmInfo;
    }

    /**
     * <p>[概 要] 抽象の行パネルです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private abstract class LinePanel extends BasePanel {

        /**
         * 第一行パネルの第一ラベルです。
         */
        BaseLabel firstLabel = null;

        /**
         * 第一行パネルの第二ラベルです。
         */
        BaseLabel seconsLabel = null;

        /**
         * 第一行パネルの第三ラベルです。
         */
        BaseLabel thirdLabel = null;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません</p>
         * <p>[備 考] 特にありません。</p>
         */
        public LinePanel() {
            super();
            this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
            //デフォルト背景色を設定。
            this.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // デフォルト前景色を設定。
            this.setForeground(BaseColorConstants.FORE_WIDGETS);
            // 開始位置設定
            this.setAlignmentX(0.0f);
            // ボーダー設定
            this.setBorder(new EmptyBorder(1, 0, 1, 0));
            // 第一番目ラベル
            firstLabel = new BaseLabel();
            // 第二番目ラベル
            seconsLabel = new BaseLabel();
            // 第三番目ラベル
            thirdLabel = new BaseLabel();
            this.add(firstLabel);
            this.add(seconsLabel);
            this.add(thirdLabel);
        }

        /**
         * <p>[概 要] 簡易しきい値内容を設定。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarm 簡易しきい値情報
         */
        public abstract void setLabel(KnniThrhldOfAlarm alarm);

    }

    /**
     * <p>[概 要] 簡易しきい値内容第一行パネル</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private class FirstLinePanel extends LinePanel {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません</p>
         * <p>[備 考] 特にありません。</p>
         */
        public FirstLinePanel() {
            super();
            // CW32-0455SI 追加開始
            // ビル特異情報ラベルマウスカーソル変更設定
            seconsLabel.addMouseMotionListener(new MouseMotionListener() {
            public void mouseDragged(MouseEvent event) {
            }

            public void mouseMoved(MouseEvent event) {

                int cursorType = Cursor.getDefaultCursor().getType();
                BaseLabel label = (BaseLabel) event.getComponent();
                Object o = label.getIcon();
                // 「特異情報」アイコンが表示されている場合
                    if (o instanceof ImageIcon) {

                        cursorType = Cursor.HAND_CURSOR;
                    }
                    label.setCursor(Cursor.getPredefinedCursor(cursorType));
                }
            });
            // ビル特異情報ラベルマウスクリック設定
            seconsLabel.addMouseListener(new MouseListener() {
               public void mouseClicked(MouseEvent e) {
                      if (e.getButton() == MouseEvent.BUTTON1) {
                            // マウスで左クリックされたとき
                        BaseLabel label = (BaseLabel) e.getComponent();
                        Object o = label.getIcon();
                        if (o instanceof ImageIcon) {

                            // 特異情報管理機能の呼び出し処理
                            SpecialtyInfoDispUtil.specialtyInfoDisp(
                                    SpecialtyInfoReqKindCdConstants.BILL_REQCD, recOpcCd, billId);
                        }
                    }
                }

                public void mouseEntered(MouseEvent e) {
                }

                public void mouseExited(MouseEvent e) {
                }

                public void mousePressed(MouseEvent e) {
                }

                public void mouseReleased(MouseEvent e) {
                }

            });
            // CW32-0455SI 追加終了
        }

        /**
         * <p>[概 要] 簡易しきい値内容第一行のパネル内容を設定。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarm 簡易しきい値情報
         */
        public void setLabel(KnniThrhldOfAlarm alarm) {
            //第一行目簡易しきい値通知情報内容を設定
            StringBuffer tempString1 = new StringBuffer();
            StringBuffer tempString3 = new StringBuffer();
            // 第一ラベル内容を設定
            // 県域支店名称
            tempString1.append(alarm.getEigyoNm());
            // "／"
            tempString1.append(COM_LINE);
            // サービスセンタ名称
            tempString1.append(alarm.getScNm());
            tempString1.append(COM_LINE);
            // CW32-0413SI 修正開始
            //tempString1.append(alarm.getBillRk());
            if (!alarm.getBillRk().equals(ALL_SPACE)) {
                // ビルランクが一般ではない場合
                tempString1.append(alarm.getBillRk());
            }
            // CW32-0413SI 修正終了
            tempString1.append(alarm.getBillNm());
            if (alarm.isBillTokuiFlg()) {
                tempString1.append(PART_SPACE);
                tempString3.append(PART_SPACE);
            }
            firstLabel.setText(tempString1.toString());
            // 第二ラベルの内容を設定
            // CW32-0455SI 修正行
            //final String billId = alarm.getBillId();
            billId = alarm.getBillId();
            if (alarm.isBillTokuiFlg()) {
                seconsLabel.setIcon(IMAGE_ICON_UPDATE);
                // CW32-0413SI 追加開始
                seconsLabel.setText("");
                // CW32-0413SI 追加終了
                seconsLabel.setToolTipText(NoticeInfoFormatUtil.createToolTip(TOUKUI_INFO));
                // CW32-0455SI 削除開始
                //seconsLabel.addMouseMotionListener(new MouseMotionListener() {
                //
                //public void mouseDragged(MouseEvent event) {
                //}
                //
                //public void mouseMoved(MouseEvent event) {
                //
                //    int cursorType = Cursor.getDefaultCursor().getType();
                //    BaseLabel label = (BaseLabel) event.getComponent();
                //    Object o = label.getIcon();
                //    // 「new」アイコンが表示されている場合
                //        if (o instanceof ImageIcon) {
                //
                //            cursorType = Cursor.HAND_CURSOR;
                //        }
                //        label.setCursor(Cursor.getPredefinedCursor(cursorType));
                //    }
                //});
                //    seconsLabel.addMouseListener(new MouseListener() {
                //
                //        public void mouseClicked(MouseEvent e) {
                //            if (e.getButton() == MouseEvent.BUTTON1) {
                //                // マウスで左クリックされたとき
                //            BaseLabel label = (BaseLabel) e.getComponent();
                //            Object o = label.getIcon();
                //            if (o instanceof ImageIcon) {
                //
                //                // 特異情報管理機能の呼び出し処理
                //                SpecialtyInfoDispUtil.specialtyInfoDisp(SpecialtyInfoReqKindCdConstants.BILL_REQCD, recOpcCd, billId);
                //            }
                //        }
                //    }
                //
                //    public void mouseEntered(MouseEvent e) {
                //    }
                //
                //    public void mouseExited(MouseEvent e) {
                //    }
                //
                //    public void mousePressed(MouseEvent e) {
                //    }
                //
                //    public void mouseReleased(MouseEvent e) {
                //    }
                //
                //
                //});
                // CW32-0455SI 削除終了
            } else {
                seconsLabel.setIcon(null);
                seconsLabel.setText(ALL_SPACE);
                seconsLabel.setToolTipText("");
            }
            // 第三ラベルの内容を設定
            // CW32-413SI 修正開始
            //if (alarm.getEnterState() > 0) {
            //    tempString3.append("入局中");
            //    thirdLabel.setText(tempString3.toString());
            //    thirdLabel.setForeground(ScreenColorConstants.CHAR_INTO_WORK);
            //}
            if (alarm.getEnterState() > 0) {
                tempString3.append("入局中");
            }
            thirdLabel.setText(tempString3.toString());
            thirdLabel.setForeground(ScreenColorConstants.CHAR_INTO_WORK);
            // CW32-413SI 修正終了

        }
    }

    /**
     * <p>[概 要] 簡易しきい値内容第二行パネル</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private class SecondLinePanel extends LinePanel {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません</p>
         * <p>[備 考] 特にありません。</p>
         */
        public SecondLinePanel() {
            super();
        }

        /**
         * <p>[概 要] 簡易しきい値内容第二行のパネル内容を設定。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarm 簡易しきい値情報
         */
        public void setLabel(KnniThrhldOfAlarm alarm) {
            // 第二行データを設定
            StringBuffer temp = new StringBuffer();
            // ビル読み仮名
            temp.append(alarm.getBillKnm());
            // ”／”を設定
            temp.append(COM_LINE);
            // ビル監視資産管理会社名称
            temp.append(alarm.getKSisnkaiNm());
            firstLabel.setText(temp.toString());
        }
    }

    /**
     * <p>[概 要] 簡易しきい値内容第三行パネル</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private class ThirdLinePanel extends LinePanel {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません</p>
         * <p>[備 考] 特にありません。</p>
         */
        public ThirdLinePanel() {
            super();
            // CW32-0455SI 追加開始
            // 装置特異情報ラベルマウスカーソル変更
            seconsLabel.addMouseMotionListener(new MouseMotionListener() {
            public void mouseDragged(MouseEvent event) {
            }

            public void mouseMoved(MouseEvent event) {

                int cursorType = Cursor.getDefaultCursor().getType();
                BaseLabel label = (BaseLabel) event.getComponent();
                Object o = label.getIcon();
                // 「特異情報」アイコンが表示されている場合
                    if (o instanceof ImageIcon) {

                        cursorType = Cursor.HAND_CURSOR;
                    }
                    label.setCursor(Cursor.getPredefinedCursor(cursorType));
                }
            });
            // 装置特異情報ラベルクリック設定
            seconsLabel.addMouseListener(new MouseListener() {
               public void mouseClicked(MouseEvent e) {
                      if (e.getButton() == MouseEvent.BUTTON1) {
                            // マウスで左クリックされたとき
                        BaseLabel label = (BaseLabel) e.getComponent();
                        Object o = label.getIcon();
                        if (o instanceof ImageIcon) {

                            // 特異情報管理機能の呼び出し処理
                            SpecialtyInfoDispUtil.specialtyInfoDisp(
                                    SpecialtyInfoReqKindCdConstants.EQUIP_REQCD, recOpcCd, sotiId);
                        }
                    }
                }

                public void mouseEntered(MouseEvent e) {
                }

                public void mouseExited(MouseEvent e) {
                }

                public void mousePressed(MouseEvent e) {
                }

                public void mouseReleased(MouseEvent e) {
                }

            });
            // CW32-0455SI 追加終了
        }

        /**
         * <p>[概 要] 簡易しきい値内容第三行のパネル内容を設定。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarm 簡易しきい値情報
         */
        public void setLabel(KnniThrhldOfAlarm alarm) {
            //第三行簡易しきい値通知情報内容を設定
            StringBuffer tempstring1 = new StringBuffer();
            StringBuffer tempstring3 = new StringBuffer();
            tempstring1.append(alarm.getFloorNm());
            tempstring1.append(COM_LINE);
            tempstring1.append(alarm.getSotNm1());
            tempstring1.append(PART_SPACE);
            tempstring1.append(alarm.getSotNm2());
            tempstring1.append(PART_SPACE);
            tempstring1.append(alarm.getGoki());
            if (alarm.isSotiTokuiFlg()) {
                tempstring1.append(PART_SPACE);
                tempstring3.append(PART_SPACE);
            }
            firstLabel.setText(tempstring1.toString());
            // 装置IDを取得
            // CW32-0455SI 修正行
            //final String sotiId = alarm.getSotID();
            sotiId = alarm.getSotID();
            // 装置特異情報有りマークを設定
            if (alarm.isSotiTokuiFlg()) {
                seconsLabel.setIcon(IMAGE_ICON_UPDATE);
                // CW32-0413SI 追加開始
                seconsLabel.setText("");
                // CW32-0413SI 追加終了
                seconsLabel.setToolTipText(NoticeInfoFormatUtil.createToolTip(TOUKUI_INFO));
                // CW32-0455SI 削除開始
                //seconsLabel.addMouseMotionListener(new MouseMotionListener() {
                //
                //    public void mouseDragged(MouseEvent event) {
                //    }
                //
                //    public void mouseMoved(MouseEvent event) {
                //
                //        int cursorType = Cursor.getDefaultCursor().getType();
                //        BaseLabel label = (BaseLabel) event.getComponent();
                //        Object o = label.getIcon();
                //        // 「new」アイコンが表示されている場合
                //        if (o instanceof ImageIcon) {
                //
                //            cursorType = Cursor.HAND_CURSOR;
                //        }
                //        label.setCursor(Cursor.getPredefinedCursor(cursorType));
                //    }
                //});
                //seconsLabel.addMouseListener(new MouseListener() {
                //
                //    public void mouseClicked(MouseEvent e) {
                //        if (e.getButton() == MouseEvent.BUTTON1) {
                //            // マウスで左クリックされたとき
                //            BaseLabel label = (BaseLabel) e.getComponent();
                //            Object o = label.getIcon();
                //            if (o instanceof ImageIcon) {
                //
                //                // 特異情報管理機能の呼び出し処理
                //                SpecialtyInfoDispUtil.specialtyInfoDisp(SpecialtyInfoReqKindCdConstants.BILL_REQCD, recOpcCd, sotiId);
                //            }
                //        }
                //    }
                //
                //    public void mouseEntered(MouseEvent e) {
                //    }
                //
                //    public void mouseExited(MouseEvent e) {
                //    }
                //
                //    public void mousePressed(MouseEvent e) {
                //    }
                //
                //    public void mouseReleased(MouseEvent e) {
                //    }
                //
                //
                //});
                // CW32-0455SI 削除終了
            } else {
                seconsLabel.setIcon(null);
                seconsLabel.setText(ALL_SPACE);
                seconsLabel.setToolTipText("");
            }


            if (alarm.getReTest() == 1 && alarm.getSotiTest() == 1) {
                tempstring3.append("ＲＥ試験中");
                tempstring3.append(COM_LINE);
                tempstring3.append("装置試験中");
            } else if (alarm.getReTest() == 1) {
                tempstring3.append("ＲＥ試験中");
            } else if (alarm.getSotiTest() == 1) {
                tempstring3.append("装置試験中");
            }
            thirdLabel.setText(tempstring3.toString());
            thirdLabel.setForeground(ScreenColorConstants.CHAR_INTO_WORK);
        }
    }

    /**
     * <p>[概 要] 簡易しきい値内容第四行パネル</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private class FourthLinePanel extends LinePanel {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません</p>
         * <p>[備 考] 特にありません。</p>
         */
        public FourthLinePanel() {
            super();
        }

        /**
         * <p>[概 要] 簡易しきい値内容第四行のパネル内容を設定。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarm 簡易しきい値情報
         */
        public void setLabel(KnniThrhldOfAlarm alarm) {
            StringBuffer tempString = new StringBuffer();
            tempString.append(alarm.getSSisnkaiNm());
            // 第四行簡易しきい値通知情報内容を設定
            firstLabel.setText(tempString.toString());
        }
    }

    /**
     * <p>[概 要] 簡易しきい値内容第五行パネル</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private class FifthLinePanel extends LinePanel {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません</p>
         * <p>[備 考] 特にありません。</p>
         */
        public FifthLinePanel() {
            super();
        }

        /**
         * <p>[概 要] 簡易しきい値内容第五行のパネル内容を設定。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarm 簡易しきい値情報
         */
        public void setLabel(KnniThrhldOfAlarm alarm) {
            //第五行値を設定
            StringBuffer tempString1 = new StringBuffer();
            // 計測内容
            tempString1.append(alarm.getKeisokuNm());
            // 全角スペース
            tempString1.append(ALL_SPACE);
            // CW32-0392SI 修正開始
            //if ("1".equals(alarm.getItsudatuFlg())) {
            //    tempString1.append("上限");
            //} else if ("2".equals(alarm.getItsudatuFlg())) {
            //    tempString1.append("下限");
            //}
            //tempString1.append(PART_SPACE);
            //// 簡易しきい値通知場合、極性１と計測値を表示する
            //// 簡易しきい値終了通知場合、極性１と計測値を表示しない
            //if (knniFlg == 2) {
            //    // 極性が1場合表示する
            //    if ("1".equals(alarm.getKyokuseiNm())) {
            //        tempString1.append("-");
            //    } else if (PART_SPACE.equals(alarm.getKyokuseiNm())) {
            //        tempString1.append(alarm.getKyokuseiNm());
            //    }
            //    tempString1.append(alarm.getKeisokuValue());
            //    tempString1.append(COM_LINE);
            //}
            //// 極性２を設定
            //if ("1".equals(alarm.getKyokuseiNm())) {
            //    tempString1.append("-");
            //} else if (PART_SPACE.equals(alarm.getKyokuseiNm())) {
            //    tempString1.append(alarm.getKyokuseiNm());
            //}
            //if ("1".equals(alarm.getItsudatuFlg())) {
            //    tempString1.append(alarm.getKanniUpValue());
            //} else if ("2".equals(alarm.getItsudatuFlg())) {
            //    tempString1.append(alarm.getKanniDownValue());
            //}
            //tempString1.append(PART_SPACE);
            //// 計測単位
            //tempString1.append(alarm.getKeisokutaniNm());
            if (knniFlg == NoticeInfoKanniKindConstants.KANNI_FLG) {
                // 逸脱簡易しきい値場合
                if (KanniItsudatsuFlgConstants.MAX_DEVIATED.equals(alarm.getItsudatuFlg())) {
                    tempString1.append("上限");
                } else if (KanniItsudatsuFlgConstants.MIN_DEVIATED.equals(alarm.getItsudatuFlg())) {
                    tempString1.append("下限");
                }
                tempString1.append(PART_SPACE);
                // 極性が1場合表示する
                if (KyokuseiConstants.MINUS.equals(alarm.getKyokuseiNm())) {
                    tempString1.append("-");
                } else if (PART_SPACE.equals(alarm.getKyokuseiNm())) {
                    tempString1.append(alarm.getKyokuseiNm());
                }
                // 計測値を表示設定
                tempString1.append(alarm.getKeisokuValue());
                tempString1.append(COM_LINE);
                // 極性２を設定
                if (KyokuseiConstants.MINUS.equals(alarm.getKyokuseiNm())) {
                    tempString1.append("-");
                } else if (PART_SPACE.equals(alarm.getKyokuseiNm())) {
                    tempString1.append(alarm.getKyokuseiNm());
                }
                // 設定値を表示設定
                if (KanniItsudatsuFlgConstants.MAX_DEVIATED.equals(alarm.getItsudatuFlg())) {
                    tempString1.append(alarm.getKanniUpValue());
                } else if (KanniItsudatsuFlgConstants.MIN_DEVIATED.equals(alarm.getItsudatuFlg())) {
                    tempString1.append(alarm.getKanniDownValue());
                }
                tempString1.append(PART_SPACE);
                // 計測単位
                tempString1.append(alarm.getKeisokutaniNm());

            } else if (knniFlg == NoticeInfoKanniKindConstants.KANNIEND_FLG) {
                // 簡易しきい値終了通知場合
                if (alarm.getKanniKubun() == KanniKubunConstants.MIN_THRHLD
                        || alarm.getKanniKubun() == KanniKubunConstants.MAX_MIN_THRHLD) {
                    //簡易しきい値区分２、３場合「下限」を設定
                    tempString1.append("下限");
                    // 半角スペースを設定
                    tempString1.append(PART_SPACE);
                    // 極性が1場合表示する
                    if (KyokuseiConstants.MINUS.equals(alarm.getKyokuseiNm())) {
                        tempString1.append("-");
                    } else if (PART_SPACE.equals(alarm.getKyokuseiNm())) {
                        tempString1.append(alarm.getKyokuseiNm());
                    }
                    // 簡易しきい値区分２、３場合下限設定値を設定
                    tempString1.append(alarm.getKanniDownValue());
                    // 半角スペースを設定
                    tempString1.append(PART_SPACE);
                    // 計測単位を設定
                    tempString1.append(alarm.getKeisokutaniNm());

                }
                if (alarm.getKanniKubun() == KanniKubunConstants.MAX_THRHLD
                        || alarm.getKanniKubun() == KanniKubunConstants.MAX_MIN_THRHLD) {
                    if (alarm.getKanniKubun() == KanniKubunConstants.MAX_MIN_THRHLD) {
                        // 簡易しきい値区分３場合両方有効
                        tempString1.append(COM_LINE);
                    }
                    // 簡易しきい値区分１,３場合「上限」を設定
                    tempString1.append("上限");
                    // 半角スペースを設定
                    tempString1.append(PART_SPACE);
                    // 極性が1場合表示する
                    if (KyokuseiConstants.MINUS.equals(alarm.getKyokuseiNm())) {
                        tempString1.append("-");
                    } else if (PART_SPACE.equals(alarm.getKyokuseiNm())) {
                        tempString1.append(alarm.getKyokuseiNm());
                    }
                    // 簡易しきい値区分１場合上限設定値を設定
                    tempString1.append(alarm.getKanniUpValue());
                    // 半角スペースを設定
                    tempString1.append(PART_SPACE);
                    // 計測単位を設定
                    tempString1.append(alarm.getKeisokutaniNm());
                }
            }
            // CW32-0392SI 修正終了
            firstLabel.setText(tempString1.toString());
        }
    }
}
/*
 * $Log: KnniThrhldPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */