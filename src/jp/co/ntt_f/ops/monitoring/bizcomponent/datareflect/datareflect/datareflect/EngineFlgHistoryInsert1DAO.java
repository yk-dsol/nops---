package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.EngineFlgTargetUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル登録クラスです。</p>
 * <p>[詳 細] エンジンフラグ更新用のレコードを追加します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class EngineFlgHistoryInsert1DAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngineFlgHistoryInsert1DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル登録(エンジン有無フラグ)機能-No.1";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EngineFlgHistoryInsert1DAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EngineFlgHistoryInsert1DAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   ("E_KIKIBILL ");
        bf.append("( ");
        bf.append   ("A_BILL_RID, ");                      // ビル履歴ＩＤ
        bf.append   ("A_BILL_ID, ");                       // ビルＩＤ
        bf.append   ("A_SITEN_CD, ");                      // ブロック支店ＣＤ
        bf.append   ("A_EIGYO_CD, ");                      // 県域支店ＣＤ
        bf.append   ("A_SC_CD, ");                         // サービスセンタＣＤ
        bf.append   ("A_BILL_NM, ");                       // ビル名称
        bf.append   ("A_BILL_KNM, ");                      // ビル読み仮名称
        bf.append   ("A_SYOZAI_NM, ");                     // 所在地
        bf.append   ("A_SYOZAI_KNM, ");                    // 所在地読み仮名
        bf.append   ("A_SISNKAI_CD, ");                    // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");                   // 資産管理事業所ＣＤ
        bf.append   ("A_BLRANK_CD, ");                     // ビルランクＣＤ
        bf.append   ("A_LAT, ");                           // ビル所在地緯度
        bf.append   ("A_LNG, ");                           // ビル所在地経度
        bf.append   ("A_GYOUKAKU_FLG, ");                  // 業拡装置有無フラグ
        bf.append   ("A_TOKUTEI_ON_FLG, ");                // 特定作業中フラグ
        bf.append   ("A_ENGINE_FLG, ");                    // エンジン有無
        bf.append   ("A_GENYOU_FLG, ");                    // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");                  // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");                   // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");                // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");                 // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID) ");                 // レコード更新者
        bf.append("(SELECT /*+ INDEX(KKB E_KIKIBILL_N8) */ ");
        bf.append   ("A_BILL_RID_SEQ.NEXTVAL, ");          // ビル履歴ＩＤ
        bf.append   ("A_BILL_ID, ");                       // ビルＩＤ
        bf.append   ("A_SITEN_CD, ");                      // ブロック支店ＣＤ
        bf.append   ("A_EIGYO_CD, ");                      // 県域支店ＣＤ
        bf.append   ("A_SC_CD, ");                         // サービスセンタＣＤ
        bf.append   ("A_BILL_NM, ");                       // ビル名称
        bf.append   ("A_BILL_KNM, ");                      // ビル読み仮名称
        bf.append   ("A_SYOZAI_NM, ");                     // 所在地
        bf.append   ("A_SYOZAI_KNM, ");                    // 所在地読み仮名
        bf.append   ("A_SISNKAI_CD, ");                    // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");                   // 資産管理事業所ＣＤ
        bf.append   ("A_BLRANK_CD, ");                     // ビルランクＣＤ
        bf.append   ("A_LAT, ");                           // ビル所在地緯度
        bf.append   ("A_LNG, ");                           // ビル所在地経度
        bf.append   ("A_GYOUKAKU_FLG, ");                  // 業拡装置有無フラグ
        bf.append   ("A_TOKUTEI_ON_FLG, ");                // 特定作業中フラグ
        bf.append   ("?, ");                               // エンジン有無
        bf.append   ("?, ");                               // 現用フラグ
        bf.append   ("?, ");                               // 有効開始日時
        bf.append   ("TO_DATE('" + EquipConstants.END_BASIC_DATE + "' ,'"
                        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), "); // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");                // データ作成日時
        bf.append   ("SYSDATE, ");                         // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID ");                  // レコード更新者
        bf.append("FROM ");
        bf.append   ("E_KIKIBILL KKB ");
        bf.append("WHERE ");
        bf.append   ("A_GENYOU_FLG = ? ");
        bf.append   ("AND ");
        bf.append   ("A_BILL_ID IN ( ");
        bf.append       ("SELECT ");
        bf.append           ("DISTINCT MIX.A_BILL_ID ");
        bf.append       ("FROM (");
        bf.append           (EngineFlgTargetUtil.SQL_1);
        bf.append           (") MIX, ");
        bf.append       ("(SELECT /*+ INDEX(ES_KIKIBILL_KS PK_ES_KIKIBILL_KS) */ ");
        bf.append           ("A_BILL_ID, ");
        bf.append           ("A_BILL_RID ");
        bf.append       (" FROM ");
        bf.append           ("ES_KIKIBILL_KS ");
        bf.append       ("WHERE ");
        bf.append           ("A_DATA_SAKUSEI_ID = ? ) KBL ");   // データ要求管理ＩＤ
        bf.append       ("WHERE ");
        bf.append           ("MIX.A_BILL_ID = KBL.A_BILL_ID(+) ");
        bf.append           ("AND ");
        bf.append           ("KBL.A_BILL_RID IS NULL ");
        bf.append   (") ");
        bf.append   (EngineFlgTargetUtil.SQL_EX);
        bf.append(") ");
        return bf.toString();
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {
        DataSakuseiBO dataBo = (DataSakuseiBO)bo;
        int index = 0;
        ps.setInt(++index, EngineFlgTargetUtil.DUMMY_ENGINE_FLG);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setTimestamp(++index, (Timestamp) dataBo.getKansiIraiDt());
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setLong(++index, dataBo.getDataSakuseiId());      // データ要求管理ＩＤ
        return ps;
    }
}

/*
 * $Log: EngineFlgHistoryInsert1DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
