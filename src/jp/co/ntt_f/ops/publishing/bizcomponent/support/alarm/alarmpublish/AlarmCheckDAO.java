package jp.co.ntt_f.ops.publishing.bizcomponent.support.alarm.alarmpublish;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0149FC 削除
//import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;

/**
 * <p>[概 要] 端末管理情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/07/19 CWK2-0149FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武正 貴嗣 初版
 * @author 2006/07/19 内海 淳 CWK2-0149FC 対応
 */
public final class AlarmCheckDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム配信機能";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     public AlarmCheckDAO() {
         super(FUNCTION_NAME, null);
     }

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(AlarmCheckDAO.class);

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        // アラーム設定情報
        sb.append("SELECT ");
        //CWK2-0149FC 修正開始
        //sb.append(DBUtil.createSelHint(" ", this.getClass().getName()) + " ");
        sb.append(DBUtil.createSelHint("", "AlarmCheckDAO") + " ");
        //CWK2-0149FC 修正終了
        sb.append("A.A_ALMS_ID A_ALMS_ID, ");
        sb.append("A.A_TAIOU_ID A_TAIOU_ID, ");
        sb.append("A.A_ALM_SBT A_ALM_SBT, ");
        sb.append("A.A_ALM_NM A_ALM_NM, ");
        sb.append("A.A_ALM_KIDO_FLG A_ALM_KIDO_FLG, ");
        sb.append("A.A_KEIHOU_CD A_KEIHOU_CD, ");
        sb.append("A.A_KEIHOUSBT_CD A_KEIHOUSBT_CD, ");
        sb.append("A.A_KEIHO_SIBT_CD A_KEIHO_SIBT_CD, ");
        sb.append("A.A_KEIHO_SIST_CD A_KEIHO_SIST_CD, ");
        sb.append("A.A_SINCYOKU_S_CD A_SINCYOKU_S_CD, ");
        sb.append("A.A_ST_ED_S_FLG A_ST_ED_S_FLG, ");
        sb.append("A.A_SINCYOKU_E_CD A_SINCYOKU_E_CD, ");
        sb.append("A.A_ST_ED_E_FLG A_ST_ED_E_FLG, ");
        sb.append("A.A_KANNI_KIDO_MDT A_KANNI_KIDO_MDT, ");
        sb.append("A.A_TUCHI_INTVAL A_TUCHI_INTVAL, ");
        sb.append("A.A_TUCHI_MTM A_TUCHI_MTM, ");
        sb.append("A.A_ORIKAE_FLG A_ORIKAE_FLG, ");
        sb.append("A.A_TERM_TUCHI A_TERM_TUCHI, ");
        sb.append("A.A_TERM_ID A_TERM_ID, ");
        sb.append("A.A_TUCHI_NM A_TUCHI_NM, ");
        sb.append("A.A_TASK_ID A_TASK_ID, ");
        sb.append("A.A_SERVERM_ID A_SERVERM_ID, ");
        sb.append("T.A_TAIOU_ID A_TAIOU_ID, ");
        sb.append("T.A_TAIOU_NO A_TAIOU_NO, ");
        sb.append("T.A_BILL_ID A_BILL_ID, ");
        sb.append("S.A_SITEN_NM A_SITEN_NM, ");
        sb.append("E.A_EIGYO_NM A_EIGYO_NM, ");
        sb.append("C.A_SC_NM A_SC_NM, ");
        sb.append("T.A_BILL_TA_NM A_BILL_TA_NM, ");
        sb.append("T.A_TAIOU_SOT_NM A_TAIOU_SOT_NM, ");
        sb.append("T.A_SOT_NM2 A_SOT_NM2, ");
        sb.append("T.A_GOKI A_GOKI, ");
        sb.append("E.A_EIGYO_CD A_EIGYO_CD, ");
        sb.append("C.A_SC_CD A_SC_CD, ");
        sb.append("T.A_FLOOR_CD A_FLOOR_CD, ");
        sb.append("T.A_FLOOR_TA_NM A_FLOOR_TA_NM, ");
        sb.append("T.A_SOTI_ID A_SOTI_ID, ");
        sb.append("T.A_SISNKAI_SOTA_CD A_SISNKAI_SOTA_CD, ");
        sb.append("T.A_SISNKAI_TA_NM A_SISNKAI_TA_NM, ");
        sb.append("S.A_SITEN_CD A_SITEN_CD, ");
        sb.append("A.A_KANNI_KIDO_MDT A_KANNI_KIDO_MDT, ");
        sb.append("X.A_BLRANK_NM A_BLRANK_NM ");

        sb.append("FROM ");
        sb.append("E_ALM A, ");
        sb.append("E_TAIOU T, ");
        sb.append("E_SITEN S, ");
        sb.append("E_EIGYO E, ");
        sb.append("E_SC C, ");
        sb.append("E_KIKIBILL K, ");
        sb.append("(SELECT TO_NUMBER(A_CODE_PROP) AS A_BLRANK_CD, A_CODE_PROP_NM AS A_BLRANK_NM" +
                " FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' " +
                " AND A_YUKO_FROM_DT <= SYSDATE AND A_YUKO_END_DT > SYSDATE) X ");
        //CWK2-0149FC 修正開始
        //sb.append("WHERE ");
        //sb.append("A.A_ALMS_ID = ? AND ");
        //sb.append("A.A_TAIOU_ID = T.A_TAIOU_ID AND ");
        //sb.append("T.A_SITEN_RID = S.A_SITEN_RID AND ");
        //sb.append("S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        //sb.append("T.A_EIGYO_RID = E.A_EIGYO_RID AND ");
        //sb.append("E.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        //sb.append("T.A_SC_RID = C.A_SC_RID AND ");
        //sb.append("C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        //sb.append("K.A_BILL_RID = T.A_BILL_RID AND ");
        //sb.append("X.A_BLRANK_CD(+) = K.A_BLRANK_CD ");
        sb.append("WHERE ");
        sb.append("A.A_ALMS_ID = ? AND ");
        sb.append("A.A_TAIOU_ID = T.A_TAIOU_ID AND ");
        sb.append("T.A_SITEN_RID = S.A_SITEN_RID AND ");
        sb.append("T.A_EIGYO_RID = E.A_EIGYO_RID AND ");
        sb.append("T.A_SC_RID = C.A_SC_RID (+) AND ");
        sb.append("K.A_BILL_RID (+) = T.A_BILL_RID AND ");
        sb.append("X.A_BLRANK_CD(+) = K.A_BLRANK_CD ");
        //CWK2-0149FC 修正終了

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        AlarmPublishBO bo = (AlarmPublishBO) ibo;

        if (MHH.isDebug()) {
            MHH.debug("sql parameter" + "\n"
                    + "\talmsId : " + bo.getAlmsId());
        }

        int index = 1;

        // アラーム設定情報
        ps.setString(index++, bo.getAlmsId()); // アラーム設定ID

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        while (rs.next()) {
            AlarmDataGetBO bo = new AlarmDataGetBO();
            bo.setAlmsId(rs.getString("A_ALMS_ID"));                // アラーム設定ID
            bo.setTaiouId(rs.getString("A_TAIOU_ID"));              // 対応基本ID
            bo.setAlmSbt(rs.getString("A_ALM_SBT"));                // アラーム種別
            bo.setAlmNm(rs.getString("A_ALM_NM"));                  // アラーム名称
            bo.setAlmKidoFlg(rs.getInt("A_ALM_KIDO_FLG"));          // アラーム起動設定フラグ
            bo.setKeihouCd(rs.getString("A_KEIHOU_CD"));            // 警報内容CD
            bo.setKeihousbtCd(rs.getString("A_KEIHOUSBT_CD"));      // 警報種別CD
            bo.setKeihoSibtCd(rs.getString("A_KEIHO_SIBT_CD"));     // 警報識別CD
            bo.setKeihoSistCd(rs.getString("A_KEIHO_SIST_CD"));     // 警報識別詳細CD
            bo.setSincyokuSCd(rs.getString("A_SINCYOKU_S_CD"));     // 進捗状況区分CD（起動）
            bo.setStCdSFlg(rs.getString("A_ST_ED_S_FLG"));          // 開始・完了フラグ（起動）
            bo.setSincyokuECd(rs.getString("A_SINCYOKU_E_CD"));     // 進捗状況区分CD（解除）
            bo.setStCdEFlg(rs.getString("A_ST_ED_E_FLG"));          // 開始・完了フラグ（解除）
            bo.setKanniKidoMdt(rs.getTime("A_KANNI_KIDO_MDT"));     // タイマ起動日時
            bo.setTuchiIntval(rs.getString("A_TUCHI_INTVAL"));      // 通知間隔
            bo.setTuchiMtm(rs.getTime("A_TUCHI_MTM"));              // 通知時間
            bo.setOrikaeFlg(rs.getInt("A_ORIKAE_FLG"));             // 繰り返し有効フラグ
            bo.setTermTuchi(rs.getString("A_TERM_TUCHI"));          // 通知端末種別CD
            bo.setTermId(rs.getString("A_TERM_ID"));                // 端末管理ID
            bo.setTuchiNm(rs.getString("A_TUCHI_NM"));              // 通知内容
            bo.setTaskId(rs.getString("A_TASK_ID"));                // タスクID
            bo.setServermId(rs.getString("A_SERVERM_ID"));          // サーバ管理ID
            bo.setTaiouId(rs.getString("A_TAIOU_ID"));              // 対応基本ID
            bo.setTaiouNo(rs.getString("A_TAIOU_NO"));              // 対応番号
            bo.setBillId(rs.getString("A_BILL_ID"));                // ビルID
            bo.setSitenNm(rs.getString("A_SITEN_NM"));              // ブロック名称
            bo.setEigyoNm(rs.getString("A_EIGYO_NM"));              // 県域支店名称
            bo.setScNm(rs.getString("A_SC_NM"));                    // サービスセンタ名称
            bo.setBillTaNm(rs.getString("A_BILL_TA_NM"));           // ビル名称（混在）
            bo.setTaiouSotNm(rs.getString("A_TAIOU_SOT_NM"));       // 対応装置名称
            bo.setSotNm2(rs.getString("A_SOT_NM2"));                // 監視装置名称（個別）
            bo.setGoki(rs.getString("A_GOKI"));                     // 号機
            bo.setEigyoCd(rs.getInt("A_EIGYO_CD"));                 // 県域支店CD
            bo.setScCd(rs.getInt("A_SC_CD"));                       // サービスセンタCD
            bo.setFloorCd(rs.getInt("A_FLOOR_CD"));                 // 設置フロアCD
            bo.setFloorTaNm(rs.getString("A_FLOOR_TA_NM"));         // 設置フロア名称
            bo.setSotiId(rs.getString("A_SOTI_ID"));                // 監視装置ID
            bo.setSisnkaiSotaCd(rs.getInt("A_SISNKAI_SOTA_CD"));    // 資産管理会社CD
            bo.setSisnkaiTaNm(rs.getString("A_SISNKAI_TA_NM"));     // 資産管理会社名称
            bo.setSitenCd(rs.getInt("A_SITEN_CD"));                 // ブロック支店CD
            bo.setBilRank(rs.getString("A_BLRANK_NM"));             // ビルランク
            list.add(bo);

            if (MHH.isDebug()) {
                MHH.debug("\ntaiouId: " + rs.getString("A_TAIOU_ID")              // 対応基本ID
                        + ", almsId: " + rs.getString("A_ALMS_ID")                // アラーム設定ID
                        + ", almSbt: " + rs.getString("A_ALM_SBT")                // アラーム種別
                        + ", almNm: " + rs.getString("A_ALM_NM")                  // アラーム名称
                        + ", almKidoFlg: " + rs.getString("A_ALM_KIDO_FLG")       // アラーム起動設定フラグ
                        + ", keihouCd: " + rs.getString("A_KEIHOU_CD")            // 警報内容CD
                        + ", keihousbtCd: " + rs.getString("A_KEIHOUSBT_CD")      // 警報種別CD
                        + ", keihoSibtCd: " + rs.getString("A_KEIHO_SIBT_CD")     // 警報識別CD
                        + ", keihoSistCd: " + rs.getString("A_KEIHO_SIST_CD")     // 警報識別詳細CD
                        + ", sincyokuSCd: " + rs.getString("A_SINCYOKU_S_CD")     // 進捗状況区分CD（起動）
                        + ", stCdSFlg: " + rs.getString("A_ST_ED_S_FLG")          // 開始・完了フラグ（起動）
                        + ", sincyokuECd: " + rs.getString("A_SINCYOKU_E_CD")     // 進捗状況区分CD（解除）
                        + ", stCdEFlg: " + rs.getString("A_ST_ED_E_FLG")          // 開始・完了フラグ（解除）
                        + ", kanniKidoMdt: " + rs.getString("A_KANNI_KIDO_MDT")   // タイマ起動日時
                        + ", tuchiIntval: " + rs.getString("A_TUCHI_INTVAL")      // 通知間隔
                        + ", tuchiMtm: " + rs.getString("A_TUCHI_MTM")            // 通知時間
                        + ", orikaeFlg: " + rs.getString("A_ORIKAE_FLG")          // 繰り返し有効フラグ
                        + ", termTuchi: " + rs.getString("A_TERM_TUCHI")          // 通知端末種別CD
                        + ", termId: " + rs.getString("A_TERM_ID")                // 端末管理ID
                        + ", tuchiNm: " + rs.getString("A_TUCHI_NM")              // 通知内容
                        + ", taskId: " + rs.getString("A_TASK_ID")                // タスクID
                        + ", servermId: " + rs.getString("A_SERVERM_ID")          // サーバ管理ID
                        + ", taiouId: " + rs.getString("A_TAIOU_ID")              // 対応基本ID
                        + ", taiouNo: " + rs.getString("A_TAIOU_NO")              // 対応番号
                        + ", billId: " + rs.getString("A_BILL_ID")                // ビルID
                        + ", sitenNm: " + rs.getString("A_SITEN_NM")              // ブロック名称
                        + ", eigyoNm: " + rs.getString("A_EIGYO_NM")              // 県域支店名称
                        + ", scNm: " + rs.getString("A_SC_NM")                    // サービスセンタ名称
                        + ", billTaNm: " + rs.getString("A_BILL_TA_NM")           // ビル名称（混在）
                        + ", taiouSotNm: " + rs.getString("A_TAIOU_SOT_NM")       // 対応装置名称
                        + ", sotNm2: " + rs.getString("A_SOT_NM2")                // 監視装置名称（個別）
                        + ", goki: " + rs.getString("A_GOKI")                     // 号機
                        + ", eigyoCd: " + rs.getString("A_EIGYO_CD")              // 県域支店CD
                        + ", scCd: " + rs.getString("A_SC_CD")                    // サービスセンタCD
                        + ", floorCd: " + rs.getString("A_FLOOR_CD")              // 設置フロアCD
                        + ", floorTaNm: " + rs.getString("A_FLOOR_TA_NM")         // 設置フロア名称
                        + ", sotiId: " + rs.getString("A_SOTI_ID")                // 監視装置ID
                        + ", sisnkaiSotaCd: " + rs.getString("A_SISNKAI_SOTA_CD") // 資産管理会社CD
                        + ", sisnkaiTaNm: " + rs.getString("A_SISNKAI_TA_NM")     // 資産管理会社名称
                        + ", sitenCd: " + rs.getString("A_SITEN_CD")              // ブロック支店CD
                        + ", kanniKidoMdt: " + rs.getString("A_KANNI_KIDO_MDT")   // 簡易起動時間
                        + ", bilRank: " + rs.getString("A_BLRANK_NM"));           // ビルランク
            }
        }
        return list;
    }
}

/*
 * $Log: AlarmCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
