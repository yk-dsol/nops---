package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.nttf.sso.wrapper.SSOFacade;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

/**
 * <p>[概 要] 対応情報詳細・対応完了者情報入力画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/07 CWK2-0082 MA 対応。</p>
 * <p>[履 歴] 2026/04/14 IV-V1-2-1 対応</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 * @author 2006/08/08 山口 優 CWK2-0082 MA コード変換異常処理対応
 * @author 2026/04/14 久保田 萌実 IV-V1-2-1 対応
 */
public class InputSupportEndInfoCL extends AbstractSupportFrame
    implements IParameterReceiver {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InputSupportEndInfoCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面名を設定します。
     */
    private static final String FUNCTION_NAME = "対応完了者入力";

    /**
     * 必須項目入力エラーメッセージIDです。
     */
    private static final String MSG_NO_INPUT = "CZ00001";

    /**
     * 全角入力エラーメッセージIDです。
     */
    private static final String MSG_INVALID_INPUT = "CZ00007";

    // CWK2-0082 MA 追加開始
    /**
     * 認証APIでユーザ情報取得失敗したときに出力するメッセージIDです。
     */
    private static final String API_GETINFOMATION_ERROR = "CI01001";
    // CWK2-0082 MA 追加終了

    /**
     * 全角入力エラーチェックフラグです。
     */
    private static final boolean MSG_INVALID_INPUT_CHK_FLAG = false;

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 対応元パネルです。
     */
    private BasePanel panel4 = null;

    /**
     * 対応元ユーザコードラベルです。
     */
    private BaseLabel label16 = null;

    /**
     * 対応元ユーザコードテキストフィールドです。
     */
    private BaseTextField text8 = null;

    /**
     * 対応元会社名ラベルです。
     */
    private BaseLabel label17 = null;

    /**
     * 対応元会社名テキストフィールドです。
     */
    private BaseTextField text9 = null;

    /**
     * 対応元部署名ラベルです。
     */
    private BaseLabel label18 = null;

    /**
     * 対応元部署名テキストフィールドです。
     */
    private BaseTextField text10 = null;

    /**
     * 対応元担当者名ラベルです。
     */
    private BaseLabel label19 = null;

    /**
     * 対応元担当者名テキストフィールドです。
     */
    private BaseTextField text11 = null;

    /**
     * 対応先コード変換ボタンです。
     */
    private BaseButton button4 = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton button7 = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton button8 = null;

    /**
     * 遷移パラメータ情報です。
     */
    private SupportEndCP taiouEndCP = new SupportEndCP();

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * ダイアログ回答です。
     */
    private int dialogAnswer;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InputSupportEndInfoCL() {
        super(true);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconifiedFlag フラグ
     */
    public InputSupportEndInfoCL(boolean iconifiedFlag) {
        super(iconifiedFlag);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 所有者
     */
    public InputSupportEndInfoCL(AbstractFrame newParentFrame) {
        super(true);
        if (newParentFrame != null) {
            this.parentFrame = newParentFrame;
            this.parentFrame.setEnabled(false);
        }
        initialize();
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        receiveParameter(null, newParameter);
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {

        if (newParameter != null) {
            this.taiouEndCP = (SupportEndCP) newParameter;
        }
    }
    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // サイズを設定
        this.setSize(555, 250);
        // 所有者の中心に表示位置を設定
        if (parentFrame != null) {
            this.setLocationRelativeTo(parentFrame);
        }
        // コンテントペインを設定
        this.setContentPane(getMainPanel());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(text8);
        order.addOrderComponent(button4);
        order.addOrderComponent(text9);
        order.addOrderComponent(text10);
        order.addOrderComponent(text11);
        order.addOrderComponent(button7);
        order.addOrderComponent(button8);
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        dialogAnswer = answer;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);

            mainPanel.add(getPanel4(), null);

            mainPanel.add(getButton7(), null);
            mainPanel.add(getButton8(), null);

        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 対応元パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元パネル
     */

    private BasePanel getPanel4() {
        if (panel4 == null) {
            panel4 = new BasePanel();
            panel4.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("対応完了者");
            panel4.setBorder(tb);
            panel4.setBounds(10, 10, 530, 165);

            panel4.add(getLabel16(), null);
            panel4.add(getText8(), null);
            panel4.add(getButton4(), null);

            panel4.add(getLabel17(), null);
            panel4.add(getText9(), null);

            panel4.add(getLabel18(), null);
            panel4.add(getText10(), null);

            panel4.add(getLabel19(), null);
            panel4.add(getText11(), null);

        }
        return panel4;
    }

    /**
     * <p>[概 要] 対応元ユーザコードラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元ユーザコードラベル
     */
    private BaseLabel getLabel16() {
        if (label16 == null) {
            label16 = new BaseLabel();
            label16.setBounds(10, 20, 100, 25);
            label16.setText("ユーザコード：");
        }
        return label16;
    }

    /**
     * <p>[概 要] 対応元ユーザコードテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元ユーザコードテキストフィールド
     */

    private BaseTextField getText8() {
        if (text8 == null) {
            text8 = new BaseTextField();
            text8.setBounds(100, 20, 105, 25);
            text8.setEditable(true);
            text8.setLimitLen(15, false);
        }
        return text8;
    }

    /**
     * <p>[概 要] コード変換ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton コード変換ボタン
     */
    private BaseButton getButton4() {
        if (button4 == null) {
            button4 = new BaseButton();
            button4.setLocation(215, 20);
            button4.setText("コード変換");
            button4.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ユーザ検索処理
                    getUserData();
                }
            });
        }
        return button4;
    }

    /**
     * <p>[概 要] 対応元会社名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元会社名ラベル
     */

    private BaseLabel getLabel17() {
        if (label17 == null) {
            label17 = new BaseLabel();
            label17.setBounds(46, 55, 65, 25);
            label17.setText("会社名：");
        }
        return label17;
    }

    /**
     * <p>[概 要] 対応元会社名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元会社名テキストフィールド
     */
    private BaseTextField getText9() {
        if (text9 == null) {
            text9 = new BaseTextField();
            text9.setBounds(100, 55, 255, 25);
            text9.setEditable(true);
            text9.setLimitLen(40, false);
        }
        return text9;
    }

    /**
     * <p>[概 要] 対応元部署名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元部署名ラベル
     */
    private BaseLabel getLabel18() {
        if (label18 == null) {
            label18 = new BaseLabel();
            label18.setBounds(46, 90, 65, 25);
            label18.setText("部署名：");
        }
        return label18;
    }

    /**
     * <p>[概 要] 対応元部署名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元部署名テキストフィールド
     */
    private BaseTextField getText10() {
        if (text10 == null) {
            text10 = new BaseTextField();
            text10.setBounds(100, 90, 375, 25);
            text10.setEditable(true);
            text10.setLimitLen(60, false);
        }
        return text10;
    }

    /**
     * <p>[概 要] 対応元担当者名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元担当者名ラベル
     */
    private BaseLabel getLabel19() {
        if (label19 == null) {
            label19 = new BaseLabel();
            label19.setBounds(30, 125, 65, 25);
            label19.setText("担当者名：");
            label19.setFont(FontFactory.getDefaultBoldFont());
        }
        return label19;
    }

    /**
     * <p>[概 要] 対応元担当者名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元担当者名テキストフィールド
     */

    private BaseTextField getText11() {
        if (text11 == null) {
            text11 = new BaseTextField();
            text11.setBounds(100, 125, 195, 25);
            text11.setEditable(true);
            text11.setLimitLen(30, false);
        }
        return text11;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 登録ボタン
     */

    private BaseButton getButton7() {
        if (button7 == null) {
            button7 = new BaseButton();
            button7.setLocation(10, 185);
            button7.setText("登録");
            button7.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    buttonActionRegist();
                }
            });
        }
        return button7;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getButton8() {
        if (button8 == null) {
            button8 = new BaseButton();
            button8.setLocation(428, 185);
            button8.setText("閉じる");
            button8.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    buttonActionClose();
                }
            });
        }
        return button8;
    }

    /**
     * <p>[概 要] ユーザ検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getUserData() {

        // 端末共通情報を取得
        String uid = "";
        uid = trimAll(text8.getText());

        if (uid == null || uid.trim().length() == 0) {
            return;
        }

        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // 認証APIを取得
        SSOFacade ssof = SSOFacade.getInstance(clientInfo.getAccessTicket());
        // CWK2-0082 MA 修正開始
//        Map userInf = ssof.getAttribute(uid, clientInfo.getAccessTicket());
//
//        if (userInf != null) {
//            // ユーザIDを設定
//            String cpnm = (String) userInf.get(ClientUtil.ATTR_COMPANY_NM);
//            String bsnm = (String) userInf.get(ClientUtil.ATTR_BUSYO_NM);
//            String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);
//
//            // 対応元情報
//            text9.setText(cpnm);
//            text10.setText(bsnm);
//            text11.setText(ttnm);
//        }
        if (ssof != null) {
            Map userInf = ssof.getAttribute(uid, clientInfo.getAccessTicket());

            if (userInf != null) {
                // ユーザIDを設定
                String cpnm = (String) userInf.get(ClientUtil.ATTR_COMPANY_NM);
                String bsnm = (String) userInf.get(ClientUtil.ATTR_BUSYO_NM);
                String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);

                // 対応元情報
                text9.setText(cpnm);
                text10.setText(bsnm);
                text11.setText(ttnm);
            } else {
                // 認証API 情報取得エラー時
                showApiErrorDialog();
            }
        } else {
            // 認証API 情報取得エラー時
            showApiErrorDialog();
        }
        // CWK2-0082 MA 修正終了
    }

    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
     */
    protected void buttonActionRegist() {
        String txt1 = trimAll(text9.getText());
        String txt2 = trimAll(text10.getText());
        String txt3 = trimAll(text11.getText());
        if (txt3 == null) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    MSG_NO_INPUT, new String[]{"担当者名"});

            // ダイアログを表示します。
            dialog.showDialog();
            return;
        }
        if (MSG_INVALID_INPUT_CHK_FLAG && txt1 != null
                && StringUtil.rtrim(txt1).getBytes().length < (2 * StringUtil.rtrim(txt1).length())) {

            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    MSG_INVALID_INPUT, new String[]{"会社名"});

            // ダイアログを表示します。
            dialog.showDialog();
            return;
        }
        if (MSG_INVALID_INPUT_CHK_FLAG && txt2 != null
                && StringUtil.rtrim(txt2).getBytes().length < (2 * StringUtil.rtrim(txt2).length())) {

            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    MSG_INVALID_INPUT, new String[]{"部署名"});

            // ダイアログを表示します。
            dialog.showDialog();
            return;
        }
        if (MSG_INVALID_INPUT_CHK_FLAG && txt3 != null
                && StringUtil.rtrim(txt3).getBytes().length < (2 * StringUtil.rtrim(txt3).length())) {

            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    MSG_INVALID_INPUT, new String[]{"担当者名"});

            // ダイアログを表示します。
            dialog.showDialog();
            return;
        }

        taiouEndCP.setTaiouEndKnm(txt1);
        taiouEndCP.setTaiouEndBnm(txt2);
        taiouEndCP.setTaiouEndNm(txt3);

        // 画面を終了
        closeActionPerformed();

        // 親画面にて、対応完了を行います。
        if (parentFrame instanceof IInputSupportEndInfoCallBack) {
            ((IInputSupportEndInfoCallBack) parentFrame).inputSupportEndInfoCallBack(taiouEndCP);
        }
    }

    // CWK2-0082 MA 追加開始
    /**
     * <p>[概 要] 認証API 情報取得エラー時に表示するダイアログです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0082 MA 対応により追加。</p>
     */
    private void showApiErrorDialog() {
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");

        BaseDialog apiDialog = null;
        apiDialog = BaseDialog.createDialog(
                this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_WARNING,
                API_GETINFOMATION_ERROR);
        apiDialog.showDialog();
    }
    // CWK2-0082 MA 追加終了

    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
     */
    protected void buttonActionClose() {
        // 画面を終了
        closeActionPerformed();
    }

    /**
     * <p>[概 要] ダイアログのモーダルをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param modalFlg モーダルフラグ
     */
    protected void setModal(boolean modalFlg) {
    }

    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     */
    public void closeActionPerformed() {

        if (parentFrame != null) {
            parentFrame.setEnabled(true);
            parentFrame.toFront();
        }
        // 画面を終了
        // ダイアログを破棄
        dispose();
    }

    /**
     * <p>[概 要] ダイアログでキーを離したときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームにキーを離された結果を返してダイアログを破棄します。</p>
     * @param e キーイベント
     */
    protected void dialogKeyReleased(KeyEvent e) {

        // 画面を終了
        closeActionPerformed();
    }

    /**
     * <p>[概 要] 画面の初期情報を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームを使用不可能に設定します。</p>
     */

    public void displaySupportEndInfoInput() {

        // 対応完了情報表示
        text9.setText(taiouEndCP.getTaiouEndKnm());
        text10.setText(taiouEndCP.getTaiouEndBnm());
        text11.setText(taiouEndCP.getTaiouEndNm());
        // ダイアログを表示
        setVisible(true);
    }

    /**
     * <p>[概 要] Stringの半角、全角スペースをTrimして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string Trim変換したいString
     * @return Trim後値
     */
    private String trimAll(String string) {
        String rtn = null;
        if (string != null) {
            rtn = StringUtil.rtrim(StringUtil.ltrim(string));
            if (rtn == null || rtn.length() == 0) {
                rtn = null;
            }
        }
        return rtn;
    }
}

/*
 * $Log: InputSupportEndInfoCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */