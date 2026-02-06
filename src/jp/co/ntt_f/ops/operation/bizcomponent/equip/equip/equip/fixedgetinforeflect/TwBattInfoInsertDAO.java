package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.EquipConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 蓄電池情報テーブルにデータをロードするクラスです。</p>
 * <p>[詳 細] 蓄電池情報テーブルクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/01 CWK2-0036S後 対応。</p>
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 * @author 2007/03/01 中村 哲也 CWK2-0036S後 対応
 */

public final class TwBattInfoInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwBattInfoInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池情報データロード機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwBattInfoInsertDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +    "TW_BATT_INFO "
            +  "(C_REC_ID, "
            +   "C_TIMESTAMP, "
            +   "C_EIGYO_CD, "
            +   "C_SOTI_ID, "
            +   "C_REKKAKEISU, "
            +   "C_STBSOTI_NM, "
            +   "C_STBGOKI, "
            +   "C_SUK_KBN, "
            +   "C_SETUBI_ID, "
            +   "C_SETUBI_TMSTAMP, "
            +   "C_KSKREC_ID, "
            +   "C_DATA_SA_ID, "
            +   "C_KANSI_IRAI_ID, "
            +   "C_DATA_SA_FLG ) "
            + "VALUES ( "
            // CWK2-0036S後 修正開始
            +   "HEXTORAW(?), "
            +   "SYSDATE, "
            +   EquipConstants.DEFAULT.EIGYO_CD + ", "
            +   "HEXTORAW(?), "
            +   EquipConstants.DEFAULT.REKKAKEISU.intValue() + ", "
            +   "?, "
            +   "?, "
            +   EquipConstants.DEFAULT.SUK_KBN + ", "
            +   "HEXTORAW(?), "
            +   "SYSDATE, "
            +   "HEXTORAW(?), "
            +   "?, "
            +   "?, "
            +   "? ) ";
            //+   "HEXTORAW(?), "
            //+   "SYSDATE, "
            //+   EquipConstants.DEFAULT.EIGYO_CD + ", "
            //+   "HEXTORAW(?), "
            //+   EquipConstants.DEFAULT.REKKAKEISU.intValue() + ", "
            //+   "' ', "
            //+   EquipConstants.DEFAULT.STBGOKI + ", "
            //+   EquipConstants.DEFAULT.SUK_KBN + ", "
            //+   "HEXTORAW(?), "
            //+   "SYSDATE, "
            //+   "HEXTORAW(?), "
            //+   "?, "
            //+   "?, "
            //+   "? ) ";
            //  CWK2-0036S後 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TwBattInfoInsertDAO(String userId) {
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
        ps.setString(++index, row[i++].trim());
        // CWK2-0036S後 追加開始
        ps.setString(++index, row[i++].trim());
        ps.setString(++index, row[i++].trim());
        // CWK2-0036S後 追加終了
        return ps;
    }
}

/*
 * $Log: TwBattInfoInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
