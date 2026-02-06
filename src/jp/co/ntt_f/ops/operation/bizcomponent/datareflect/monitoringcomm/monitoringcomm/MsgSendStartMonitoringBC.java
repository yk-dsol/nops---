package jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm;

// CWK2-0258SI4 削除開始
//import java.util.ArrayList;
//import java.util.HashSet;
// CWK2-0258SI4 削除終了
import java.util.List;
// CWK2-0258SI4 削除開始
//import java.util.Set;
//import java.sql.SQLException;
// CWK2-0258SI4 削除終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0258SI4 追加開始
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
// CWK2-0258SI4 削除開始
//import jp.co.ntt_f.ops.base.util.db.DBConnection;
//// CWK2-0259SI4 追加行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// CWK2-0258SI4 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0094 FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;
// CWK2-0094 FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// CWK2-0258SI4 削除開始
//import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
//import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
//import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroup;
//import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;
// CWK2-0258SI4 削除終了

/**
 * <p>[概 要] 対監視サーバ電文送信開始処理クラスです。</p>
 * <p>[詳 細] 電文送信依頼処理により蓄積された電文を監視サーバに送信します。
 *            電文の送信は蓄積された順に実行されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/22 CWK2-0259SI4 対応。
 *            2006/05/29 CWK2-0258SI4 対応。
 *            2006/09/21 CWK2-0094 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2006/05/22 西田 淳 CWK2-0259SI4 バグ修正
 * @author 2006/05/29 西田 淳 CWK2-0258SI4 バグ修正
 * @author 2006/09/21 鈴木 加奈 CWK2-0094 FC2 メッセージ変更
 */

public class MsgSendStartMonitoringBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgSendStartMonitoringBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MsgSendStartMonitoringBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文送信開始処理";

    /**
     * 蓄積されている送信電文のキーです。
     */
    static final String MSG_REQ_KEY = MsgSendReqMonitoringBC.MSG_REQ_KEY;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public MsgSendStartMonitoringBC(BusinessComponentContext newContext) {
        super(newContext);
    }

    /**
     * <p>[概 要] ビジネスコンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException DBエラーが発生した場合
     * @throws EscapeBusinessComponentException 送信先監視サーバのIPが取得できなかった場合
     */
    protected void doMain(BusinessComponentContext newContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + "開始▲＿");
            MHH.debug("■送信依頼電文リスト取得");
        }
// CWK2-0258SI4 修正開始
//        DataReflectRequestBO sendMessage = null;    // 送信する各電文を格納します。
//        String ipAddress = null;
//
//        // 蓄積されている電文リストを取得します。
//        ArrayList msgSendReqList = (ArrayList)newContext.get(MSG_REQ_KEY);
//
//        if (MHH.isDebug()) {
//            MHH.debug("□送信依頼電文リスト：" + msgSendReqList);
//        }
//
//        // 電文リストがセットされていない、もしくは空だった場合は処理をしません。
//        if (msgSendReqList == null || msgSendReqList.isEmpty()) {
//            if (MHH.isDebug()) {
//                MHH.debug("◆送信依頼電文リストがセットされていません。");
//                MHH.debug("＿▼" + FUNCTION_NAME + "終了▼＿");
//            }
//            return;
//        }
//
//        // コンテキストからDB接続を取得します。
//        DBConnection conn = (DBConnection)newContext.get(DB_CONNECTION_KEY);
//
//        for (int i = 0; i < msgSendReqList.size(); i++) {
//            sendMessage = (DataReflectRequestBO)msgSendReqList.get(i);
//            if (MHH.isDebug()) {
//                MHH.debug("■電文送信処理：" + (i + 1) + "件目");
//                MHH.debug("□送信依頼電文：" + sendMessage);
//            }
//            if (sendMessage == null) {
//                if (MHH.isDebug()) {
//                    MHH.debug("◆電文がNULLのため、送信はされません。");
//                }
//                continue;
//            }
//
//            try {
//                // ２．１監視サーバまでの接続パスを特定します。
//                MonitoringServerIpBO serverIpBo = getIpAddress(conn, sendMessage);
//
//                // ＩＰアドレスを取得します。
//                if (serverIpBo.getConnectIpAddress() == null
//                        && serverIpBo.getConnectSvrJotaiFlg() == NullValueConstants.INT_NULL) {
//                    // ２．２ 監視サーバを特定できなかった場合は固定監視サーバを取得します。
//                    ipAddress = getKoteiMonitoringIpAddress(conn, sendMessage);
//                } else {
//
//                    // ２．３ 取得したサーバ状態フラグをチェックします。
//                    ipAddress = getNormalIpAdress(conn, serverIpBo, sendMessage.getUserId());
//                }
//                if (MHH.isDebug()) {
//                    MHH.debug("□IPアドレス : " + ipAddress);
//                }
//                if (ipAddress == null) {
//                    if (MHH.isDebug()) {
//                        MHH.debug("◆監視サーバ無し");
//                    }
//                    String userId = sendMessage.getUserId();
//                    writeFatalErrorLog(userId, "LA00029", null, null);
//                } else {
//                    if (MHH.isDebug()) {
//                        MHH.debug("■電文送信");
//                    }
//                    sendMessage(ipAddress, sendMessage);
//                }
//            } catch (ComwareEisConnectionException ce) {
//                String userId = sendMessage.getUserId();
//                writeFatalErrorLog(userId, "LZ00102", new String[] {"業務サーバ～監視サーバ"}, ce);
//                throw new EscapeBusinessComponentException();
//            } catch (EscapeBusinessComponentException escEx) {
//                // 電文を送信せずに破棄する場合：次の電文を処理します
//                continue;
//            } catch (SQLException sqlEx) {
//                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//            }
//        }
//
//        // 送信完了事後処理
//        msgSendReqList.clear();
//        newContext.put(MSG_REQ_KEY, msgSendReqList);
//        if (MHH.isDebug()) {
//            MHH.debug("■送信依頼電文リストクリア");
//            MHH.debug("□送信依頼電文リスト：" + msgSendReqList);
//            MHH.debug("＿▼" + FUNCTION_NAME + "終了▼＿");
//        }
        // 蓄積されている監視サーバ送信用電文格納オブジェクトリストを取得します。
        List msgSendList = (List)newContext.get(MsgSendMonitoringBO.MSG_SEND_MONITORING_BO_LIST_KEY);
        if (MHH.isDebug()) {
            MHH.debug("□監視サーバ送信用電文格納オブジェクトリスト：" + msgSendList);
        }
        /*
         * 監視サーバ送信用電文格納オブジェクトリストがセットされていない、
         * もしくは空だった場合は処理をしません。
         */
        if (msgSendList == null || msgSendList.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("◆ 監視サーバ送信用電文格納オブジェクトリストがセットされていません。");
                MHH.debug("＿▼" + FUNCTION_NAME + "終了▼＿");
            }
            return;
        }
        for (int i = 0; i < msgSendList.size(); i++) {
                MsgSendMonitoringBO msgSendBO = (MsgSendMonitoringBO)msgSendList.get(i);
                String ipAddress = msgSendBO.getDestinationIpAddress();
                AbstractNodeMessage sendMessage = msgSendBO.getNodeMessage();
                if (MHH.isDebug()) {
                    MHH.debug("■電文送信処理：" + (i + 1) + "件目");
                    MHH.debug("□送信先IPアドレス：" + ipAddress);
                    MHH.debug("□送信依頼電文：" + sendMessage);
                }
                if (ipAddress == null || ipAddress.length() == 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("◆送信先IPドレスがNULLまたは空のため、送信はされません。");
                    }
                    continue;
                }
                if (sendMessage == null) {
                    if (MHH.isDebug()) {
                        MHH.debug("◆電文がNULLのため、送信はされません。");
                    }
                    continue;
                }
            try {
                if (MHH.isDebug()) {
                    MHH.debug("■電文送信:" + sendMessage);
                }
                sendMessage(ipAddress, sendMessage);
            } catch (ComwareEisConnectionException ce) {
                String userId = sendMessage.getUserId();
                // CWK2-0094 FC2 修正行
                //writeFatalErrorLog(userId, "LZ00102", new String[] {"業務サーバ～監視サーバ"}, ce);
                writeWarningLog(userId, "LZ00102", new String[] {"業務サーバ～監視サーバ"}, ce);
                throw new EscapeBusinessComponentException();
            }
        }
        // 送信完了事後処理
        msgSendList.clear();
        newContext.put(MsgSendMonitoringBO.MSG_SEND_MONITORING_BO_LIST_KEY, msgSendList);
        newContext.put(MSG_REQ_KEY, null);
        if (MHH.isDebug()) {
            MHH.debug("＿▼" + FUNCTION_NAME + "終了▼＿");
        }
// CWK2-0258SI4 修正終了
    }

    /**
     * <p>[概 要] 送信先監視サーバIPアドレス取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0258SI4対応により削除。</p>
     * @param conn データベースコネクション
     * @param bo ビジネスオブジェクト
     * @return SelectMonitoringServerIpBO 監視サーバのIPアドレス情報
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws SQLException SQL例外
     */
//    private MonitoringServerIpBO getIpAddress(DBConnection conn, DataReflectRequestBO bo)
//        throws EscapeBusinessComponentException, SQLException {
//        DataReflectRequestGroupList groupList = bo.getGroupList();
//        MonitoringServerIpBO resultBo = new MonitoringServerIpBO();
//
//        // ２．１．１ 電文の詳細情報を順次参照します。
//        for (int i = 0; i < groupList.size(); i++) {
//            DataReflectRequestGroup group = (DataReflectRequestGroup)groupList.get(i);
//            ArrayList resultList = new ArrayList();
//
//            // 電文詳細情報を格納します。
//            DataRefrectDetailBO detailBo = new DataRefrectDetailBO();
//            detailBo.setDataSakuseiId(Long.parseLong(group.getDataSakuseiId().toString()));
//            detailBo.setDataSaId(Long.parseLong(group.getDataSaId().toString()));
//            detailBo.setDataSasbtCd(Integer.parseInt(group.getDataSasbtCd().toString()));
//            detailBo.setDataSatblId(group.getDataSatblId().toString());
//            detailBo.setKansiIraiDt(group.getKansiIraiDt().toString());
//
//            if (MHH.isDebug()) {
//                MHH.debug("◇電文詳細情報：" + detailBo.toString());
//            }
//
//            if (detailBo.getDataSasbtCd() == DataSasbtCdConstants.BILL_EN) {
//                // ２．１．１．１ データ反映識別CD＝ビル単位
//                if (MHH.isDebug()) {
//                    MHH.debug("■２．１．１．１ データ反映識別CD＝ビル単位_詳細" + i);
//                }
//                BillMonitoringServerIpSelectDAO ipSelectDAO = new BillMonitoringServerIpSelectDAO(bo.getUserId());
//                resultList = (ArrayList)ipSelectDAO.select(conn, detailBo);
//            } else if (detailBo.getDataSasbtCd() == DataSasbtCdConstants.RE_EN) {
//                // ２．１．１．２ データ反映識別CD＝RE単位
//                if (MHH.isDebug()) {
//                    MHH.debug("■２．１．１．２ データ反映識別CD＝RE単位_詳細" + i);
//                }
//                REMonitoringServerIpSelectDAO ipSelectDAO = new REMonitoringServerIpSelectDAO(bo.getUserId());
//                resultList = (ArrayList)ipSelectDAO.select(conn, detailBo);
//            } else if (detailBo.getDataSasbtCd() == DataSasbtCdConstants.SNMP_EN) {
//                // ２．１．１．３ データ反映識別CD＝SNMP単位
//                if (MHH.isDebug()) {
//                    MHH.debug("■２．１．１．３ データ反映識別CD＝SNMP単位_詳細" + i);
//                }
//                SNMPMonitoringServerIpSelectDAO ipSelectDAO = new SNMPMonitoringServerIpSelectDAO(bo.getUserId());
//                resultList = (ArrayList)ipSelectDAO.select(conn, detailBo);
//            } else if (detailBo.getDataSasbtCd() == DataSasbtCdConstants.NTRL_EN) {
//                // ２．１．１．４ データ反映識別CD＝通常監視依頼
//                if (MHH.isDebug()) {
//                    MHH.debug("■２．１．１．４ データ反映識別CD＝通常監視依頼_詳細" + i);
//                }
//                NrmlMonitoringServerIpSelectDAO ipSelectDAO = new NrmlMonitoringServerIpSelectDAO(bo.getUserId());
//                resultList = (ArrayList)ipSelectDAO.select(conn, detailBo);
//            }
//
//            if (!resultList.isEmpty()) {
//                resultBo = (MonitoringServerIpBO)resultList.get(0);
//                break;
//            }
//        }
//        return resultBo;
//    }

    /**
     * <p>[概 要] 固定送信先監視サーバIPアドレス取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0258SI4対応により削除。</p>
     * @param conn データベースコネクション
     * @param bo ビジネスオブジェクト
     * @return 取得した固定監視サーバのIPアドレス
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws SQLException SQL例外
     */
