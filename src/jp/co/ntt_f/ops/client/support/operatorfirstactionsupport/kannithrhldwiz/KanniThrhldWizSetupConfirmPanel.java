package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz;

import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;

import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.LineBorder;
import javax.swing.text.BadLocationException;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizardFrame;
import jp.co.ntt_f.ops.common.constants.KanniKubunConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;

/**
 * <p>[概 要] 設定確認画面の画面実装</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/18 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/27 CW32-0409 SI修正。</p>
 * <p>[履 歴] 2008/04/15 CW32-0475 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/18 胡 佳平 初版
 * @author 2008/03/27 胡 佳平 CW32-0409 SI修正
 * @author 2008/04/15 胡 佳平 CW32-0475 SI修正
 */
public class KanniThrhldWizSetupConfirmPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizSetupConfirmPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020205";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "設定確認";
    /**
     * 確認内容のScrollPaneです。
     */
    protected JScrollPane jspKakuninnnayou = null;
    /**
     * 簡易しきい値名の内容です。
     */
    protected BaseLabel confirmkanishikichimei = null;
    /**
     * 確認内容のテキストアリアです。
     */
    protected JTextArea kakuninnnayouTextArea = null;
    /**
     * 通知内容の改行専用テキストアリアです。
     */
    protected KaigyouTextArea tsuchinaiyouTextArea = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL 簡易しきい値作成ウィザード画面
     */
    public KanniThrhldWizSetupConfirmPanel(AbstractWizardFrame newWizCL) {
        super(newWizCL);
        //画面実装
        initPanel();
    }

    /**
     * <p>[概 要] 簡易しきい値名の内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return confirmkanishikichimei
     */
    private BaseLabel getConfirmkanishikichimei() {
        if (confirmkanishikichimei == null) {
            confirmkanishikichimei = new BaseLabel();
            confirmkanishikichimei.setBounds(100 - 8, 10, 600, 20);
        }
        return confirmkanishikichimei;
    }
    /**
     * <p>[概 要] 確認内容のScrollPaneのラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel　確認内容のScrollPane;
     */
    private JScrollPane getJspKakuninnnayou() {
        if (jspKakuninnnayou == null) {
            jspKakuninnnayou = new JScrollPane();
            jspKakuninnnayou.setBounds(10, 35, 720 + 21, 500 - 180);
            jspKakuninnnayou.setViewportView(getKakuninnnayouTextArea());
            jspKakuninnnayou.setBorder(new LineBorder(BaseColorConstants.BACK_WIDGETS));
        }
        return jspKakuninnnayou;
    }
    /**
     * <p>[概 要] 確認内容のテキストアリアのラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel　確認内容のテキストアリア;
     */
    protected JTextArea getKakuninnnayouTextArea() {
        if (kakuninnnayouTextArea == null) {
            kakuninnnayouTextArea = new JTextArea();
            kakuninnnayouTextArea.setEditable(false);
            kakuninnnayouTextArea.setBackground(BaseColorConstants.BACK_WIDGETS);
        }
        return kakuninnnayouTextArea;
    }
    /**
     * <p>[概 要] 通知内容のテキストアリアのラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return JTextArea　通知内容のテキストアリア;
     */
    protected KaigyouTextArea getTsuchinaiyouTextArea() {
        if (tsuchinaiyouTextArea == null) {
            tsuchinaiyouTextArea = new KaigyouTextArea();
        }
        return tsuchinaiyouTextArea;
    }
    /**
     * <p>[概 要] 確認内容のテキストアリアの内容設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setKakuninnnayou() {
        /**
         * 簡易しきい値名称です。
         */
        String kanniShikiiNm = getKanniThrhldWizCLBO().getEnData().getKanniShikiiNm();
        /**
         * 連絡先です。
         */
        String renrakuNm = getKanniThrhldWizCLBO().getEnData().getRenrakuNm();
        /**
         * 通知内容です。
         */
        String tuchiNm = getKanniThrhldWizCLBO().getEnData().getTuchiNm();
        getTsuchinaiyouTextArea().setText("");
        for (int i = 0; i < tuchiNm.length(); i++) {
            getTsuchinaiyouTextArea().append(tuchiNm.charAt(i));
        }
        tuchiNm = getTsuchinaiyouTextArea().getText();
        /**
         * 通知端末です。
         */
        String termTuchi = getKanniThrhldWizCLBO().getTermTuchi();
        /**
         * 県域名称
         */
        String eigyoNm = getKanniThrhldWizCLBO().getEigyoNm();
        /**
         * サービスセンタ名称
         */
        String scNm = getKanniThrhldWizCLBO().getScNm();
        /**
         * ビル名称
         */
        String billNm = getKanniThrhldWizCLBO().getBillNm();
        /**
         * フロア
         */
        String floor = getKanniThrhldWizCLBO().getFloorNm();
        /**
         * 設備・号器
         */
        String setubiGoki = getKanniThrhldWizCLBO().getSotNm() + " " + getKanniThrhldWizCLBO().getGoKi();
        /**
         * 終了予定
         */
        StringBuffer endYtiTimeSB = new StringBuffer();

        if (kanniShikiiNm != null && kanniShikiiNm.length() > 0) {
            getConfirmkanishikichimei().setText(kanniShikiiNm + "を次の条件で設定します");
        }
        StringBuffer sb = new StringBuffer();
        // 連絡先内容を設定です。
        if (renrakuNm != null && renrakuNm.length() > 0) {
            sb.append("　連絡先　　　　　：" + renrakuNm + "\n");
        }
        // 通知内容を設定です。
        if (tuchiNm != null && tuchiNm.length() > 0) {
            String tmp = tuchiNm;
            String tasuuchi;
            if (tmp.charAt(tmp.length() - 1) == '\n') {
                tasuuchi = tmp.substring(0, tmp.length() - 1);
            } else {
                tasuuchi = tmp;
            }
            tasuuchi = tasuuchi.replaceAll("\n", "\n　　　　　　　　　　");
            tasuuchi = tasuuchi + "\n";
            sb.append("　通知内容　　　　：" + tasuuchi);
        }
        // 通知端末種別ＣＤを設定です。
        if (termTuchi != null && termTuchi.length() > 0) {
            sb.append("　通知端末　　　　：" + termTuchi + "\n");
        }
        // 県域名称を設定です。
        if (eigyoNm != null && eigyoNm.length() > 0) {
            sb.append("　県域　　　　　　：" + eigyoNm + "\n");
        }
        // サービスセンタを設定です。
        if (scNm != null && scNm.length() > 0) {
            sb.append("　サービスセンタ　：" + scNm + "\n");
        }
        // ビルを設定です。
        if (billNm != null && billNm.length() > 0) {
            sb.append("　ビル　　　　　　：" + billNm + "\n");
        }
        // フロアを設定ですfloor
        if (floor != null && floor.length() > 0) {
            sb.append("　フロア　　　　　：" + floor + "\n");
        }
        // 設備・号器を設定です。
        if (setubiGoki != null && setubiGoki.length() > 0) {
            sb.append("　設備・号器　　　：" + setubiGoki + "\n");
        }
        // 簡易しきい値指定区分
        int kanniKubun =  getKanniThrhldWizCLBO().getEnData().getKanniKubun();
        if (kanniKubun == KanniKubunConstants.MAX_THRHLD || kanniKubun == KanniKubunConstants.MAX_MIN_THRHLD) {
            // 上限値あり、かつ
            // 下限値なしの場合
            sb.append("　上限設定　　　　：");
            sb.append(getKanniThrhldWizCLBO().getKeisokuNm() + " ");
            sb.append(getKanniThrhldWizCLBO().getKyokuseiNm());
            sb.append(realNumberFormat(getKanniThrhldWizCLBO().getEnData().getKanniUpValue().toString()) + " ");
            sb.append(getKanniThrhldWizCLBO().getKeisokutaniNm() + "　");
            sb.append(String.valueOf(getKanniThrhldWizCLBO().getEnData().getKanniUpKeizoku()));
            sb.append("分間継続で通知" + "\n");
        }
        if (kanniKubun == KanniKubunConstants.MIN_THRHLD || kanniKubun == KanniKubunConstants.MAX_MIN_THRHLD) {
            // 上限値なし、かつ
            // 下限値ありの場合
            sb.append("　下限設定　　　　：");
            sb.append(getKanniThrhldWizCLBO().getKeisokuNm() + " ");
            sb.append(getKanniThrhldWizCLBO().getKyokuseiNm());
            sb.append(realNumberFormat(getKanniThrhldWizCLBO().getEnData().getKanniDownValue().toString()) + " ");
            sb.append(getKanniThrhldWizCLBO().getKeisokutaniNm() + "　");
            sb.append(String.valueOf(getKanniThrhldWizCLBO().getEnData().getKanninDownKeizoku()));
            sb.append("分間継続で通知" + "\n");
        }
        /**
         * 終了予定
         */
        // 終了予定を設定です
        Timestamp endYtiTime = getKanniThrhldWizCLBO().getEnData().getEndYtiTime();
        Calendar cale = new GregorianCalendar();
        cale.setTime(endYtiTime);
        endYtiTimeSB.append(String.valueOf(cale.get(Calendar.YEAR)));
        endYtiTimeSB.append("/");
        endYtiTimeSB.append(getFormartNum(cale.get(Calendar.MONTH) + 1));
        endYtiTimeSB.append("/");
        endYtiTimeSB.append(getFormartNum(cale.get(Calendar.DAY_OF_MONTH)));
        endYtiTimeSB.append(" ");
        endYtiTimeSB.append(getFormartNum(cale.get(Calendar.HOUR_OF_DAY)));
        endYtiTimeSB.append(":");
        NumberFormat formatter = new DecimalFormat("00");
        endYtiTimeSB.append(formatter.format(cale.get(Calendar.MINUTE)));
        sb.append("　終了予定　　　　：" + endYtiTimeSB.toString() + "\n");

        // 確認内容のテキストアリアの内容設定です
        if (sb.toString().length() > 1) {
            getKakuninnnayouTextArea().setText(sb.toString());
        }
    }
    /**
     * <p>[概 要] スペース自動追加。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 追加前に内容
     * @return　追加後に内容
     */
    private String getFormartNum(int value) {
        if (value < 10) {
            return " " + String.valueOf(value);
        }
        return String.valueOf(value);
    }
    /**
     * <p>[概 要] 「次へ」ボタン押下時、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void nextBtnActionPerfomced() {
        getKanniThrhldWizCLBO().setTransitionEvent(true);
    }
    /**
     * <p>[概 要] フォーカス移動順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setFocusControl() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // キャンセル
        order.addOrderComponent(wizCL.getCancelButton());
        // 戻るボタン
        order.addOrderComponent(wizCL.getPreviewButton());
        // 次へボタン
        order.addOrderComponent(wizCL.getNextButton());
        // 登録ボタン
        order.addOrderComponent(wizCL.getRegisterButton());
        wizCL.setFocusTraversalPolicy(order);
        // デフォルトフォーカス設定
        wizCL.getCancelButton().requestFocus();
    }
    /**
     * <p>[概 要] パネル表示の場合、ボタン選択可能を設定する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void dispPanel() {
        // title設定する

        // CW32-0409 SI修正開始
        // wizCL.getHead1Label().setText("設定条件を確認の上、誤りがなれば登録して下さい");
        wizCL.getHead1Label().setText("設定条件を確認の上、誤りがなければ登録して下さい");
        // CW32-0409 SI修正終了

        wizCL.getHead1Label().setForeground(ScreenColorConstants.CHAR_BASE);
        setFocusControl();
        chkPanel();
        repeatChk();
        setKakuninnnayou();
    }
    /**
     * <p>[概 要] 重複チェックする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void repeatChk() {
        // 簡易しきい値作成ウィザード要求BOです.
        KanniThrhldWizReqBO kanniThrhldWizReqBO = new KanniThrhldWizReqBO();
        // 簡易しきい値作成ウィザード画面持ち回データ
        KanniThrhldWizCLBO wizCLBO = getKanniThrhldWizCLBO();
        // 起動元種別
        kanniThrhldWizReqBO.setStartUpSbt(wizCLBO.getStartUpSbt());
        // 要求種別 ４：現用チェックを設定
        kanniThrhldWizReqBO.setReqSbt(KanniThrhldWizReqBO.REQSBT_REPEATCHK);
        // チェック種別 null
        kanniThrhldWizReqBO.setChkSbt(NullValueConstants.INT_NULL);
        // 選択ＯＰＣ
        kanniThrhldWizReqBO.setSelectOpcSbtCd(wizCLBO.getSelectOpcSbtCd());
        kanniThrhldWizReqBO.setOpcSbtCd(wizCLBO.getSelectOpcSbtCd());
        // 簡易しきい値管理ＩＤ
        kanniThrhldWizReqBO.getKeyEnData().setKanniShikiiId(wizCLBO.getEnData().getKanniShikiiId());
        // ビルＩＤ
        kanniThrhldWizReqBO.getKeyEnData().setBillId(wizCLBO.getEnData().getBillId());
        // 監視装置ＩＤ
        kanniThrhldWizReqBO.getKeyEnData().setSotiId(wizCLBO.getEnData().getSotiId());
        // 計測内容CD
        kanniThrhldWizReqBO.getKeyEnData().setKeisokuCd(wizCLBO.getEnData().getKeisokuCd());
        // 簡易しきい値指定区分
        kanniThrhldWizReqBO.getKeyEnData().setKanniKubun(wizCLBO.getEnData().getKanniKubun());
        // 簡易しきい値上限値
        kanniThrhldWizReqBO.getKeyEnData().setKanniUpValue(wizCLBO.getEnData().getKanniUpValue());
        // 簡易しきい値下限値
        kanniThrhldWizReqBO.getKeyEnData().setKanniDownValue(wizCLBO.getEnData().getKanniDownValue());
        // 上限逸脱継続時間
        kanniThrhldWizReqBO.getKeyEnData().setKanniUpKeizoku(wizCLBO.getEnData().getKanniUpKeizoku());
        // 下限逸脱継続時間
        kanniThrhldWizReqBO.getKeyEnData().setKanninDownKeizoku(wizCLBO.getEnData().getKanninDownKeizoku());
        // messageID
        kanniThrhldWizReqBO.setMessageId("BM0204");
        // DB処理
        wizCL.sendMessage(kanniThrhldWizReqBO);
    }

    /**
     * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void previewActionPerfomced() {
        getKanniThrhldWizCLBO().setTransitionEvent(false);
    }
    /**
     * <p>[概 要] 画面実装を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initPanel() {
        this.setBounds(200, 40, 6017, 540 - 180);
        this.setLayout(null);
        BaseLabel temp = new BaseLabel("簡易しきい値：");
        temp.setBounds(10, 10, 90, 20);
        this.add(temp, null);
        this.add(getConfirmkanishikichimei(), null);
        this.add(getJspKakuninnnayou(), null);

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // キャンセル
        order.addOrderComponent(wizCL.getCancelButton());
        // 戻るボタン
        order.addOrderComponent(wizCL.getPreviewButton());
        // 次へボタン
        order.addOrderComponent(wizCL.getNextButton());
        // 登録ボタン
        order.addOrderComponent(wizCL.getRegisterButton());
        wizCL.setFocusTraversalPolicy(order);
    }
    /**
     * <p>[概 要] 画面項目チェックする。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ボタンを選択可能状態設定する</p>
     */
    protected void chkPanel() {
        //「次へ」設定
        wizCL.disableNextButton();
        //「戻る」は選択可能を設定
        wizCL.enablePreviewButton();
    }
    /**
     * <p>[概 要] コンボ・一覧リスト取得。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage 取得結果BO
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {
        KanniThrhldWizResBO wizResBO = (KanniThrhldWizResBO) newResMessage;
        // 処理結果正常の場合
        if (KanniThrhldWizResBO.PROCRESULT_OK == wizResBO.getProcResult()) {
            wizCL.enableRegisterButton();
        // 結果重複チェックエラーの場合
        } else if (KanniThrhldWizResBO.PROCRESULT_REPEATCHKERR == wizResBO.getProcResult()) {
            //「登録」ボタンを選択不可状態(disabel)とする。
            wizCL.disableRegisterButton();
            // CW32-0475 SI追加開始
            //キャンセルボタンにフォーカス設定
            wizCL.getCancelButton().requestFocus();
            // CW32-0475 SI追加終了
            // ガイダンスメッセージに以下のメッセージを赤文字で表示する。
            wizCL.getHead1Label().setForeground(ScreenColorConstants.CHAR_ERR_GENYOU);
            wizCL.getHead1Label().setText(
                    "設定された条件で既に簡易しきい値が設定されています");
            wizCL.getHead2Label().setForeground(ScreenColorConstants.CHAR_ERR_GENYOU);
            wizCL.getHead2Label().setText("同条件ではメンテナンス性を向上させる為に設定できません");
        // 処理結果異常（正常以外）
        } else {
            //「登録」ボタンを選択不可状態(disabel)とする。
            wizCL.disableRegisterButton();
            BaseDialog dialog = null;
            // 返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
            dialog = wizCL.createDialog(DialogConstants.BUTTON_KIND_OK, wizResBO);
            dialog.showDialog();
        }
    }
    // CW32-0475 SI追加開始
    /**
     * <p>[概 要] 設定確認画面のエラー処理。</p>
     * <p>[詳 細] エラー発生時のボタン非活性を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setConfirmErr() {
        //「登録」ボタンを選択不可状態(disable)
        wizCL.disableRegisterButton();
        //キャンセルボタンにフォーカス設定
        wizCL.getCancelButton().requestFocus();
    }
    // CW32-0475 SI追加終了
    /**
     * <p>[概 要] 画面持ち回りデータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return kanniThrhldWizCLBO を戻します。
     */
    protected KanniThrhldWizCLBO getKanniThrhldWizCLBO() {
        return ((KanniThrhldWizCL)wizCL).getKanniThrhldWizCLBO();
    }
    /**
     * <p>[概 要] 簡易しきい値WIZ通知内容の改行用テキストアリア内容変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    protected class KaigyouTextArea extends JTextArea {
        /**
         * 限定の横値
         */
        private int preferredwide = 605;
        /**
         * <p>[概 要] 内容追加。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param c 追加字符
         */
        public void append(char c) {
            char []tmp = {c};
            this.append(new String(tmp));
            // 改行判定
            if (this.getPreferredSize().width > preferredwide) {
                try {
                    this.getDocument().remove(this.getDocument().getLength() - 1, 1);
                } catch (BadLocationException e) {
                    // 自動生成された catch ブロック
                }
                this.append("\n");
                this.append(new String(tmp));
            }
        }
    }
    /**
     * <p>[概 要] 小数部が０の場合、小数点を取り除きます。</p>
     * <p>[詳 細] String オブジェクトの内容に小数点が無い場合（整数）、引数をそのまま返します。</p>
     * <p>[備 考] 小数部が有効な場合、引数をそのまま返します。</p>
     * @param strval 変換対象となる String オブジェクト
     * @return 上記メソッド説明を参照
     */
    public static String realNumberFormat(String strval) {

        if (strval.indexOf('.') < 0) {
            return strval;
        }

        DecimalFormat dft = new DecimalFormat("#0.0#####");
        String dftval = dft.format(Double.parseDouble(strval));

        if (((Double.parseDouble(dftval)) % 1) == 0) {
            return dftval.substring(0, strval.indexOf('.'));
        }

        return dftval;
    }
}

/*
 * $Log: KanniThrhldWizSetupConfirmPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
