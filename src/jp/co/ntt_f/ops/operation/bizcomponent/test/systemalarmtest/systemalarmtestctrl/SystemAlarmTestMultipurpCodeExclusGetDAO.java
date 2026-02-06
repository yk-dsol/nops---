package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtestctrl;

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
 * <p>[概 要] システム警報試験制御汎用コードマスタ排他取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0084 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/3/22 山中 泉 初版
 */
final class SystemAlarmTestMultipurpCodeExclusGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestMultipurpCodeExclusGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
     private static final String HINT = DBUtil.createSelHint("", "SystemAlarmTestMultipurpCodeExclusGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "システム警報試験制御汎用コードマスタ排他取得";

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
        + HINT
        + " A_CODE_PROP"
        + " FROM"
        + " E_MULTIPURP_CODE"
        + " WHERE"
        + " A_MULTCODE_ID = ?"
        + " AND A_CODE_PROP = ?"
        + " FOR UPDATE";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SystemAlarmTestMultipurpCodeExclusGetDAO(String userId) {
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
        return SQL;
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

        SystemAlarmTestMultipurpCodeExclusGetBO paramBO = (SystemAlarmTestMultipurpCodeExclusGetBO) bo;

        int i = 1;
        ps.setString(i++ , MultipurpCodeManager.CONFLICT_CHECK);
        ps.setString(i++ , toCodeProp(paramBO.getOpcSbtCd(), paramBO.getYoukyuSbt()));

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
            SystemAlarmTestMultipurpCodeExclusGetBO record = new SystemAlarmTestMultipurpCodeExclusGetBO();
            record.setCodeProp(rs.getString("A_CODE_PROP"));
            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: SystemAlarmTestMultipurpCodeExclusGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */