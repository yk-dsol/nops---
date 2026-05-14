package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.DefaultComboBoxModel;
// CW32-0411 SI追加開始
import javax.swing.JSpinner;
// CW32-0411 SI追加終了
import javax.swing.ScrollPaneConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseSpinner;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// CW32-0411 SI削除開始
//import jp.co.ntt_f.ops.client.base.util.SingleKanaNoinputPlainDocument;
// CW32-0411 SI削除終了
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.NoticeInfoCancelConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TermTuchiConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListNoticeInfoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdResBO;

/**
 * <p>[概 要] アラム作成画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/27 CW32-0411 SI修正。</p>
 * <p>[履 歴] 2026/04/14 IV-V1-2-1 対応</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/9　胡　佳平  初版
 * @author 2008/03/27 胡　佳平 CW32-0411 SI修正
 * @author 2026/04/14 久保田 萌実 IV-V1-2-1 対応
 */
public class OpeFstActSptListNoticeInfoEntryChgCL extends AbstractFrame implements ActionListener {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListNoticeInfoEntryChgCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 画面名称です。
     */
    private static final String FUNCTION_NAME = "アラーム作成・変更";
    /**
     * 機能IDに画面IDを設定します。
     */
     public static final String FUNCTION_ID = "M010103";
    /**
     * OKボタンです。
     */
    private BaseButton buttonOk = null;

