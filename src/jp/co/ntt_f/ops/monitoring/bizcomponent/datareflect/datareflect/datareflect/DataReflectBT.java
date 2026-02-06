package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
// CWK2-0040PT3 追加開始
import java.util.Collection;
import java.util.HashMap;
// CWK2-0040PT3 追加終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
// CWIII-0690 SI追加行
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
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
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataEsWkDeleteBC;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateCommon;
import jp.co.ntt_f.ops.common.bizcomponent.data.SchemaManager;
// CWIII-0690 SI追加行
import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
import jp.co.ntt_f.ops.common.constants.DataSaStsConstants;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GyoKiseiStsConstants;
import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.DataSakuseiId;
import jp.co.ntt_f.ops.message.eis.node.items.DataSasbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.DataSatblId;
import jp.co.ntt_f.ops.message.eis.node.items.KansiIraiId;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractDataReflectBT;
// CWK2-0048MA 修正開始
//import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest.CenterDivIdGetBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng.WkXferInfoBO;
// CWK2-0102PT2 追加行
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate.InitLoadTermEditBC;
// CWK2-0048MA 修正終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initinfogetreqrequest.InitInfoGetReqRequestBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initloadrequest.BillIdGetBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initloadrequest.InitLoadRequestBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm.MsgSendStartMediationBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendStartPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl.DataReflectSynchroCtrlBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0040PT3 追加開始
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataDoubleReqCheckBC;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataDoubleReqCheckBO;
// CWK2-0040PT3 追加終了

/**
 * <p>[概 要] データ反映機能Ｇのトランザクションコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/25 CWK2-0180SI4 対応。
 *            2006/07/13 CWK2-0040PT3 対応。
 *            2006/07/28 CWK2-0048MA  対応。
 *            2006/08/07 CWK2-0048MA  対応。
 *            2006/08/15 CWK2-0085FC2 対応。
 *            2006/09/12 CWK2-0102PT2 対応。
 *            2006/09/15 CWK2-0148MA  対応。
 *            2006/10/23 CWK2-0013S後 対応。
 *            2006/12/13 CWK2-0027S後 対応。
 *            2006/12/26 CWK2-0043S後 対応。
 *            2006/12/27 v2_2-28変更
 *            2007/01/19 CWK2-0045S後 対応。
 *            2018/02/09 CWIII-0690 SI修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 中村 哲也
 * @author 2006/04/25 中村 哲也 CWK2-0180SI4 対応(解析ログ出力)
 * @author 2006/07/13 広瀬 直之 CWK2-0040PT3
 * @author 2006/07/28 野崎 啓史 CWK2-0048MA 対応
 * @author 2006/08/07 津崎 真一 CWK2-0048MA  対応(ログレベル修正)
 * @author 2006/08/15 広瀬 直之 CWK2-0085FC2
 * @author 2006/09/12 鈴木 加奈 CWK2-0102PT2
 * @author 2006/09/15 津崎 真一 CWK2-0148MA 対応
 * @author 2006/10/23 鈴木 加奈 CWK2-0013S後
 * @author 2006/12/13 広瀬 直之 CWK2-0027S後
 * @author 2006/12/27 増子 涼介 v2_2-28変更
 * @author 2007/01/19 中村 哲也 CWK2-0045S後 対応(解析ログ出力)
 * @author 2018/02/09 陳 ろ CWIII-0690 SI修正
 */
public final class DataReflectBT extends AbstractDataReflectBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectBT.java,v 1.3 2017/06/26 09:52:21 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataReflectBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映機能";

    /**
     * 業務トランザクションカウンタです。
     */
    private int tranCount = 0;

    /**
     * データ作成BOです。
     */
    private DataSakuseiBO dbo = null;

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00102";

    /**
     * 不正な電文を受信した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String INVALID_BUSINESSOBJECT_ERROR = "LZ00105";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_FINISH = "LZ00107";

    /**
     * データが無い場合に出力する異常ログのメッセージ ID です。
     */
    private static final String NOT_FOUND_DATA = "LZ00108";

    /**
     * リトライ時に出力するメッセージ ID です。
     */
    private static final String INFO_RETRY = "LA00013";

    /**
     * 処理開始時にログ出力エラーの場合、出力するメッセージ ID です。
     */
    // CWK2-0085FC2 修正開始
    //private static final String START_LOG_ERROR = "CZ00102";
    private static final String START_LOG_ERROR = "LZ00104";
    // CWK2-0085FC2 修正終了

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "DataReflectBT";

    // CWK2-0040PT3 追加開始
    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);
    // CWK2-0040PT3 追加終了

    // CWIII-0690 SI追加開始
    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);
    // CWIII-0690 SI追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataReflectBT() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataReflectBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2018/02/09 CWIII-0690 SI修正。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                            EscapeBusinessComponentException {

        DataReflectRequestBO reqBo = null;
        DataSourceControllerProxy dscProxy = null;

        try {
            // 開始ログを出力します。
            writeInfoLog(INFO_START, context);

            if (MHH.isDebug()) {
                MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
            }

            if (dbProblemRetryFlg) {
                // リトライ実行中です。
                writeInfoLog(INFO_RETRY, context);
                if (MHH.isDebug()) {
                    MHH.debug("※※※※※リトライ実行※※※※※");
                }
            }

            // EISデータ反映要求電文を取得します。
            reqBo =
                (DataReflectRequestBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // CWK2-0027S後 削除開始
            //if (MHH.isDebug()) {
            //    MHH.debug("△データ反映依頼格納電文「受信」成功△");
            //    // 東西ＯＰＣ識別ＣＤ
            //    MHH.debug("●東西ＯＰＣ識別ＣＤ：：" + reqBo.getOpcSbtCd());
            //    // ユーザーＩＤ
            //    MHH.debug("●ユーザーＩＤ：：" + reqBo.getUserId());
            //    // 個人ユーザーＩＤ
            //    MHH.debug("●個人ユーザーＩＤ：：" + reqBo.getPersonalUserId());
            //    // 個人氏名（漢字）
            //    MHH.debug("●個人氏名（漢字）：：" + reqBo.getPersonalUserName());
            //    // 会社
            //    MHH.debug("●会社：：" + reqBo.getCompanyNm());
            //    // 部署
            //    MHH.debug("●部署：：" + reqBo.getBusyoNm());
            //    // 送信元機能ＩＤ
            //    MHH.debug("●送信元機能ＩＤ：：" + reqBo.getSenderFunctionId());
            //    // 送信元機能名
            //    MHH.debug("●送信元機能名：：" + reqBo.getSenderFunctionName());
            //    // 送信元ＩＰアドレス
            //    MHH.debug("●送信元ＩＰアドレス：：" + reqBo.getSenderIpAddress());
            //
            //    DataReflectRequestGroupList gList = reqBo.getGroupList();
            //    DataReflectRequestGroup group = null;
            //    for (int index = tranCount; index < gList.size(); index++) {
            //        MHH.debug("☆繰り返し項目：：" + (index + 1) + "件目");
            //        group = (DataReflectRequestGroup)gList.get(index);
            //        // 監視依頼ＩＤ
            //        MHH.debug("◎監視依頼ＩＤ：：" + reqBo.getKansiIraiId());
            //        // データ作成要求管理ＩＤ
            //        MHH.debug("◎データ作成要求管理ＩＤ：：" + group.getDataSakuseiId().getValue());
            //        // データ作成要求ＩＤ
            //        MHH.debug("◎データ作成要求ＩＤ：：" + group.getDataSaId().getValue());
            //        // データ作成識別ＣＤ
            //        MHH.debug("◎データ作成識別ＣＤ：：" + group.getDataSasbtCd().getValue());
            //        // データ作成対象ＩＤ
            //        MHH.debug("◎データ作成対象ＩＤ：：" + group.getDataSatblId().getValue());
            //        // 監視依頼日時
            //        MHH.debug("◎監視依頼日時：：" + group.getKansiIraiDt().getValue());
            //    }
            //}
            // CWK2-0027S後 削除終了

            dscProxy = DataSourceControllerProxy.getInstance();

        } catch (Exception e) {
            try {
                statErrorProcess(context);
            } catch (SQLException es) {
                throw new EscapeBusinessComponentException();
            }
            throw new EscapeBusinessComponentException();
        }

        DBConnection conn = null;

        // 通常監視依頼処理BC
        NormalMonitoringAcceptBC normalMonitoringAcceptBC = null;
        // 業務規制電文作成BC
        RegulationMsgMakingCtrlBC regulationMsgMakingCtrlBC = null;
        // データ反映処理同期制御処理BC
        DataReflectSynchroCtrlBC dataReflectSynchroCtrlBC = null;
        // データ反映制御処理BC
        DataReflectCtrlBC dataReflectCtrlBC = null;
        // 初期ロード依頼処理BC
        InitLoadRequestBC initLoadRequestBC = null;
        // CWK2-0102PT2 追加開始
        // 初期ロード電文再編集処理BC
        InitLoadTermEditBC initLoadTermEditBC = null;
        // CWK2-0102PT2 追加終了
        // 初期情報取得要求依頼処理BC
        InitInfoGetReqRequestBC initInfoGetReqRequestBC = null;
        // 初期ロード依頼電文送信BC
        MsgSendStartPublishingBC msgSendStartPublishingBC = null;
        // 初期情報取得要求依頼電文送信BC
        MsgSendStartMediationBC msgSendStartMediationBC = null;
        // 差分データ、WKデータ削除処理BC
        DataEsWkDeleteBC dataEsWkDeleteBC = null;

        try {
            // 電文内容をチェックします。
            if (reqBo.getGroupList() == null || reqBo.getGroupList().size() == 0) {
                // エラーログを出力します。
                writeErrorLogMsg(INVALID_BUSINESSOBJECT_ERROR, context);
                throw new EscapeBusinessComponentException();
            }

            // DBコネクションを取得します。
            conn = dscProxy.getDBConnection(reqBo.getOpcSbtCd().getValue());
            if (conn == null) {
                writeFatalLog(context);
                throw new EscapeBusinessComponentException();
            }

            context.put(DB_CONNECTION_KEY, conn);
            AbstractSchemaBO schemaBo = SchemaManager.getInstance().getSchemaBO(reqBo.getOpcSbtCd().getValue());
            context.put(AbstractSchemaBO.PARAM_KEY, schemaBo);
            context.put(DBLINK_FLG, new Boolean(false));

            // CWIII-0690 SI追加開始
            String schemaName = conn.getSchema();
            String wkSchemaNm = "scott";
            if ((DataCreateConstants.KANSHI_EAST_SCHEMA_NM).equals(schemaName)) {
                wkSchemaNm = AdhocConfigMap.get("DATA_SAKUSEI_WKSCHEMA_EAST");
            } else if ((DataCreateConstants.KANSHI_WEST_SCHEMA_NM).equals(schemaName)) {
                wkSchemaNm = AdhocConfigMap.get("DATA_SAKUSEI_WKSCHEMA_WEST");
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("■想定外！スキーマ名の取得失敗■schemaName = " + schemaName);
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("◇WK・差分テーブルのスキーマ名◇WK_SCHEMA_NM = " + wkSchemaNm);
            }
            // CWIII-0690 SI追加開始
            // CWK2-0027S後 追加開始

            // <<注意>>
            //  当処理で電文リストの別インスタンスを生成することがあります。
            //  この処理より前で電文リストの参照を取得しないでください。
            DataReflectRequestGroupListSortBC dataReflectRequestGroupListSortBC =
                new DataReflectRequestGroupListSortBC(context);
            dataReflectRequestGroupListSortBC.action();

            if (MHH.isDebug()) {
                MHH.debug("△データ反映依頼格納電文(MURE追加分ソート済み)△");
                // 東西ＯＰＣ識別ＣＤ
                MHH.debug("●東西ＯＰＣ識別ＣＤ：：" + reqBo.getOpcSbtCd());
                // ユーザーＩＤ
                MHH.debug("●ユーザーＩＤ：：" + reqBo.getUserId());
                // 個人ユーザーＩＤ
                MHH.debug("●個人ユーザーＩＤ：：" + reqBo.getPersonalUserId());
                // 個人氏名（漢字）
                MHH.debug("●個人氏名（漢字）：：" + reqBo.getPersonalUserName());
                // 会社
                MHH.debug("●会社：：" + reqBo.getCompanyNm());
                // 部署
                MHH.debug("●部署：：" + reqBo.getBusyoNm());
                // 送信元機能ＩＤ
                MHH.debug("●送信元機能ＩＤ：：" + reqBo.getSenderFunctionId());
                // 送信元機能名
                MHH.debug("●送信元機能名：：" + reqBo.getSenderFunctionName());
                // 送信元ＩＰアドレス
                MHH.debug("●送信元ＩＰアドレス：：" + reqBo.getSenderIpAddress());

                DataReflectRequestGroupList gList = reqBo.getGroupList();
                DataReflectRequestGroup group = null;
                for (int index = tranCount; index < gList.size(); index++) {
                    MHH.debug("☆繰り返し項目：：" + (index + 1) + "件目");
                    group = (DataReflectRequestGroup)gList.get(index);
                    // 監視依頼ＩＤ
                    MHH.debug("◎監視依頼ＩＤ：：" + reqBo.getKansiIraiId());
                    // データ作成要求管理ＩＤ
                    MHH.debug("◎データ作成要求管理ＩＤ：：" + group.getDataSakuseiId().getValue());
                    // データ作成要求ＩＤ
                    MHH.debug("◎データ作成要求ＩＤ：：" + group.getDataSaId().getValue());
                    // データ作成識別ＣＤ
                    MHH.debug("◎データ作成識別ＣＤ：：" + group.getDataSasbtCd().getValue());
                    // データ作成対象ＩＤ
                    MHH.debug("◎データ作成対象ＩＤ：：" + group.getDataSatblId().getValue());
                    // 監視依頼日時
                    MHH.debug("◎監視依頼日時：：" + group.getKansiIraiDt().getValue());
                }
            }

            // CWK2-0027S後 追加終了

// CWK2-0048MA 修正開始
////          CWK2-0180SI4 追加開始（データ反映更新イベントエラー解析用ログ出力処理）
//            writeInfoDataSaEvent(conn, context);
////          CWK2-0180SI4 追加終了
            if (MHH.isDebug()) {
                writeDebugDataSaEvent(conn, context);
            }
// CWK2-0048MA 修正終了

            // 初期ロード対象ビル情報BOを生成します。
            BillIdGetBO billIdGetBO = new BillIdGetBO();
            context.put(BillIdGetBO.PARAM_KEY, billIdGetBO);

            // 上位センタ接続装置情報BOを生成します。
            // CWK2-0048MA 修正開始
            // CenterDivIdGetBO centerDivIdGetBO = new CenterDivIdGetBO();
            // context.put(CenterDivIdGetBO.PARAM_KEY, centerDivIdGetBO);
            WkXferInfoBO wkXferInfoBO = new WkXferInfoBO();
            context.put(WkXferInfoBO.PARAM_KEY, wkXferInfoBO);
            // CWK2-0048MA 修正終了

            // 初期カウンタ値です。
            int startCount = 0;
            if (tranCount != 0) {
                startCount = tranCount;
            }

            for (int index = startCount; index < reqBo.getGroupList().size(); index++) {
                // データ作成BOを生成します。
                dbo = getDataSakuseiBO(reqBo, index);
                context.put(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY, dbo);

                if (MHH.isDebug()) {
                    MHH.debug("★★☆☆★★ ループ index = " + index);
                    MHH.debug(dbo.toString());
                }

                // データ作成識別CDです。
                int dataSasbtCd =
                    ((DataReflectRequestGroup)reqBo.getGroupList().get(index)).getDataSasbtCd().getValue();

                try {
                    // 電文内容をチェックします。
                    if (dbo == null || !this.isValidDataSakuseiBO(dbo, dataSasbtCd)) {
                        // エラーログを出力します。
                        writeErrorLogMsg(INVALID_BUSINESSOBJECT_ERROR, context);
                        throw new EscapeBusinessComponentException();
                    }

                    // 通常監視依頼処理の場合、以下の処理を行います。
                    if (dataSasbtCd == DataSasbtCdConstants.NTRL_EN) {

                        normalMonitoringAcceptBC = new NormalMonitoringAcceptBC(context);
                        normalMonitoringAcceptBC.action();

                        if (MHH.isDebug()) {
                            MHH.debug("＜＜通常監視依頼処理実施＞＞");
                        }

                        // 初期ロード依頼処理を行います。
                        initLoadRequestBC = new InitLoadRequestBC(context);
                        initLoadRequestBC.action();

                        // CWIII-0690 SI追加開始
                        WhereClause where = new WhereClause();
                        where.clear();
                        HintClause hint = new HintClause();
                        hint.setComment(HINT_DEL);
                        SimpleSQLExecuter.delete(conn,
                                wkSchemaNm + ".TEMP_E_TS_KOAREA_TERM_LIST", where, hint);
                        SimpleSQLExecuter.delete(conn,
                                wkSchemaNm + ".TEMP_E_TS_KAAREA_TERM_LIST", where, hint);
                        SimpleSQLExecuter.delete(conn,
                                wkSchemaNm + ".TEMP_E_OK_KOAREA_TERM_LIST", where, hint);
                        // CWIII-0690 SI追加終了

                        // CWK2-0013S後 追加開始
                        conn.commit();

                        // 初期ロード電文再編集処理
                        initLoadTermEditBC = new InitLoadTermEditBC(context);
                        initLoadTermEditBC.action();
                        // CWK2-0013S後 追加終了

                        // 電文送信
                        msgSendStartPublishingBC = new MsgSendStartPublishingBC(context);
                        msgSendStartPublishingBC.action();

                        if (MHH.isDebug()) {
                            MHH.debug("＜＜初期ロード依頼処理実施＞＞");
                        }

                        /*
                         * 初期ロード依頼（通常監視依頼）の場合
                         * NormalMonitoringAcceptBC で
                         * 繰り返し項目のデータ作成対象ID全件に対して
                         * 処理を行っているのでここでループする必要が無く
                         * １件目処理後このループを抜けています。
                         */
                        break;
                    }

                    // CWK2-0040PT3 追加開始

                    getDataSakusei(conn, dbo);

                    MonitorDataDoubleReqCheckBO paramBo = new MonitorDataDoubleReqCheckBO();
                    paramBo.setDataSasbtCd(dbo.getDataSasbtCd());
                    paramBo.setDataSatblId(dbo.getDataSatblId());
                    paramBo.setDataSaFlg(dbo.getDataSaFlg());
                    context.put(MonitorDataDoubleReqCheckBO.PARAM_KEY, paramBo);

                    MonitorDataDoubleReqCheckBC chkbc = new MonitorDataDoubleReqCheckBC(context);
                    chkbc.action();
                    if (paramBo.isDouble()) {
                        // データ反映処理状態更新(8:正常終了)
                        MonitorDataCreateCommon.statusUpdateForDataRefrect(
                                        context, dbo, MonitorDataCreateCommon.STATUS_8);
                        continue;
                    }

                    // CWK2-0040PT3 追加終了

                    // 後続処理が必要かどうかを判定します。
                    if (!isExecuteFollowProcess(conn, context)) {
                        continue;
                    }

                    // 以下の処理はREのみ行います。
                    if (dataSasbtCd == DataSasbtCdConstants.RE_EN) {
                        // 業務規制電文生成を実施します。
                        regulationMsgMakingCtrlBC = new RegulationMsgMakingCtrlBC(context);
                        regulationMsgMakingCtrlBC.action();

                        conn.commit();

                        if (MHH.isDebug()) {
                            MHH.debug("＜＜業務規制電文生成処理実施＞＞");
                        }
                    }

                    // データ反映処理同期制御処理を実施します。
                    dataReflectSynchroCtrlBC = new DataReflectSynchroCtrlBC(context);
                    dataReflectSynchroCtrlBC.action();

                    if (MHH.isDebug()) {
                        MHH.debug("＜＜データ反映処理同期制御処理実施＞＞");
                    }

                    // データ反映制御処理を行います。（以下の処理を内部で実施します）
                    // 警報再評価制御処理（マスタ更新前）
                    // データ反映処理
                    // 警報再評価制御処理（マスタ更新後）
                    // 初期ロード依頼処理
                    // 初期情報取得要求依頼処理
                    dataReflectCtrlBC = new DataReflectCtrlBC(context);
                    dataReflectCtrlBC.action();

                    if (MHH.isDebug()) {
                        MHH.debug("＜＜データ反映制御処理実施＞＞");
                    }

                    // CWK2-0043S後 追加開始

                    // SNMP/SIRU 接続更新処理
                    SnmpSiruConnectUpdBC snmpSiruConnectUpdBC = new SnmpSiruConnectUpdBC(context);
                    snmpSiruConnectUpdBC.action();

                    // CWK2-0043S後 追加終了

                    try {
                        // データ反映処理状態更新(8:正常終了)
                        MonitorDataCreateCommon.statusUpdateForDataRefrect(
                                context, dbo, MonitorDataCreateCommon.STATUS_8);
                        // 業務規制状態解除処理
                        new RegulationStateCrearUpdateBC(context).action();
                    } catch (SQLException e) {
                        throw new BusinessComponentException(e.getMessage(), e);
                    }

                    // CWIII-0690 SI追加開始
                    WhereClause where = new WhereClause();
                    where.clear();
                    HintClause hint = new HintClause();
                    hint.setComment(HINT_DEL);
                    SimpleSQLExecuter.delete(conn,
                            wkSchemaNm + ".TEMP_E_TS_KOAREA_TERM_LIST", where, hint);
                    SimpleSQLExecuter.delete(conn,
                            wkSchemaNm + ".TEMP_E_TS_KAAREA_TERM_LIST", where, hint);
                    SimpleSQLExecuter.delete(conn,
                            wkSchemaNm + ".TEMP_E_OK_KOAREA_TERM_LIST", where, hint);
                    // CWIII-0690 SI追加終了

                    if (MHH.isDebug()) {
                        MHH.debug("＜＜要求管理更新処理実施--" + MonitorDataCreateCommon.STATUS_8);
                    }

                    conn.commit();

                    // CWK2-0102PT2 追加開始
                    // 初期ロード電文再編集処理
                    initLoadTermEditBC = new InitLoadTermEditBC(context);
                    initLoadTermEditBC.action();
                    // CWK2-0102PT2 追加終了

                    // 初期ロード依頼電文送信
                    msgSendStartPublishingBC = new MsgSendStartPublishingBC(context);
                    msgSendStartPublishingBC.action();

                    if (MHH.isDebug()) {
                        MHH.debug("＜＜初期ロード依頼電文送信実施＞＞");
                    }

                    // 初期情報取得要求依頼電文送信
                    msgSendStartMediationBC = new MsgSendStartMediationBC(context);
                    msgSendStartMediationBC.action();

                    if (MHH.isDebug()) {
                        MHH.debug("＜＜初期情報取得要求依頼電文送信実施＞＞");
                    }

                    // CWK2-0045S後 追加開始
                    writeXferPosInfo(conn, paramBo.getDataSatblId(), PG_NAME, reqBo.getUserId());
                    // CWK2-0045S後 追加終了

                } catch (EscapeBusinessComponentException e) {
                    // 以下の処理は初期ロード依頼以外のみ行います。
                    if (dataSasbtCd != DataSasbtCdConstants.NTRL_EN) {
                        if (conn != null) {
                            try {
                                conn.rollback();

                                try {
                                    // 初期情報取得要求依頼処理を実施します。
                                    initInfoGetReqRequestBC = new InitInfoGetReqRequestBC(context);
                                    initInfoGetReqRequestBC.action();
                                } catch (BusinessComponentException es) {
                                    // ログ出力
                                    writeErrorLogMsg(context, es);

                                    // ROLLBACKして、処理を続行します。
                                    conn.rollback();
                                }

                                try {
                                    // データ反映処理状態更新(9:異常終了)
                                    MonitorDataCreateCommon.statusUpdateForDataRefrect(
                                            context, dbo, MonitorDataCreateCommon.STATUS_9);
                                    // 業務規制状態解除処理
                                    new RegulationStateCrearUpdateBC(context).action();

                                    if (MHH.isDebug()) {
                                        MHH.debug("＜＜要求管理更新処理実施--" + MonitorDataCreateCommon.STATUS_9);
                                    }

                                } catch (BusinessComponentException es) {
                                    // ログ出力
                                    writeErrorLogMsg(context, es);

                                    // ROLLBACKして、処理を続行します。
                                    conn.rollback();
                                }

                            } catch (SQLException es) {
                                throw es;
                            }
                        }
                    } else {
                        if (conn != null) {
                            conn.rollback();
                        }
                        /*
                         * 初期ロード依頼（通常監視依頼）の場合
                         * NormalMonitoringAcceptBC で
                         * 繰り返し項目のデータ作成対象ID全件に対して
                         * 処理を行っているのでここでループする必要が無く
                         * １件目処理後このループを抜けています。
                         */
                        break;
                    }
                } catch (Exception e) {
                    if (e instanceof BusinessComponentException) {
                        // エラーログ出力
                        writeErrorLogMsg(context, e);
                    } else {
                        // Fatalログ
                        writeFatalLog(context, e);
                    }
                    // 以下の処理は通常監視依頼以外のみ行います。
                    if (dataSasbtCd != DataSasbtCdConstants.NTRL_EN) {

                        if (conn != null) {
                            try {

                                conn.rollback();

                                try {
                                    // 初期情報取得要求依頼処理を実施します。
                                    initInfoGetReqRequestBC = new InitInfoGetReqRequestBC(context);
                                    initInfoGetReqRequestBC.action();
                                } catch (BusinessComponentException es) {
                                    // ログ出力
                                    writeErrorLogMsg(context, es);

                                    // ROLLBACKして、処理を続行します。
                                    conn.rollback();
                                }

                                try {
                                    // データ反映処理状態更新(9:異常終了)
                                    dbo.setErrorNaiyo(e.getCause().toString());
                                    MonitorDataCreateCommon.statusUpdateForDataRefrect(
                                            context, dbo, MonitorDataCreateCommon.STATUS_9);
                                    // 業務規制状態解除処理
                                    new RegulationStateCrearUpdateBC(context).action();

                                    if (MHH.isDebug()) {
                                        MHH.debug("＜＜要求管理更新処理実施--" + MonitorDataCreateCommon.STATUS_9);
                                    }

                                } catch (SQLException es) {
                                    // ログ出力
                                    writeErrorLogMsg(context, es);

                                    // ROLLBACKして、処理を続行します。
                                    conn.rollback();
                                }

                            } catch (SQLException es) {
                                throw es;
                            }
                        }
                    } else {

                        if (conn != null) {
                            conn.rollback();
                        }
                        /*
                         * 初期ロード依頼（通常監視依頼）の場合
                         * NormalMonitoringAcceptBC で
                         * 繰り返し項目のデータ作成対象ID全件に対して
                         * 処理を行っているのでここでループする必要が無く
                         * １件目処理後このループを抜けています。
                         */
                        break;
                    }
                } finally {
                    if (conn != null) {
                        // 差分データ、WKデータを削除します。
                        dataEsWkDeleteBC = new DataEsWkDeleteBC(context);
                        dataEsWkDeleteBC.action();

                        conn.commit();
                    }

                    // 業務トランザクションカウント
                    this.tranCount++;
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
            }

        } catch (SQLException e) {
            // ログ出力
            writeErrorLogMsg(context, e);

            // 全処理を中断してリトライ判断を基盤にゆだねます。
            throw new BusinessComponentException(e.getMessage(), e);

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
                    // DBLINKのセッションをクローズします
                    closeDblinkCursor(context);

                    conn.close();

                } catch (SQLException e) {
                    writeErrorLogMsg(context, e);
                    throw new BusinessComponentException(e.getMessage(), e);
                }
            }
            // 終了ログを出力します。
            writeInfoLog(INFO_FINISH, context);
        }
    }

    //  CWK2-0040PT3 追加開始
    /**
     * <p>[概 要] データ作成要求管理En を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo DataSakuseiBO オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void getDataSakusei(DBConnection conn, DataSakuseiBO bo) throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.column("A_DATA_SA_FLG");
        //v2_2-28追加行
        select.column("A_DATA_SA_DT");
        where.longColumn("A_DATA_SAKUSEI_ID").equal(bo.getDataSakuseiId());

        Collection ret = SimpleSQLExecuter.select(conn, "E_DATA_SAKUSEI", select, where, order, hint);
        if (ret.size() > 0) {
            HashMap hash = (HashMap) ret.iterator().next();
            bo.setDataSaFlg(SimpleSQLExecuterUtil.getIntNull(hash.get("A_DATA_SA_FLG")));
            //v2_2-28追加行
            bo.setDataSaDt((Timestamp)hash.get("A_DATA_SA_DT"));
            //v2_2-28追加開始
            if (MHH.isDebug()) {
                MHH.debug("getDataSakusei結果=[" + bo.toString() + "]");
            }
            //v2_2-28追加終了
        }
    }
    // CWK2-0040PT3 追加終了

    /**
     * <p>[概 要] データ作成BOを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo データ作成要求電文
     * @param index インデックス
     * @return データ作成BO
     */
    private DataSakuseiBO getDataSakuseiBO(DataReflectRequestBO reqBo, int index) {
        DataSakuseiBO dataSakuseiBO = new DataSakuseiBO();
        DataReflectRequestGroup dataReflectRequestGroup = null;

        // ユーザーID
        dataSakuseiBO.setUserId(reqBo.getUserId());
        // 東西識別CD
        dataSakuseiBO.setOpcSbtCd(reqBo.getOpcSbtCd().getValue());

        dataReflectRequestGroup =
            (DataReflectRequestGroup)reqBo.getGroupList().get(index);
        // 監視依頼ＩＤ
        dataSakuseiBO.setKansiIraiId(
                reqBo.getKansiIraiId().getValue());
        // データ作成要求管理ID
        dataSakuseiBO.setDataSakuseiId(
                dataReflectRequestGroup.getDataSakuseiId().getValue());
        // データ作成要求ID
        dataSakuseiBO.setDataSaId(
                dataReflectRequestGroup.getDataSaId().getValue());
        // データ作成識別CD
        dataSakuseiBO.setDataSasbtCd(
                dataReflectRequestGroup.getDataSasbtCd().getValue());
        // データ作成対象ID
        dataSakuseiBO.setDataSatblId(
                dataReflectRequestGroup.getDataSatblId().getValue());
        // 監視依頼日時
        dataSakuseiBO.setKansiIraiDt(
                new Timestamp(dataReflectRequestGroup.getKansiIraiDt().getValue()));

        return dataSakuseiBO;
    }

    /**
     * <p>[概 要] 不正電文チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDbo        データ作成要求電文
     * @param dataSasbtCd   データ作成識別ＣＤ
     * @return チェック結果 true or false
     */
    private boolean isValidDataSakuseiBO(DataSakuseiBO newDbo, int dataSasbtCd) {
        if (dataSasbtCd == DataSasbtCdConstants.NTRL_EN) {
            // データ作成識別ＣＤが初期ロード依頼の場合
            if (new DataSasbtCd(newDbo.getDataSasbtCd()).isNull()
             || (new DataSatblId(newDbo.getDataSatblId()).isNull()
             || "".equals(newDbo.getDataSatblId()))) {
                return false;
            }

        } else {
            // データ作成識別ＣＤが初期ロード依頼以外の場合
            if (new KansiIraiId(newDbo.getKansiIraiId()).isNull()
             || (new DataSakuseiId(newDbo.getDataSakuseiId()).isNull()
             || (new DataSasbtCd(newDbo.getDataSasbtCd()).isNull()
             || (new DataSatblId(newDbo.getDataSatblId()).isNull()
             || "".equals(newDbo.getDataSatblId()))))) {
                return false;
            }
        }

        return true;
    }

    /**
     * <p>[概 要] データ作成要求管理テーブルを検索し、
     *            後続処理が必要かどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データ反映処理状態 = 異常終了 AND データ作成識別CD = RE AND 業務規制中 の場合、
     *            初期情報取得要求依頼処理を行います。</p>
     * @param conn コネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @return 判定結果(true: 要／false: 不要)
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    private boolean isExecuteFollowProcess(DBConnection conn, BusinessComponentContext context)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
        /*
         * -- SQLイメージ
         * SELECT A_DATA_SA_FLG   -- データ作成フラグ num(1)
         *        A_DATA_SA_STS,    -- データ反映処理状態 num(1)
         *        A_GYO_KISEI_STS   -- 業務規制状態 num(1)
         *   FROM E_DATA_SAKUSEI    -- データ作成要求管理テーブル
         *  WHERE A_DATA_SAKUSEI_ID = ? -- データ作成要求管理ID num(16)
         */
        SelectClause select = new SelectClause();
        select.column("A_DATA_SA_FLG");   // データ作成フラグ num(1)
        select.column("A_DATA_SA_STS");   // データ反映処理状態 num(1)
        select.column("A_GYO_KISEI_STS"); // 業務規制状態 num(1)
        WhereClause where = new WhereClause();
        where.longColumn("A_DATA_SAKUSEI_ID").equal(dbo.getDataSakuseiId()); // データ作成要求管理ID num(16)
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        List result = (List)SimpleSQLExecuter.select(
                conn, "E_DATA_SAKUSEI", select, where, hint);

        // レコードなしの場合
        if (result == null || result.isEmpty()) {
            writeErrorLogMsg(NOT_FOUND_DATA, context, new String[]{
                    "E_DATA_SAKUSEI",
                    "A_DATA_SAKUSEI_ID = [" + dbo.getDataSakuseiId() + "]"});
            return false;
        }

        // 検索結果取得
        Map row = (Map)result.get(0);
        // データ作成フラグ
        Number dataSaFlg = (Number)row.get("A_DATA_SA_FLG");
        // データ反映処理状態
        Number dataSaSts = (Number)row.get("A_DATA_SA_STS");
        // 業務規制状態
        Number gyoKiseiSts = (Number)row.get("A_GYO_KISEI_STS");

        if (MHH.isDebug()) {
            MHH.debug("◆◆◆データ反映処理状態：" + dataSaSts.intValue());
        }

        // データ反映処理状態 = データ更新中 の場合
        // または、データ反映処理状態 = 監視依頼受付、且つ、データ作成フラグ = 2(削除)の場合
        if (dataSaSts.intValue() == DataSaStsConstants.DATA_UPD_DURING
                || (dataSaSts.intValue() == DataSaStsConstants.MONITOR_REQ_ACCEPT
                    && dataSaFlg.intValue() == DataSaFlgConstants.IF_DELETE)) {
            if (MHH.isDebug()) {
                MHH.debug("◆◆◆「データ反映処理状態 = データ更新中」 なので後続処理を行います。");
            }
            return true;
        }

        // データ反映処理状態 = 異常終了 AND データ作成識別CD = RE AND 業務規制中 の場合
        if (dataSaSts.intValue() == DataSaStsConstants.TRBL_END
                && dbo.getDataSasbtCd() == DataSasbtCdConstants.RE_EN
                && gyoKiseiSts != null && gyoKiseiSts.intValue() == GyoKiseiStsConstants.FLAG_ON) {
            // 初期情報取得要求依頼処理を実施します。
            InitInfoGetReqRequestBC reqBC = new InitInfoGetReqRequestBC(context);
            reqBC.action();
            // 初期情報取得要求依頼電文送信
            MsgSendStartMediationBC sendBC = new MsgSendStartMediationBC(context);
            sendBC.action();
        }

        // データ反映処理状態 != データ更新中 の場合
        if (MHH.isDebug()) {
            MHH.debug("◆◆◆「データ反映処理状態 != データ更新中」 なので後続処理を行いません。「データ反映処理状態 = " + dataSaSts.intValue() + "」");
        }
        return false;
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

    /**
     * <p>[概 要] 開始エラー対応処理です。</p>
     * <p>[詳 細] 開始エラー時、データ反映処理状態更新と差分、ワークデータ削除を実施します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    private void statErrorProcess(BusinessComponentContext context)
            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
// CWK2-0148MA 追加開始
        DBConnection conn = null;
        try {
// CWK2-0148MA 追加終了
        // EISデータ反映要求電文を取得します。
        DataReflectRequestBO reqBo =
            (DataReflectRequestBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 電文内容をチェックします。
        if (reqBo.getGroupList() == null || reqBo.getGroupList().size() == 0) {
            throw new EscapeBusinessComponentException();
        }

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
// CWK2-0148MA 削除行
        //DBConnection conn = null;

        // DBコネクションを取得します。
        conn = dscProxy.getDBConnection(reqBo.getOpcSbtCd().getValue());
        if (conn == null) {
            throw new EscapeBusinessComponentException();
        }
        context.put(DB_CONNECTION_KEY, conn);
        AbstractSchemaBO schemaBo = SchemaManager.getInstance().getSchemaBO(reqBo.getOpcSbtCd().getValue());
        context.put(AbstractSchemaBO.PARAM_KEY, schemaBo);

        // 差分データ、WKデータ削除処理BC
        DataEsWkDeleteBC dataEsWkDeleteBC = null;

        for (int index = 0; index < reqBo.getGroupList().size(); index++) {
            // データ作成BOを生成します。
            dbo = getDataSakuseiBO(reqBo, index);
            context.put(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY, dbo);

            // データ作成識別CDです。
            int dataSasbtCd =
                ((DataReflectRequestGroup)reqBo.getGroupList().get(index)).getDataSasbtCd().getValue();

            // 通常監視依頼処理の場合、以降の処理は行いません。
            if (dataSasbtCd == DataSasbtCdConstants.NTRL_EN) {
                continue;
            }

            // 電文内容をチェックします。
            if (dbo == null || !this.isValidDataSakuseiBO(dbo, dataSasbtCd)) {
                throw new EscapeBusinessComponentException();
            }

            // データ反映処理状態更新(9:異常終了)
            dbo.setErrorNaiyo(MessageHandlerUtil.getMessage(START_LOG_ERROR));
            MonitorDataCreateCommon.statusUpdateForDataRefrect(
                    context, dbo, MonitorDataCreateCommon.STATUS_9);
            // 業務規制状態解除処理
            new RegulationStateCrearUpdateBC(context).action();

            if (conn != null) {
                // 差分データ、WKデータを削除します。
                dataEsWkDeleteBC = new DataEsWkDeleteBC(context);
                dataEsWkDeleteBC.action();

                conn.commit();
            }

        }
// CWK2-0148MA 追加開始
    } finally {
        if (conn != null) {
            conn.close();
        }
    }
// CWK2-0148MA 追加終了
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
//    private void writeInfoDataSaEvent(DBConnection conn, BusinessComponentContext context)
//            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
      private void writeDebugDataSaEvent(DBConnection conn, BusinessComponentContext context)
              throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
// CWK2-0048MA 修正終了
        // EISデータ反映要求電文を取得します。
        DataReflectRequestBO reqBo =
            (DataReflectRequestBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (conn == null) {
            throw new EscapeBusinessComponentException();
        }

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
        DataReflectRequestGroupList gList = ((DataReflectRequestBO)reqBo).getGroupList();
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
                conn, "E_DATA_SA_EVENT", select, where, order, hint);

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

    // CWK2-0045S後 追加開始
      /**
       * <p>[概 要] 情報転送装置状態管理を検索して、結果をログ出力します。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param conn コネクション
       * @param xferId 情報転送装置ID
       * @param pgname プログラム名
       * @param userId ユーザーID
       * @throws SQLException データベースアクセスエラーが発生した場合
       */
      private void writeXferPosInfo(DBConnection conn, String xferId, String pgname, String userId)
          throws SQLException {
          String sXferId = xferId;
          String sMureTusinCd = "-";
          String sReTusinCd = "-";
          String sRecTimeStamp = "-";
          String sRecUpdateId = "-";

          StringBuffer buffer = null;
          jp.co.ntt_f.ops.base.util.db.SelectClause select = null;
          jp.co.ntt_f.ops.base.util.db.WhereClause where = null;
          jp.co.ntt_f.ops.base.util.db.HintClause hint = null;
          try {
              select = new jp.co.ntt_f.ops.base.util.db.SelectClause();
              select.column("A_XFER_ID");
              select.column("A_MURE_TUSHIN_CD");
              select.column("A_RE_TUSHIN_CD");
              select.column("A_REC_TIMESTAMP");
              select.column("A_REC_UPDATE_ID");
              where = new jp.co.ntt_f.ops.base.util.db.WhereClause();
              where.stringColumn("A_XFER_ID").equal(xferId);

              hint = new jp.co.ntt_f.ops.base.util.db.HintClause();
              hint.setComment(DBUtil.createSelHintComment(pgname));
              java.util.Iterator result = jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter.select(
                      conn, "E_XFER_POS", select, where, hint).iterator();

              if (result.hasNext()) {
                  Map map = (Map)result.next();
                  sMureTusinCd = ((java.math.BigDecimal)map.get("A_MURE_TUSHIN_CD")).toString();
                  sReTusinCd = ((java.math.BigDecimal)map.get("A_RE_TUSHIN_CD")).toString();
                  sRecTimeStamp = ((java.util.Date)map.get("A_REC_TIMESTAMP")).toString();
                  sRecUpdateId = (String)map.get("A_REC_UPDATE_ID");
              }

              buffer = new StringBuffer();
              buffer.append("CWK2-0045S後 解析ログ：");
              buffer.append("情報転送装置ID：");
              buffer.append(sXferId);
              buffer.append(" | ");
              buffer.append("MURE通信状態判定CD: ");
              buffer.append(sMureTusinCd);
              buffer.append(" | ");
              buffer.append("RE通信状態判定CD: ");
              buffer.append(sReTusinCd);
              buffer.append(" | ");
              buffer.append("レコード更新日時: ");
              buffer.append(sRecTimeStamp);
              buffer.append(" | ");
              buffer.append("レコード更新者: ");
              buffer.append(sRecUpdateId);

              writeInfoLog("LA00037", userId, buffer.toString());

          } catch (SQLException e) {
              if (MHH.isDebug()) {
                  MHH.debug("■■■解析ログ出力時、DBエラー発生！！■■■");
                  MHH.debug("エラー内容 : " + e.toString());
              }

          } catch (Exception e) {
              if (MHH.isDebug()) {
                  MHH.debug("■■■解析ログ出力時、エラー発生！！■■■");
                  MHH.debug("エラー内容 : " + e.toString());
              }

          }

      }

    /**
     * <p>[概 要] インフォメーションログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param userId    ユーザーID
     * @param message   メッセージ内容
     */
    private void writeInfoLog(String messageId, String userId, String message) {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(userId);
        infoLogHelper.setMessageId(messageId);
        infoLogHelper.setMessageValues(new Object[] {message});
        infoLogHelper.writeLog();

    }
    // CWK2-0045S後 追加終了

    /**
     * <p>[概 要] インフォメーションログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeInfoLog(String messageId, BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage)context.get(
                DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);
        String userId = req == null ? null : req.getUserId();
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(userId);
        infoLogHelper.setMessageId(messageId);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        writeFatalLog(context, null);
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e エラーログの出力原因となった例外
     */
    private void writeFatalLog(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param context 共有オブジェクト格納オブジェクト
     */
    private static void writeErrorLogMsg(String messageId, BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        if (req != null) {
            logHelper.setUserId(req.getUserId());
        }
        logHelper.setMessageId(messageId);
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
                            context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);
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
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e エラーログの出力原因となった例外
     */
    private static void writeErrorLogMsg(BusinessComponentContext context, Exception e) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(e.getMessage());
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: DataReflectBT.java,v $
 * Revision 1.3  2017/06/26 09:52:21  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */

