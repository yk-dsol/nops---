package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
// CWK2-0107MA 追加行
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation.DataReflectUdpEventGetBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報履歴（復旧）の追加処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/22 CWK2-0107MA 対応。
 *            2006/08/31 CWK2-0114MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2006/08/22 津崎 真一 CWK2-0107MA 故障対応
 * @author 2006/08/31 広瀬 直之 CWK2-0114MA
 */

public class KeihorInsertBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorInsertBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(KeihorInsertBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴（復旧）追加処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "KeihorInsertBC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KeihorInsertBC(BusinessComponentContext context) {
        super(context);

    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネント実行時例外
     * @throws EscapeBusinessComponentException コンポーネント実行時例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // BOの取得
        KeihorBO keihorBo = (KeihorBO)context.get(KeihorBO.PARAM_KEY);
        int cd = keihorBo.getKeihoSistCd();

        DataReflectUdpEventGetBO req = (DataReflectUdpEventGetBO) context.get(DataReflectUdpEventGetBO.PARAM_KEY);
        String userId = req.getUserId();

        try {

            // 警報履歴・警報種別CD＝通信異常の場合
            if (keihorBo.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {

                // 発生中警報・警報ID
                long keihoId = keihorBo.getKeihoKeihoId();
                // 警報履歴(復旧)・警報ID
                long fukkyuKeihoId = keihorBo.getFukkyuKeihoId();

                List list = selectTuShinMng(conn, keihoId);

                for (int i = 0; i < list.size(); i++) {

                    Object[] obj = (Object[])list.get(i);

                    // 発生・復旧フラグ
                    int heHuFlg = Integer.parseInt(obj[0].toString());
                    // 警報履歴発生警報ID
                    long keihorGenId = NullValueConstants.LONG_NULL;
                    if (obj[1] != null) {
                        keihorGenId = Long.parseLong(obj[1].toString());
                    }
                    // 警報履歴復旧警報ID
                    long keihorRecvId = NullValueConstants.LONG_NULL;
                    if (obj[2] != null) {
                        keihorRecvId = Long.parseLong(obj[2].toString());
                    }

                    // 通信異常管理・発生復旧フラグ＝発生の場合
                    if (heHuFlg == HeHuFlgConstants.GENERATING) {

                        // 発生中警報・通信異常マスク中フラグ＝通常の場合
                        if (keihorBo.getKeihoTushincFlg() == TushinCFlgConstants.NORMAL) {

                            // 警報履歴（復旧）を追加
                            continue;

                        // 発生中警報・通信異常マスク中フラグ＝マスク中の場合
                        } else if (keihorBo.getKeihoTushincFlg() == TushinCFlgConstants.MASK) {

                            // 警報履歴（発生）を更新
                            updateKeihor1(conn, fukkyuKeihoId, keihorGenId);
                        }

                    // 通信異常管理・発生復旧フラグ＝復旧の場合
                    } else if (heHuFlg == HeHuFlgConstants.RESTORATION) {

                        // 警報履歴（復旧）を更新
                        updateKeihor2(conn, keihoId, keihorRecvId);

                        // 処理終了
                        return;
                    }
                }
            }

            // RE試験中フラグを編集
            // 発生中警報・情報転送装置ID＝NULLの場合
            if (keihorBo.getKeihoXferId() == null) {

                keihorBo.setEditResikenFlg(ReSikenFlgConstants.FLAG_OFF);

            // 発生中警報・情報転送装置ID≠NULLの場合
            } else {
                int count = selectKeiho1(conn, keihorBo.getKeihoXferId());

                if (count > 0) {
                    keihorBo.setEditResikenFlg(ReSikenFlgConstants.FLAG_ON);
                } else {
                    keihorBo.setEditResikenFlg(ReSikenFlgConstants.FLAG_OFF);
                }
            }

            // 装置試験中フラグを編集
            int count = selectKeiho2(conn, keihorBo.getSotiId());

            if (count > 0) {
                keihorBo.setEditSikenFlg(SikenFlgConstants.FLAG_ON);
            } else {
                keihorBo.setEditSikenFlg(SikenFlgConstants.FLAG_OFF);
            }

            // 警報履歴・警報識別詳細CD＝MURE/IMRE通信異常、基板異常の場合
            if (cd == KeihoSistCdConstants.MURE_COMM_ERROR
                    || cd == KeihoSistCdConstants.BASE_ERROR) {
                new KeihorInsertMureBaseDAO(userId).insert(conn, keihorBo);

            // 警報履歴・警報識別詳細CD＝RE通信異常、業務規制の場合
            } else if (cd == KeihoSistCdConstants.RE_COMM_ERROR
                    || cd == KeihoSistCdConstants.BIZ_RGLT) {
                new KeihorInsertReBizDAO(userId).insert(conn, keihorBo);

// CWK2-0107MA 修正開始
            //// 警報履歴・警報識別詳細CD＝S/L-U通信異常、M/L-U通信異常、FU通信異常の場合
            //} else if (cd == KeihoSistCdConstants.SLU_COMM_ERROR
            //        || cd == KeihoSistCdConstants.MLU_COMM_ERROR
            //        || cd == KeihoSistCdConstants.FU_COMM_ERROR) {
            // 警報履歴・警報識別詳細CD＝S/L-U通信異常、M/L-U通信異常、FU通信異常かつ
            // 警報履歴・地気端子種別CD＝RE・U異常ではない場合
            } else if ((cd == KeihoSistCdConstants.SLU_COMM_ERROR
                    || cd == KeihoSistCdConstants.MLU_COMM_ERROR
                    || cd == KeihoSistCdConstants.FU_COMM_ERROR)
                    && keihorBo.getTikitansisbtCd() != TikiTansiSbtCdConstants.REU_ERROR) {
// CWK2-0107MA 修正終了
                new KeihorInsertSMFCommDAO(userId).insert(conn, keihorBo);

            } else {
                // 警報履歴・M系・簡易RE識別フラグ＝M系の場合
                if (keihorBo.getMbFlg() == MbFlgConstants.M) {
                    new KeihorInsertMKeiDAO(userId).insert(conn, keihorBo);

                // 警報履歴・M系・簡易RE識別フラグ＝B系の場合
                } else if (keihorBo.getMbFlg() == MbFlgConstants.BKUPRE) {
                    new KeihorInsertBKeiDAO(userId).insert(conn, keihorBo);

                }
                // それ以外の場合は考慮しない
            }

            // CWK2-0114MA 追加開始
            // 対応基本．復旧日時 更新
            new TaiouHukuDtUpdateDAO(userId).update(conn, keihorBo, true);
            // CWK2-0114MA 追加終了

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);

        } finally {
            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        }
    }

    /**
     * <p>[概 要] 異常通信管理を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection
     * @param keihoId 警報ID
     * @return 検索結果リスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List selectTuShinMng(DBConnection conn, long keihoId) throws SQLException {

        List resList = new ArrayList();

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        SelectClause select = new SelectClause();
        // 発生・復旧フラグ
        select.column("A_HE_HU_FLG");
        // 警報履歴発生警報ID
        select.column("A_KEIHOR_GEN_ID");
        // 警報履歴復旧警報ID
        select.column("A_KEIHOR_RECV_ID");

        WhereClause where = new WhereClause();
        // 警報ID
        where.longColumn("A_KEIHO_ID").equal(keihoId);

        List list = (List)SimpleSQLExecuter.select(conn, "E_TUSHIN_MNG", select, where, hint);

        if (!list.isEmpty()) {

            for (int i = 0; i < list.size(); i++) {

                Object[] obj = new Object[12];

                int j = 0;
                // 発生・復旧フラグ
                obj[j++] = ((HashMap)list.get(i)).get("A_HE_HU_FLG");
                // 警報履歴発生警報ID
                obj[j++] = ((HashMap)list.get(i)).get("A_KEIHOR_GEN_ID");
                // 警報履歴復旧警報ID
                obj[j++] = ((HashMap)list.get(i)).get("A_KEIHOR_RECV_ID");

                resList.add(obj);
            }
        }

        return resList;
    }

    /**
     * <p>[概 要] 警報履歴（発生）を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection
     * @param keihoId 警報ID
     * @param recvId 復旧警報ID
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int updateKeihor1(DBConnection conn, long keihoId, long recvId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createDelHintComment(PG_NAME));

        UpdateClause update = new UpdateClause();
        // 復旧警報ＩＤ
        update.longColumn("A_RECV_ID").setValue(keihoId);
        // レコード更新日時
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者
        update.stringColumn("A_REC_UPDATE_ID").setValue(FunctionConstants.DATA_REFLECT_ID);

        WhereClause where = new WhereClause();
        // 警報ID
        where.longColumn("A_KEIHO_ID").equal(recvId);

        int count = SimpleSQLExecuter.update(conn, "E_KEIHOR", update, where, hint, true);

        return count;
    }

    /**
     * <p>[概 要] 警報履歴（復旧）を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection
     * @param keihoId 警報ID
     * @param genId 発生警報ID
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int updateKeihor2(DBConnection conn, long keihoId, long genId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createDelHintComment(PG_NAME));

        UpdateClause update = new UpdateClause();
        // 通信異常マスク中フラグ
        update.intColumn("A_TUSHINC_FLG").setValue(TushinCFlgConstants.NORMAL);
        // 確認決定日時
        update.timestampColumn("A_YOKUKAI_MDT").setSysdate();
        // 発生警報ID
        update.longColumn("A_GEN_ID").setValue(keihoId);
        // レコード更新日時
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者
        update.stringColumn("A_REC_UPDATE_ID").setValue(FunctionConstants.DATA_REFLECT_ID);

        WhereClause where = new WhereClause();
        // 警報ID
        where.longColumn("A_KEIHO_ID").equal(genId);

        int count = SimpleSQLExecuter.update(conn, "E_KEIHOR", update, where, hint, true);

        return count;
    }

    /**
     * <p>[概 要] 発生中警報を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection
     * @param xferId 情報転送装置ID
     * @return 検索件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int selectKeiho1(DBConnection conn, String xferId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        // 監視装置ID
        where.stringColumn("A_SOTI_ID").equal(xferId);
        // 警報種別CD
        where.intColumn("A_KEIHOUSBT_CD").equal(KeihouSbtCdConstants.RE_TESTING);

        int count = SimpleSQLExecuter.selectCount(conn, "E_KEIHO", where, hint);

        return count;
    }

    /**
     * <p>[概 要] 発生中警報を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection
     * @param xferId 情報転送装置ID
     * @return 検索件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int selectKeiho2(DBConnection conn, String xferId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        // 監視装置ID
        where.stringColumn("A_SOTI_ID").equal(xferId);
        // 警報種別CD
        where.intColumn("A_KEIHOUSBT_CD").equal(KeihouSbtCdConstants.DT);

        int count = SimpleSQLExecuter.selectCount(conn, "E_KEIHO", where, hint);

        return count;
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
 * $Log: KeihorInsertBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
