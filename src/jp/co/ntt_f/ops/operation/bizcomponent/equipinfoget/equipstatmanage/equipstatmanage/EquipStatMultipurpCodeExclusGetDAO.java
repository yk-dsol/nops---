package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備状態汎用コードマスタ排他取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0076 SI4,CWK2-0077 SI4,CWK2-0078 SI4,CWK2-0079 SI4,
 *            CWK2-0080 SI4,CWK2-0081 SI4,CWK2-0082 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/3/15 藤本 薫 初版
 */
final class EquipStatMultipurpCodeExclusGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatMultipurpCodeExclusGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
     private static final String HINT = DBUtil.createSelHint("", "EquipStatMultipurpCodeExclusGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "設備状態汎用コードマスタ排他取得";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipStatMultipurpCodeExclusGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        EquipStatMultipurpCodeExclusGetBO paramBO = (EquipStatMultipurpCodeExclusGetBO) bo;

        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" A_CODE_PROP");
        sql.append(" FROM");
        sql.append(" E_MULTIPURP_CODE");
        sql.append(" WHERE");
        sql.append(" A_MULTCODE_ID = ?");
        sql.append(" AND A_CODE_PROP IN (");
        for (int i = 0; i < paramBO.getYoukyuSbt().length; i++) {
            if (i > 0) {
                sql.append(", ");
            }
            sql.append("?");
        }
        sql.append(")");
        sql.append(" FOR UPDATE");

        return sql.toString();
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        EquipStatMultipurpCodeExclusGetBO paramBO = (EquipStatMultipurpCodeExclusGetBO) bo;

        int i = 1;
        ps.setString(i++ , MultipurpCodeManager.CONFLICT_CHECK);
        for (int j = 0; j < paramBO.getYoukyuSbt().length; j++) {
            ps.setString(i++ , toCodeProp(paramBO.getOpcSbtCd(), paramBO.getYoukyuSbt()[j]));
        }

        return ps;
    }

    /**
     * <p>[概 要] コード値を組み立てて返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 要求種別CDは2桁まで左に0埋めします。</p>
     * @param opcSbtCd 東西OPC識別CD
     * @param youkyuSbt 要求種別CD
     * @return パラメタが設定されたプリペアドステートメント
     */
    private String toCodeProp(int opcSbtCd, int youkyuSbt) {

        return String.valueOf(opcSbtCd) + (youkyuSbt < 10
                        ? "0" + String.valueOf(youkyuSbt) : String.valueOf(youkyuSbt));

    }

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();

        while (rs.next()) {
            EquipStatMultipurpCodeExclusGetBO record = new EquipStatMultipurpCodeExclusGetBO();
            record.setCodeProp(rs.getString("A_CODE_PROP"));
            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: EquipStatMultipurpCodeExclusGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */