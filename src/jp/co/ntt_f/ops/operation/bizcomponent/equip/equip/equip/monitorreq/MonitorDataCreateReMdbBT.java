package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// CWK2-0048MA 削除開始
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataCreateNoticeBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataEsWkDeleteBC;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateCommon;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateReMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.DataSaStsConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.SchemaManager;
import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.DataSaId;
import jp.co.ntt_f.ops.message.eis.node.items.DataSakuseiId;
import jp.co.ntt_f.ops.message.eis.node.items.DataSasbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.DataSatblId;
import jp.co.ntt_f.ops.message.eis.node.items.KansiIraiDt;
import jp.co.ntt_f.ops.message.eis.node.items.KansiIraiId;
import jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm.MonitoringSerevrDetermineBC;
import jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm.MsgSendReqMonitoringBC;
import jp.co.ntt_f.ops.operation.bizcomponent.datareflect.monitoringcomm.monitoringcomm.MsgSendStartMonitoringBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipFunctionConstants;
//CWK2-0026S後 追加開始
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.GetComVersionCheckListBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.GetComVersionCheckListBO;
// CWK2-0026S後 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0040PT3 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataDoubleReqCheckBC;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataDoubleReqCheckBO;
// CWK2-0040PT3 追加終了

/**
 * <p>[概 要] ＲＥのＭＤＢトランザクションコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/17 CWK2-0015SP 対応。
 *            2006/04/27 CWK2-0180SI4 対応。
 *            2006/05/31 CWK2-0258SI4 対応。
 *            2006/07/13 CWK2-0040PT3 対応。
 *            2006/07/13 CWK2-0048MA  対応。
 *            2006/12/18 CWK2-0026S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/03/17 鈴木 加奈 CWK2-0015SP 機能改善
 * @author 2006/04/27 中村 哲也 CWK2-0180SI4 対応(解析ログ出力)
 * @author 2006/05/31 西田 淳 CWK2-0258SI4 バグ対応
 * @author 2006/07/13 広瀬 直之 CWK2-0040PT3
 * @author 2006/08/07 津崎 真一 CWK2-0048MA 対応(ログレベル修正)
 * @author 2006/12/14 中村 哲也 CWK2-0026S後
 */
public final class MonitorDataCreateReMdbBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataCreateReMdbBT.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataCreateReMdbBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "REＭＤＢ機能";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * データが無い場合に出力する異常ログのメッセージ ID です。
     */
    private static final String NOT_FOUND_DATA = "LZ00108";

    /**
     * 監視ＳＶへ電文送信に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String SEND_ERROR = "LZ00102";

    // CWK2-0026S後 追加開始
    /**
     * 全国共通データの取り込みに失敗した場合のメッセージIDです。
     */
    private static final String COMDATA_CREATE_ERROR = "LA00036";
    // CWK2-0026S後 追加終了

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MonitorDataCreateReMdbBT";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataCreateReMdbBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/03/17 CWK2-0015SP 対応により修正。
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        }

        MonitorDataCreateReMdbMessageBO mdbBo =
                    (MonitorDataCreateReMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//      CWK2-0258SI4 追加行
        DataReflectRequestBO sendBo = (DataReflectRequestBO)getDataReflectRequestBO(mdbBo);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;

        try {
            conn = dscProxy.getDBConnection(mdbBo.getOpcSbtCd());
            if (conn == null) {
                writeFatalLog(context);
                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);
            AbstractSchemaBO schemaBo = SchemaManager.getInstance().getSchemaBO(mdbBo.getOpcSbtCd());
            if (MHH.isDebug()) {
                MHH.debug("◇東西OPC識別CD = " + mdbBo.getOpcSbtCd() + " ◇");
            }
            context.put(AbstractSchemaBO.PARAM_KEY, schemaBo);
            context.put(MonitorDataCreateCommon.DATADISTINGCD_TYPE, MonitorDataCreateCommon.RE_MESSAGE_KEY);

            // 監視依頼要求通知情報
            DataCreateNoticeBO noticeBo = new DataCreateNoticeBO();

            ArrayList listRe = mdbBo.getListRe();

            for (int index = 0; index < listRe.size(); index++) {

                DataSakuseiBO dbo = (DataSakuseiBO)listRe.get(index);

                // CWK2-0026S後 追加開始
                GetComVersionCheckListBO chkListBo = new GetComVersionCheckListBO();
                chkListBo.setUserId(mdbBo.getUserId());
                chkListBo.setOpcSbtCd(mdbBo.getOpcSbtCd());

                monitorDataComDataProcess(conn, chkListBo, context);
                context.put(ICsMessage.REQUEST_MESSAGE_KEY, mdbBo);
                // CWK2-0026S後 追加終了

                mdbBo.setUserId(dbo.getDataYoukyuId());
                mdbBo.setDataSakuseiBO(dbo);
                mdbBo.setNoticeBo(noticeBo);

                // CWK2-0040PT3 追加開始

                MonitorDataDoubleReqCheckBO paramBo = new MonitorDataDoubleReqCheckBO();
                paramBo.setDataSasbtCd(dbo.getDataSasbtCd());
                paramBo.setDataSatblId(dbo.getDataSatblId());
                paramBo.setDataSaFlg(dbo.getDataSaFlg());
                context.put(MonitorDataDoubleReqCheckBO.PARAM_KEY, paramBo);

                MonitorDataDoubleReqCheckBC chkbc = new MonitorDataDoubleReqCheckBC(context);
                chkbc.action();
                if (paramBo.isDouble()) {
                    continue;
                }

                // CWK2-0040PT3 追加終了

                try {
                    // 設備管理データの抽出(Sophia(RMI)呼出) / Oracle7 ⇒ CSV
                    IBusinessComponent bbc = new MonitorDataExportRequestReMdbBC(context);
                    bbc.action();

                    if (mdbBo.getProcessResult().equals(ProcessResultConstants.ERROR)) {
                        writeFatalLog(context);

                        // データ反映処理状態更新(9:異常終了)
                        dbo.setErrorNaiyo("SOPHIA DBアクセスエラー");
                        MonitorDataCreateCommon.statusUpdate(context, dbo, MonitorDataCreateCommon.STATUS_9);
                        continue;
                    }

                    // 設備管理データのロード / CSV ⇒ Oracle9i(TW)
                    IBusinessComponent mdibc = new MonitorDataImportReBC(context);
                    mdibc.action();
                    if (!mdbBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                        continue;
                    }

// CWK2-0015SP 削除行
//                    try {

                    // 差分比較
                    IBusinessComponent mdmbc = new MonitorDataMergeReBC(context);
                    mdmbc.action();
                    if (!mdbBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                        continue;
                    }

// CWK2-0015SP 削除開始
//                    } catch (EscapeBusinessComponentException e) {
//                        if (conn != null) {
//                            conn.rollback();
//                        }
//                      // データ反映処理状態更新(9:異常終了)
//
//                      MonitorDataCreateCommon.statusUpdate
//                          (getBusinessComponentContext(), mdbBo.getDataSakuseiBO(), MonitorDataCreateCommon.STATUS_9);
//
//                        continue;
//                    }
// CWK2-0015SP 削除終了

                    // 地気テーブルデータの更新イベントテーブル更新
                    IBusinessComponent chikiBc = new MonitorDataInsertEvEsChikiReBC(context);
                    chikiBc.action();
                    if (!mdbBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                        continue;
                    }

                    // 計測テーブルデータの更新イベントテーブル更新
                    IBusinessComponent keisokuBc = new MonitorDataInsertEvEsKeisokuReBC(context);
                    keisokuBc.action();
                    if (!mdbBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                        continue;
                    }

                    // マクロ警報テーブルデータの更新イベントテーブル更新
                    IBusinessComponent macroKeihoBc = new MonitorDataInsertEvEsMacroKeihoReBC(context);
                    macroKeihoBc.action();
                    if (!mdbBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                        continue;
                    }

                    // 情報転送装置ユニットテーブルデータの更新イベントテーブル更新
                    IBusinessComponent xferunitBc = new MonitorDataInsertEvEsXferunitReBC(context);
                    xferunitBc.action();
                    if (!mdbBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                        continue;
                    }

                    // 情報転送装置テーブルデータの更新イベントテーブル更新
                    IBusinessComponent xferBc = new MonitorDataInsertEvEsXferReBC(context);
                    xferBc.action();
                    if (!mdbBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                        continue;
                    }

                    // センタ接続装置テーブルデータの更新イベントテーブル更新
                    IBusinessComponent centerDivBc = new MonitorDataInsertEvEsCenterDivReBC(context);
                    centerDivBc.action();
                    if (!mdbBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                        continue;
                    }

                    // 簡易ＲＥ収容テーブルデータの更新イベントテーブル更新
                    IBusinessComponent kanniSyuuBc = new MonitorDataInsertEvEsKanniSyuuReBC(context);
                    kanniSyuuBc.action();
                    if (!mdbBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                        continue;
                    }

                    // 監視装置テーブルデータの更新イベントテーブル更新
                    IBusinessComponent sotiBc = new MonitorDataInsertEvEsSotiReBC(context);
                    sotiBc.action();
                    if (!mdbBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                        continue;
                    }

                // CWK2-0015SP 追加開始
                } catch (EscapeBusinessComponentException e) {
                    if (conn != null) {
                        try {
                            if (MHH.isDebug()) {
                                MHH.debug("ロールバック");
                            }
                            conn.rollback();
                            // データ反映処理状態更新(9:異常終了)
                            MonitorDataCreateCommon.statusUpdate(context, dbo, MonitorDataCreateCommon.STATUS_9);

                        } catch (SQLException es) {
                            throw es;
                        }
                    }
                // CWK2-0015SP 追加終了

                } catch (BusinessComponentException e) {
                    writeFatalLog(context, e);
                    if (conn != null) {
                        try {
                            conn.rollback();

                            // データ反映処理状態更新(9:異常終了)
                            dbo.setErrorNaiyo(e.getCause().toString());
                            MonitorDataCreateCommon.statusUpdate(context, dbo, MonitorDataCreateCommon.STATUS_9);

                        } catch (SQLException es) {
                            throw es;
                        }
                    }
                } finally {

                    // CSVファイル削除
                    IBusinessComponent dbc = new MonitorDataCsvDeleteReBC(context);
                    dbc.action();

                    conn.commit();
                }
            }

            try {
// CWK2-0048MA 修正開始
////              CWK2-0180SI4 追加開始（データ反映更新イベントエラー解析用ログ出力処理）
//                writeInfoDataSaEvent(conn, context);
////              CWK2-0180SI4 追加終了
                if (MHH.isDebug()) {
                    writeDebugDataSaEvent(conn, context);
                }
// CWK2-0048MA 修正終了

                // データ反映依頼格納電文を監視サーバーに送信
// CWK2-0258SI4 修正開始
//                MonitoringSVDataReflectSendReBC sendBC = new MonitoringSVDataReflectSendReBC(context);
//                sendBC.action();
                // データ反映依頼電文をコンテキストに格納
                context.put(DataReflectRequestBO.MESSAGE_ID.toString(), sendBo);
                // 対監視サーバ電文送信依頼処理
                IBusinessComponent msgReqMonitoringBC = new MsgSendReqMonitoringBC(context);
                msgReqMonitoringBC.action();
                // 監視サーバ特定処理
                IBusinessComponent monitoringSerevrDetermineBC = new MonitoringSerevrDetermineBC(context);
                monitoringSerevrDetermineBC.action();
                conn.commit();
                // 対監視サーバ電文送信開始処理
                IBusinessComponent msgStartMonitoringBC = new MsgSendStartMonitoringBC(context);
                msgStartMonitoringBC.action();
// CWK2-0258SI4 修正終了

            } catch (EscapeBusinessComponentException e) {
                writeFatalLog(context, e);
                if (conn != null) {

                    troubleEndProcess(conn, context, listRe);
                    conn.commit();
                }
            } catch (BusinessComponentException e) {
                writeFatalLog(context, e);
                if (conn != null) {

                    troubleEndProcess(conn, context, listRe);
                    conn.commit();
                }

            }

            if (MHH.isDebug()) {
                MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
            }

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new EscapeBusinessComponentException();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }
        }
    }

    // CWK2-0026S後 追加開始
    /**
     * <p>[概 要] 監視依頼全国共通データ反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConn コネクション
     * @param chkListBo 全国共通データバージョン差異比較結果リスト格納BOクラス
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void monitorDataComDataProcess(DBConnection newConn,
                                            GetComVersionCheckListBO chkListBo,
                                            BusinessComponentContext newContext)
                                            throws SQLException {
        try {
            // 全国共通データバージョン差異比較結果リスト取得処理を実行する
            newContext.put(GetComVersionCheckListBO.PARAM_KEY, chkListBo);
            GetComVersionCheckListBC chkListbc = new GetComVersionCheckListBC(newContext);
            chkListbc.action();

            // 管理側、監視側で不一致になる全国共通データリストにデータが存在する場合
            if (chkListBo.getUnMatchList() != null && chkListBo.getUnMatchList().size() != 0) {
                // 全国共通データ反映処理を実施する
                MonitorDataComDataCtrlBC ctrlBC = new MonitorDataComDataCtrlBC(newContext);
                ctrlBC.action();
            }
            newConn.commit();

        } catch (BusinessComponentException e) {
            writeErrorLogMsg(COMDATA_CREATE_ERROR, newContext, null);
            // エラー対応は行わない、データ反映処理を続行する
            newConn.rollback();

        } catch (EscapeBusinessComponentException e) {
            writeErrorLogMsg(COMDATA_CREATE_ERROR, newContext, null);
            // エラー対応は行わない、データ反映処理を続行する
            newConn.rollback();

        }

    }
    // CWK2-0026S後 追加終了

    /**
     * <p>[概 要] データ反映依頼格納電文を監視サーバーに送信失敗した場合、
     *            処理を行います。</p>
     * <p>[詳 細] データ反映処理状態の更新を行います。
     *            ＷＫ・差分テーブルの削除を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConn コネクション
     * @param newContext 共有オブジェクト格納オブジェクト
     * @param newListRe REリスト
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void troubleEndProcess(DBConnection newConn,
                                    BusinessComponentContext newContext,
                                    ArrayList newListRe)
                                    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        try {

            DataSakuseiBO dbo = null;
            IBusinessComponent dataEsWkDeleteBC = null;
            for (int i = 0; i < newListRe.size(); i++) {
                dbo = (DataSakuseiBO)newListRe.get(i);
                // データ反映処理状態を取得
                int dataSaSts = getDataSaSts(newConn, dbo);
                if (dataSaSts == NullValueConstants.INT_NULL) {
                    writeErrorLogMsg(NOT_FOUND_DATA, newContext,
                                     new String[]{"E_DATA_SAKUSEI",
                                                  "A_DATA_SAKUSEI_ID = [" + dbo.getDataSakuseiId() + "]"});

                } else if (dataSaSts != DataSaStsConstants.TRBL_END) {

                    // データ反映処理状態更新(9:異常終了)
                    dbo.setErrorNaiyo(MessageHandlerUtil.getMessage(SEND_ERROR, new String[] {"業務サーバ～監視サーバ"}));
                    MonitorDataCreateCommon.statusUpdate(newContext, dbo, MonitorDataCreateCommon.STATUS_9);

                    // ＷＫ・差分テーブルの削除
                    newContext.put(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY, dbo);
                    dataEsWkDeleteBC = new DataEsWkDeleteBC(newContext);
                    dataEsWkDeleteBC.action();
                }
            }

        } catch (SQLException es) {
            throw es;
        }
    }

    /**
     * <p>[概 要] データ作成要求管理テーブルを検索し、データ反映処理状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConn コネクション
     * @param newDbo データ作成要求管理テーブル格納クラス
     * @return データ反映処理状態
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getDataSaSts(DBConnection newConn, DataSakuseiBO newDbo) throws SQLException {

        // ヒント句の設定
        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        // SELECT句
        SelectClause select = new SelectClause();
        select.clear();
        // データ反映処理状態
        select.column("A_DATA_SA_STS");

        // WHERE句
        WhereClause where = new WhereClause();
        where.clear();
        where.longColumn("A_DATA_SAKUSEI_ID").equal(newDbo.getDataSakuseiId()); // データ作成要求管理ID num(16)


        List result = (List)SimpleSQLExecuter.select(newConn, "E_DATA_SAKUSEI",
                                                     select, where, hint);

        int dataSaSts = NullValueConstants.INT_NULL;
        if (result.size() != 0) {
            // 検索結果取得
            Map row = (Map)result.get(0);
            // データ反映処理状態
            dataSaSts = ((Number)row.get("A_DATA_SA_STS")).intValue();
        }

        if (MHH.isDebug()) {
            MHH.debug("●●●データ反映処理状態 = [" + dataSaSts + "]");
        }
        return dataSaSts;
    }

    /**
     * <p>[概 要] データ反映更新イベントエラー解析用ログを出力します。</p>
     * <p>[詳 細] データ反映更新イベントよりエラー解析用の情報を取得します。</p>
     * <p>[履 歴] CWK2-0180SI4対応により追加。</p>
     * <p>        CWK2-0048MA対応により修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn    DBコネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
// CWK2-0048MA 修正開始
    //private void writeInfoDataSaEvent(DBConnection conn, BusinessComponentContext context)
    //        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
    private void writeDebugDataSaEvent(DBConnection conn, BusinessComponentContext context)
             throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
// CWK2-0048MA 修正終了
        // EISデータ反映要求電文を取得します。
        AbstractCsMessage csBo = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        DataReflectRequestBO reqBo = (DataReflectRequestBO)getDataReflectRequestBO(csBo);
        if (conn == null) {
            throw new EscapeBusinessComponentException();
        }
        AbstractSchemaBO schemaBo = SchemaManager.getInstance().getSchemaBO(reqBo.getOpcSbtCd().getValue());

// CWK2-0048MA 削除開始
        //String userId = reqBo == null ? null : reqBo.getUserId();
        //InformationLogHelper infoLogHelper = new InformationLogHelper();
        //infoLogHelper.setExecutorName(FUNCTION_NAME);
        //infoLogHelper.setUserId(userId);
        //infoLogHelper.setMessageId("LA00099");
// CWK2-0048MA 削除終了

        /*
         * -- SQLイメージ
         * SELECT A_DATA_SA_EVENT_ID             -- データ反映更新イベントＩＤ num(16)
         *        A_DATA_SAKUSEI_ID,             -- データ作成要求管理ＩＤ num(16)
         *        A_DATA_SASBT_CD,               -- データ作成識別ＣＤ num(1)
         *        A_DATA_SATBL_CD,               -- データ作成対象ＩＤ char(32)
         *        A_DATA_SAKBN_CD                -- データ反映区分ＣＤ num(3)
         *   FROM E_DATA_SA_EVENT                -- データ反映更新イベントテーブル
         *  WHERE A_DATA_SAKUSEI_ID IN (?, ?, ?) -- データ作成要求管理ID num(16)
         */
        SelectClause select = new SelectClause();
        select.column("A_DATA_SA_EVENT_ID");   // データ反映更新イベントＩＤ num(16)
        select.column("A_DATA_SAKUSEI_ID");    // データ作成要求管理ＩＤ num(16)
        select.column("A_DATA_SASBT_CD");      // データ作成識別ＣＤ num(1)
        select.column("A_DATA_SATBL_ID");      // データ作成対象ＩＤ char(32)
        select.column("A_DATA_SAKBN_CD");      // データ反映区分ＣＤ num(3)

        WhereClause where = new WhereClause();
        // IN句にあてる条件を設定します。
        // CWK2-0040PT3 修正開始
        //DataReflectRequestGroupList gList = ((DataReflectRequestBO)reqBo).getGroupList();
        DataReflectRequestGroupList gList = reqBo.getGroupList();
        // CWK2-0040PT3 修正終了
        DataReflectRequestGroup group = null;

        long[] inList = new long[gList.size()];
        for (int index = 0; index < gList.size(); index++) {
            group = (DataReflectRequestGroup)gList.get(index);
            // データ作成要求管理ＩＤ
            inList[index] = group.getDataSakuseiId().getValue();
        }

        where.longColumn("A_DATA_SAKUSEI_ID").in(inList); // データ作成要求管理ID num(16)
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // Order句を設定します。
        OrderByClause order = new OrderByClause();
        order.clear();
        order.column("A_DATA_SAKUSEI_ID").asc();
        order.column("A_DATA_SAKBN_CD").asc();
        order.column("A_DATA_SA_EVENT_ID").asc();

        List result = (List)SimpleSQLExecuter.select(
                conn, schemaBo.getKanshiSchemaNm() + ".E_DATA_SA_EVENT", select, where, order, hint);

        if (result != null) {
            // レコード有りの場合
            StringBuffer row = null;
            Map rowMap = null;
            for (int i = 0; i < result.size(); i++) {
                rowMap = (Map)result.get(i);
                row = new StringBuffer();
                row.append("データ反映更新イベントＩＤ：")
                    .append(rowMap.get("A_DATA_SA_EVENT_ID")).append("  ");
                row.append("データ反映要求管理ＩＤ：")
                    .append(rowMap.get("A_DATA_SAKUSEI_ID")).append("  ");
                row.append("データ作成識別ＣＤ：")
                    .append(rowMap.get("A_DATA_SASBT_CD")).append("  ");
                row.append("データ作成対象ＩＤ：")
                    .append(rowMap.get("A_DATA_SATBL_ID")).append("  ");
                row.append("データ反映区分ＣＤ：")
                    .append(rowMap.get("A_DATA_SAKBN_CD")).append("  ");

                // 取得した情報をログ出力します。
// CWK2-0048MA 修正開始
                //infoLogHelper.setMessageValues(new Object[] {row.toString()});
                //infoLogHelper.writeLog();
                MHH.debug(row.toString());
// CWK2-0048MA 修正終了
            }
            // 取得した件数をログ出力します。
// CWK2-0048MA 修正開始
            //infoLogHelper.setMessageValues(new Object[] {"取得した件数：" + result.size()});
            //infoLogHelper.writeLog();
            MHH.debug("取得した件数：" + result.size() + "|" + FUNCTION_NAME);
// CWK2-0048MA 修正終了
        }
    }

    /**
     * <p>[概 要] データ反映依頼格納電文を生成して取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] CWK2-0180SI4対応により追加。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  newCsBo CS電文
     * @return データ反映依頼格納電文
     */
    private AbstractNodeMessage getDataReflectRequestBO(AbstractCsMessage newCsBo) {
        DataReflectRequestBO requestBO = new DataReflectRequestBO();

        // 東西ＯＰＣ識別ＣＤ
        requestBO.setOpcSbtCd(new OpcSbtCd(newCsBo.getOpcSbtCd()));
        // ユーザーＩＤ
        requestBO.setEisUserId(new EisUserId(newCsBo.getUserId()));
        // 個人ユーザーＩＤ
        requestBO.setPersonalUserId(new EisUserId(newCsBo.getPersonalUserId()));
        // 個人氏名（漢字）
        requestBO.setPersonalUserName(new UserName(newCsBo.getPersonalUserName()));
        // 会社
        requestBO.setCompanyNm(new CompanyNm(newCsBo.getCompanyNm()));
        // 部署
        requestBO.setBusyoNm(new BusyoNm(newCsBo.getBusyoNm()));
        // 送信元機能ＩＤ
        requestBO.setSenderFunctionId(new SenderFunctionId(newCsBo.getSenderFunctionId()));
        // 送信元機能名
        requestBO.setSenderFunctionName(new SenderFunctionName(EquipFunctionConstants.FUNCTION_NM));

        DataReflectRequestGroupList gList = new DataReflectRequestGroupList();
        ArrayList listRe = ((MonitorDataCreateReMdbMessageBO)newCsBo).getListRe();

        DataSakuseiBO dbo = null;
        DataReflectRequestGroup group = null;
        for (int index = 0; index < listRe.size(); index++) {
            dbo = (DataSakuseiBO)listRe.get(index);
            group = new DataReflectRequestGroup();
            // 監視依頼ＩＤ
            requestBO.setKansiRequestId(new KansiIraiId(dbo.getKansiIraiId()));
            // データ作成要求管理ＩＤ
            group.setDataSakuseiId(new DataSakuseiId(dbo.getDataSakuseiId()));
            // データ作成要求ＩＤ
            group.setDataSaId(new DataSaId(dbo.getDataSaId()));
            // データ作成識別ＣＤ
            group.setDataSasbtCd(new DataSasbtCd(dbo.getDataSasbtCd()));
            // データ作成対象ＩＤ
            group.setDataSatblId(new DataSatblId(dbo.getDataSatblId()));
            // 監視依頼日時
            group.setKansiIraiDt(new KansiIraiDt(dbo.getKansiIraiDt().getTime()));

            gList.add(group);
        }
        requestBO.setGroupList(gList);

        return requestBO;

    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 異常ログの出力原因となった例外
     */
    private void writeFatalLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        BusinessComponentException be = new BusinessComponentException(e.getMessage(), e);
        FatalErrorLogHelper logHelper =
            LogUtil.createFatalErrorLogHelper(FUNCTION_NAME, req.getUserId(), be);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param context 共有オブジェクト格納オブジェクト
     * @param values メッセージのプレースホルダに埋め込む値の配列
     */
    private static void writeErrorLogMsg(String messageId, BusinessComponentContext context, String[] values) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        if (req != null) {
            logHelper.setUserId(req.getUserId());
        }
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(values);
        logHelper.writeLog();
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
 * $Log: MonitorDataCreateReMdbBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

