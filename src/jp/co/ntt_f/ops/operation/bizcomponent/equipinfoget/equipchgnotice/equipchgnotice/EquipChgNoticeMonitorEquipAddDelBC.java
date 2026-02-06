package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備変更通知監視装置追加・削除ビジネスコンポーネントです。</p>
 * <p>[詳 細] 設備変更通知監視装置追加・削除を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public class EquipChgNoticeMonitorEquipAddDelBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipChgNoticeMonitorEquipAddDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = EquipChgNoticeConstants.FUNCTION_NAME_SOTI;

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = EquipChgNoticeConstants.FUNCTION_ID;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipChgNoticeMonitorEquipAddDelBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "EquipChgNoticeMonitorEquipAddDelBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipChgNoticeMonitorEquipAddDelBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipChgNoticeMonitorEquipAddDelBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 設備変更通知監視装置追加・削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 設備変更通知監視装置追加・削除処理に失敗した場合
     * @throws EscapeBusinessComponentException 設備変更通知監視装置追加・削除処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // センタ接続装置追加依頼電文
        CenterConnectEquipAddBO recvBO = (CenterConnectEquipAddBO) context
                                .get(CenterConnectEquipAddBO.PARAM_KEY);
        try {
            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (recvBO.getUpdateFlg() == CenterConnectEquipAddBO.UPDFLG_ADD) {

                // 監視装置追加処理
                equipChgNoticeMonitorEquipAdd(conn, context);
            } else if (recvBO.getUpdateFlg() == CenterConnectEquipAddBO.UPDFLG_DEL) {

                // 監視装置削除処理
                equipChgNoticeMonitorEquipDel(conn, context);
            }
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 監視装置追加処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB コネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void equipChgNoticeMonitorEquipAdd(DBConnection conn,
                    BusinessComponentContext context) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("監視装置追加処理を行います。");
        }
        // センタ接続装置追加依頼電文
        CenterConnectEquipAddBO recvBO = (CenterConnectEquipAddBO) context
                                .get(CenterConnectEquipAddBO.PARAM_KEY);

        // ビル定間隔要求中取得
        MonitorEquipBilRegIntReqDuringGetBO bilRegIntReqGetBO
                                = new MonitorEquipBilRegIntReqDuringGetBO();
        bilRegIntReqGetBO.setKsouchiRid(recvBO.getRirekilId());
        bilRegIntReqGetBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
        if (MHH.isDebug()) {
            MHH.debug("ビル定間隔要求中取得 条件：" + bilRegIntReqGetBO.toString());
        }

        MonitorEquipBilRegIntReqDuringGetDAO bilRegIntReqGetDAO
                                = new MonitorEquipBilRegIntReqDuringGetDAO(null);

        // 件数
        int bilCount = ((MonitorEquipBilRegIntReqDuringGetBO) ((List) bilRegIntReqGetDAO
                        .select(conn, bilRegIntReqGetBO)).get(0)).getCount();

        if (bilCount > 0) {
            // 対象ビルで定間隔計中の場合
            if (MHH.isDebug()) {
                MHH.debug("対象ビル定間隔計中 count： " + bilCount);
            }

            if (recvBO.getSotiIfCd() != SotiIfCdConstants.SNMP) {
                // 設備Ｉ／Ｆ種別が"RE 装置"の場合
                if (MHH.isDebug()) {
                    MHH.debug("設備Ｉ／Ｆ種別が\"RE 装置\"");
                }

                // 監視装置要求管理情報取得
                MonitorEquipReqManageGetBO sotiReqManageGetBO = new MonitorEquipReqManageGetBO();
                sotiReqManageGetBO.setKsouchiRid(recvBO.getRirekilId());
                sotiReqManageGetBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                sotiReqManageGetBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
                if (MHH.isDebug()) {
                    MHH.debug("監視装置要求管理情報取得 条件：" + sotiReqManageGetBO.toString());
                }

                MonitorEquipReqManageGetDAO sotiReqManageGetDAO
                                = new MonitorEquipReqManageGetDAO(null);
                // 件数
                int sotiCount = ((MonitorEquipReqManageGetBO) ((List) sotiReqManageGetDAO
                                .select(conn, sotiReqManageGetBO)).get(0)).getCount();

                if (sotiCount == 0) {
                    // 該当装置を収容する情報転送装置が定間隔計測中でない場合
                    if (MHH.isDebug()) {
                        MHH.debug("該当装置を収容する情報転送装置は定間隔計測中ではありません。");
                    }

                    // 監視装置要求管理情報取得
                    MonitorInfoTransEquipReqManageGetBO reqManageGetBO
                                = new MonitorInfoTransEquipReqManageGetBO();
                    reqManageGetBO.setKsouchiRid(recvBO.getRirekilId());
                    reqManageGetBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                    reqManageGetBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
                    if (MHH.isDebug()) {
                        MHH.debug("監視装置要求管理情報取得 条件：" + reqManageGetBO.toString());
                    }

                    MonitorInfoTransEquipReqManageGetDAO reqManageGetDAO
                                = new MonitorInfoTransEquipReqManageGetDAO(null);

                    // 検索結果は1レコードのみ
                    List reqManageGetList = (List) reqManageGetDAO.select(conn, reqManageGetBO);
                    if (!reqManageGetList.isEmpty()) {

                        MonitorInfoTransEquipReqManageGetBO rsltBO
                            = (MonitorInfoTransEquipReqManageGetBO) reqManageGetList.get(0);
                        if (MHH.isDebug()) {
                            MHH.debug("テーブル取得内容：" + rsltBO.toString());
                        }
                        // ビル要求情報を設定
                        BilReqInfoGroup group = new BilReqInfoGroup();
                        group.setBillId(rsltBO.getBillId());
                        group.setGamenId(rsltBO.getGamenId());
                        group.setSessionId(rsltBO.getSessionId());
                        group.setHwebFlg(rsltBO.getHwebFlg());
                        group.setUserId(rsltBO.getUserId());
                        group.setTermId(rsltBO.getTermId());
                        group.setIpAddress(rsltBO.getIpAddress());

                        // 対象ビル ID 、要求管理情報を設定
                        setBilReqManageInfo(context, group);
                    }
                }
            } else if (recvBO.getSotiIfCd() == SotiIfCdConstants.SNMP) {
                // 設備Ｉ／Ｆ種別が"SNMP 装置"の場合
                if (MHH.isDebug()) {
                    MHH.debug("設備Ｉ／Ｆ種別が\"SNMP 装置\"");
                }

                // SNMP 監視装置要求管理情報取得
                EquipInfoTransEquipReqManageGetBO reqManageGetBO
                            = new EquipInfoTransEquipReqManageGetBO();
                reqManageGetBO.setKsouchiRid(recvBO.getRirekilId());
                reqManageGetBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
                if (MHH.isDebug()) {
                    MHH.debug("SNMP 監視装置要求管理情報取得 条件：" + reqManageGetBO.toString());
                }

                EquipInfoTransEquipReqManageGetDAO reqManageGetDAO
                            = new EquipInfoTransEquipReqManageGetDAO(null);

                // 検索結果は1レコードのみ
                List reqManageGetList = (List) reqManageGetDAO.select(conn, reqManageGetBO);
                if (!reqManageGetList.isEmpty()) {

                    EquipInfoTransEquipReqManageGetBO rsltBO
                        = (EquipInfoTransEquipReqManageGetBO) reqManageGetList.get(0);
                    if (MHH.isDebug()) {
                        MHH.debug("テーブル取得内容：" + rsltBO.toString());
                    }
                    // ビル要求情報を設定
                    BilReqInfoGroup group = new BilReqInfoGroup();
                    group.setBillId(rsltBO.getBillId());
                    group.setGamenId(rsltBO.getGamenId());
                    group.setSessionId(rsltBO.getSessionId());
                    group.setHwebFlg(rsltBO.getHwebFlg());
                    group.setUserId(rsltBO.getUserId());
                    group.setTermId(rsltBO.getTermId());
                    group.setIpAddress(rsltBO.getIpAddress());

                    // 対象ビル ID 、要求管理情報を設定
                    setBilReqManageInfo(context, group);
                }
            }
        }
    }

    /**
     * <p>[概 要] 監視装置削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB コネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void equipChgNoticeMonitorEquipDel(DBConnection conn,
                    BusinessComponentContext context) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("監視装置削除処理を行います。");
        }
        // センタ接続装置追加依頼電文
        CenterConnectEquipAddBO recvBO = (CenterConnectEquipAddBO) context
                                .get(CenterConnectEquipAddBO.PARAM_KEY);

        if (recvBO.getSotiIfCd() == SotiIfCdConstants.SNMP) {
            // 設備Ｉ／Ｆ種別が"SNMP 装置"の場合
            if (MHH.isDebug()) {
                MHH.debug("設備Ｉ／Ｆ種別が\"SNMP 装置\"");
            }

            // 要求管理削除
            ReqManageDeleteBO reqManageDelBO = new ReqManageDeleteBO();
            reqManageDelBO.setKsouchiRid(recvBO.getRirekilId());
            reqManageDelBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
            if (MHH.isDebug()) {
                MHH.debug("要求管理削除 条件：" + reqManageDelBO.toString());
            }

            ReqManageDeleteDAO reqManageDelDAO = new ReqManageDeleteDAO(null);

            reqManageDelDAO.delete(conn, reqManageDelBO);
        } else if (recvBO.getSotiIfCd() != SotiIfCdConstants.SNMP) {
            // 設備Ｉ／Ｆ種別が"RE 装置"の場合

            // 遠隔試験中遠隔試験管理更新
            RemoteTestDuringRemoteTestManageUpdBO remoteTestUpdBO
                                    = new RemoteTestDuringRemoteTestManageUpdBO();
            remoteTestUpdBO.setKsouchiRid(recvBO.getRirekilId());
            remoteTestUpdBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);
            remoteTestUpdBO.setSknjisCd(SknJisCdConstants.TEST_ERROR);
            remoteTestUpdBO.setErrorCd(ErrorCdConstants.SOTI_DELETE);
            remoteTestUpdBO.setRecUpdateId(FUNCTION_ID);
            if (MHH.isDebug()) {
                MHH.debug("遠隔試験中遠隔試験管理更新 条件：" + remoteTestUpdBO.toString());
            }

            RemoteTestDuringRemoteTestManageUpdDAO remoteTestUpdDAO
                               = new RemoteTestDuringRemoteTestManageUpdDAO(null);

            remoteTestUpdDAO.update(conn, remoteTestUpdBO, true);
        }
    }

    /**
     * <p>[概 要] 対象ビル ID 、要求管理情報の設定を行います。</p>
     * <p>[詳 細] 重複ビルかどうかのチェックを行い、重複でない場合は要求管理情報
     *            を追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param group ビル要求情報
     */
    private void setBilReqManageInfo(BusinessComponentContext context, BilReqInfoGroup group) {

        // 重複ビルかどうかのチェック
        BilReqInfoBO bilInfoBO = ((BilReqInfoBO) context.get(BilReqInfoBO.PARAM_KEY));
        if (bilInfoBO == null) {
            bilInfoBO = new BilReqInfoBO();
        }
        // ビル要求情報を取得
        boolean repeatFlg = false;
        for (int i = 0; i < bilInfoBO.getGroupNum(); i++) {
            // すでに設定されているビル ID を取得
            String billId = bilInfoBO.getGroupList()[i].getBillId();

            if (group.getBillId().equals(billId)) {
                repeatFlg = true;
            }
        }

        // 重複ビルでなければ、対象ビル ID 、要求管理情報を設定する
        if (!repeatFlg) {
            // 新しい配列
            BilReqInfoGroup[] newGroupList = new BilReqInfoGroup[bilInfoBO.getGroupNum() + 1];
            if (bilInfoBO.getGroupNum() > 0) {
                // すでに取得されている要求管理情報をコピー
                System.arraycopy(bilInfoBO.getGroupList(), 0, newGroupList,
                                0, bilInfoBO.getGroupNum());
            }
            // 新規に取得した要求管理情報を追加
            newGroupList[bilInfoBO.getGroupNum()] = group;

            bilInfoBO.setGroupList(newGroupList);
            if (MHH.isDebug()) {
                MHH.debug("ビル要求情報：" + bilInfoBO.toString());
            }
            // コンテキストにセット
            context.put(BilReqInfoBO.PARAM_KEY, bilInfoBO);
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}
/*
 * $Log: EquipChgNoticeMonitorEquipAddDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */