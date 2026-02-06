package jp.co.ntt_f.ops.client.base.control;

import java.io.FileOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.channels.FileLock;
import java.util.Hashtable;
import java.util.Map;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
// CWK2-0260 PT 対応により追加
import jp.co.ntt_f.ops.client.common.gui.StartUpErrorFrame;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttf.sso.common.SSOConst;
import jp.co.nttf.sso.wrapper.SSOFacade;

/**
 * <p>[概 要] ログインの初期処理及び終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/09 CWK2-0044PT 対応。
 *            2006/02/14 CWK2-0260PT 対応。
 *            2006/07/27 CWK2-0026MA 対応。
 *            2006/07/31 CWK2-0005FC2 対応。
 *            2017/06/01 III-V1-5-1 変更。
 *            2017/09/15 CWIII-0054SI 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 西村 正英
 * @author 2006/02/14 西村 正英 CWK2-0260PT 対応
 * @author 2006/07/27 藤本 勇人 CWK2-0026MA 対応
 * @author 2006/07/31 西村 正英 CWK2-0005FC2 対応
 * @author 2017/06/01 土屋 裕児  III-V1-5-1 変更
 * @author 2017/09/15 田頭 翼 CWIII-0054SI 修正
 */
public final class LoginInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LoginInitFin.java,v 1.5 2017/08/23 01:07:21 h-koike Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(LoginInitFin.class);

    /**
     * Hashtable から設定ログイン ID を取得するためのキーです。
     */
    private static final String KEY_LOGIN_ID = "LOGIN_ID";

    /**
     * ファイルロック名です。
     */
    private static final String FILE_LOCK_NAME = "Login.lock";
    
    // III-V1-5-1 追加開始
    /**
     * サイト切替切戻機能でロックするファイル名です。
     */
    private static final String SWITCH_SITE_FILE_LOCK_NAME = "SwitchSiteLogin.lock";
    // III-V1-5-1 追加終了
    
    /**
     * ファイルロックオブジェクトです。
     */
    private static FileLock lock;

    // CWIII-0054SI 追加開始
    /**
     * システム名を設定します。
     */
    private static final String SYSTEM_NAME = "通信ビル監視システム";
    
    /**
     * 機能名を設定します。
     */
    private static final String SWITCH_SITE_FUNCTION_NAME = "サイト切替切戻";
    // CWIII-0054SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LoginInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable に通信クライアントの初期設定値を格納しています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("ログイン処理開始");
        }
        
        // III-V1-5-1 変更開始
        // サイト切替切戻機能として実行されたことを判断する為のフラグを取得する。
        boolean isSwitchSiteFlg = Boolean.parseBoolean((String) args.get("SWITCH_SITE_FLG"));
        // III-V1-5-1 変更終了
        
        // クライアント設定ディレクトリのパスを取得
        String configPath = ClientCommonPathConstants.CONFIG_PATH + ClientUtil.FILE_SEPARATOR;
        
        // III-V1-5-1 変更開始
        String lockFileName = null;
        
        // CWIII-0054SI 追加行
        String functionName = null;
        
        // サイト切替切戻機能として実行された場合は、SwitchSiteLogin.lockをロックし、
        // 通常のログインの場合は、Login.lockのファイルをロックするようにパスを設定する。
        // 備考：trueがサイト切替切戻機能での実行
        if (isSwitchSiteFlg) {
            lockFileName = SWITCH_SITE_FILE_LOCK_NAME;
            // CWIII-0054SI 追加行
            functionName = SWITCH_SITE_FUNCTION_NAME;
        } else {
            lockFileName = FILE_LOCK_NAME;
            // CWIII-0054SI 追加行
            functionName = SYSTEM_NAME;
        }
        // III-V1-5-1 変更終了

        try {

            // III-V1-5-1 修正行
//            // ファイル出力ストリームを生成
//            FileOutputStream outputStream = new FileOutputStream(configPath + FILE_LOCK_NAME);
            FileOutputStream outputStream = new FileOutputStream(configPath + lockFileName);

            // ファイルロックオブジェクトを取得
            lock = outputStream.getChannel().tryLock();
        } catch (IOException e) {

            // CWIII-0054SI 修正行
            // 二重起動エラーである事を通知
            //StartUpErrorFrame.showFrame("二重起動エラー", "CJ01009");
            StartUpErrorFrame.showFrame("二重起動エラー", "CJ01009",new String[]{functionName});
            throw new ComwareAppInitFinException(e.getMessage());
        }

        // ファイルロックオブジェクトが無い又はロックが無効な場合
        if (lock == null || !lock.isValid()) {

            // CWIII-0054SI 修正行
            // 二重起動エラーである事を通知
            //StartUpErrorFrame.showFrame("二重起動エラー", "CJ01009");
            StartUpErrorFrame.showFrame("二重起動エラー", "CJ01009",new String[]{functionName});
            throw new ComwareAppInitFinException("FileLock error of initialize.");
        }
        // III-V1-5-1 追加開始
        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        
        // 他機能・画面側でサイト切替切戻機能として実行された事を
        // 判断可能なように端末共通情報にサイト切替切戻のフラグを設定する。
        clientInfo.setSwitchSiteFlg(isSwitchSiteFlg);
        // III-V1-5-1 追加終了
        
        try {

            // ログイン画面を表示
            Class loginClass = Class.forName((String) args.get(KEY_LOGIN_ID));
            loginClass.newInstance();
        } catch (Exception e) {

            throw new ComwareAppInitFinException(e.getMessage());
        }
        
        // III-V1-5-1 変更開始
