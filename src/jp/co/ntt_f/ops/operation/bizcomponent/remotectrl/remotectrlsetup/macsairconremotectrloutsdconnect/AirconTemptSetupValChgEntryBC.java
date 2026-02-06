package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 空調温度設定値変更登録処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class AirconTemptSetupValChgEntryBC extends
                AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValChgEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "空調温度設定値変更登録処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "D0107";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AirconTemptSetupValChgEntryBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AirconTemptSetupValChgEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupValChgEntryBC(BusinessComponentContext context) {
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
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(MacsAirconLogUtil.INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] MACS空調遠隔制御設定登録処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException MACS空調遠隔制御設定登録処理に失敗した場合
     * @throws EscapeBusinessComponentException MACS空調遠隔制御設定登録処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractMacsAirconRemoteCtrlBO req = (AbstractMacsAirconRemoteCtrlBO) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // MACS空調シリアル制御要求電文受信
            AirconTemptSetupValChgReqBO reqBo = (AirconTemptSetupValChgReqBO) req;
            // 要求管理テーブルから遠隔制御設定ID取得
            long enkseId = enkseIdGet(conn, reqBo);
            // 要求管理のデータが取得できなかった場合
            if (enkseId == NullValueConstants.LONG_NULL) {
                // メッセージID（LZ00108）のログ出力
                MacsAirconLogUtil.writeDBErrorLog(FUNCTION_NAME,
                                reqBo.getUserId(), "E_REQUEST",
                                "A_YOUKYUK_ID = " + reqBo.getYoukyukId()
                                                + ", A_YOUKYU_SBT = "
                                                + YoukyuSbtConstants.REMOTE_CONTROL);

                throw new EscapeBusinessComponentException();
            }
            for (int i = 0; i < reqBo.getZoneInfoNum() && i < reqBo.getGroup().length; i++) {
                // ゾーン情報繰り返し部を取得
                AirconTemptSetupValChgReqGroup zoneInfoGroup = reqBo.getGroup()[i];
                for (int j = 0; j < zoneInfoGroup.getUnitInfoNum() && j < zoneInfoGroup.getGroup().length; j++) {
                    // ユニット情報繰り返し部を取得
                    AirconTemptSetupValChgReqGroupGroup unitInfoGroup = zoneInfoGroup
                                    .getGroup()[j];
                    // MACS空調遠隔制御設定テーブルからMACS空調遠隔制御設定ID取得
                    long macsSeigyosId = macsCheck(conn, enkseId, zoneInfoGroup,
                                    unitInfoGroup);
                    // MACS空調遠隔制御設定のデータが取得できなかった場合
                    if (macsSeigyosId == NullValueConstants.LONG_NULL) {
                        // MACS空調遠隔制御設定の登録２を実行
                        macsEntry2(conn, reqBo, zoneInfoGroup, unitInfoGroup, enkseId);
                    }
                }
            }
            // 遠隔制御設定の更新
            remoteCtrlSetupUpd(conn, reqBo, enkseId);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 要求管理の遠隔制御設定IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo MACS空調シリアル制御要求電文
     * @return 遠隔制御設定ID取得結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long enkseIdGet(DBConnection conn, AirconTemptSetupValChgReqBO reqBo)
                    throws SQLException {
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_ENKSE_ID");

        // 検索条件
        where.longColumn("A_YOUKYUK_ID").equal(reqBo.getYoukyukId());
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where,
                        ordClause, hintClauseSel).iterator();
        HashMap data = null;
        long enkseId = NullValueConstants.LONG_NULL;
        if (it.hasNext()) {
            data = (HashMap) it.next();
            enkseId = SimpleSQLExecuterUtil.getLongNull(data.get("A_ENKSE_ID"));
        }
        return enkseId;
    }

    /**
     * <p>[概 要] MACS空等遠隔制御設定のMACS空調遠隔制御設定IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param enkseId 遠隔制御設定ID
     * @param zoneInfoGroup ゾーン情報グループ部
     * @param unitInfoGroup ユニット情報グループ部
     * @return MACS空調遠隔制御設定ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long macsCheck(DBConnection conn, long enkseId,
                    AirconTemptSetupValChgReqGroup zoneInfoGroup,
                    AirconTemptSetupValChgReqGroupGroup unitInfoGroup)
                    throws SQLException {
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_MACS_SEIGYOS_ID");
        // 検索条件
        where.longColumn("A_ENKSE_ID").equal(enkseId);
        where.stringColumn("A_ZONE_NO").equal(zoneInfoGroup.getZoneNo());
        where.stringColumn("A_UNIT_NO").equal(unitInfoGroup.getUnitNo());
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_MACS_REMCONTL_S", selClause,
                        where, ordClause, hintClauseSel).iterator();
        HashMap data = null;
        long macsSeigyosId = NullValueConstants.LONG_NULL;
        if (it.hasNext()) {
            data = (HashMap) it.next();
            macsSeigyosId = ((BigDecimal) data.get("A_MACS_SEIGYOS_ID")).longValue();
        }
        return macsSeigyosId;
    }

    /**
     * <p>[概 要] MACS空調遠隔制御設定の登録2を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo MACS空調シリアル制御要求電文
     * @param zoneInfoGroup ゾーン情報繰り返し部分
     * @param unitInfoGroup ユニット情報繰り返し部分
     * @param enkseId 遠隔制御設定ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void macsEntry2(DBConnection conn, AirconTemptSetupValChgReqBO reqBo,
                    AirconTemptSetupValChgReqGroup zoneInfoGroup,
                    AirconTemptSetupValChgReqGroupGroup unitInfoGroup, long enkseId)
                    throws SQLException {
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);
        final long autoNo = OracleSequenceGenerator.nextLongValue(conn,
                        "A_MACS_SEIGYOS_ID_SEQ");
        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(autoNo);
        insert.stringColumn("A_ZONE_NO").setValue(zoneInfoGroup.getZoneNo());
        insert.stringColumn("A_UNIT_NO").setValue(unitInfoGroup.getUnitNo());
        insert.stringColumn("A_SEIGYOKOMOKU").setValue(unitInfoGroup.getSeigyokomoku());
        insert.intColumn("A_SEIGYO_NO").setValue(unitInfoGroup.getSeigyoNo());
        insert.stringColumn("A_ONDO_SET").setValue(unitInfoGroup.getOndoSet());
        insert.longColumn("A_ENKSE_ID").setValue(enkseId);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
        SimpleSQLExecuter.insert(conn, "E_MACS_REMCONTL_S", insert, hint);
    }

    /**
     * <p>[概 要] 遠隔制御設定の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo MACS空調シリアル制御要求電文
     * @param enkseId 遠隔制御設定ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void remoteCtrlSetupUpd(DBConnection conn, AirconTemptSetupValChgReqBO reqBo,
                    long enkseId) throws SQLException {
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        updClause.intColumn("A_CONTL_KBN").setValue(reqBo.getContlKbn());
        updClause.timestampColumn("A_JIKKOU_DT").setSysdate();
        updClause.intColumn("A_DIV_SBT_FLG").setValue(Integer.parseInt(reqBo.getDivSbtFlag()));
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
        where.longColumn("A_ENKSE_ID").equal(enkseId);
        SimpleSQLExecuter.update(conn, "E_REMCONTL", updClause, where, hint, true);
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
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(MacsAirconLogUtil.INFO_END);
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
 * $Log: AirconTemptSetupValChgEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
