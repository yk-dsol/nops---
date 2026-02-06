package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
// CWK2-0169 SI4 追加行
import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備運転状態Eの装置状態と運転可能日時を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/05/04 CWK2-0169 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/05/04 鈴木 加奈 CWK2-0139 SI4 故障対応
 */
final class EquipStatOpeTimeUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatOpeTimeUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置状態・運転可能日時更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createUpdHint("", "EquipStatOpeTimeUpdateDAO");

    /**
     * 更新用の SQL 文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatOpeTimeUpdateDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public EquipStatOpeTimeUpdateDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 条件に応じて動的に生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // 機能IDの定数です。
        final String kinouId = FunctionConstants.EQUIP_STAT_MANAGE_ID;  // "設備状態管理機能"
        // エンジン・蓄電池CDの定数です。
        final String eng = EngBatSbtCdConstants.ENGINE;   // "エンジン"
        final String bat48v = EngBatSbtCdConstants.BAT_48V;  // "蓄電池(-48V)"
        final String bat = EngBatSbtCdConstants.BAT_OTHER;   // "蓄電池(その他)"

        // BOから判定に使用する項目を取り出します。
        EquipStatOpeTimeUpdateBO param = (EquipStatOpeTimeUpdateBO)bo;
        String updOpeCd = param.getUpdOpeCd();   // レコード更新方法
        int tiki = param.getTikitansiSbtCd();    // 地気端子種別



        updateSQL = new StringBuffer();
        updateSQL.append("UPDATE ").append(HINT).append(" E_UNTEN_TM");
// CWK2-0169 SI4 修正開始
//        updateSQL.append(  " SET A_SOUCHI_COND = ?");     // 1 装置状態

        // 運転可能日時を更新する場合で、運転可能初期時間が未設定の場合
        if (updOpeCd.equals(EquipOpeStatUpdBC.DT_UPD)) {
            updateSQL.append(" SET A_SOUCHI_COND = DECODE(A_UNTEN_IM_TM, NULL")
                                                    .append(", ").append(SouchiCondConstants.RUNNING_UNKNOWN)
                                                    .append(", ?)");  // 1 装置状態
            
        } else if (updOpeCd.equals(EquipOpeStatUpdBC.DT_CLEAR)){
            updateSQL.append(" SET A_SOUCHI_COND = ?");     // 1 装置状態
            
        }
//      CWK2-0169 SI4 修正終了

        // 運転可能日時を更新またはクリアする場合: 句を追加します。
        if (updOpeCd.equals(EquipOpeStatUpdBC.DT_UPD)) {
            updateSQL.append( ", A_UNTEN_DT = ? + (A_UNTEN_IM_TM / 1440)");  // 運転可能日時
        } else if (updOpeCd.equals(EquipOpeStatUpdBC.DT_CLEAR)) {
            updateSQL.append( ", A_UNTEN_DT = NULL");     // 2 運転可能日時
        }

        updateSQL.append(     ", A_REC_TIMESTAMP = SYSDATE");    // レコード更新日時
        updateSQL.append(     ", A_REC_UPDATE_ID = '").append(kinouId).append("'");  // レコード更新者
        updateSQL.append(" WHERE A_SOTI_ID = ?");         // 3(2) 監視装置ID

        // 地気端子種別CDからエンジン蓄電池CDを求めます。
        if (tiki == TikiTansiSbtCdConstants.ENGINE_OPERATION           // "エンジン運転"
                || tiki == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {   // "エンジン故障"
            updateSQL.append(" AND A_ENGBATSBT_CD = '").append(eng).append("'");
        } else {
            updateSQL.append(" AND (A_ENGBATSBT_CD = '").append(bat48v).append("'");
            updateSQL.append(  " OR A_ENGBATSBT_CD = '").append(bat).append("')");
        }


        return updateSQL.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // パラメータをセットする際のインデックスです。
        int paramIndex = 1;

        EquipStatOpeTimeUpdateBO param = (EquipStatOpeTimeUpdateBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // パラメータを設定します。
        psWrap.setInt(paramIndex, param.getSouchiCond());    // 1 装置状態
        paramIndex++;

        // 運転可能日時を更新する場合:
        if (param.getUpdOpeCd().equals(EquipOpeStatUpdBC.DT_UPD)) {
            psWrap.setTimestamp(paramIndex, param.getTourokuMdt());  // 2 運転可能日時
            paramIndex++;
        }

        psWrap.setString(paramIndex, param.getSotiId());     // 3(2) 監視装置ID


        return ps;
    }

}

/*
 * $Log: EquipStatOpeTimeUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
