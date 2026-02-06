package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CNormalHojiTmFlgConstants;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 耐用保持時間管理テーブルにデータをロードするクラスです。</p>
 * <p>[詳 細] 耐用保持時間管理テーブルクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 * @author 2006/06/07 広瀬 直之 CWK2-0117FC
 */

public final class TwHojiKanriInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwHojiKanriInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "耐用保持時間管理データロード機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwHojiKanriInsertDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +    "TW_HOJI_KANRI "
            +  "(C_REC_ID, "
            +   "C_TIMESTAMP, "
            +   "C_EIGYO_CD, "
            +   "C_SOTI_ID, "
            +   "C_SOTI_SBT, "
            +   "C_SETUBI_ID, "
            +   "C_KSKREC_ID, "
            +   "C_NORMAL_HOJI_TM_FLG, "
            +   "C_NORMAL_HOJI_TM, "
            +   "C_HAN_HOJI_TM, "
            +   "C_DATA_SA_ID, "
            +   "C_KANSI_IRAI_ID, "
            +   "C_DATA_SA_FLG ) "
            + "VALUES( "
            +   "HEXTORAW(?), "
            +   "TO_DATE(?, "
            +   "'" + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), "
            +   "?, "
            +   "HEXTORAW(?), "
            +   EquipConstants.DEFAULT.SOTISBT_CD + ", "
            +   "HEXTORAW('" + EquipConstants.DEFAULT.SETUBI_ID + "'), "
            // CWK2-0117FC 修正開始
            //+   "HEXTORAW('" + EquipConstants.DEFAULT.KSKREC_ID + "'), "
            +   "HEXTORAW(?), "
            // CWK2-0117FC 修正終了
            +   CNormalHojiTmFlgConstants.GENERAL + ", "
            +   "?, "
            +   "?, "
            +   "?, "
            +   "?, "
            +   "? ) ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TwHojiKanriInsertDAO(String userId) {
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
        // CWK2-0117FC 削除行
        //int i = 0;
        int index = 0;
        // CWK2-0117FC 追加開始
        //ps.setString(++index, row[i++].trim());
        //ps.setString(++index, row[i++].trim());
        //ps.setString(++index, row[i++].trim());
        //ps.setString(++index, row[i++].trim());
        //ps.setString(++index, row[i++].trim());
        //ps.setString(++index, row[i++].trim());
        //ps.setString(++index, row[i++].trim());
        //ps.setString(++index, row[i++].trim());
        //ps.setString(++index, row[i++].trim());
        ps.setString(++index, row[0].trim());
        ps.setString(++index, row[1].trim());
        ps.setString(++index, row[2].trim());
        ps.setString(++index, row[3].trim());
        ps.setString(++index, row[9].trim());
        ps.setString(++index, row[4].trim());
        ps.setString(++index, row[5].trim());
        ps.setString(++index, row[6].trim());
        ps.setString(++index, row[7].trim());
        ps.setString(++index, row[8].trim());
        // CWK2-0117FC 追加終了
        return ps;
    }
}

/*
 * $Log: TwHojiKanriInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
