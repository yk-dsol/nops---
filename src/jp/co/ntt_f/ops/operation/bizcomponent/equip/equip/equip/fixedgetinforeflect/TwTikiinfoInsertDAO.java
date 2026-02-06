package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CHaisinFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CMaskFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTaioFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CYokusiFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CDeleteFlgConstants;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 地気テーブルにデータをロードするクラスです。</p>
 * <p>[詳 細] 地気テーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */

public final class TwTikiinfoInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwTikiinfoInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "地気データロード機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", "TwTikiinfoInsertDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +    "TW_TIKIINFO "
            +  "(C_REC_ID, "
            +   "C_TIMESTAMP, "
            +   "C_DELETE_FLG, "
            +   "C_EIGYO_CD, "
            +   "C_KANSI_ID, "
            +   "C_KEIHO_CD, "
            +   "C_KEIHOSBT_CD, "
            +   "C_YOKUSI_FLG, "
            +   "C_MASK_FLG, "
            +   "C_HAISIN_FLG, "
            +   "C_TAIO_FLG, "
            +   "C_DATA_SA_ID, "
            +   "C_KANSI_IRAI_ID, "
            +   "C_DATA_SA_FLG) "
            + "VALUES( "
            +   "HEXTORAW(?), "
            +   "SYSDATE, "
            +   CDeleteFlgConstants.NON_DELETE + ", "
            +   EquipConstants.DEFAULT.EIGYO_CD + ", "
            +   "HEXTORAW(?), "
            +   EquipConstants.DEFAULT.KEIHO_CD + ", "
            +   EquipConstants.DEFAULT.KEIHOSBT_CD + ", "
            +   CYokusiFlgConstants.FLAG_OFF + ", "
            +   CMaskFlgConstants.FLAG_OFF + ", "
            +   CHaisinFlgConstants.FLAG_OFF + ", "
            +   CTaioFlgConstants.FLAG_OFF + ", "
            +   "?, "
            +   "?, "
            +   "? )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TwTikiinfoInsertDAO(String userId) {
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
 * $Log: TwTikiinfoInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
