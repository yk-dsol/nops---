package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CDensaiKbnConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CKadoFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTekyoFlgConstants;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置情報テーブルにデータをロードするクラスです。</p>
 * <p>[詳 細] 装置情報テーブルクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */

public final class TwSotiHInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwSotiHInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置情報データロード機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", "TwSotiHInsertDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +    "TW_SOTI_H "
            +  "(C_REC_ID, "
            +   "C_TIMESTAMP, "
            +   "C_SITEN_CD, "
            +   "C_EIGYO_CD, "
            +   "C_SC_CD, "
            +   "C_BILL_ID, "
            +   "C_FLOOR_CD, "
            +   "C_DENSAI_KBN, "
            +   "C_SOTIGN_CD, "
            +   "C_SOTISBT_CD, "
            +   "C_KIKI_CD, "
            +   "C_KIKI_NM, "
            +   "C_GOKI, "
            +   "C_SISNKAI_CD, "
            +   "C_SISNJGHB_CD, "
            +   "C_SISNJGBU_CD, "
            +   "C_SISNJGSH_CD, "
            +   "C_KADO_FLG, "
            +   "C_TEKYO_FLG, "
            +   "C_KANSI_ID, "
            +   "C_DATA_SA_ID, "
            +   "C_KANSI_IRAI_ID, "
            +   "C_DATA_SA_FLG) "
            + "VALUES ( "
            +   "HEXTORAW(?), "
            +   "SYSDATE, "
            +   EquipConstants.DEFAULT.SITEN_CD + ", "
            +   EquipConstants.DEFAULT.EIGYO_CD + ", "
            +   EquipConstants.DEFAULT.SC_CD + ", "
            +   "HEXTORAW('" + EquipConstants.DEFAULT.BILL_ID + "'), "
            +   EquipConstants.DEFAULT.FLOOR_CD + ", "
            +   CDensaiKbnConstants.ELECTRIC_AIRCON_EQUIP + ", "
            +   EquipConstants.DEFAULT.SOTIGN_CD + ", "
            +   EquipConstants.DEFAULT.SOTISBT_CD + ", "
            +   EquipConstants.DEFAULT.KIKI_CD + ", "
            +   "?, "
            +   "?, "
            +   EquipConstants.DEFAULT.SISNKAI_CD + ", "
            +   EquipConstants.DEFAULT.SISNJGHB_CD + ", "
            +   EquipConstants.DEFAULT.SISNJGBU_CD + ", "
            +   EquipConstants.DEFAULT.SISNJGSH_CD + ", "
            +   CKadoFlgConstants.OPERATION + ", "
            +   CTekyoFlgConstants.FLAG_UNREMOVE + ", "
            +   "HEXTORAW(?), "
            +   "?, "
            +   "?, "
            +   "? ) ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TwSotiHInsertDAO(String userId) {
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
        ps.setString(++index , row[i++].trim());
        ps.setString(++index , row[i++].trim());
        ps.setString(++index , row[i++].trim());
        ps.setString(++index , row[i++].trim());
        ps.setString(++index , row[i++].trim());
        ps.setString(++index , row[i++].trim());
        ps.setString(++index , row[i++].trim());
        return ps;
    }
}

/*
 * $Log: TwSotiHInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
