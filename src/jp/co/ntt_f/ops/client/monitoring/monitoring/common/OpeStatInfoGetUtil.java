package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 設備運転状況項目取得ユーティリティクラスです。</p>
 * <p>[詳 細] コンテキストメニュー表示のために設備運転状況項目取得を行います。</p>
 * <p>[備 考] 非常駐、同期通信についてはスレッドを呼び出して処理を行います。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public final class OpeStatInfoGetUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名に設備運転状況項目取得の実行機能名を設定します。
     */
    private static final String EXECUTOR_NAME = " 設備運転状況項目取得機能";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(OpeStatInfoGetUtil.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private OpeStatInfoGetUtil() {
    }

    /**
     * <p>[概 要] 親画面から受け取ったパラメータをCS間通信BOにセットします。</p>
     * <p>[詳 細] 設備運転状況項目取得処理を非同期で行うスレッドを呼び出します。</p>
     * <p>[備 考] 画面表示に必要なデータを取得するためにスレッドを呼び出します。</p>
     * @param opeStatBO パラメータ情報
     * @return パラメータ情報に成功したかどうか  true:成功/false:失敗
     */
    public static boolean getOpeStatInfo(OpeStatBO opeStatBO) {

        if (MHH.isDebug()) {
            MHH.debug("(input) opeStatBO = " + opeStatBO.toString());
        }

        // 情報要求電文項目
        if (opeStatBO == null) {
            setErrorLog();
            opeStatBO.setInfoRsltCnt(0);
            return false;
        }

        try {

            // 設備運転状況項目取得処理を同期で行うクラス呼出
            OpeStatInfoEvent opeStatInfoEv = new OpeStatInfoEvent(opeStatBO);
            OpeStatBO opeStatRslt = opeStatInfoEv.action();

            // 結果を設定する
            opeStatBO.setInfoRsltCnt(opeStatRslt.getInfoRsltCnt());

            // 設備運転状況項目数0件以上の場合
            if (opeStatRslt.getInfoRsltCnt() > 0) {

                opeStatBO.setSknKomokuNm(opeStatRslt.getSknKomokuNm());
                opeStatBO.setShoriNo(opeStatRslt.getShoriNo());
                opeStatBO.setSotiId(StringUtil.rtrim(opeStatRslt.getSotiId()));
                opeStatBO.setChildSotiId(opeStatRslt.getChildSotiId());
                return true;

            // 設備運転状況項目数0件の場合
            } else {

                opeStatBO.setSknKomokuNm("");
                opeStatBO.setShoriNo("");
                opeStatBO.setSotiId("");
                opeStatBO.setChildSotiId("");
                return false;
            }

        } catch (Exception ex) {
            setErrorLog(ex);
            opeStatBO.setInfoRsltCnt(0);
            return false;
        }
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     */
    private static void setErrorLog() {
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(EXECUTOR_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * @param ex 例外
     */
    private static void setErrorLog(Exception ex) {
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(EXECUTOR_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.setException(ex);
        logHelper.writeLog();
    }

}

/*
* $Log: OpeStatInfoGetUtil.java,v $
* Revision 1.1.1.1  2017/04/26 10:02:12  cvs
*
*
*/
