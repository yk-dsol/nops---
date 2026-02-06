package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 装置・供給先対応テーブルにデータをロードクラスです。</p>
 * <p>[詳 細] 装置・供給先対応テーブルクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */

public final class TwSotiKyokyuInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwSotiKyokyuInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置供給先対応データロード機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", "TwSotiKyokyuInsertDAO");

    /**
     * 登録用SQL文です。
     */
    private static final String SQL =
        "INSERT "
            + HINT + " "
            + "INTO "
            +    "TW_SOTI_KYOKYU "
            +  "(C_REC_ID, "           // レコードID
            +   "C_HONKIKI_ID, "       // 本体装置ID(レコードID)
            +   "C_KYOKYU_CD, "        // 供給先コード
            +   "C_KYOKYUGA, "         // 電源供給架
            +   "C_BASYO, "            // 設置場所
            +   "C_RENRAKU_ID1, "      // 監視担当連絡先ID
            +   "C_RENRAKU_ID2, "      // 保守担当連絡先ID
            +   "C_TIMESTAMP, "        // タイムスタンプ
            +   "C_EIGYO_CD, "         // 営業CD
            +   "C_DATA_SA_ID, "       // データ作成要求ＩＤ
            +   "C_KANSI_IRAI_ID, "    // 監視依頼ＩＤ
            +   "C_DATA_SA_FLG) "      // データ作成フラグ
            + "VALUES( "
            +   "HEXTORAW(?), "        // レコードID
            +   "HEXTORAW(?), "        // 本体装置ID(レコードID)
            +   "?, "                  // 供給先コード
            +   "?, "                  // 電源供給架
            +   "?, "                  // 設置場所
            +   "HEXTORAW(?), "        // 監視担当連絡先ID
            +   "HEXTORAW(?), "        // 保守担当連絡先ID
            +   "TO_DATE(?, "
            +   "'" + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), " // タイムスタンプ
            +   "?, "                  // 営業CD
            +   "?, "
            +   "?, "
            +   "?  )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public TwSotiKyokyuInsertDAO(String userId) {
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
        ps.setString(++index, row[i++].trim());
        ps.setString(++index, row[i++].trim());
        ps.setString(++index, row[i++].trim());
        ps.setString(++index, row[i++].trim());
        ps.setString(++index, row[i++].trim());
        return ps;
    }
}

/*
 * $Log: TwSotiKyokyuInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
