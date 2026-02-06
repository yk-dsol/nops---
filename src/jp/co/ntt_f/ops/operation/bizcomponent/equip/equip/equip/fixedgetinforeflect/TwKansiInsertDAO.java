package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CRelayFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CDeleteFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CRegistFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CSetuzokuConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTutiFlgConstants;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視設備テーブルにデータをロードするクラスです。</p>
 * <p>[詳 細] 監視設備テーブルクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */

public final class TwKansiInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKansiInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視設備データロード機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", "TwKansiInsertDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +    "TW_KANSI "
            +  "(C_REC_ID, "
            +   "C_TIMESTAMP, "
            +   "C_DELETE_FLG, "
            +   "C_SITEN_CD, "
            +   "C_EIGYO_CD, "
            +   "C_SC_CD, "
            +   "C_BILL_ID, "
            +   "C_FLOOR_CD, "
            +   "C_SOTI_NM1, "
            +   "C_GOKI, "
            +   "C_IF_SBT, "
            +   "C_SOTIGN_CD, "
            +   "C_SOTISBT_CD, "
            +   "C_SOTIKBN_CD, "
            +   "C_KIKI_CD, "
            +   "C_RELAY_FLG, "
            +   "C_STATUS, "
            +   "C_SETUZOKU, "
            +   "C_TUTI_FLG, "
            +   "C_REGIST_FLG, "
            +   "C_DATA_SA_ID, "
            +   "C_KANSI_IRAI_ID, "
            +   "C_DATA_SA_FLG) "
            + "VALUES( "
            +   "HEXTORAW(?), "
            +   "SYSDATE, "
            +   CDeleteFlgConstants.NON_DELETE + ", "
            +   EquipConstants.DEFAULT.SITEN_CD + ", "
            +   EquipConstants.DEFAULT.EIGYO_CD + ", "
            +   EquipConstants.DEFAULT.SC_CD + ", "
            +   "HEXTORAW(?), "
            +   EquipConstants.DEFAULT.FLOOR_CD + ", "
            +   "' ', "
            +   EquipConstants.DEFAULT.GOKI + ", "
            +   EquipConstants.DEFAULT.IF_SBT + ", "
            +   EquipConstants.DEFAULT.SOTIGN_CD + ", "
            +   EquipConstants.DEFAULT.SOTISBT_CD + ", "
            +   EquipConstants.DEFAULT.SOTIKBN_CD + ", "
            +   EquipConstants.DEFAULT.KIKI_CD + ", "
            +   CRelayFlgConstants.NOT_EXIST + ", "
            +   EquipConstants.DEFAULT.STATUS + ", "
            +   CSetuzokuConstants.DISCONNECT + ", "
            +   CTutiFlgConstants.NON_TARGET + ", "
            +   CRegistFlgConstants.NON_REGIST + ", "
            +   "?, "
            +   "?, "
            +   "? ) ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TwKansiInsertDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {
        GetDataReflectMdbMessageBO dataBo = (GetDataReflectMdbMessageBO)bo;
        String[] row = dataBo.getCsvRowData();
        int i = 0;
        int index = 0;
        ps.setString(++index, row[i++].trim());
        ps.setString(++index, row[i++].trim());
        ps.setString(++index, row[i++].trim());
        ps.setString(++index, row[i++].trim());
        ps.setString(++index, row[i++].trim());
        return ps;
    }
}

/*
 * $Log: TwKansiInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
