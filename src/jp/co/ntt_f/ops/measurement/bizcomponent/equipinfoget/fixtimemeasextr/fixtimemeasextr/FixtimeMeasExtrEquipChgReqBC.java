package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.StatusFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokyuPosFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqChgEquipChg;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ResChgEquipChg;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時計測採取設備変更要求処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/05 CWK2-0010 SP 対応。<br>
 *            2006/08/16 CWK2-0012 FC2 対応。<br>
 *            2017/05/18 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 藤本 薫
 * @author 2006/04/05 野崎 啓史 CWK2-0010 SP 機能改善
 * @author 2006/08/16 野崎 啓史 CWK2-0012 FC2 故障対応
 * @author 2017/05/18 李 恵真 III-V1-5-1 変更
 */
public final class FixtimeMeasExtrEquipChgReqBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrEquipChgReqBC.java,v 1.2 2017/05/18 08:15:08 h-lee Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = FixtimeMeasExtrConstants.FUNCTION_NAME_EQUIP_CHG;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
             = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrEquipChgReqBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrEquipChgReqBC";

    /**
     * 定時計測スケジュールIDが存在しない時のメッセージIDです。
     */
    private static final String MSG_NO_SCDUL_ID = "LC04003";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrEquipChgReqBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrEquipChgReqBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定時計測採取設備変更要求処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // 定時計測採取設備変更要求を取得
            ReqChgEquipChg reqMsg = (ReqChgEquipChg)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

            // 定時計測採取設備変更応答を取得
            ResChgEquipChg resMsg = (ResChgEquipChg)context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // III-V1-5-1 変更開始
            //// 激甚状態チェック
            //if (FixtimeMeasExtrUtil.isChangeGekijin(conn, Integer.parseInt(reqMsg.getOpcSbtCd()))) {
            //// 激甚切替／切戻中の場合
            if(!OperatingSiteStateManager.isOperatingSite(conn)) {
                // 自サーバが運用中サイトサーバではない場合
            // III-V1-5-1 変更終了    
                FixtimeMeasExtrLogUtil.writeErrorGekijin(FUNCTION_NAME, reqMsg.getUserId());
                resMsg.editAsFatalErrorMessage();
                throw new EscapeBusinessComponentException();
            }

            // 定時計測スケジュールID取得
            long teijiScheId = Long.parseLong(reqMsg.getTeijiScheId());

            // 定時計測スケジュール情報
            FixtimeMeasScdulBO scdulBO = new FixtimeMeasScdulBO();
            // 定時計測スケジュールID設定
            scdulBO.setTeijiScheId(teijiScheId);
            // ユーザID設定
            scdulBO.setUserId(reqMsg.getUserId());

            // 定時計測スケジュール情報取得
            if (!getFixtimeMeasScdulInfo(conn, scdulBO)) {
                // エラー「定時計測スケジュールIDが不正」
                // CWK2-0012FC2 修正開始
                //FixtimeMeasExtrLogUtil.writeErrorLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_NO_SCDUL_ID);
                FixtimeMeasExtrLogUtil.writeInfoLog(FUNCTION_NAME, reqMsg.getUserId(), MSG_NO_SCDUL_ID);
                // CWK2-0012FC2 修正終了
                // 定時計測採取設備変更応答のステータスを設定
                resMsg.setStat(ResChgEquipChg.STAT_ILLEGAL_SCHE_ID);
                throw new EscapeBusinessComponentException();
            }

            List addSotiIdList = new ArrayList();   // 追加対象の監視装置IDのリスト

            // 要求設備数ごとに処理
            for (int i = 0, max = Integer.parseInt(reqMsg.getReqEquipNum()); i < max; i++) {

                // 要求状態フラグ
                int yokyuPosFlg = Integer.parseInt(reqMsg.getYokyuPosFlg()[i]);
                if (MHH.isDebug()) {
                    MHH.debug("要求状態フラグ：" + yokyuPosFlg);
                }

                // 監視装置ID
                String sotiId = reqMsg.getSotiId()[i];

                if (yokyuPosFlg == YokyuPosFlgConstants.ADD) {
                    // 「追加」の場合
                    addSotiIdList.add(sotiId);

                    // 既存設備存在チェック
                    if (!isExistReqEquip(conn, teijiScheId, sotiId)) {
                        // 未登録の場合
                        // 定時計測スケジュール詳細登録
                        insertFixtimeMeasScdulDetail(conn, reqMsg, sotiId);
                    } else {
                        // 登録済の場合
                        // 定時計測スケジュール詳細更新
                        updateFixtimeMeasScdulDetail(conn, reqMsg, sotiId, YokyuPosFlgConstants.ADD);
                    }
                } else if (yokyuPosFlg == YokyuPosFlgConstants.DELETE) {
                    // 「削除」の場合
                    // 定時計測スケジュール詳細更新
                    updateFixtimeMeasScdulDetail(conn, reqMsg, sotiId, YokyuPosFlgConstants.DELETE);
                }

                // 定時計測スケジュール更新
                updateFixtimeMeasScdul(conn, reqMsg);

            }

            // 状態フラグ判定
            if (scdulBO.getStatus() == StatusFlgConstants.MID && !addSotiIdList.isEmpty()) {
                // 「記録中」で追加対象の監視装置が存在する場合

                // 上位情報転送装置が定時計測中であるかどうかをチェック
                if (!isFixtimeMeasuring(conn, reqMsg, addSotiIdList)) {
                    // 定時計測中でない場合
                    // 定時計測スケジュール変更依頼
                    FixtimeMeasScdulChgReqBO reqBO = new FixtimeMeasScdulChgReqBO(reqMsg);
                    reqBO.setTeijiScheId(teijiScheId);
                    reqBO.setScheStrtMdt(scdulBO.getScheStrtMdt());
                    reqBO.setScheEndMdt(scdulBO.getScheEndMdt());
                    reqBO.setChgDiv(FixtimeMeasScdulChgReqBO.CHGDIV_INTERVAL);  // 「設備追加」
                    reqBO.setStatus(scdulBO.getStatus());
                    reqBO.setScheExe(scdulBO.getScheExe());
                    if (MHH.isDebug()) {
                        MHH.debug("定時計測スケジュール変更依頼：" + reqBO);
                    }
                    context.put(AbstractFixtimeMeasExtrTimerReqBO.PARAM_KEY, reqBO);

                    // CWK2-0010 SP 修正開始
                    // 定時計測採取タイマ依頼処理
                    // IBusinessComponent bc = new FixtimeMeasExtrTimerReqBC(context);
                    // bc.action();
                    try {
                        IBusinessComponent bc = new FixtimeMeasExtrTimerReqBC(context);
                        bc.action();
                    } catch (EscapeBusinessComponentException e) {
                        resMsg.setStat(ResChgEquipChg.STAT_NORMAL);
                        throw e;
                    }
                    // CWK2-0010 SP 修正終了
                }

            }

            // 応答電文編集
            resMsg.setStat(ResChgEquipChg.STAT_NORMAL);   // 「正常」

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 既存設備存在チェックを行います。</p>
     * <p>[詳 細] 定時計測スケジュール詳細テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param teijiScheId 定時計測スケジュールID
     * @param sotiId 監視装置ID
     * @return 定時計測スケジュールIDが存在する場合はtrue、しない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isExistReqEquip(DBConnection conn, long teijiScheId, String sotiId) throws SQLException {

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);
        where.stringColumn("A_SOTI_ID").equal(sotiId);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        int count = SimpleSQLExecuter.selectCount(conn, "E_TEIIJ_TIME_LINE_S", where, hint);

        return (count > 0);

    }

    /**
     * <p>[概 要] 定時計測スケジュール情報を取得します。</p>
     * <p>[詳 細] 定時計測スケジュールテーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param scdulBO 定時計測スケジュール情報
     * @return 定時計測スケジュール情報が存在する場合はtrue、しない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean getFixtimeMeasScdulInfo(DBConnection conn, FixtimeMeasScdulBO scdulBO) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_SCHE_STRT_MDT");    // スケジュール開始日時
        selClause.column("A_SCHE_END_MDT");     // スケジュール終了日時
        selClause.column("A_SCHE_EXE");         // スケジュール実行間隔
        selClause.column("A_STATUS");           // 状態フラグ

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(scdulBO.getTeijiScheId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                                               where, new OrderByClause(), hint).iterator();

        if (!it.hasNext()) {
            // データが存在しない場合
            return false;
        }

        HashMap record = (HashMap)it.next();
        scdulBO.setScheStrtMdt((Timestamp)record.get("A_SCHE_STRT_MDT"));
        scdulBO.setScheEndMdt((Timestamp)record.get("A_SCHE_END_MDT"));
        scdulBO.setScheExe(((BigDecimal)record.get("A_SCHE_EXE")).intValue());
        scdulBO.setStatus(((BigDecimal)record.get("A_STATUS")).intValue());

        return true;

    }

    /**
     * <p>[概 要] 定時計測スケジュール詳細テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取設備変更要求
     * @param sotiId 監視装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertFixtimeMeasScdulDetail(DBConnection conn, ReqChgEquipChg reqMsg, String sotiId)
                                                                                   throws SQLException {

        InsertClause insClause = new InsertClause();

        // 定時計測スケジュール詳細IDをシーケンスから取得
        long teijiSchesyId = OracleSequenceGenerator.nextLongValue
                                                (conn, "A_TEIJI_SCHESY_ID_SEQ");

        insClause.longColumn("A_TEIJI_SCHESY_ID").setValue(teijiSchesyId);
        insClause.longColumn("A_TEIJI_SCHE_ID").setValue(Long.parseLong(reqMsg.getTeijiScheId()));
        insClause.stringColumn("A_SOTI_ID").setValue(sotiId);
        insClause.longColumn("A_KSOUCHI_RID").setValue(getKsouchiRid(conn, sotiId));
        insClause.intColumn("A_YOKYU_POS_FLG").setValue(YokyuPosFlgConstants.ADD);
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMsg.getUserId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PG_NAME));

        SimpleSQLExecuter.insert(conn, "E_TEIIJ_TIME_LINE_S", insClause, hint);

    }

    /**
     * <p>[概 要] 監視装置履歴IDを取得して返します。</p>
     * <p>[詳 細] 監視装置テーブルを検索します。結果がなかった場合はLONG型の
     *            論理的NULL値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @return 監視装置履歴ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long getKsouchiRid(DBConnection conn, String sotiId) throws SQLException {

        // 検索列
        SelectClause selClause = new SelectClause();
        selClause.column("A_KSOUCHI_RID");
        // 検索条件
        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // SQL発行
        Iterator it = SimpleSQLExecuter.select(conn, "E_SOTI", selClause,
                                               where, new OrderByClause(), hint).iterator();

        long ksouchiRid = NullValueConstants.LONG_NULL;
        if (it.hasNext()) {
            // 結果は一件のみ
            ksouchiRid = ((BigDecimal)((HashMap)it.next()).get("A_KSOUCHI_RID")).longValue();
        }

        return ksouchiRid;

    }

    /**
     * <p>[概 要] 定時計測スケジュール詳細テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取設備変更要求
     * @param sotiId 監視装置ID
     * @param yokyuPosFlg 要求状態フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasScdulDetail(DBConnection conn, ReqChgEquipChg reqMsg,
                                                String sotiId, int yokyuPosFlg) throws SQLException {

        UpdateClause updClause = new UpdateClause();

        updClause.intColumn("A_YOKYU_POS_FLG").setValue(yokyuPosFlg);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMsg.getUserId());

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(Long.parseLong(reqMsg.getTeijiScheId()));
        where.stringColumn("A_SOTI_ID").equal(sotiId);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        SimpleSQLExecuter.update(conn, "E_TEIIJ_TIME_LINE_S", updClause, where, hint, true);

    }

    /**
     * <p>[概 要] 上位情報転送装置が定時計測中かどうかを返します。</p>
     * <p>[詳 細] 追加対象の監視装置の上位情報転送装置で定時計測中でないものを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取設備変更要求
     * @param addSotiIdList 追加対象の監視装置IDのリスト
     * @return 上位情報転送装置が定時計測中の場合はtrue、そうでない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isFixtimeMeasuring(DBConnection conn, ReqChgEquipChg reqMsg, List addSotiIdList)
                                                                            throws SQLException {

        FixtimeMeasuringCheckBO condBO = new FixtimeMeasuringCheckBO();
        condBO.setTeijiScheId(Long.parseLong(reqMsg.getTeijiScheId()));
        condBO.setSotiId((String[])addSotiIdList.toArray(new String[addSotiIdList.size()]));
        condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

        FixtimeMeasuringCheckDAO checkDAO = new FixtimeMeasuringCheckDAO(reqMsg.getUserId());

        return (checkDAO.select(conn, condBO).isEmpty());

    }

    /**
     * <p>[概 要] 定時計測スケジュールテーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqMsg 定時計測採取設備変更要求パラメータ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasScdul(DBConnection conn, ReqChgEquipChg reqMsg) throws SQLException {

        UpdateClause updClause = new UpdateClause();
        // スケジュール設定日時に現在日時の設定を追加
        updClause.timestampColumn("A_SCHE_MDT").setSysdate();
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMsg.getUserId());

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(Long.parseLong(reqMsg.getTeijiScheId()));

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        SimpleSQLExecuter.update(conn, "E_TEIIJ_TIME_LINE", updClause, where, hint, true);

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
 * $Log: FixtimeMeasExtrEquipChgReqBC.java,v $
 * Revision 1.2  2017/05/18 08:15:08  h-lee
 * III-V1-5-1 変更 コーディング完了
 *
 */
