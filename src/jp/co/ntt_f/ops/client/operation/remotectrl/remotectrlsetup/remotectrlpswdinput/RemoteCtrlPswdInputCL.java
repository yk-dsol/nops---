package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlpswdinput;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// CWK2-0032 PT2 削除開始
//import java.util.Map;
// CWK2-0032 PT2 削除終了
import javax.swing.JPasswordField;
//IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// CWK2-0032 PT2 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
// CWK2-0032 PT2 削除終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.BasePlainDocument;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup.RemoteCtrlSetupCL;
// CWK2-0032 PT2 削除開始
//import jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup.RemoteCtrlSetupReceParamCP;
// CWK2-0032 PT2 削除終了
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
// CWK2-0032 PT2 削除開始
//import jp.co.ntt_f.ops.common.constants.FunctionNumConstants;
//import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CWK2-0032 PT2 削除終了
// IV-V1-2-1 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0032 PT2 削除開始
//import jp.co.nttf.sso.common.SSOConst;
//import jp.co.nttf.sso.wrapper.SSOFacade;
// CWK2-0032 PT2 削除終了


/**
 * <p>[概 要] 遠隔制御パスワード入力画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/05/30 CWK2-0032 PT2 対応。</p>
 * <p>[履 歴] 2007/06/04 故障管理ID:0000354 対応。</p>
 * <p>[履 歴] 2026/03/06 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/05/30 梅崎 聡 CWK2-0032 PT2 故障対応
 * @author 2007/06/04 原口 雅則 故障管理ID:0000354 対応
 * @author 2026/03/06 竹村 昇丸 IV-V1-2-1 変更
 */
public class RemoteCtrlPswdInputCL extends AbstractOperationFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlPswdInputCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能 ID に遠隔制御パスワード入力の画面 ID を設定します。
     */
    private static final String FUNCTION_ID = "D010100";

    /**
     * 機能名に遠隔制御パスワード入力の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "遠隔制御用パスワード入力";
    // IV-V1-2-1 削除開始
    ///**
    // * デバッグログを出力するための MessageHandlingHelper です。
    // */
    //private static final MessageHandlingHelper MHH = MessageHandlerUtil
    //    .getMessageHandlingHelper(RemoteCtrlPswdInputCL.class);
    // IV-V1-2-1 削除終了
    /**
     * 遠隔制御パスワード入力画面の表示領域の高さです。
     */
    private static final int VIEW_HEIGHT = 160;

    /**
     * 遠隔制御パスワード入力画面の表示領域の幅です。
     */
    private static final int VIEW_WIDTH = 325;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * ユーザＩＤラベルです。
     */
    private BaseLabel userIdLbl = null;

    /**
     * パスワードラベルです。
     */
    private BaseLabel pswdLbl = null;

    /**
     * ユーザＩＤテキストフィールドです。
     */
    private BaseTextField userIdTxtFld = null;

    /**
     * パスワードフィールドです。
     */
    private JPasswordField pswdFld = null;

    /**
     * OK ボタンです。
     */
    private BaseButton okBtn = null;

    /**
     * ｷｬﾝｾﾙ ボタンです。
     */
    private BaseButton cancellBtn = null;

    // CWK2-0032 PT2 削除開始
//  /**
//   * ダイアログです。
//   */
//  private BaseDialog dialog;
    // CWK2-0032 PT2 削除終了

    /**
     * 機能終了フラグです。
     */
    private boolean endFuncFlag;
    // IV-V1-2-1 削除開始
    ///**
    // * 遠隔制御設定画面です。
    // */
    //private RemoteCtrlSetupCL remoteCtrlSetupCL;
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteCtrlPswdInputCL() {
        super(false);
        initialize();
    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 画面の設定及びディスパッチャーにCS間メッセージのリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);
        // タイトル
        this.setTitle(FUNCTION_NAME);
        // 位置とサイズを設定
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, VIEW_WIDTH, VIEW_HEIGHT));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, VIEW_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, VIEW_HEIGHT + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        // contentPaneプロパティを設定
        this.setContentPane(getMainPanel());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        // 「パスワードフィールド」をフォーカスオーダー次に設定
        order.addOrderComponent(pswdFld);
        // 「OKボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(okBtn);
        // 「ｷｬﾝｾﾙボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(cancellBtn);
        // 「ユーザＩＤテキストフィールド」をフォーカスオーダーの最初に設定
        order.addOrderComponent(userIdTxtFld);

        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
        // デフォルトボタンを「ログイン」ボタンに設定します。
        this.rootPane.setDefaultButton(okBtn);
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
            mainPanel.add(getUserIdLbl(), null);
            mainPanel.add(getPswdLbl(), null);
            mainPanel.add(getUserIdTxtFld(), null);
            mainPanel.add(getPswdFld(), null);
            mainPanel.add(getOkBtn(), null);
            mainPanel.add(getCancellBtn(), null);
        }
        return mainPanel;
    }


    /**
     * <p>[概 要] ユーザＩＤラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザＩＤラベル
     */
    private BaseLabel getUserIdLbl() {
        if (userIdLbl == null) {
            userIdLbl = new BaseLabel();
            userIdLbl.setSize(90, 25);
            userIdLbl.setLocation(45, 20);
            userIdLbl.setText("ユーザＩＤ：");
        }
        return userIdLbl;
    }


    /**
     * <p>[概 要] パスワードラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パスワードラベル
     */
    private BaseLabel getPswdLbl() {
        if (pswdLbl == null) {
            pswdLbl = new BaseLabel();
            pswdLbl.setSize(90, 25);
            pswdLbl.setLocation(45, 55);
            pswdLbl.setText("パスワード：");
        }
        return pswdLbl;
    }


    /**
     * <p>[概 要] ユーザＩＤテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザＩＤテキストフィールド
     */
    private BaseTextField getUserIdTxtFld() {
        if (userIdTxtFld == null) {
            userIdTxtFld = new BaseTextField();
            userIdTxtFld.setLocation(140, 20);
            userIdTxtFld.setLimitLen(256, false);
            userIdTxtFld.setText(ClientCommonInfo.getInstance().getPersonalUserId());
            // 故障管理ID:0000354 追加行
            userIdTxtFld.setImeEnabled(false);
        }
        return userIdTxtFld;
    }


    /**
     * <p>[概 要] パスワードフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パスワードフィールド
     */
    private JPasswordField getPswdFld() {
        if (pswdFld == null) {
            pswdFld = new JPasswordField();
            pswdFld.setLocation(140, 55);
            pswdFld.setSize(130, 25);
            pswdFld.setDocument(new BasePlainDocument(256, false));
            pswdFld.setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
            pswdFld.setForeground(BaseColorConstants.FORE_WIDGETS);
        }
        return pswdFld;
    }


    /**
     * <p>[概 要] OK ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OK ボタン
     */
    private BaseButton getOkBtn() {
        if (okBtn == null) {
            okBtn = new BaseButton("OK");
            okBtn.setLocation(45, 95);
            okBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // OK実行処理
                    okBtnActionPerformed(e);
                }
            });
        }
        return okBtn;
    }


    /**
     * <p>[概 要] ｷｬﾝｾﾙ ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ｷｬﾝｾﾙ ボタン
     */
    private BaseButton getCancellBtn() {
        if (cancellBtn == null) {
            cancellBtn = new BaseButton("ｷｬﾝｾﾙ");
            cancellBtn.setLocation(160, 95);
            cancellBtn.addActionListener(new CloseButtonActionAdapter(this));
        }
        return cancellBtn;
    }


    /**
     * <p>[概 要] OK ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void okBtnActionPerformed(ActionEvent e) {
        // CWK2-0032 PT2 修正開始
//      // メッセージID
//      String messageId;
//      // メッセージに埋め込む文字列
//      String messageValues = null;
//      char[] password = pswdFld.getPassword();
//
//      // ユーザＩＤ入力判定
//      if (userIdTxtFld.getText().length() <= 0) {
//          // 機能終了フラグを設定
//          endFuncFlag = false;
//          messageId = "CZ00001";
//          messageValues = "ユーザＩＤ";
//      // パスワード入力判定
//      } else if (String.valueOf(password).length() <= 0) {
//          // 機能終了フラグを設定
//          endFuncFlag = false;
//          messageId = "CZ00001";
//          messageValues = "パスワード";
//      // 上記以外の場合
//      } else {
//          // アクセスチケット
//          StringBuffer ticketBuffer = new StringBuffer();
//          // 認証APIを取得(初回のアクセスチケットはnull)
//          SSOFacade ssof = SSOFacade.getInstance(null);
//          // ログインした結果
//          int loginState;
//          // ログアウトした結果
//          int logoutState;
//
//          // 認証APIを判定
//          if (ssof != null) {
//              // ログインした結果を取得
//              loginState = ssof.login(userIdTxtFld.getText(), String.valueOf(password), ticketBuffer);
//              // ログインした結果が正常の場合
//              if (loginState == SSOConst.SSO_MSG_GENERAL_SUCCESS) {
//                  // 属性情報を取得
//                  Map ssofMap = ssof.getAttribute(userIdTxtFld.getText(), ticketBuffer.toString());
//                  // 属性情報を判定
//                  if (ssofMap != null) {
//                      // ログアウトした結果を取得
//                      logoutState = ssof.logout(ticketBuffer.toString());
//                      // ログアウトした結果が異常の場合
//                      if (logoutState == SSOConst.SSO_MSG_GENERAL_ERROR) {
//                          // 機能終了フラグを設定
//                          endFuncFlag = true;
//                          messageId = "CD01003";
//                      } else {
//
//                          /*
//                           * 属性情報(ユーザ区分コード)チェック
//                           */
//                          int userCd = Integer.parseInt((String)ssofMap.get(ClientUtil.ATTR_USERKBN_CD));
//                          if (userCd != UserDivCdConstants.F_CO_USER
//                                  && userCd != UserDivCdConstants.FE_CO_USER) {
//                              endFuncFlag = true;
//                              messageId = "CD01004";
//
//                          } else {
//
//                              /*
//                               * 属性情報(機能番号)チェック
//                               */
//                              boolean hasFunctionNo = false;
//                              int[] functionNo = toFunctionNoArray(ssofMap
//                                  .get(ClientUtil.ATTR_FUNCTION_NO));
//                              if (MHH.isDebug()) {
//                                  int length = functionNo.length;
//                                  MHH.debug("遠隔制御パスワード入力より機能番号を取得しました length = [" + length + "]");
//                                  for (int i = 0; i < length; i++) {
//                                      MHH.debug("functionNo[" + i + "]"
//                                          + String.valueOf(functionNo[i]));
//                                  }
//                                  MHH.debug(ssofMap.toString());
//                              }
//                              int length = functionNo.length;
//                              for (int i = 0; i < length; i++) {
//                                  if (functionNo[i] == FunctionNumConstants.REMOTE_CONTROL) {
//                                      // 遠隔制御機能番号がある場合
//                                      hasFunctionNo = true;
//                                      break;
//                                  }
//                              }
//                              if (hasFunctionNo) {
//                                  // 機能番号に遠隔制御機能番号 ("106") があった場合
//
//                                  // 遠隔制御設定画面画面起動時の受取パラメータを生成
//                                  RemoteCtrlSetupReceParamCP param = new RemoteCtrlSetupReceParamCP();
//                                  int connopcKbn = Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_CONNOPC_KBN));
//                                  // 東西OPC識別CDを設定
//                                  param.setOpssbtCd(connopcKbn);
//                                  // 制御用ユーザＩＤを設定
//                                  param.setCtrlUserId((String) ssofMap.get(ClientUtil.ATTR_USER_ID));
//                                  // 制御用会社名称を設定
//                                  param.setCtrlCompNm((String) ssofMap.get(ClientUtil.ATTR_COMPANY_NM));
//                                  // 制御用部署名称を設定
//                                  param.setCtrlUserBumnNm((String) ssofMap.get(ClientUtil.ATTR_BUSYO_NM));
//                                  // 制御用担当者名称を設定
//                                  param.setCtrlUserNm((String) ssofMap.get(ClientUtil.ATTR_USER_NAME));
//                                  // 遠隔制御設定画面を表示
//                                  remoteCtrlSetupCL = new RemoteCtrlSetupCL();
//                                  remoteCtrlSetupCL.receiveParentParameter(param);
//                                  remoteCtrlSetupCL.setVisible(true);
//                                  // 画面終了
//                                  closeActionPerformed();
//                                  return;
//                              } else {
//                                  // 機能番号に遠隔制御機能番号 ("106") が無かった場合
//                                  // 指定されたアカウントでは、遠隔制御は実行できません。
//                                  // 機能終了フラグを設定
//                                  endFuncFlag = true;
//                                  messageId = "CD01004";
//                              }
//                          }
//                      }
//                  } else {
//                      // 属性エラー時
//                      // ログアウトした結果を取得
//                      logoutState = ssof.logout(ticketBuffer.toString());
//                      // ログアウトした結果が正常の場合
//                      if (logoutState == SSOConst.SSO_MSG_GENERAL_SUCCESS) {
//                          // 機能終了フラグを設定
//                          endFuncFlag = true;
//                          messageId = "CD01002";
//                      } else {
//                          // 機能終了フラグを設定
//                          endFuncFlag = true;
//                          messageId = "CD01003";
//                      }
//                  }
//              } else if (loginState == SSOConst.SSO_MSG_LOGIN_WARN_EXPIRED) {
//                  // 有効期限切れ（"指定されたアカウント／パスワードの有効期限が切れています。"）
//                  // 機能終了フラグを設定
//                  endFuncFlag = false;
//                  messageId = "CD01005";
//              } else {
//                  // 機能終了フラグを設定
//                  endFuncFlag = false;
//                  // ログインエラー
//                  messageId = "CD01001";
//              }
//          } else {
//              // 機能終了フラグを設定
//              endFuncFlag = true;
//              // 認証API取得失敗
//              messageId = "CD01002";
//          }
//      }
//
//      // 機能終了フラグを判定
//      if (endFuncFlag) {
//          // ダイアログを生成
//          dialog = BaseDialog.createDialog(this,
//                                           this.getTitle(),
//                                           null,
//                                           DialogConstants.BUTTON_KIND_OK,
//                                           DialogConstants.MESSAGE_KIND_ERROR,
//                                           messageId);
//
//          // ダイアログを表示
//          dialog.showDialog();
//      } else {
//          // 機能終了フラグを設定
//          endFuncFlag = false;
//          // ダイアログを生成
//          dialog = BaseDialog.createDialog(this,
//                                           this.getTitle(),
//                                           null,
//                                           DialogConstants.BUTTON_KIND_OK,
//                                           DialogConstants.MESSAGE_KIND_WARNING,
//                                           messageId,
//                                           new String[]{messageValues});
//
//          // ダイアログを表示
//          dialog.showDialog();
//      }

        // OK・キャンセルボタンを非活性
        setOkCancellBtn(false);

        // ログイン処理を非同期で行う為のスレッドを生成
        RemoteCtrlPswdInputProcessThread thread
                = new RemoteCtrlPswdInputProcessThread(this,
                                                       userIdTxtFld.getText(),
                                                       String.valueOf(pswdFld.getPassword()));

        // ログイン処理を非同期で行う為のスレッドをを開始
        thread.start();
        // CWK2-0032 PT2 修正終了
    }


    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        // ボタン押下結果が「OK」及び機能終了フラグが「true」の場合
        if (answer == DialogConstants.OK_OPTION && endFuncFlag) {
            // 画面終了
            closeActionPerformed();

        // CWK2-0032 PT2 修正開始
//      }
        } else {
            // OK・キャンセルボタンを活性
            setOkCancellBtn(true);
        }
        // CWK2-0032 PT2 修正終了
    }


    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        // CWK2-0032 PT2 修正開始
