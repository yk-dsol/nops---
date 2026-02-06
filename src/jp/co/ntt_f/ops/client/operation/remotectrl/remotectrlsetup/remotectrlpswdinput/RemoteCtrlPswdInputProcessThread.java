package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlpswdinput;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup.RemoteCtrlSetupCL;
import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup.RemoteCtrlSetupReceParamCP;
import jp.co.ntt_f.ops.common.constants.FunctionNumConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
import jp.co.nttf.sso.wrapper.SSOFacade;

/**
 * <p>[概 要] ログイン処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] ログイン処理の際に処理中ダイアログを生成し、表示します。
 *            ユーザーの認証結果が正常の場合は、待機中の全てのスレッドを再開します。
 *            ユーザーの認証結果が異常の場合は、処理中ダイアログを消去後に生成した警告ダイアログを表示します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/30 CWK2-0032 PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/30 梅崎 聡 初版
 */
public final class RemoteCtrlPswdInputProcessThread extends AbstractEventThread  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlPswdInputProcessThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RemoteCtrlPswdInputProcessThread.class);

    /**
     * ログイン ID です。
     */
    private String loginId = null;

    /**
     * パスワードです。
     */
    private String password = null;

    /**
     * 警告ダイアログです。
     */
    private BaseDialog warningDialog = null;

    /**
     * 遠隔制御設定画面です。
     */
    private RemoteCtrlSetupCL remoteCtrlSetupCL = null;

    /**
     * 機能終了フラグです。
     */
    private boolean endFuncFlag;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 処理中ダイアログの親フレーム
     * @param newLoginId     ログイン ID
     * @param newPassword    パスワード
     */
    public RemoteCtrlPswdInputProcessThread(AbstractFrame newParentFrame, String newLoginId, String newPassword) {

        super(newParentFrame, false);
        this.loginId = newLoginId;
        this.password = newPassword;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("ログイン機能：ログイン処理を非同期で行う為のスレッド開始");
        }

        // メッセージID
        String messageId = null;
        // メッセージに埋め込む文字列
        String messageValues = null;

        // ユーザＩＤ入力判定
        if (loginId.length() <= 0) {
            // 機能終了フラグを設定
            endFuncFlag = false;
            messageId = "CZ00001";
            messageValues = "ユーザＩＤ";
        // パスワード入力判定
        } else if (password.length() <= 0) {
            // 機能終了フラグを設定
            endFuncFlag = false;
            messageId = "CZ00001";
            messageValues = "パスワード";
        // 上記以外の場合
        } else {

            // アクセスチケットの格納領域を生成
            StringBuffer ticketBuffer = new StringBuffer();
            // 認証 API を取得（初回のアクセスチケットは null）
            SSOFacade ssof = SSOFacade.getInstance(null);

            // ログインした結果
            int loginState;
            // ログアウトした結果
            int logoutState;

            // 認証 API の取得に成功した場合
            if (ssof != null) {

                // ログイン結果を取得
                loginState = ssof.login(loginId, password, ticketBuffer);

                // デバック出力の場合
                if (MHH.isDebug()) {

                    MHH.debug("ログインする際に使用するログインID       ：【" + loginId + "】");
                    MHH.debug("ログインする際に使用するパスワード       ：【" + password + "】");
                    MHH.debug("ログインする際に使用するアクセスチケット ：【" + ticketBuffer + "】");
                    MHH.debug("ログイン結果                             ：【" + loginState + "】");
                }

                // ログインした結果が正常の場合
                if (loginState == SSOConst.SSO_MSG_GENERAL_SUCCESS) {
                    // 属性情報を取得
                    Map ssofMap = ssof.getAttribute(loginId, ticketBuffer.toString());
                    // 属性情報を判定
                    if (ssofMap != null) {
                        // ログアウトした結果を取得
                        logoutState = ssof.logout(ticketBuffer.toString());
                        // ログアウトした結果が異常の場合
                        if (logoutState == SSOConst.SSO_MSG_GENERAL_ERROR) {
                            // 機能終了フラグを設定
                            endFuncFlag = true;
                            messageId = "CD01003";
                        } else {

                            /*
                             * 属性情報(ユーザ区分コード)チェック
                             */
                            int userCd = Integer.parseInt((String)ssofMap.get(ClientUtil.ATTR_USERKBN_CD));
                            if (userCd != UserDivCdConstants.F_CO_USER
                                    && userCd != UserDivCdConstants.FE_CO_USER) {
                                endFuncFlag = true;
                                messageId = "CD01004";

                            } else {

                                /*
                                 * 属性情報(機能番号)チェック
                                 */
                                boolean hasFunctionNo = false;
                                int[] functionNo = toFunctionNoArray(ssofMap
                                    .get(ClientUtil.ATTR_FUNCTION_NO));
                                if (MHH.isDebug()) {
                                    int length = functionNo.length;
                                    MHH.debug("遠隔制御パスワード入力より機能番号を取得しました length = [" + length + "]");
                                    for (int i = 0; i < length; i++) {
                                        MHH.debug("functionNo[" + i + "]"
                                            + String.valueOf(functionNo[i]));
                                    }
                                    MHH.debug(ssofMap.toString());
                                }

                                int length = functionNo.length;
                                for (int i = 0; i < length; i++) {
                                    if (functionNo[i] == FunctionNumConstants.REMOTE_CONTROL) {
                                        // 遠隔制御機能番号がある場合
                                        hasFunctionNo = true;
                                        break;
                                    }
                                }

                                if (hasFunctionNo) {
                                    // 機能番号に遠隔制御機能番号 ("106") があった場合

                                    // 遠隔制御設定画面画面起動時の受取パラメータを生成
                                    RemoteCtrlSetupReceParamCP param = new RemoteCtrlSetupReceParamCP();
                                    int connopcKbn =
                                        Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_CONNOPC_KBN));
                                    // 東西OPC識別CDを設定
                                    param.setOpssbtCd(connopcKbn);
                                    // 制御用ユーザＩＤを設定
                                    param.setCtrlUserId((String) ssofMap.get(ClientUtil.ATTR_USER_ID));
                                    // 制御用会社名称を設定
                                    param.setCtrlCompNm((String) ssofMap.get(ClientUtil.ATTR_COMPANY_NM));
                                    // 制御用部署名称を設定
                                    param.setCtrlUserBumnNm((String) ssofMap.get(ClientUtil.ATTR_BUSYO_NM));
                                    // 制御用担当者名称を設定
                                    param.setCtrlUserNm((String) ssofMap.get(ClientUtil.ATTR_USER_NAME));
                                    // 遠隔制御設定画面を表示
                                    remoteCtrlSetupCL = new RemoteCtrlSetupCL();
                                    remoteCtrlSetupCL.receiveParentParameter(param);
                                    remoteCtrlSetupCL.setVisible(true);
                                    // ログイン画面にログインが完了したことを通知
                                    ((RemoteCtrlPswdInputCL)getParentFrame()).loginCompletion();
                                    return;
                                } else {
                                    // 機能番号に遠隔制御機能番号 ("106") が無かった場合
                                    // 指定されたアカウントでは、遠隔制御は実行できません。
                                    // 機能終了フラグを設定
                                    endFuncFlag = true;
                                    messageId = "CD01004";
                                }
                            }
                        }
                    } else {
                        // 属性エラー時
                        // ログアウトした結果を取得
                        logoutState = ssof.logout(ticketBuffer.toString());
                        // ログアウトした結果が正常の場合
                        if (logoutState == SSOConst.SSO_MSG_GENERAL_SUCCESS) {
                            // 機能終了フラグを設定
                            endFuncFlag = true;
                            messageId = "CD01002";

                        } else {
                            // 機能終了フラグを設定
                            endFuncFlag = true;
                            messageId = "CD01003";
                        }
                    }
                } else if (loginState == SSOConst.SSO_MSG_LOGIN_WARN_EXPIRED) {
                    // 有効期限切れ（"指定されたアカウント／パスワードの有効期限が切れています。"）
                    // 機能終了フラグを設定
                    endFuncFlag = false;
                    messageId = "CD01005";

                } else {
                    // 機能終了フラグを設定
                    endFuncFlag = false;
                    // ログインエラー
                    messageId = "CD01001";
                }

            // 上記以外の場合（認証 API の取得に失敗した場合）
            } else {
                // 機能終了フラグを設定
                endFuncFlag = true;
                // 認証API取得失敗
                messageId = "CD01002";
            }
        }

        ((RemoteCtrlPswdInputCL)getParentFrame()).setEndFuncFlag(endFuncFlag);

        // 機能終了フラグを判定
        if (endFuncFlag) {
            // エラーダイアログを生成
            warningDialog = BaseDialog.createDialog(this.getParentFrame(),
                                                    this.getParentFrame().getTitle(),
                                                    null,
                                                    DialogConstants.BUTTON_KIND_OK,
                                                    DialogConstants.MESSAGE_KIND_ERROR,
                                                    messageId);
        } else {
            // 警告ダイアログを生成
            warningDialog = BaseDialog.createDialog(this.getParentFrame(),
                                                    this.getParentFrame().getTitle(),
                                                    null,
                                                    DialogConstants.BUTTON_KIND_OK,
                                                    DialogConstants.MESSAGE_KIND_WARNING,
                                                    messageId,
                                                    new String[]{messageValues});
        }

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("ログイン機能：ログイン処理を非同期で行う為のスレッド終了");
        }
    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

        // 警告ダイアログが存在する場合
        if (warningDialog != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        // 警告ダイアログを表示
                        warningDialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        } else {

            if (remoteCtrlSetupCL != null) {
                ((RemoteCtrlPswdInputCL)getParentFrame()).setVisible(false);
            }
        }
    }


    /**
     * <p>[概 要] Object を int の配列を作成しその配列へ設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param attrFunctionNoObj 機能番号(Object)
     * @return 機能番号(int[])
     */
    private int[] toFunctionNoArray(Object attrFunctionNoObj) {

        int[] functionNo;
        if (attrFunctionNoObj != null) {
            try {
                if (attrFunctionNoObj instanceof String[]) {
                    String[] attrFunctionNo = (String[]) attrFunctionNoObj;
                    if (attrFunctionNo != null) {
                        int length = attrFunctionNo.length;
                        functionNo = new int[length];
                        for (int i = 0; i < length; i++) {
                            functionNo[i] = Integer.parseInt(attrFunctionNo[i]);
                        }
                        return functionNo;
                    }
                } else if (attrFunctionNoObj instanceof String) {
                    String attrFunctionNo = (String) attrFunctionNoObj;
                    if (attrFunctionNo != null) {
                        int fc = Integer.parseInt(attrFunctionNo);
                        return new int[] {fc};
                    }
                }
            } catch (NumberFormatException e) {
            } catch (NullPointerException e) {
            }
        }
        return new int[0];
    }
}

/*
 * $Log: RemoteCtrlPswdInputProcessThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