//    private String getKoteiMonitoringIpAddress(DBConnection conn, DataReflectRequestBO bo)
//        throws EscapeBusinessComponentException, SQLException {
//        ArrayList resultList = null;
//        if (MHH.isDebug()) {
//            MHH.debug("■２．２ 固定監視サーバIP取得");
//        }
//// CWK2-0259 SI4 追加開始
//        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
//        OperationServerOpssbtBO opssbtBO = new OperationServerOpssbtBO();
//        opssbtBO.setOpssbtCd(dscProxy.getPrimaryOpcSbtCd());
//        if (MHH.isDebug()) {
//            MHH.debug("業務サーバの東西ＯＰＣ識別ＣＤ:" + opssbtBO.getOpssbtCd());
//        }
//// CWK2-0259 SI4 追加終了
//        MonitoringServerIpBO resultBo = new MonitoringServerIpBO();
//        KoteiMonitoringServerIpSelectDAO ipSelectDAO = new KoteiMonitoringServerIpSelectDAO(bo.getUserId());
//// CWK2-0259 SI4 修正行
////        resultList = (ArrayList)ipSelectDAO.select(conn, bo);
//        resultList = (ArrayList)ipSelectDAO.select(conn, opssbtBO);
//        if (!resultList.isEmpty()) {
//            resultBo = (MonitoringServerIpBO)resultList.get(0);
//        }
//        return resultBo.getConnectIpAddress();
//    }

    /**
     * <p>[概 要] ＩＰアドレス取得処理です。</p>
     * <p>[詳 細] サーバの状態が正常のＩＰアドレスを返します。</p>
     * <p>[備 考] サーバの状態が正常以外の場合、nullを返します。</p>
     * <p>[履 歴] CWK2-0258SI4対応により削除。</p>
     * @param conn データベースコネクション
     * @param bo 監視ＳＶ検索情報
     * @param userId ユーザーＩＤ
     * @return ＩＰアドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
//    private String getNormalIpAdress(DBConnection conn, MonitoringServerIpBO bo,
//            String userId) throws SQLException {
//
//        if (MHH.isDebug()) {
//            MHH.debug("■２．３ サーバ状態フラグチェック");
//            MHH.debug("◇◇取得サーバデータ：" + bo.toString());
//        }
//
//        String ipAddress = null;
//
//        // 状態フラグが正常の場合
//        if (bo.getConnectSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
//            // IPアドレス取得
//            ipAddress = bo.getConnectIpAddress();
//            if (MHH.isDebug()) {
//                MHH.debug("□サーバIPアドレス特定 : " + ipAddress);
//            }
//        // 状態フラグが正常以外の場合
//        } else {
//            // 代替サーバの状態フラグが正常の場合
//            if (bo.getTrblIpAddress() != null
//                    && bo.getTrblSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
//                // IPアドレス取得
//                ipAddress = bo.getTrblIpAddress();
//                if (MHH.isDebug()) {
//                    MHH.debug("□代替サーバIPアドレス特定 : " + ipAddress);
//                }
//
//            // サーバ、代替サーバが共に正常以外の場合
//            } else if (bo.getTrblIpAddress() != null
//                    && bo.getTrblSvrJotaiFlg() != SvrJotaiFlgConstants.NORMAL) {
//                if (MHH.isDebug()) {
//                    MHH.debug("■２．３．２ 代替サーバＩＰアドレス取得処理");
//                }
//                // 代替サーバＩＰアドレス取得処理
//                ipAddress = getSubServerIpAdress(conn, bo, userId);
//            }
//        }
//        return ipAddress;
//    }

    /**
     * <p>[概 要] 代替サーバＩＰアドレス取得処理です。</p>
     * <p>[詳 細] サーバの状態が正常のＩＰアドレスを返します。</p>
     * <p>[備 考] サーバの状態が正常以外の場合、nullを返します。</p>
     * <p>[履 歴] CWK2-0258SI4対応により削除。</p>
     * @param conn データベースコネクション
     * @param bo 監視ＳＶ検索情報
     * @param userId ユーザーＩＤ
     * @return ＩＰアドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
//    private String getSubServerIpAdress(DBConnection conn, MonitoringServerIpBO bo,
//            String userId)
//        throws SQLException {
//
//        String ipAddress = null;
//
//        // DBの作成
//        SubMonitoringServerIpSelectDAO subMonitoringServerIpSelectDao
//            = new SubMonitoringServerIpSelectDAO(userId);
//        // BOの作成
//        MonitoringServerIpBO subServerIpBO = new MonitoringServerIpBO();
//
//        boolean serverFlg = true;
//        String newIpAddress = bo.getTrblIpAddress();
//        Set ipAdress = new HashSet();
//
//        // 取得したＩＰアドレスを追加
//        ipAdress.add(bo.getConnectIpAddress());
//        ipAdress.add(bo.getTrblIpAddress());
//
//        // 正常なサーバが検索されるか同じサーバが検索されるまで以下の処理を繰り返す
//        while (serverFlg) {
//
//            // データ設定
//            subServerIpBO.setConnectIpAddress(newIpAddress);
//            // 代替サーバＩＰアドレス取得処理
//            List lstSubServerIp = (List)subMonitoringServerIpSelectDao.select(conn, subServerIpBO);
//
//            // 代替サーバＩＰアドレスが取得できなかった場合
//            if (lstSubServerIp.isEmpty()) {
//                serverFlg = false;
//                if (MHH.isDebug()) {
//                    MHH.debug("◆代替サーバIPアドレス特定不可(未取得)");
//                }
//                break;
//            }
//
//            // 代替サーバＩＰアドレスを取得
//            subServerIpBO = (MonitoringServerIpBO)lstSubServerIp.get(0);
//            MHH.debug("◇◇取得代替サーバデータ：" + subServerIpBO.toString());
//
//            // 代替サーバの状態フラグが正常の場合
//            if (subServerIpBO.getTrblSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
//                ipAddress = subServerIpBO.getTrblIpAddress();
//                serverFlg = false;
//                if (MHH.isDebug()) {
//                    MHH.debug("□代替サーバIPアドレス特定 : " + ipAddress);
//                }
//                break;
//            // 代替サーバの状態フラグが正常以外の場合
//            } else {
//                // 今まで取得した代替サーバが異常でサーバＩＰが重複した場合
//                if (ipAdress.contains(subServerIpBO.getTrblIpAddress())) {
//                    serverFlg = false;
//                    if (MHH.isDebug()) {
//                        MHH.debug("◆代替サーバIPアドレス特定不可(重複)");
//                    }
//                    break;
//                }
//                // 検索した代替サーバＩＰアドレスを追加
//                ipAdress.add(subServerIpBO.getTrblIpAddress());
//                // 次回検索のＩＰアドレスを設定
//                newIpAddress = subServerIpBO.getTrblIpAddress();
//            }
//        }
//        return ipAddress;
//    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/21 CWK2-0094 FC2による修正。</p>
     * @param userId ユーザ ID
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    //protected final void writeFatalErrorLog(String userId, String messageId, String[] messageValues, Throwable t) {
    protected final void writeWarningLog(String userId, String messageId, String[] messageValues, Throwable t) {
        // CWK2-0094 FC2 修正行
        //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FUNCTION_NAME 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: MsgSendStartMonitoringBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