//      if (remoteCtrlSetupCL == null) {
//          // 遠隔制御設定画面を開いていない場合
//
//          // メニューインジケータへ遠隔制御機能グループが全て閉じられたことを通知
//          MenuIndicatorCL.getInstance().menuReturn("D0101");
//      }

        // メニューインジケータへ遠隔制御機能グループが全て閉じられたことを通知
        MenuIndicatorCL.getInstance().menuReturn("D0101");
        // CWK2-0032 PT2 修正終了

        // フレームを破棄
        dispose();
    }


    // CWK2-0032 PT2 削除開始
//  /**
//   * <p>[概 要] Object を int の配列を作成しその配列へ設定します。</p>
//   * <p>[詳 細] 特にありません。</p>
//   * <p>[備 考] 特にありません。</p>
//   * @param attrFunctionNoObj 機能番号(Object)
//   * @return 機能番号(int[])
//   */
//  private int[] toFunctionNoArray(Object attrFunctionNoObj) {
//
//      int[] functionNo;
//      if (attrFunctionNoObj != null) {
//          try {
//              if (attrFunctionNoObj instanceof String[]) {
//                  String[] attrFunctionNo = (String[]) attrFunctionNoObj;
//                  if (attrFunctionNo != null) {
//                      int length = attrFunctionNo.length;
//                      functionNo = new int[length];
//                      for (int i = 0; i < length; i++) {
//                          functionNo[i] = Integer.parseInt(attrFunctionNo[i]);
//                      }
//                      return functionNo;
//                  }
//              } else if (attrFunctionNoObj instanceof String) {
//                  String attrFunctionNo = (String) attrFunctionNoObj;
//                  if (attrFunctionNo != null) {
//                      int fc = Integer.parseInt(attrFunctionNo);
//                      return new int[] {fc};
//                  }
//              }
//          } catch (NumberFormatException e) {
//          } catch (NullPointerException e) {
//          }
//      }
//      return new int[0];
//  }
    // CWK2-0032 PT2 削除終了


    /**
     * <p>[概 要] ログインが完了した際に呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0032 PT2 対応により追加
     */
    public void loginCompletion() {

        // 画面をプライベートロック
        synchronized (this) {
            // 待機中の全てのスレッドを再開
            notifyAll();
        }
    }


    /**
     * <p>[概 要] 機能終了フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0032 PT2 対応により追加
     * @param newEndFuncFlag 機能終了フラグ
     */
    public void setEndFuncFlag(boolean newEndFuncFlag) {

        endFuncFlag = newEndFuncFlag;
    }


    /**
     * <p>[概 要] ＯＫ・キャンセルボタンの活性・非活性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0032 PT2 対応により追加
     * @param flg 活性・非活性フラグ
     */
    public void setOkCancellBtn(boolean flg) {

        okBtn.setEnabled(flg);
        cancellBtn.setEnabled(flg);
        repaint();
    }
}


/*
 * $Log: RemoteCtrlPswdInputCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */