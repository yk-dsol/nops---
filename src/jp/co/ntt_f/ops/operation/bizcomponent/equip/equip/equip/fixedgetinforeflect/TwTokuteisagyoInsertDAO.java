package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 特定作業テーブルにデータをロードするクラスです。</p>
 * <p>[詳 細] 特定作業テーブルクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */

public final class TwTokuteisagyoInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwTokuteisagyoInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "特定作業データロード機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", "TwTokuteisagyoInsertDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +    "TW_TOKUTEISAGYO "
            +  "(C_REC_ID, "
            +   "C_TIMESTAMP, "
            +   "C_EIGYO_CD, "
            +   "C_SGUKMK_ID, "
            +   "C_TOKUTEISGU_CD, "
            +   "C_DATA_SA_ID, "
            +   "C_KANSI_IRAI_ID, "
            +   "C_DATA_SA_FLG ) "
            + "VALUES ( "
            +   "HEXTORAW(?), "
            +   "SYSDATE, "
            +   "?, "
            +   "HEXTORAW(?), "
            +   "?, "
            +   "?, "
            +   "?, "
            +   "?) ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TwTokuteisagyoInsertDAO(String userId) {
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
        ps.setString(++index, row[i++].trim());                 // レコードID
        ps.setInt(++index, EquipConstants.DEFAULT.EIGYO_CD);    // 県域支店コード
        ps.setString(++index, row[i++].trim());                 // 作業項目ID
        ps.setString(++index, row[i++].trim());                 // 特定作業CD
        ps.setString(++index, row[i++].trim());                 // データ作成要求ID
        ps.setString(++index, row[i++].trim());                 // 監視依頼ID
        ps.setString(++index, row[i++].trim());                 // データ作成フラグ
        return ps;
    }
}

/*
 * $Log: TwTokuteisagyoInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
