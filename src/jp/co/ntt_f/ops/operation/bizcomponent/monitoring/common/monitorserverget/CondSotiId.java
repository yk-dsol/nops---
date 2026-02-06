package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.common.monitorserverget;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask.AlarmMaskBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視サーバのIPアドレスを取得するためのユーティリティメソッド
 *            コレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class CondSotiId {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CondSotiId.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskBT.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "監視サーバIPアドレス取得処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private CondSotiId() {
    }

    /**
     * <p>[概 要] 監視装置IDから監視サーバのIPアドレスを取得します。</p>
     * <p>[詳 細] 指定された監視装置IDをもとにテーブルを検索し、</p>
     *            得られた監視サーバの IP アドレスを返します。</p>
     * <p>[備 考] 監視サーバのIPアドレスを取得できなかった場合は nullを返しログを出力します。</p>
     * @param userId ユーザーＩＤ
     * @param conn 共有オブジェクト格納オブジェクト
     * @param sotiId 監視装置ID
     * @return 監視サーバのIPアドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String getIpAddress(String userId, DBConnection conn, String sotiId)
            throws SQLException {

        //IPアドレス
        String ipAddress = null;

        //DBの作成
        CondSotiIdGetSotiIfCdDAO condSotiIdGetSotiIfCdDAO
            = new CondSotiIdGetSotiIfCdDAO(userId);
        //BOの作成
        CondSotiIdBO condSotiIdBO = new CondSotiIdBO();
        //データ設定
        condSotiIdBO.setSotiId(sotiId);

        //設備Ｉ／Ｆ種別検索処理
        List lstSotiIfCd = (List)condSotiIdGetSotiIfCdDAO.select(conn, condSotiIdBO);

        //設備Ｉ／Ｆ種別が取得できなかった場合
        if (lstSotiIfCd.isEmpty()) {
            // メッセージの設定
            String[] messageValue = new String[]{"監視装置", "監視装置ＩＤ＝" + sotiId};
            //ログの設定
            setErrorLogHelper(userId, messageValue);
            return ipAddress;
        }

        // 設備Ｉ／Ｆ種別検索結果を取得
        condSotiIdBO = (CondSotiIdBO)lstSotiIfCd.get(0);
        // 監視装置ＩＤを再設定
        condSotiIdBO.setSotiId(sotiId);

        // 取得したデータがnullだった場合
        if (condSotiIdBO.getSotiIfCd() == NullValueConstants.INT_NULL) {
            // メッセージの設定
            String[] messageValue = new String[]{"監視装置", "監視装置ＩＤ＝" + sotiId};
            //ログの設定
            setErrorLogHelper(userId, messageValue);
            return ipAddress;
        }

        //ＳＮＭＰ装置の場合
        if (condSotiIdBO.getSotiIfCd() == SotiIfCdConstants.SNMP) {

            //DBの作成
            CondSotiIdSnmpDAO condSotiIdSnmpDAO
                = new CondSotiIdSnmpDAO(userId);
            //監視装置ID処理
            List lstSnmp = (List)condSotiIdSnmpDAO.select(conn, condSotiIdBO);
            if (!lstSnmp.isEmpty()) {
                CondSotiIdBO row = (CondSotiIdBO)lstSnmp.get(0);

                // メッセージの設定
                String[] messageValue = new String[]{"監視サーバIPアドレス取得情報(サーバ管理、"
                                                    + "ＳＮＭＰ装置・通信サーバ管理)",
                                                    "監視装置ＩＤ＝" + sotiId};
                //ＩＰアドレス取得
                ipAddress = getNormalIpAdress(conn, row, userId, messageValue);

            // データが取得できない場合
            } else {
                // メッセージの設定
                String[] messageValue = new String[]{"監視サーバIPアドレス取得情報(サーバ管理、"
                                                    + "ＳＮＭＰ装置・通信サーバ管理)",
                                                    "監視装置ＩＤ＝" + sotiId};
                //ログの設定
                setErrorLogHelper(userId, messageValue);
            }

        //センタ接続装置の場合
        } else {

            // 取得したデータがnullだった場合
            if (condSotiIdBO.getXferId() == null) {
                // メッセージの設定
                String[] messageValue = new String[]{"監視装置", "監視装置ＩＤ＝" + sotiId};
                //ログの設定
                setErrorLogHelper(userId, messageValue);
            }

            //DBの作成
            CondSotiIdMureDAO condSotiIdMureDAO
                = new CondSotiIdMureDAO(userId);
            //センタ接続装置ID処理
            List lstMure = (List)condSotiIdMureDAO.select(conn, condSotiIdBO);
            if (!lstMure.isEmpty()) {
                CondSotiIdBO row = (CondSotiIdBO)lstMure.get(0);

                // メッセージの設定
                String[] messageValue = new String[]{"監視サーバIPアドレス取得情報(サーバ管理、"
                                                    + "センタ接続装置・通信サーバ管理、"
                                                    + "情報転送装置)",
                                                    "情報転送装置ＩＤ＝" + condSotiIdBO.getXferId()};
                //ＩＰアドレス取得
                ipAddress = getNormalIpAdress(conn, row, userId, messageValue);

            // データが取得できない場合
            } else {
                // メッセージの設定
                String[] messageValue = new String[]{"監視サーバIPアドレス取得情報(サーバ管理、"
                                                    + "センタ接続装置・通信サーバ管理、"
                                                    + "情報転送装置)",
                                                    "情報転送装置ＩＤ＝" + condSotiIdBO.getXferId()};
                //ログの設定
                setErrorLogHelper(userId, messageValue);
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("送信ＩＰアドレス：" + ipAddress);
        }
        return ipAddress;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    private static String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] ＩＰアドレス取得。</p>
     * <p>[詳 細] サーバの状態が正常のＩＰアドレスを返します。</p>
     * <p>[備 考] サーバの状態が正常以外の場合、nullを返しログを出力します。</p>
     * @param conn 共有オブジェクト格納オブジェクト
     * @param condSotiIdBO 監視ＳＶ検索情報
     * @param userId ユーザーＩＤ
     * @param messageValue ログメッセージ
     * @return ＩＰアドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private static String getNormalIpAdress(DBConnection conn, CondSotiIdBO condSotiIdBO,
            String userId, String[] messageValue)
        throws SQLException {

        String ipAddress = null;
        //状態フラグが正常の場合
        if (condSotiIdBO.getConnectSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
            //IPアドレス取得
            ipAddress = condSotiIdBO.getConnectIpAddress();
        //状態フラグが正常以外の場合
        } else {
            //代替サーバのデータが存在しない場合
            if (condSotiIdBO.getTrblIpAddress() == null
                    && condSotiIdBO.getTrblSvrJotaiFlg() == NullValueConstants.INT_NULL) {
                //ログの設定
                setErrorLogHelper(userId, messageValue);
            //代替サーバの状態フラグが正常の場合
            } else if (condSotiIdBO.getTrblSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
                //IPアドレス取得
                ipAddress = condSotiIdBO.getTrblIpAddress();
            //サーバ、代替サーバが共に正常以外の場合
            } else {
                // 代替サーバＩＰアドレス取得処理
                ipAddress = getSubServerIpAdress(conn, condSotiIdBO, userId, messageValue);
            }
        }
        return ipAddress;
    }

    /**
     * <p>[概 要] 代替サーバＩＰアドレス取得。</p>
     * <p>[詳 細] サーバの状態が正常のＩＰアドレスを返します。</p>
     * <p>[備 考] サーバの状態が正常以外の場合、nullを返しログを出力します。</p>
     * @param conn 共有オブジェクト格納オブジェクト
     * @param condSotiIdBO 監視ＳＶ検索情報
     * @param userId ユーザーＩＤ
     * @param messageValue ログメッセージ
     * @return ＩＰアドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private static String getSubServerIpAdress(DBConnection conn, CondSotiIdBO condSotiIdBO,
            String userId, String[] messageValue)
        throws SQLException {

        String ipAddress = null;

        //DBの作成
        CondSotiIdGetSubServerIpDAO condSotiIdGetSubServerIpDAO
            = new CondSotiIdGetSubServerIpDAO(userId);
        //BOの作成
        CondSotiIdGetSubServerIpBO condSotiIdGetSubServerIpBO = new CondSotiIdGetSubServerIpBO();

        boolean serverFlg = true;
        String newIpAddress = condSotiIdBO.getTrblIpAddress();
        Set ipAdress = new HashSet();

        // 取得したＩＰアドレスを追加
        ipAdress.add(condSotiIdBO.getConnectIpAddress());
        ipAdress.add(condSotiIdBO.getTrblIpAddress());
        // エラーログ用の代替サーバＩＰアドレス
        StringBuffer trblIpAddress = new StringBuffer(condSotiIdBO.getTrblIpAddress());
        boolean trblIpAddressFlg = false;

        // 正常なサーバが検索されるか同じサーバが検索されるまで以下の処理を繰り返す
        while (serverFlg) {

            // データ設定
            condSotiIdGetSubServerIpBO.setConnectIpAddress(newIpAddress);
            // 代替サーバＩＰアドレス取得処理
            List lstSubServerIp = (List)condSotiIdGetSubServerIpDAO.select(conn, condSotiIdGetSubServerIpBO);

            // 代替サーバＩＰアドレスが取得できなかった場合
            if (lstSubServerIp.isEmpty()) {
                //ログの設定
                setErrorLogHelper(userId, messageValue);
                trblIpAddressFlg = true;
                break;
            }

            // 代替サーバＩＰアドレスを取得
            condSotiIdGetSubServerIpBO = (CondSotiIdGetSubServerIpBO)lstSubServerIp.get(0);
            // エラーログ用に代替サーバＩＰアドレスを設定
            trblIpAddress = trblIpAddress.append(" " + new StringBuffer(condSotiIdGetSubServerIpBO.getTrblIpAddress()));

            // 代替サーバの状態フラグが正常の場合
            if (condSotiIdGetSubServerIpBO.getTrblSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
                ipAddress = condSotiIdGetSubServerIpBO.getTrblIpAddress();
                break;
            // 代替サーバの状態フラグが正常以外の場合
            } else {
                // 今まで取得した代替サーバが異常でサーバＩＰが重複した場合。
                if (ipAdress.contains(condSotiIdGetSubServerIpBO.getTrblIpAddress())) {
                    break;
                }
                // 検索した代替サーバＩＰアドレスを追加
                ipAdress.add(condSotiIdGetSubServerIpBO.getTrblIpAddress());
                // 次回検索のＩＰアドレスを設定
                newIpAddress = condSotiIdGetSubServerIpBO.getTrblIpAddress();
            }
        }

        if (!trblIpAddressFlg) {
            if (ipAddress == null) {
                //ログの設定
                setErrorLogHelperLA00019(userId,
                        condSotiIdBO.getConnectIpAddress(), new String(trblIpAddress));
            }
        }
        return ipAddress;
    }

    /**
     * <p>[概 要] ログの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param messageValue メッセージ内容
     */
    private static void setErrorLogHelper(String userId, String[] messageValue) {

        //ログの設定
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setUserId(userId);
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId("LZ00108");
        logHelper.setMessageValues(messageValue);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] ログの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param serverIp ＩＰアドレス（サーバ）
     * @param subIp ＩＰアドレス（代替サーバ）
     */
    private static void setErrorLogHelperLA00019(String userId, String serverIp, String subIp) {

        // メッセージの設定
        String[] messageValue = new String[]{serverIp, subIp};

        //ログの設定
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setUserId(userId);
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId("LA00019");
        logHelper.setMessageValues(messageValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: CondSotiId.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
