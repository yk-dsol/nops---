package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CStbtekyoFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTeikakuFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTikudentiFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CUnitFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CYosokuFlgConstants;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測対象収容管理テーブルにデータをロードするクラスです。</p>
 * <p>[詳 細] 計測対象収容管理テーブルクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */

public final class TwKskSetteInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKskSetteInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測対象収容管理データロード機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", "TwKskSetteInsertDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +    "TW_KSK_SETTEI "
            +  "(C_REC_ID, "
            +   "C_TIMESTAMP,    "
            +   "C_SITEN_CD,     "
            +   "C_EIGYO_CD,     "
            +   "C_SC_CD, "
            +   "C_SOTI_ID, "
            +   "C_KANSI_TMSTAMP, "
            +   "C_KNSSOTI_NM1, "
            +   "C_KNSGOKI, "
            +   "C_KEISOKU_CD, "
            +   "C_KNSTANI_CD, "
            +   "C_DENRYU_FLG, "
            +   "C_KEISOKU_PR, "
            +   "C_STBTEKYO_FLG, "
            +   "C_UNIT_FLG, "
            +   "C_TIKUDENTI_FLG, "
            +   "C_TEIKAKU_FLG, "
            +   "C_YOSOKU_FLG, "
            +   "C_SYUKEI_KBN_CD, "
            +   "C_DATA_SA_ID, "
            +   "C_KANSI_IRAI_ID, "
            +   "C_DATA_SA_FLG ) "
            + "VALUES ( "
            +   "HEXTORAW(?), "
            +   "SYSDATE, "
            +   EquipConstants.DEFAULT.SITEN_CD + ", "
            +   EquipConstants.DEFAULT.EIGYO_CD + ", "
            +   EquipConstants.DEFAULT.SC_CD + ", "
            +   "HEXTORAW(?), "
            +   "SYSDATE, "
            +   "' ', "
            +   EquipConstants.DEFAULT.KNSGOKI + ", "
            +   EquipConstants.DEFAULT.KEISOKU_CD + ", "
            +   EquipConstants.DEFAULT.KNSTANI_CD + ", "
            +   EquipConstants.DEFAULT.DENRYU_FLG + ", "
            +   EquipConstants.DEFAULT.KEISOKU_PR + ", "
            +   CStbtekyoFlgConstants.EQUIP_OPERATION + ", "
            +   CUnitFlgConstants.FLAG_OFF + ", "
            +   CTikudentiFlgConstants.FLAG_OFF + ", "
            +   CTeikakuFlgConstants.AUTO_CALC + ", "
            +   CYosokuFlgConstants.INITIAL_VALUE_INFO + ", "
            +   "?, "
            +   "?, "
            +   "?, "
            +   "? "
            +   ") ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TwKskSetteInsertDAO(String userId) {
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
        ps.setString(++index, row[i++].trim());
        return ps;
    }
}

/*
 * $Log: TwKskSetteInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