//        // 端末共通情報を取得
//        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        // III-V1-5-1 変更終了

        // 認証APIを取得
        SSOFacade ssof = SSOFacade.getInstance(clientInfo.getAccessTicket());
        // 認証APIを判定
        if (ssof != null) {

            // 属性情報を取得
            Map ssofMap = ssof.getAttribute(clientInfo.getUserId(), clientInfo.getAccessTicket());
            // 属性情報を判定
            if (ssofMap != null) {

                // ユーザIDを設定
                clientInfo.setUserId((String) ssofMap.get(ClientUtil.ATTR_USER_ID));

                // ユーザ名称を設定
                clientInfo.setUserName((String) ssofMap.get(ClientUtil.ATTR_USER_NAME));

                // ユーザ区分コードを設定
                clientInfo.setUserKbnCd(Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_USERKBN_CD)));

                // ログイン可能ユーザ以外の場合
                if (!clientInfo.isAvailableUser()) {

                    // ユーザ区分エラーである事を通知
                    StartUpErrorFrame.showFrame("ユーザ区分エラー", "CJ01008");
                    throw new ComwareAppInitFinException("【CD:" + clientInfo.getUserKbnCd() + "】is error.");
                }

                // 東西OPC区分を判定(nullの場合はデフォルト値を使用)
                if (!ssofMap.get(ClientUtil.ATTR_OPC_KBN).equals("")) {

                    // 東西OPC区分を設定
                    clientInfo.setOpcKbn(Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_OPC_KBN)));
                }

                // ブロック支店コードを判定(空文字の場合はデフォルト値を使用)
                if (!ssofMap.get(ClientUtil.ATTR_SITEN_CD).equals("")) {

                    // ブロック支店コードのインスタンスを判定
                    if (ssofMap.get(ClientUtil.ATTR_SITEN_CD) instanceof String[]) {

                        String[] buffer = (String[]) ssofMap.get(ClientUtil.ATTR_SITEN_CD);
                        int length = buffer.length;
                        int[] sitenCd = new int[length];

                        for (int i = 0; i < length; i++) {

                            sitenCd[i] = Integer.parseInt(buffer[i]);
                        }
                        // ブロック支店コードを設定
                        clientInfo.setSitenCd(sitenCd);
                    } else {

                        // ブロック支店コードを設定
                        int sitenCd = Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_SITEN_CD));
                        clientInfo.setSitenCd(new int[]{sitenCd});
                    }
                }

                // 県域支店コードを判定(空文字の場合はデフォルト値を使用)
                if (!ssofMap.get(ClientUtil.ATTR_EIGYO_CD).equals("")) {

                    // 県域支店コードのインスタンスを判定
                    if (ssofMap.get(ClientUtil.ATTR_EIGYO_CD) instanceof String[]) {

                        String[] buffer = (String[]) ssofMap.get(ClientUtil.ATTR_EIGYO_CD);
                        int length = buffer.length;
                        int[] eigyoCd = new int[length];

                        for (int i = 0; i < length; i++) {

                            eigyoCd[i] = Integer.parseInt(buffer[i]);
                        }
                        // 県域支店コードを設定
                        clientInfo.setEigyoCd(eigyoCd);
                    } else {

                        // 県域支店コードを設定
                        int eigyoCd = Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_EIGYO_CD));
                        clientInfo.setEigyoCd(new int[]{eigyoCd});
                    }
                }

                // サービスセンタコードを判定(空文字の場合はデフォルト値を使用)
                if (!ssofMap.get(ClientUtil.ATTR_SC_CD).equals("")) {

                    // サービスセンタコードのインスタンスを判定
                    if (ssofMap.get(ClientUtil.ATTR_SC_CD) instanceof String[]) {

                        String[] buffer = (String[]) ssofMap.get(ClientUtil.ATTR_SC_CD);
                        int length = buffer.length;
                        int[] scCd = new int[length];

                        for (int i = 0; i < length; i++) {

                            scCd[i] = Integer.parseInt(buffer[i]);
                        }
                        // サービスセンタコードを設定
                        clientInfo.setScCd(scCd);
                    } else {

                        // サービスセンタコードを設定
                        clientInfo.setScCd(new int[]{Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_SC_CD))});
                    }
                }

                // 資産管理会社コードを判定(空文字の場合はデフォルト値を使用)
                if (!ssofMap.get(ClientUtil.ATTR_SISNKAI_CD).equals("")) {

                    // 資産管理会社コードを設定
                    clientInfo.setSisnKaiCd(Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_SISNKAI_CD)));
                }

                // 資産管理事業本部コードを判定(空文字の場合はデフォルト値を使用)
                if (!ssofMap.get(ClientUtil.ATTR_SISNJGHB_CD).equals("")) {

                    // 資産管理事業本部コードを設定
                    clientInfo.setSisnJghbCd(Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_SISNJGHB_CD)));
                }

                // 資産管理事業部コードを判定(空文字の場合はデフォルト値を使用)
                if (!ssofMap.get(ClientUtil.ATTR_SISNJGBU_CD).equals("")) {

                    // 資産管理事業部コードを設定
                    clientInfo.setSisnJgbuCd(Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_SISNJGBU_CD)));
                }

                // 資産管理事業所コードを判定(空文字の場合はデフォルト値を使用)
                if (!ssofMap.get(ClientUtil.ATTR_SISNJGSH_CD).equals("")) {

                    // 資産管理事業所コードを設定
                    clientInfo.setSisnJgshCd(Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_SISNJGSH_CD)));
                }

                // メーカコードを判定(空文字の場合はデフォルト値を使用)
                if (!ssofMap.get(ClientUtil.ATTR_MAKER_CD).equals("")) {

                    // メーカコードを設定
                    clientInfo.setMakerCd(Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_MAKER_CD)));
                }

                // 接続先OPC区分を設定
                clientInfo.setConnOpcKbn((String) ssofMap.get(ClientUtil.ATTR_CONNOPC_KBN));

                // 機能番号を判定
                if (!ssofMap.get(ClientUtil.ATTR_FUNCTION_NO).equals("")) {

                    // 機能番号のインスタンスを判定
                    if (ssofMap.get(ClientUtil.ATTR_FUNCTION_NO) instanceof String[]) {

                        String[] buffer = (String[]) ssofMap.get(ClientUtil.ATTR_FUNCTION_NO);
                        int length = buffer.length;
                        int[] functionNo = new int[length];

                        for (int i = 0; i < length; i++) {

                            // 機能番号の要素が空文字の場合
                            if (buffer[i].equals("")) {

                                functionNo[i] = NullValueConstants.INT_NULL;
                            } else {

                                functionNo[i] = Integer.parseInt(buffer[i]);
                            }
                        }
                        // 機能番号を設定
                        clientInfo.setFunctionNo(functionNo);
                    } else {

                        // 機能番号を設定
                        int functionNo = Integer.parseInt((String) ssofMap.get(ClientUtil.ATTR_FUNCTION_NO));
                        clientInfo.setFunctionNo(new int[]{functionNo});
                    }
                // CWK2-0026MA 追加開始
                } else {
                    // 空文字の場合は空配列を使用
                    clientInfo.setFunctionNo(new int[]{});
                // CWK2-0026MA 追加終了
                }

                // アイネットアドレスを取得
                InetAddress ia = null;

                try {

                    ia = InetAddress.getByName(InetAddress.getLocalHost().getHostName());
                    // 端末ホスト名を設定
                    clientInfo.setTermHostName(ia.getHostName());
                    // 端末IPアドレスを設定
                    clientInfo.setTermIpAddrss(ia.getHostAddress());
                } catch (UnknownHostException e) {

                    // 端末IPアドレスの取得に失敗した事を通知
                    StartUpErrorFrame.showFrame("端末IPアドレス取得エラー", "CJ01007");
                    throw new ComwareAppInitFinException("TermIpAddrss acquisition error of initialize.");
                }

                // 個人ユーザIDを設定(ログイン時はユーザIDを設定する)
                clientInfo.setPersonalUserId((String) ssofMap.get(ClientUtil.ATTR_USER_ID));

                // 会社を設定
                clientInfo.setCompanyNm((String) ssofMap.get(ClientUtil.ATTR_COMPANY_NM));

                // 部署を設定
                clientInfo.setBusyoNm((String) ssofMap.get(ClientUtil.ATTR_BUSYO_NM));
                
                // III-V1-5-1 追加開始
                // サイト切替切戻機能として実行された場合、ログインユーザが統制措置者以外はエラーダイアログを表示して処理終了
                if (isSwitchSiteFlg && clientInfo.getUserKbnCd() != 12) {
                    StartUpErrorFrame.showFrame("ユーザー属性情報取得エラー", "CJ01006");
                    throw new ComwareAppInitFinException("User attribute information acquisition error of initialize.");
                }
                // III-V1-5-1 追加終了

                // デバック出力の場合
                if (MHH.isDebug()) {

                    MHH.debug("端末共通情報：" + clientInfo.toString());
                }
            } else {

                // ユーザー属性情報の取得に失敗した事を通知
                StartUpErrorFrame.showFrame("ユーザー属性情報取得エラー", "CJ01006");
                throw new ComwareAppInitFinException("User attribute information acquisition error of initialize.");
            }
        } else {

            // ユーザー属性情報の取得に失敗した事を通知
            StartUpErrorFrame.showFrame("ユーザー属性情報取得エラー", "CJ01006");
            throw new ComwareAppInitFinException("User attribute information acquisition error of initialize.");
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] ログアウト処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        // 端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // 認証APIを取得
        SSOFacade ssof = SSOFacade.getInstance(clientInfo.getAccessTicket());

        // 認証APIを判定
        if (ssof != null) {

            // ログアウトした結果を取得
            int logoutState = ssof.logout(clientInfo.getAccessTicket());

            // ログアウトした結果が異常の場合
            if (logoutState == SSOConst.SSO_MSG_GENERAL_ERROR) {

                // CWK2-0005FC2 削除開始
//                // システム異常ログを出力
//                FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
//                fatalLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
//                fatalLogHelper.setMessageId("CJ01010");
//                fatalLogHelper.setMessageValues(new String[]{String.valueOf(logoutState)});
//                fatalLogHelper.writeLog();
                // CWK2-0005FC2 削除終了
            }
        } else {

            // システム異常ログを出力
            FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
            fatalLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            fatalLogHelper.setMessageId("LZ00104");
            fatalLogHelper.writeLog();
        }
    }
}

/*
 * $Log: LoginInitFin.java,v $
 * Revision 1.5  2017/08/23 01:07:21  h-koike
 * III-V1-4 ポーティングの修正内容を元に戻す。（二重起動チェックできなくなるため）
 *
 */