    /**
     * キャンセルボタンです。
     */
    private BaseButton buttonCancel = null;
    /**
     * アラム名称ラベルです。
     */
    private BaseLabel alarmMeishouLabel = null;
    /**
     * アラム名称テキストフィールドです。
     */
    private BaseTextField alarmMeishouTextField = null;
    /**
     * 連絡先ラベルです。
     */
    private BaseLabel renrakusenLabel = null;
    /**
     * 連絡先テキストフィールドです。
     */
    private BaseTextField renrakuTextField = null;
    /**
     * アラム内容ラベルです。
     */
    private BaseLabel alarmnaiyouLabel = null;
    /**
     * アラム内容のテキストフィールドです。
     */
    private BaseTextArea alarmnaiyouTextArea = null;
    /**
     * アラム時間のラベルです。
     */
    private BaseLabel alarmjikan1 = null;
    /**
     * アラム時間のラベルです。
     */
    private BaseLabel alarmjikan2 = null;
    /**
     * アラム時間のラベルです。
     */
    private BaseLabel alarmjikan3 = null;
    /**
     * 時間のスピンボタンです。
     */
    private BaseSpinner almTuchiJikan = null;
    /**
     * 分のスピンボタンです。
     */
    private BaseSpinner almTuchiPun = null;
    /**
     * 繰り返し設定チェックボックスです。
     */
    private BaseCheckBox tuchiIntvCheckBox = null;
    /**
     * 更にラベルです。
     */
    private BaseLabel saraniLabel1 = null;
    /**
     *  更にラベルです。
     */
    private BaseLabel saraniLabel2 = null;
    /**
     * 更にラベルです。
     */
    private BaseLabel saraniLabel3 = null;
    /**
     * 繰り返し時間（時）のスピンボタンです。
     */
    private BaseSpinner tuchiIntvJikan = null;
    /**
     * 繰り返し時間（分）のスピンボタンです。
     */
    private BaseSpinner tuchiIntvPun = null;
    /**
     * 通知のラベルです。
     */
    private BaseLabel tsuuchiLabel1 = null;
    /**
     * 通知のラベルです。
     */
    private BaseLabel tsuuchiLabel1a = null;
    /**
     * 通知のラベルです。
     */
    private BaseLabel tsuuchiLabel2 = null;
    /**
     * 通知端末のコンボボックスです。
     */
    private BaseComboBox termTuchiComboBox = null;
    /**
     * 解除条件のチェックボックスです。
     */
    private BaseComboBox tuchiKaijoComboBox = null;
    /**
     * 通知のラベルです。
     */
    private BaseLabel tsuuchiLabel2a = null;
    /**
     * 対応分類・アラーム作成ウィザード画面間パラメータ
     */
    private OpeFstActSptListTaiouNoticeInfoCP taiouSysalmCP = null;
    /**
     * 親ダイアログ
     */
    private OpeFstActSptListCL parentFrame = null;
    /**
     * 登録結果のCS間メッセージです。
     */
    private OpeFstActSptListUpdResBO resBO = null;
    /**
     * 削除済みエラーの場合
     */
    public static final int DIALOG_RES_EXISTERR = 1;
    /**
     * 何もしない
     */
    public static final int DIALOG_DO_NOTHING = 0;
    /**
     * 画面閉じる
     */
    public static final int DIALOG_GAME_CLOSE = 99;
    /**
     * dialogの種別です。
     */
    protected int dialogStat = NullValueConstants.INT_NULL;
    /**
     * 入力エリアのDocumentListenerです。
     */
    protected NoticeInfoDocumentListener docListener = new NoticeInfoDocumentListener();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親ダイアログ
     */
    public OpeFstActSptListNoticeInfoEntryChgCL(AbstractFrame newParentFrame) {
        super(true, false, 0);
        parentFrame = (OpeFstActSptListCL) newParentFrame;
        initialize();
        // 親フレームを判定
        if (parentFrame != null) {
            // 親フレームを使用不可能に設定
            parentFrame.setEnabled(false);
        }
    }
    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
   private void initialize() {
       // 機能IDを設定します。
       setFunctionId(FUNCTION_ID);
       this.setTitle(FUNCTION_NAME);
       getContentPane().setLayout(null);
       // IV-V1-2-1 変更行
       // setSize(740, 480);
       setSize(740 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 480 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM);
       // スクリーンサイズを取得
       Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
       // 画面の中央
       int centerY = new Double(dim.height / 2 - getSize().getHeight() / 2).intValue();
       setLocation(new Double(dim.width / 2 - getSize().getWidth() / 2).intValue(), centerY);
       setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
       BaseLabel tmp = new BaseLabel();
       tmp = new BaseLabel();
       tmp.setBounds(10, 30, 50, 20);
       tmp.setText("(必須)");
       getContentPane().add(tmp);

       tmp = new BaseLabel();
       tmp.setText("(必須)");
       tmp.setBounds(10, 60, 50, 20);
       getContentPane().add(tmp);

       tmp = new BaseLabel("(必須)");
       tmp.setBounds(10, 90, 50, 20);
       getContentPane().add(tmp);

       tmp = new BaseLabel("(必須)");
       tmp.setBounds(10, 275, 50, 20);
       getContentPane().add(tmp);

       tmp = new BaseLabel("(必須)");
       tmp.setBounds(10, 355, 150, 20);
       getContentPane().add(tmp);

       tmp = new BaseLabel("(必須)");
       tmp.setBounds(10, 385, 120, 20);
       getContentPane().add(tmp);

       tmp = new BaseLabel("※繰り返し間隔は01分以上です");
       tmp.setBounds(50, 315, 300, 20);
       getContentPane().add(tmp);

       getContentPane().add(getButtonOk());
       getContentPane().add(getButtonCancel());

       getContentPane().add(getAlarmMeishouLabel());
       getContentPane().add(getAlarmMeishouTextField());
       getContentPane().add(getRenrakusenLabel());
       getContentPane().add(getRenrakuNmTextField());
       getContentPane().add(getAlarmnaiyouLabel());
       getContentPane().add(getAlmNaiyoTextArea());
       getContentPane().add(getAlarmjikan1());
       getContentPane().add(getAlarmjikan2());
       getContentPane().add(getAlarmjikan3());
       getContentPane().add(getAlmTuchiJikan());
       getContentPane().add(getAlmTuchiPun());
       getContentPane().add(getTuchiIntvCheckBox());
       getContentPane().add(getSaraniLabel1());
       getContentPane().add(getSaraniLabel2());
       getContentPane().add(getSaraniLabel3());
       getContentPane().add(getTuchiIntvJikan());
       getContentPane().add(getTuchiIntvPun());
       getContentPane().add(getTsuuchiLabel1());
       getContentPane().add(getTuchiKaijoComboBox());
       getContentPane().add(getTsuuchiLabel1a());
       getContentPane().add(getTsuuchiLabel2());
       getContentPane().add(getTermTuchiComboBox());
       getContentPane().add(getTsuuchiLabel2b());

       // フォーカストラヴァーサルポリシーを生成
       BaseFocusTraversalPolicy order =
           new BaseFocusTraversalPolicy();
       order.addOrderComponent(getAlarmMeishouTextField());
       order.addOrderComponent(getRenrakuNmTextField());
       order.addOrderComponent(getAlmNaiyoTextArea().getTextArea());
       // CW32-0411 SI修正開始
       // order.addOrderComponent(getAlmTuchiJikan());
       // order.addOrderComponent(getAlmTuchiPun());
       order.addOrderComponent(((JSpinner.NumberEditor)getAlmTuchiJikan().getEditor()).getTextField());
       order.addOrderComponent(((JSpinner.NumberEditor)getAlmTuchiPun().getEditor()).getTextField());
       // CW32-0411 SI修正終了
       order.addOrderComponent(getTuchiIntvCheckBox());
       // CW32-0411 SI修正開始
       // order.addOrderComponent(getTuchiIntvJikan());
       // order.addOrderComponent(getTuchiIntvPun());
       order.addOrderComponent(((JSpinner.NumberEditor)getTuchiIntvJikan().getEditor()).getTextField());
       order.addOrderComponent(((JSpinner.NumberEditor)getTuchiIntvPun().getEditor()).getTextField());
       // CW32-0411 SI修正終了
       order.addOrderComponent(getTuchiKaijoComboBox());
       order.addOrderComponent(getTermTuchiComboBox());
       order.addOrderComponent(getButtonOk());
       order.addOrderComponent(getButtonCancel());
       // フォーカストラヴァーサルポリシーをフレームに設定
       this.setFocusTraversalPolicy(order);
   }

   /**
    * <p>[概 要] パラメータを受けます。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newTaiouSysalmCP 対応分類・アラーム作成画面間パラメータ
    */
   public void recieveParament(OpeFstActSptListTaiouNoticeInfoCP newTaiouSysalmCP) {
       taiouSysalmCP = newTaiouSysalmCP;
       if (OpeFstActSptListTaiouNoticeInfoCP.PROCSBT_CHANGE == taiouSysalmCP.getProcSbt()) {
           OpeFstActSptListNoticeInfoListBO listBO = (OpeFstActSptListNoticeInfoListBO) taiouSysalmCP
                    .getSysalmList().get(0);
           // アラーム名称テキストボックス
           getAlarmMeishouTextField().setText(listBO.getAlmNm());
           // 連絡先テキストボックス
           getRenrakuNmTextField().setText(listBO.getRenrakuNm());
           // アラーム通知内容
           getAlmNaiyoTextArea().setText(listBO.getAlmNaiyo());
           // アラーム開始時間（時）
           getAlmTuchiJikan().setValue(new Integer(listBO.getAlmTuchiTime() / 60));
           // アラーム開始時間（分）
           getAlmTuchiPun().setValue(new Integer(listBO.getAlmTuchiTime() % 60));
           // 繰り返し時間 > 0 の場合
           if (listBO.getTuchiIntv() > 0) {
               getTuchiIntvCheckBox().setSelected(true);
               getTuchiIntvJikan().setEnabled(true);
               getTuchiIntvPun().setEnabled(true);
               // 繰り返し時間（時）
               getTuchiIntvJikan().setValue(new Integer(listBO.getTuchiIntv() / 60));
               // 繰り返し時間（分）
               getTuchiIntvPun().setValue(new Integer(listBO.getTuchiIntv() % 60));
           }
           // 解除条件コンボボックス
           getTuchiKaijoComboBox().setSelectedIndex(
                    getComboSelectedIndex(getTuchiKaijoComboBox(), String
                            .valueOf(listBO.getTuchiKaijo())));
           // 通知端末コンボボックス
           getTermTuchiComboBox().setSelectedIndex(
                    getComboSelectedIndex(getTermTuchiComboBox(), String
                            .valueOf(listBO.getTermTuchi())));
           chkPanel();
       }
   }
   /**
    * <p>[概 要] ボタンを選択可能を設定。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
   protected void chkPanel() {
       // chkFlgです。
       boolean chkFlg = true;
       // アラーム名称テキストボックス
       String alarmMeishou = new String(getAlarmMeishouTextField().getText());
       // 連絡先テキストボックス
       String renrakuNm = new String(getRenrakuNmTextField().getText());
       // アラーム通知内容テキストボックス
       String almNaiyo = new String(getAlmNaiyoTextArea().getText());

       if (alarmMeishou == null) {
           chkFlg = false;
       } else {
           // 半角スペースを削除し
           alarmMeishou = alarmMeishou.replaceAll(" ", "");
           // 全角スペースを削除し
           alarmMeishou = alarmMeishou.replaceAll("　", "");
           if (alarmMeishou.length() == 0) {
               chkFlg = false;
           }
       }
       if (renrakuNm == null) {
           chkFlg = false;
       } else {
           // 半角スペースを削除し
           renrakuNm = renrakuNm.replaceAll(" ", "");
           // 全角スペースを削除し
           renrakuNm = renrakuNm.replaceAll("　", "");
           if (renrakuNm.length() == 0) {
               chkFlg = false;
           }
       }
       if (almNaiyo == null) {
           chkFlg = false;
       } else {
           // 半角スペースを削除し
           almNaiyo = almNaiyo.replaceAll(" ", "");
           // 全角スペースを削除し
           almNaiyo = almNaiyo.replaceAll("　", "");
           if (almNaiyo.length() == 0) {
               chkFlg = false;
           }
       }

       if (chkFlg) {
           getButtonOk().setEnabled(true);
       } else {
           getButtonOk().setEnabled(false);
       }
   }

   /**
    * <p>[概 要] テキストフィールド内容変更処理です。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
    */
   protected final class NoticeInfoDocumentListener implements DocumentListener {

