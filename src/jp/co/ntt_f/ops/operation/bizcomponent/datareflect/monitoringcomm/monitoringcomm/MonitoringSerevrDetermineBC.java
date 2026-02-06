package jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0151FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0151FC2 追加行
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視サーバ特定処理です。</p>
 * <p>[詳 細] 送信先の監視サーバを特定します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/05/29 CWK2-0258SI4 対応により追加。<br>
 *            2006/10/05 CWK2-0151FC2 対応。<br>
 *            2017/07/14 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2006,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2006/05/29 西田 淳 初版
 * @author 2006/10/05 鈴木 加奈 CWK2-0151FC2 メッセージ変更
 * @author 2017/07/14 陳 ろ III-V1-5-1 変更。
 */

public class MonitoringSerevrDetermineBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitoringSerevrDetermineBC.java,v 1.4 2017/07/14 04:26:20 chin Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MonitoringSerevrDetermineBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視サーバ特定処理";

    /**
     * 蓄積されている送信電文のキーです。
     */
    static final String MSG_REQ_KEY = MsgSendReqMonitoringBC.MSG_REQ_KEY;

    // CWK2-0151FC2 追加開始
    /**
     * データが無い場合に出力する異常ログのメッセージ ID です。
     */
    private static final String NOT_FOUND_DATA = "LZ00108";
    // CWK2-0151FC2 追加終了

    // III-V1-5-1 追加行
    /**
     * 自サーバの東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public MonitoringSerevrDetermineBC(BusinessComponentContext newContext) {
        super(newContext);
    }

    /**
     * <p>[概 要] ビジネスコンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/14 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException DBエラーが発生した場合
     * @throws EscapeBusinessComponentException 送信先監視サーバのIPが取得できなかった場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + "開始▲＿");
            MHH.debug("■送信依頼電文リスト取得");
        }

        // 蓄積されている電文リストを取得します。
        List msgSendReqList = (List)context.get(MSG_REQ_KEY);

        if (MHH.isDebug()) {
            MHH.debug("□送信依頼電文リスト：" + msgSendReqList);
        }

        // 電文リストがセットされていない、もしくは空だった場合は処理をしません。
        if (msgSendReqList == null || msgSendReqList.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("◆送信依頼電文リストがセットされていません。");
                MHH.debug("＿▼" + FUNCTION_NAME + "終了▼＿");
            }
            return;
        }

        // コンテキストからDB接続を取得します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 監視サーバ送信用電文管理リスト
        List msgSendList = new ArrayList();
        for (int i = 0; i < msgSendReqList.size(); i++) {
            DataReflectRequestBO dataReflectRequestBO = (DataReflectRequestBO)msgSendReqList.get(i);
            if (MHH.isDebug()) {
                MHH.debug("■電文送信処理：" + (i + 1) + "件目");
                MHH.debug("□送信依頼電文：" + dataReflectRequestBO);
            }
            if (dataReflectRequestBO == null) {
                if (MHH.isDebug()) {
                    MHH.debug("◆電文がNULLのため、処理されません。");
                }
                continue;
            }

            try {
                MsgSendMonitoringBO msgSendBO = new MsgSendMonitoringBO();
                String ipAddress = null;
                // III-V1-5-1 追加行
                // サーバ管理検索のため、自サーバの東西OPC識別CDを取得
                opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);

                // ２．１監視サーバまでの接続パスを特定します。
                MonitoringServerIpBO serverIpBO = getIpAddress(conn, dataReflectRequestBO);

                // IPアドレスを取得します。
                if (serverIpBO.getConnectIpAddress() == null
                        && serverIpBO.getConnectSvrJotaiFlg() == NullValueConstants.INT_NULL) {
                    // ２．２ 監視サーバを特定できなかった場合は固定監視サーバを取得します。
                    MonitoringServerIpBO koteiIpBo = getKoteiMonitoringIpAddress(conn, dataReflectRequestBO);
                    ipAddress = koteiIpBo.getConnectIpAddress();
                } else {
                    // ２．３ 取得したサーバ状態フラグをチェックします。
                    ipAddress = getNormalIpAdress(conn, serverIpBO, dataReflectRequestBO.getUserId());
                }
                if (MHH.isDebug()) {
                    MHH.debug("□IPアドレス : " + ipAddress);
                }
                if (ipAddress == null) {
                    if (MHH.isDebug()) {
                        MHH.debug("◆監視サーバ無し");
                    }
                    // CWK2-0151FC2 修正開始
                    //String userId = dataReflectRequestBO.getUserId();
                    //writeFatalErrorLog(userId, "LA00029", null, null);
                    String userId = dataReflectRequestBO.getUserId();
                    String table = "E_SERVER";
                    String key = "A_SVR_JOTAI_FLG = " + SvrJotaiFlgConstants.NORMAL
                                // III-V1-5-1 変更行
                                //+ ", A_OPSSBT_CD = " + DataSourceControllerProxy.getInstance().getPrimaryOpcSbtCd()
                                + ", A_OPSSBT_CD = " + opcSbtCd
                                + ", A_SERVER_SBT = " + ServerSbtConstants.MONITORING;
                    writeWarningLog(userId, NOT_FOUND_DATA, new String[] {table, key}, null);
                    // CWK2-0151FC2 修正終了
                } else {
                    // 電文内の先頭の要求のデータ作成識別CDで判断します。
                    DataReflectRequestGroup group = (DataReflectRequestGroup)dataReflectRequestBO.getGroupList().get(0);
                    int dataSasbtCd = group.getDataSasbtCd().getValue();
                    if (MHH.isDebug()) {
                        MHH.debug("□データ作成識別CD:" + dataSasbtCd);
                    }
                    if (dataSasbtCd == DataSasbtCdConstants.BILL_EN
                            || dataSasbtCd == DataSasbtCdConstants.RE_EN
                            || dataSasbtCd == DataSasbtCdConstants.SNMP_EN
                            || dataSasbtCd == DataSasbtCdConstants.NTRL_EN) {
                        // 送信先IPアドレス
                        msgSendBO.setDestinationIpAddress(ipAddress);
                        // 送信電文
                        msgSendBO.setNodeMessage(dataReflectRequestBO);
                        // 監視サーバ送信用電文格納オブジェクトリスト
                        msgSendList.add(msgSendBO);
                        try {
                            // データ作成要求管理を更新します。
                            updateDataSakusei(conn, ipAddress, dataReflectRequestBO);
                        } catch (SQLException e) {
                            if (MHH.isDebug()) {
                                MHH.debug("サーバ管理IDの更新失敗" + e.getStackTrace());
                            }
                            // 失敗時は次の電文を処理します。
                            throw new EscapeBusinessComponentException();
                        }
                    }
                }
            } catch (EscapeBusinessComponentException ebcEx) {
                continue;
            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }
        }
        context.put(MsgSendMonitoringBO.MSG_SEND_MONITORING_BO_LIST_KEY, msgSendList);
        if (MHH.isDebug()) {
            MHH.debug("■監視サーバ送信用電文リスト" + msgSendList);
        }
     }

    /**
     * <p>[概 要] 送信先監視サーバIPアドレス取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param bo ビジネスオブジェクト
     * @return SelectMonitoringServerIpBO 監視サーバのIPアドレス情報
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws SQLException SQL例外
     */
    private MonitoringServerIpBO getIpAddress(DBConnection conn, DataReflectRequestBO bo)
        throws EscapeBusinessComponentException, SQLException {
        DataReflectRequestGroupList groupList = bo.getGroupList();
        MonitoringServerIpBO resultBo = new MonitoringServerIpBO();

        // ２．１．１ 電文の詳細情報を順次参照します。
        for (int i = 0; i < groupList.size(); i++) {
            DataReflectRequestGroup group = (DataReflectRequestGroup)groupList.get(i);
            ArrayList resultList = new ArrayList();

            // 電文詳細情報を格納します。
            DataRefrectDetailBO detailBo = new DataRefrectDetailBO();
            detailBo.setDataSakuseiId(Long.parseLong(group.getDataSakuseiId().toString()));
            detailBo.setDataSaId(Long.parseLong(group.getDataSaId().toString()));
            detailBo.setDataSasbtCd(Integer.parseInt(group.getDataSasbtCd().toString()));
            detailBo.setDataSatblId(group.getDataSatblId().toString());
            detailBo.setKansiIraiDt(group.getKansiIraiDt().toString());

            if (MHH.isDebug()) {
                MHH.debug("◇電文詳細情報：" + detailBo.toString());
            }

            if (detailBo.getDataSasbtCd() == DataSasbtCdConstants.BILL_EN) {
                // ２．１．１．１ データ反映識別CD＝ビル単位
                if (MHH.isDebug()) {
                    MHH.debug("■２．１．１．１ データ反映識別CD＝ビル単位_詳細" + i);
                }
                BillMonitoringServerIpSelectDAO ipSelectDAO = new BillMonitoringServerIpSelectDAO(bo.getUserId());
                resultList = (ArrayList)ipSelectDAO.select(conn, detailBo);
            } else if (detailBo.getDataSasbtCd() == DataSasbtCdConstants.RE_EN) {
                // ２．１．１．２ データ反映識別CD＝RE単位
                if (MHH.isDebug()) {
                    MHH.debug("■２．１．１．２ データ反映識別CD＝RE単位_詳細" + i);
                }
                REMonitoringServerIpSelectDAO ipSelectDAO = new REMonitoringServerIpSelectDAO(bo.getUserId());
                resultList = (ArrayList)ipSelectDAO.select(conn, detailBo);
            } else if (detailBo.getDataSasbtCd() == DataSasbtCdConstants.SNMP_EN) {
                // ２．１．１．３ データ反映識別CD＝SNMP単位
                if (MHH.isDebug()) {
                    MHH.debug("■２．１．１．３ データ反映識別CD＝SNMP単位_詳細" + i);
                }
                SNMPMonitoringServerIpSelectDAO ipSelectDAO = new SNMPMonitoringServerIpSelectDAO(bo.getUserId());
                resultList = (ArrayList)ipSelectDAO.select(conn, detailBo);
            } else if (detailBo.getDataSasbtCd() == DataSasbtCdConstants.NTRL_EN) {
                // ２．１．１．４ データ反映識別CD＝通常監視依頼
                if (MHH.isDebug()) {
                    MHH.debug("■２．１．１．４ データ反映識別CD＝通常監視依頼_詳細" + i);
                }
                NrmlMonitoringServerIpSelectDAO ipSelectDAO = new NrmlMonitoringServerIpSelectDAO(bo.getUserId());
                resultList = (ArrayList)ipSelectDAO.select(conn, detailBo);
            }

            if (!resultList.isEmpty()) {
                resultBo = (MonitoringServerIpBO)resultList.get(0);
                break;
            }
        }
        return resultBo;
    }

    /**
     * <p>[概 要] 固定送信先監視サーバIPアドレス取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/14 III-V1-5-1 変更。</p>
     * @param conn データベースコネクション
     * @param bo ビジネスオブジェクト
     * @return 取得した固定監視サーバのIP情報
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws SQLException SQL例外
     */
    private MonitoringServerIpBO getKoteiMonitoringIpAddress(DBConnection conn, DataReflectRequestBO bo)
        throws EscapeBusinessComponentException, SQLException {
        ArrayList resultList = null;
        if (MHH.isDebug()) {
            MHH.debug("■２．２ 固定監視サーバIP取得");
        }
        // III-V1-5-1 削除行
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        OperationServerOpssbtBO opssbtBO = new OperationServerOpssbtBO();
        // III-V1-5-1 変更行
        //opssbtBO.setOpssbtCd(dscProxy.getPrimaryOpcSbtCd());
        opssbtBO.setOpssbtCd(opcSbtCd);
        if (MHH.isDebug()) {
            MHH.debug("業務サーバの東西ＯＰＣ識別ＣＤ:" + opssbtBO.getOpssbtCd());
        }
        MonitoringServerIpBO resultBo = new MonitoringServerIpBO();
        KoteiMonitoringServerIpSelectDAO ipSelectDAO = new KoteiMonitoringServerIpSelectDAO(bo.getUserId());
        resultList = (ArrayList)ipSelectDAO.select(conn, opssbtBO);
        if (!resultList.isEmpty()) {
            resultBo = (MonitoringServerIpBO)resultList.get(0);
        }
        return resultBo;
    }

    /**
     * <p>[概 要] ＩＰアドレス取得処理です。</p>
     * <p>[詳 細] サーバの状態が正常のＩＰアドレスを返します。</p>
     * <p>[備 考] サーバの状態が正常以外の場合、nullを返します。</p>
     * @param conn データベースコネクション
     * @param bo 監視ＳＶ検索情報
     * @param userId ユーザーＩＤ
     * @return ＩＰアドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String getNormalIpAdress(DBConnection conn, MonitoringServerIpBO bo,
            String userId) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("■２．３ サーバ状態フラグチェック");
            MHH.debug("◇◇取得サーバデータ：" + bo.toString());
        }

        String ipAddress = null;

        // 状態フラグが正常の場合
        if (bo.getConnectSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
            // IPアドレス取得
            ipAddress = bo.getConnectIpAddress();
            if (MHH.isDebug()) {
                MHH.debug("□サーバIPアドレス特定 : " + ipAddress);
            }
        // 状態フラグが正常以外の場合
        } else {
            // 代替サーバの状態フラグが正常の場合
            if (bo.getTrblIpAddress() != null
                    && bo.getTrblSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
                // IPアドレス取得
                ipAddress = bo.getTrblIpAddress();
                if (MHH.isDebug()) {
                    MHH.debug("□代替サーバIPアドレス特定 : " + ipAddress);
                }

            // サーバ、代替サーバが共に正常以外の場合
            } else if (bo.getTrblIpAddress() != null
                    && bo.getTrblSvrJotaiFlg() != SvrJotaiFlgConstants.NORMAL) {
                if (MHH.isDebug()) {
                    MHH.debug("■２．３．２ 代替サーバＩＰアドレス取得処理");
                }
                // 代替サーバＩＰアドレス取得処理
                ipAddress = getSubServerIpAdress(conn, bo, userId);
            }
        }
        return ipAddress;
    }

    /**
     * <p>[概 要] 代替サーバＩＰアドレス取得処理です。</p>
     * <p>[詳 細] サーバの状態が正常のＩＰアドレスを返します。</p>
     * <p>[備 考] サーバの状態が正常以外の場合、nullを返します。</p>
     * @param conn データベースコネクション
     * @param bo 監視ＳＶ検索情報
     * @param userId ユーザーＩＤ
     * @return ＩＰアドレス
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String getSubServerIpAdress(DBConnection conn, MonitoringServerIpBO bo,
            String userId)
        throws SQLException {

        String ipAddress = null;

        // DBの作成
        SubMonitoringServerIpSelectDAO subMonitoringServerIpSelectDao
            = new SubMonitoringServerIpSelectDAO(userId);
        // BOの作成
        MonitoringServerIpBO subServerIpBO = new MonitoringServerIpBO();

        boolean serverFlg = true;
        String newIpAddress = bo.getTrblIpAddress();
        Set ipAdress = new HashSet();

        // 取得したＩＰアドレスを追加
        ipAdress.add(bo.getConnectIpAddress());
        ipAdress.add(bo.getTrblIpAddress());

        // 正常なサーバが検索されるか同じサーバが検索されるまで以下の処理を繰り返す
        while (serverFlg) {

            // データ設定
            subServerIpBO.setConnectIpAddress(newIpAddress);
            // 代替サーバＩＰアドレス取得処理
            List lstSubServerIp = (List)subMonitoringServerIpSelectDao.select(conn, subServerIpBO);

            // 代替サーバＩＰアドレスが取得できなかった場合
            if (lstSubServerIp.isEmpty()) {
                serverFlg = false;
                if (MHH.isDebug()) {
                    MHH.debug("◆代替サーバIPアドレス特定不可(未取得)");
                }
                break;
            }

            // 代替サーバＩＰアドレスを取得
            subServerIpBO = (MonitoringServerIpBO)lstSubServerIp.get(0);
            MHH.debug("◇◇取得代替サーバデータ：" + subServerIpBO.toString());

            // 代替サーバの状態フラグが正常の場合
            if (subServerIpBO.getTrblSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
                ipAddress = subServerIpBO.getTrblIpAddress();
                serverFlg = false;
                if (MHH.isDebug()) {
                    MHH.debug("□代替サーバIPアドレス特定 : " + ipAddress);
                }
                break;
            // 代替サーバの状態フラグが正常以外の場合
            } else {
                // 今まで取得した代替サーバが異常でサーバＩＰが重複した場合
                if (ipAdress.contains(subServerIpBO.getTrblIpAddress())) {
                    serverFlg = false;
                    if (MHH.isDebug()) {
                        MHH.debug("◆代替サーバIPアドレス特定不可(重複)");
                    }
                    break;
                }
                // 検索した代替サーバＩＰアドレスを追加
                ipAdress.add(subServerIpBO.getTrblIpAddress());
                // 次回検索のＩＰアドレスを設定
                newIpAddress = subServerIpBO.getTrblIpAddress();
            }
        }
        return ipAddress;
    }

    /**
     * <p>[概 要] データ作成要求管理テーブル更新処理です。</p>
     * <p>[詳 細] サーバ管理IDを更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param ipAddress IPアドレス
     * @param bo データ反映依頼格納電文
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int updateDataSakusei(DBConnection conn, String ipAddress, DataReflectRequestBO bo) throws SQLException {
        DataReflectRequestGroup group = (DataReflectRequestGroup)bo.getGroupList().get(0);
        MonitoringServerIpBO param = new MonitoringServerIpBO();
        param.setConnectIpAddress(ipAddress);
        param.setDataSaId(group.getDataSaId().getValue());
        DataSakuseiUpdateDAO dao = new DataSakuseiUpdateDAO(bo.getUserId());
        return dao.update(conn, param, true);
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    protected final void writeFatalErrorLog(String userId, String messageId, String[] messageValues, Throwable t) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151FC2 対応により追加。</p>
     * @param userId ユーザ ID
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    protected final void writeWarningLog(String userId, String messageId, String[] messageValues, Throwable t) {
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
 * $Log: MonitoringSerevrDetermineBC.java,v $
 * Revision 1.4  2017/07/14 04:26:20  chin
 * III-V1-5-1 変更 CDレビュー反映（いらないimportを削除）
 *
 */
