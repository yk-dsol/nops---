package jp.co.ntt_f.ops.switchsiteclient.base.ServerAccess;

import java.util.HashMap;
import java.util.Hashtable;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.services.rmi.severe.ReqChangeBO;
import jp.co.ntt_f.ops.base.services.rmi.severe.ReqRecoverBO;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// III-V1-5-1 変更開始
//import jp.co.ntt_f.ops.sysutil.dr.GekijinConstants;
//import jp.co.ntt_f.ops.sysutil.dr.util.GekijinUtil;
import jp.co.ntt_f.ops.switchsiteclient.base.log.LogHelperWrapper;
import jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite.SwitchSiteCL;
//III-V1-5-1 変更終了

/**
 * <p>[概 要] このクラスの概要を記述する。（末尾に「。」を必ず付加すること）</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] ※ II期のソースをコピー</p>
 * <p>[環 境] Java2SDK 1.4.2, JDBC 2.0</p>
 * <p>[履 歴] 2017/07/28 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 日本HP 鈴木 靖之
 * @author 2017/07/28 土屋 裕児  III-V1-5-1 変更
 */
public class ServerAccess extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ServerAccess.java,v 1.3 2017/07/28 08:24:58 y-tuchiya Exp $";

    /**
     * 呼び出し機能（激甚切替）
     */
    public static final int FUNCTION_TYPE_CHANGE = 1;

    /**
     * 呼び出し機能（激甚切戻）
     */
    public static final int FUNCTION_TYPE_RECOVER = 2;

    /**
     * サーバタイプ初期値
     */
    private static final int SERVER_TYPE_NOT_SETTING = 0;

    /**
     * サーバ処理中フラグ　未起動(-1)
     */
    public static final int SERVER_CALL_NOT_RUNNING = -1;

    /**
     * サーバ処理中フラグ　正常終了(0)
     */
    public static final int SERVER_CALL_OK = 0;

    /**
     * サーバ処理中フラグ　異常終了(1)
     */
    public static final int SERVER_CALL_NG = 1;

    /**
     * サーバ処理中フラグ　起動中(2)
     */
    public static final int SERVER_CALL_RUNNING = 2;

    /**
     * ステータス（正常）
     */
    public static final String SERVER_STATUS_OK = "0000";

    /**
     * ステータス（異常）
     */
    public static final String SERVER_STATUS_NG = "9999";

    /**
     * サーバタイプ
     */
    public int serverType = SERVER_TYPE_NOT_SETTING;

    /**
     * サーバ処理中フラグ
     */
    private int callStatus = SERVER_CALL_NOT_RUNNING;

    /**
     * サーバデータマップ
     */
    private HashMap svDataMap = null;

    /**
     * 激甚切替要求ビジネスオブジェクト
     */
    public ReqChangeBO reqChangeBO = null;

    /**
     * 激甚切戻要求ビジネスオブジェクト
     */
    public ReqRecoverBO reqRecoverBO = null;

    /**
     * 呼び出し元機能
     */
    public int functionType = 0;

    /**
     * context factory.
     */
    private final static String JNDI_FACTORY = "weblogic.jndi.WLInitialContextFactory";
    
    // III-V1-5-1 追加開始
    /**
     * サイト切替切戻画面のオブジェクト。
     */
    protected SwitchSiteCL switchSiteCL = SwitchSiteCL.getInstance();
    
    /**
     * ログ出力用インスタンス
     */
    protected final LogHelperWrapper logHelper = new LogHelperWrapper();
    // III-V1-5-1 追加終了
    
    /**
     * <p>[概 要] 処理中フラグを起動中に設定します。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。 </p>
     */
    public ServerAccess(HashMap svDataMap, int gekijinJoutaiFlg, int functionType) {
        // サーバ処理中フラグを「起動中」に設定
        this.callStatus = SERVER_CALL_RUNNING;
        this.svDataMap = svDataMap;
        this.functionType = functionType;

        // 端末共通情報の取得
        ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();

        if (functionType == FUNCTION_TYPE_CHANGE) {
            // 激甚切替の時
            // 激甚切替要求オブジェクト実装
            reqChangeBO = new ReqChangeBO();
            reqChangeBO.setSvreFlag(gekijinJoutaiFlg);

            reqChangeBO.setBusyoNm(clientCommonInfo.getBusyoNm());
            reqChangeBO.setCompanyNm(clientCommonInfo.getCompanyNm());
            reqChangeBO.setIpAddress(clientCommonInfo.getTermIpAddrss());
            reqChangeBO.setUserId(clientCommonInfo.getPersonalUserId());
            reqChangeBO.setUserKbnCd(clientCommonInfo.getUserKbnCd());
            if (clientCommonInfo.isPersonalized()) {
                reqChangeBO.setUserName(clientCommonInfo.getPersonalUserName());
            } else {
                reqChangeBO.setUserName(clientCommonInfo.getUserName());
            }

            // 被災センタを示す東西OPC識別CDを設定する
            int destCentCd = 0;
            // III-V1-5-1 変更行
            //if(GekijinUtil.getEWFlg().equals(GekijinConstants.FLG_EAST)) {
            if(switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.YOBI_OPERATING) {

                destCentCd = Integer.parseInt(GekijinConstants.FLG_WEST);

            } else {
                destCentCd = Integer.parseInt(GekijinConstants.FLG_EAST);

            }
            reqChangeBO.setDestCentCd(destCentCd);

        } else if (functionType == FUNCTION_TYPE_RECOVER) {
            // 激甚切戻の時
            // 激甚切戻要求オブジェクト実装
            reqRecoverBO = new ReqRecoverBO();
            reqRecoverBO.setSvreFlag(gekijinJoutaiFlg);

            reqRecoverBO.setBusyoNm(clientCommonInfo.getBusyoNm());
            reqRecoverBO.setCompanyNm(clientCommonInfo.getCompanyNm());
            reqRecoverBO.setIpAddress(clientCommonInfo.getTermIpAddrss());
            reqRecoverBO.setUserId(clientCommonInfo.getPersonalUserId());
            reqRecoverBO.setUserKbnCd(clientCommonInfo.getUserKbnCd());
            if (clientCommonInfo.isPersonalized()) {
                reqRecoverBO.setUserName(clientCommonInfo.getPersonalUserName());
            } else {
                reqRecoverBO.setUserName(clientCommonInfo.getUserName());
            }

            int recvCentCd = 0;
            // III-V1-5-1 変更行
            //if(GekijinUtil.getEWFlg().equals(GekijinConstants.FLG_EAST)) {
            if(switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING) {
            
                recvCentCd = Integer.parseInt(GekijinConstants.FLG_EAST);

            } else {
                recvCentCd = Integer.parseInt(GekijinConstants.FLG_WEST);

            }
            reqRecoverBO.setRecvCentCd(recvCentCd);
        }
    }

    /**
     * <p>[概 要] 処理中フラグを起動中に設定します。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。 </p>
     * @param svDataMap サーバ情報ハッシュ
     * @param functionType 呼び出し元機能
     */
    public ServerAccess(HashMap svDataMap, int functionType) {
        // サーバ処理中フラグを「起動中」に設定
        this.callStatus = SERVER_CALL_RUNNING;
        this.svDataMap = svDataMap;
        this.functionType = functionType;

    }

    /**
     * <p>[概 要] サーバ処理中フラグを返却します。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。 </p>
     * @return
     */
    public int getStatus() {
        return this.callStatus;
    }

    /**
     * <p>[概 要] サーバ処理中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。 </p>
     * @param callStatus
     */
    public void setStatus(int callStatus) {
        this.callStatus = callStatus;
    }

    /**
     * <p>[概 要] 処理対象ホスト名を返却します。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。 </p>
     * @return
     */
    public String getServerHostName() {
        return (String) svDataMap.get("host");
    }

    /**
     * <p>[概 要] ポート番号を返却します。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。 </p>
     * @return
     */
    public String getServerPort() {
        return (String) svDataMap.get("port");
    }

    /**
     * <p>[概 要] サーバオブジェクト名を返却します。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。 </p>
     * @return
     */
    public String getServerObject() {
        return (String) svDataMap.get("object");
    }

    /**
     * <p>[概 要] lookupのURIを返却します。</p>
     * <p>[詳 細] 特にありません。 </p>
     * <p>[備 考] 特にありません。 </p>
     * @return
     */
    public String getRMIAddress() {
        String address = getServerHostName() + ":" + getServerPort() + "/" + getServerObject();

        return address;
    }

    /**
     * <p>[概 要] InitialContext。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public static InitialContext getInitialContext(String url) throws NamingException {
        Hashtable env = new Hashtable();
        env.put(Context.INITIAL_CONTEXT_FACTORY, JNDI_FACTORY);
        env.put(Context.PROVIDER_URL, url);
        return new InitialContext(env);
    }
    
    // III-V1-5-1 削除開始
//    /**
//     * <p>[概 要] サーバAP停止用TeraTermMacroを実行します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。 </p>
//     * @param ttlFileName AP停止TeraTermMacroファイル名
//     * @param host 実行先ホスト名
//     * @param ttlLogFileName 実行ログファイル名
//     * @param ttlLogOkStr 実行ログ正常文字列
//     * @param sleepTime 処理待ち合わせ時間
//     * @param loginUser ログインユーザID
//     * @param loginPasswd ログインパスワード
//     * @param suInfoStr スイッチユーザ情報文字列
//     * @return 正常に停止したらtrue、そうでなければfalse
//     * @throws Exception
//     */
//    public boolean execStopServer(String ttlFileName, String host, String ttlLogFileName,
//            String ttlLogOkStr, long sleepTime, String loginUser, String loginPasswd, String suInfoStr) throws Exception {
//
//        boolean isOk = true;
//
//        // Tera Term Macroを実行する
//        GekijinUtil.sshConnect(ttlFileName, host, host + "_" + ttlLogFileName, loginUser, loginPasswd, suInfoStr);
//
//        // 処理待ち合わせ
//        Thread.sleep(sleepTime);
//
//        // ログファイル解析
//        isOk = GekijinUtil.teraTermLogAnalyze(host + "_" + ttlLogFileName, ttlLogOkStr);
//
//        return isOk;
//
//    }
    // III-V1-5-1 削除終了
}

/*
 * $Log: ServerAccess.java,v $
 * Revision 1.3  2017/07/28 08:24:58  y-tuchiya
 * イベント履歴登録の修正対応
 *
 * Revision 1.2  2006/02/01 09:07:02  alice
 * *** empty log message ***
 *
 * Revision 1.1  2005/08/31 09:36:16  alice
 * change module.
 *
 * Revision 1.2  2005/07/29 02:07:03  alice
 * change logfile -> host_logfile.
 *
 * Revision 1.1  2005/06/30 09:48:15  alice
 * create "ALICE" repository.
 *
 */