       /**
        * <p>[概 要] テキストフィールド内容更新処理。</p>
        * <p>[詳 細] 特にありません。</p>
        * <p>[備 考] 特にありません。</p>
        * @param newE マウスイベント
        */
       public void changedUpdate(DocumentEvent newE) {
       }

       /**
        * <p>[概 要] テキストフィールド内容追加処理。</p>
        * <p>[詳 細] 特にありません。</p>
        * <p>[備 考] 特にありません。</p>
        * @param newE マウスイベント
        */
       public void insertUpdate(DocumentEvent newE) {
           chkPanel();
       }

       /**
        * <p>[概 要] テキストフィールド内容削除処理。</p>
        * <p>[詳 細] 特にありません。</p>
        * <p>[備 考] 特にありません。</p>
        * @param newE マウスイベント
        */
       public void removeUpdate(DocumentEvent newE) {
           Component ownerTextField = null;
           // アラーム名称テキストボックス
           if (newE.getDocument().equals(getAlarmMeishouTextField().getDocument())) {
               ownerTextField = getAlarmMeishouTextField();
           }
           // 連絡先テキストボックス
           if (newE.getDocument().equals(getRenrakuNmTextField().getDocument())) {
               ownerTextField = getRenrakuNmTextField();
           }
           // アラーム通知内容テキストボックス
           if (newE.getDocument().equals(getAlmNaiyoTextArea().getTextArea().getDocument())) {
               ownerTextField = getAlmNaiyoTextArea().getTextArea();
           }
           if (ownerTextField != null && ownerTextField.isFocusOwner()) {
               chkPanel();
           }
       }
    }
    /**
     * <p>[概 要] コンボボックス選択indexを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComboBox コンボボックス
     * @param newCode コード
     * @return index
     */
    private int getComboSelectedIndex(BaseComboBox newComboBox, String newCode) {
        for (int i = 0; i < newComboBox.getModel().getSize(); i++) {
            BaseComboBoxItem boxItem = newComboBox.getBaseComboBoxItemAt(i);
            if (boxItem.getCode().equals(newCode)) {
                return i;
            }
        }
        return 0;
    }
    /**
    * <p>[概 要] 通知のラベルを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 通知のラベル
    */
    private Component getTsuuchiLabel2b() {
        if (tsuuchiLabel2a == null) {
            tsuuchiLabel2a = new BaseLabel("です");
            tsuuchiLabel2a.setBounds(300 - 30, 270 + 95 + 5, 50, 20);
        }
        return tsuuchiLabel2a;
    }
    /**
     * <p>[概 要] 通知端末種別のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末種別のラベル
     */
    private BaseComboBox getTermTuchiComboBox() {
        if (termTuchiComboBox == null) {
            termTuchiComboBox = new BaseComboBox();
            termTuchiComboBox.setBounds(100, 270 + 95 + 5, 170, 20);
            Vector temp = new Vector();
            BaseComboBoxItem item;
            item = new BaseComboBoxItem("監視端末", String.valueOf(TermTuchiConstants.MONITORING));
            temp.add(item);
            item = new BaseComboBoxItem("統制措置者端末", String.valueOf(TermTuchiConstants.CONTROL));
            temp.add(item);
            item = new BaseComboBoxItem("監視端末と統制措置者端末", String.valueOf(TermTuchiConstants.MONITORING_CONTROL));
            temp.add(item);
            termTuchiComboBox.setModel(new DefaultComboBoxModel(temp));
        }
        return termTuchiComboBox;
    }
    /**
     * <p>[概 要] 通知のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知のラベル
     */
    private Component getTsuuchiLabel2() {
        if (tsuuchiLabel2 == null) {
            tsuuchiLabel2 = new BaseLabel("通知する端末は");
            tsuuchiLabel2.setBounds(10, 270 + 95 + 5, 120, 20);
        }
        return tsuuchiLabel2;
    }
    /**
     * <p>[概 要] 通知のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知のラベル
     */
    private Component getTsuuchiLabel1a() {
        if (tsuuchiLabel1a == null) {
            tsuuchiLabel1a = new BaseLabel("です");
            tsuuchiLabel1a.setBounds(300 - 30, 240 + 95 + 5, 50, 20);
        }
        return tsuuchiLabel1a;
    }
    /**
     * <p>[概 要] 通知解除条件のチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知解除条件のチェックボックス
     */
    private BaseComboBox getTuchiKaijoComboBox() {
        if (tuchiKaijoComboBox == null) {
            tuchiKaijoComboBox = new BaseComboBox();
            tuchiKaijoComboBox.setBounds(145, 240 + 95 + 5, 130 + 15 - 20, 20);
            Vector temp = new Vector();
            BaseComboBoxItem item;
            item = new BaseComboBoxItem("のは元警報の復旧", String.valueOf(NoticeInfoCancelConstants.FLG_ON));
            temp.add(item);
            item = new BaseComboBoxItem("事は無い", String.valueOf(NoticeInfoCancelConstants.FLG_OFF));
            temp.add(item);
            tuchiKaijoComboBox.setModel(new DefaultComboBoxModel(temp));
        }
        return tuchiKaijoComboBox;
    }
    /**
     * <p>[概 要] 通知のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知のラベル
     */
    private Component getTsuuchiLabel1() {
        if (tsuuchiLabel1 == null) {
            tsuuchiLabel1 = new BaseLabel("通知を自動的に中止する");
            tsuuchiLabel1.setBounds(10, 240 + 95 + 5, 150, 20);
        }
        return tsuuchiLabel1;
    }
    /**
     * <p>[概 要] 通知のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知のラベル
     */
    private Component getSaraniLabel3() {
        if (saraniLabel3 == null) {
            saraniLabel3 = new BaseLabel("分毎　通知を繰り返します");
            saraniLabel3.setBounds(210, 200 + 95, 180, 20);
        }
        return saraniLabel3;
    }
    /**
     * <p>[概 要] 更にラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更にラベル
     */
    private Component getSaraniLabel2() {
        if (saraniLabel2 == null) {
            saraniLabel2 = new BaseLabel("時間");
            saraniLabel2.setBounds(120, 200 + 95, 30, 20);
        }
        return saraniLabel2;
    }
    /**
     * <p>[概 要] 繰り返し時間の分のスピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し時間分のスピンボタン
     */
    private BaseSpinner getTuchiIntvPun() {
        if (tuchiIntvPun == null) {
            tuchiIntvPun = new BaseSpinner();
            tuchiIntvPun.setBounds(155, 200 + 95, 50, 20);
            tuchiIntvPun.setDefinition(0, 0, 59, 1, "#00");
            tuchiIntvPun.setSize(50, 20);
            tuchiIntvPun.setEnabled(false);
        }
        return tuchiIntvPun;
    }
    /**
     * <p>[概 要] 繰り返し時間の時のスピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更にスピンボタン
     */
    private BaseSpinner getTuchiIntvJikan() {
        if (tuchiIntvJikan == null) {
            tuchiIntvJikan = new BaseSpinner();
            tuchiIntvJikan.setBounds(60, 200 + 95, 55, 20);
            tuchiIntvJikan.setDefinition(0, 0, 999, 1, "#000");
            tuchiIntvJikan.setSize(55, 20);
            tuchiIntvJikan.setEnabled(false);
        }
        return tuchiIntvJikan;
    }
    /**
     * <p>[概 要] 更にラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更にラベル
     */
    private Component getSaraniLabel1() {
        if (saraniLabel1 == null) {
            saraniLabel1 = new BaseLabel("更に");
            saraniLabel1.setBounds(30, 200 + 95, 30, 20);
        }
        return saraniLabel1;
    }
    /**
     * <p>[概 要] チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェックボックス
     */
    private BaseCheckBox getTuchiIntvCheckBox() {
        if (tuchiIntvCheckBox == null) {
            tuchiIntvCheckBox = new BaseCheckBox();
            tuchiIntvCheckBox.setBounds(8, 200 + 95, 20, 20);
            tuchiIntvCheckBox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent newE) {
                    getTuchiIntvJikan().setEnabled(tuchiIntvCheckBox.isSelected());
                    getTuchiIntvPun().setEnabled(tuchiIntvCheckBox.isSelected());
                }
            });
        }
        return tuchiIntvCheckBox;
    }
    /**
     * <p>[概 要] アラム時間のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラム時間のラベル
     */
    private Component getAlarmjikan3() {
        if (alarmjikan3 == null) {
            alarmjikan3 = new BaseLabel("分後です");
            alarmjikan3.setBounds(425, 260, 80, 20);
        }
        return alarmjikan3;
    }
    /**
     * <p>[概 要] 分のスピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分のスピンボタン
     */
    private BaseSpinner getAlmTuchiPun() {
        if (almTuchiPun == null) {
            almTuchiPun = new BaseSpinner();
            almTuchiPun.setBounds(370, 260 , 50, 20);
            almTuchiPun.setDefinition(0, 0, 59, 1, "#00");
            almTuchiPun.setSize(50, 20);
        }
        return almTuchiPun;
    }
    /**
     * <p>[概 要] アラム時間のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラム時間のラベル
     */
    private Component getAlarmjikan2() {
        if (alarmjikan2 == null) {
            alarmjikan2 = new BaseLabel("時間");
            alarmjikan2.setBounds(335, 260, 40, 20);
        }
        return alarmjikan2;
    }
    /**
     * <p>[概 要] 時間のスピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間のスピンボタン
     */
    private BaseSpinner getAlmTuchiJikan() {
        if (almTuchiJikan == null) {
            almTuchiJikan = new BaseSpinner();
            almTuchiJikan.setBounds(270, 260, 55, 20);
            almTuchiJikan.setDefinition(0, 0, 999, 1, "#000");
            almTuchiJikan.setSize(55, 20);
        }
        return almTuchiJikan;
    }
    /**
     * <p>[概 要] アラム時間のラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラム時間のラベル
     */
    private Component getAlarmjikan1() {
        if (alarmjikan1 == null) {
            alarmjikan1 = new BaseLabel("アラームを最初に通知するのは警報の発生から");
            alarmjikan1.setBounds(10, 260, 270, 20);
        }
        return alarmjikan1;
    }
    /**
     * <p>[概 要] アラム内容のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラム内容のテキストフィールド
     */
    private BaseTextArea getAlmNaiyoTextArea() {
        if (alarmnaiyouTextArea == null) {
            alarmnaiyouTextArea = new BaseTextArea();
            alarmnaiyouTextArea.setBounds(95, 75, 605 + 21, 175);
            alarmnaiyouTextArea.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            alarmnaiyouTextArea.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            // CW32-0411 SI修正開始
            // alarmnaiyouTextArea.getTextArea().setDocument(new SingleKanaNoinputPlainDocument(1000, false));
            alarmnaiyouTextArea.setLimitLen(1000);
            // CW32-0411 SI修正終了
            // アラム内容テキストフィールドへDocumentListenerの追加
            alarmnaiyouTextArea.getTextArea().getDocument().addDocumentListener(docListener);
        }
        return alarmnaiyouTextArea;
    }
    /**
     * <p>[概 要] アラム内容ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラム内容ラベル
     */
    private Component getAlarmnaiyouLabel() {
        if (alarmnaiyouLabel == null) {
            alarmnaiyouLabel = new BaseLabel("アラーム内容：");
            alarmnaiyouLabel.setBounds(10, 75, 100, 20);
        }
        return alarmnaiyouLabel;
    }
    /**
     * <p>[概 要] 連絡先テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先テキストフィールド
     */
    private BaseTextField getRenrakuNmTextField() {
        if (renrakuTextField == null) {
            renrakuTextField = new BaseTextField();
            renrakuTextField.setBounds(95, 45, 605 + 21, 20);
            renrakuTextField.setLimitLen(100, false);

            renrakuTextField.getDocument().addDocumentListener(docListener);
        }
        return renrakuTextField;
    }
    /**
     * <p>[概 要] 連絡先ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先ラベル
     */
    private Component getRenrakusenLabel() {
        if (renrakusenLabel == null) {
            renrakusenLabel = new BaseLabel("連絡先：");
            renrakusenLabel.setBounds(10, 45, 100, 20);
        }
        return renrakusenLabel;
    }
    /**
     * <p>[概 要] アラム名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラム名称テキストフィールド
     */
    private BaseTextField getAlarmMeishouTextField() {
        if (alarmMeishouTextField == null) {
            alarmMeishouTextField = new BaseTextField();
            alarmMeishouTextField.setBounds(95, 15, 195, 20);
            alarmMeishouTextField.setLimitLen(30, false);

            alarmMeishouTextField.getDocument().addDocumentListener(docListener);
        }
        return alarmMeishouTextField;
    }
    /**
     * <p>[概 要] アラム名称ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラム名称ラベル
     */
    private Component getAlarmMeishouLabel() {
        if (alarmMeishouLabel == null) {
            alarmMeishouLabel = new BaseLabel("アラーム名称：");
            alarmMeishouLabel.setBounds(10, 15, 100, 20);
        }
        return alarmMeishouLabel;
    }
    /**
     * <p>[概 要] キャンセルボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キャンセルボタン
     */
   private Component getButtonCancel() {
       if (buttonCancel == null) {
           buttonCancel = new BaseButton("キャンセル");
           buttonCancel.setLocation(610, 415);
           buttonCancel.addActionListener(this);
       }
       return buttonCancel;
   }

   /**
    * <p>[概 要] OKボタンを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return OKボタン
    */
   private Component getButtonOk() {
       if (this.buttonOk == null) {
           this.buttonOk = new BaseButton("ＯＫ");
           this.buttonOk.setLocation(10, 415);
           buttonOk.setEnabled(false);
           this.buttonOk.addActionListener(this);
       }
       return this.buttonOk;
   }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ボタン押下結果
     */
    public void receiveDialogAnswer(int newAnswer) {
        if (dialogStat == DIALOG_GAME_CLOSE) {
            parentFrame.setListUpdResBO(resBO);
            closeFrame();
        }
        if (dialogStat == DIALOG_RES_EXISTERR) {
            parentFrame.setListUpdResBO(resBO);
            closeFrame();
        }
    }
    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] サブクラスでは、画面生成時に登録した CS 間メッセージのリスナーを
     *            削除して下さい。その後に画面終了を実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        closeFrame();
    }
    /**
     * <p>[概 要] アクションイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE アクションイベント
     */
    public void actionPerformed(ActionEvent newE) {
        // 「OK」ボタン押すの時
        if (newE.getSource().equals(getButtonOk())) {
            // 繰り返し時間チェック
            if (getTuchiIntvCheckBox().isSelected()) {
                int ji = Integer.valueOf(String.valueOf(getTuchiIntvJikan().getValue())).intValue();
                //分
                int fun = Integer.valueOf(String.valueOf(getTuchiIntvPun().getValue())).intValue();
                int jikan = ji * 60 + fun;
                if (jikan == 0) {
                    BaseDialog dialog = null;
                    //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                    dialog = BaseDialog.createDialog(this,
                                                     FUNCTION_NAME,
                                                     null,
                                                     DialogConstants.BUTTON_KIND_OK,
                                                     DialogConstants.MESSAGE_KIND_WARNING,
                                                     "CM03002");
                    dialog.showDialog();
                    return;
                }
            }
            OpeFstActSptListUpdReqBO reqBO = new OpeFstActSptListUpdReqBO();
            OpeFstActSptListNoticeInfoListBO sysalmData = new OpeFstActSptListNoticeInfoListBO();
            reqBO.setSysalmData(sysalmData);

            //要求種別 パラメータの同項目を設定
            reqBO.setReqSbt(taiouSysalmCP.getReqSbt());
            //処理種別
            reqBO.setProcSbt(taiouSysalmCP.getProcSbt());
            //選択OPC
            reqBO.setSelectOpcSbtCd(taiouSysalmCP.getSelectOpcSbtCd());
            reqBO.setOpcSbtCd(taiouSysalmCP.getSelectOpcSbtCd());
            // messageID
            reqBO.setMessageId("BM0102");
            //アラームＩＤ
            if (OpeFstActSptListTaiouNoticeInfoCP.PROCSBT_ADD == taiouSysalmCP.getProcSbt()) {
                sysalmData.setAlmID(0);
            } else {
                OpeFstActSptListNoticeInfoListBO listBO = (OpeFstActSptListNoticeInfoListBO) taiouSysalmCP
                        .getSysalmList().get(0);
                sysalmData.setAlmID(listBO.getAlmID());
            }
            // アラーム名称
            sysalmData.setAlmNm(getAlarmMeishouTextField().getText());
            // 連絡先
            sysalmData.setRenrakuNm(getRenrakuNmTextField().getText());
            // 通知内容
            sysalmData.setAlmNaiyo(getAlmNaiyoTextArea().getText());
            // 通知開始時間
            //時
            int ji = Integer.valueOf(String.valueOf(getAlmTuchiJikan().getValue())).intValue();
            //分
            int fun = Integer.valueOf(String.valueOf(getAlmTuchiPun().getValue())).intValue();
            int jikan = ji * 60 + fun;
            sysalmData.setAlmTuchiTime(jikan);
            // 繰り返し通知間隔
            if (getTuchiIntvCheckBox().isSelected()) {
                ji = Integer.valueOf(String.valueOf(getTuchiIntvJikan().getValue())).intValue();
                fun = Integer.valueOf(String.valueOf(getTuchiIntvPun().getValue())).intValue();
                jikan = ji * 60 + fun;
            } else {
                jikan = 0;
            }
            sysalmData.setTuchiIntv(jikan);
            //通知解除条件
            sysalmData.setTuchiKaijo(Integer.valueOf(getTuchiKaijoComboBox().getSelectedCode()).intValue());
            //通知端末種別
            sysalmData.setTermTuchi(Integer.valueOf(getTermTuchiComboBox().getSelectedCode()).intValue());

            sendMessage(reqBO);
        }
        // 「キャンセル」ボタン押すの時
        if (newE.getSource().equals(getButtonCancel())) {
            closeActionPerformed();
        }
    }
    /**
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqMessage CS間メッセージ
     */
    public void sendMessage(AbstractCsMessage newReqMessage) {
        OpeFstActSptListExecThread thread = new OpeFstActSptListExecThread(this, newReqMessage);
        thread.start();
    }
    /**
     * <p>[概 要] 画面終わる時処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void closeFrame() {
        if (parentFrame != null) {
            // 親フレームを使用可能に設定
            parentFrame.setEnabled(true);
            // 親フレームを最前面に移動
            parentFrame.toFront();
        }
        this.dispose();
    }
    /**
     * <p>[概 要] 結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage オペレータ初動サポート一覧の表示情報検索結果
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {
        resBO = (OpeFstActSptListUpdResBO) newResMessage;
        // 処理結果正常の場合
        if (OpeFstActSptListUpdResBO.PROCRESULT_OK == resBO.getProcResult()) {
            OpeFstActSptListNoticeInfoListBO listBO = resBO.getSysalmData();
            // 通知開始時間
            int time = listBO.getAlmTuchiTime();
            if (time <= 0) {
                listBO.setAlmTuchiTimeDisp("警報発生");
            } else if (time <= 59) {
                listBO.setAlmTuchiTimeDisp("警報発生" + getFormatNum(time, 2) + "分経過");
            } else {
                int hour   = time / 60;
                int minute = time % 60;
                listBO.setAlmTuchiTimeDisp("警報発生" + getFormatNum(hour, 3) + "時間"
                                        + getFormatNum(minute, 2) + "分経過");
            }
            // 繰り返し通知間隔
            time = listBO.getTuchiIntv();
            if (time <= 0) {
                listBO.setTuchiIntvDisp("繰り返しなし");
            } else if (time <= 59) {
                listBO.setTuchiIntvDisp(getFormatNum(time, 2) + "分毎繰り返し");
            } else {
                int hour   = time / 60;
                int minute = time % 60;
                listBO.setTuchiIntvDisp(getFormatNum(hour, 3) + "時間"
                                        + getFormatNum(minute, 2) + "分毎繰り返し");
            }
            // 通知解除条件
            if (listBO.getTuchiKaijo() == NoticeInfoCancelConstants.FLG_OFF) {
                listBO.setTuchiKaijoDisp("解除無し");
            } else if (listBO.getTuchiKaijo() == NoticeInfoCancelConstants.FLG_ON) {
                listBO.setTuchiKaijoDisp("警報復旧で解除");
            }
            // 通知端末種別
            if (listBO.getTermTuchi() == TermTuchiConstants.MONITORING) {
                listBO.setTermTuchiDisp("監視端末");
            } else if (listBO.getTermTuchi() == TermTuchiConstants.CONTROL) {
                listBO.setTermTuchiDisp("統制措置者端末");
            } else if (listBO.getTermTuchi() == TermTuchiConstants.MONITORING_CONTROL) {
                listBO.setTermTuchiDisp("監視端末\n統制措置者端末");
            }
            // 画面入力情報をアラーム一覧リストに反映する。（新規の場合、末尾に優先順位をMAX＋１して追加）
            parentFrame.setListUpdResBO(resBO);
            closeFrame();
        // 処理結果エラーの場合
        } else {
            if (resBO.getDialogMessageId() != null && resBO.getDialogMessageId().equals("CM01006")) {
                dialogStat = DIALOG_GAME_CLOSE;
            } else if (OpeFstActSptListUpdResBO.PROC_RESULT_EXISTERR == resBO.getProcResult()) {
                dialogStat = DIALOG_RES_EXISTERR;
            } else {
                dialogStat = DIALOG_DO_NOTHING;
            }
            BaseDialog dialog = null;
            //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
            dialog = parentFrame.createDialog(this, DialogConstants.BUTTON_KIND_OK, resBO);
            dialog.showDialog();
        }
    }
    /**
     * <p>[概 要] スペース自動追加を行います。</p>
     * <p>[詳 細] 編集対象を桁数で半角スペース埋めします。</p>
     *            桁数2,3以外の場合、編集しません。
     * <p>[備 考] 特にありません。</p>
     * @param value 編集対象
     * @param digit 桁数
     * @return　編集結果
     */
    private String getFormatNum(int value, int digit) {
        if (digit == 2) {
            if (value < 10) {
                return " " + String.valueOf(value);
            } else {
                return String.valueOf(value);
            }
        } else if (digit == 3) {
            if (value < 10) {
                return "  " + String.valueOf(value);
            } else if (value < 100) {
                return " " + String.valueOf(value);
            } else {
                return String.valueOf(value);
            }
        }
        return String.valueOf(value);
    }

}
