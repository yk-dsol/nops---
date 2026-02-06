package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 業拡設備を監視するサービスセンタを検索するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/15 広瀬 直之 初版
 */
public final class GyoukakuScGykknsCountDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GyoukakuScGykknsCountDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業拡監視サービスセンタ検索(ビル毎)処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "GyoukakuScGykknsCountDAO");

    /**
     * 検索用SQL文です。
     */
    private static final String SQL =
        "SELECT "
        + HINT + " "
        +     "COUNT(A_BILL_ID) CNT "
        + "FROM "
        +     "E_KIKIBILL KB, "
        +     "E_SC SC "
        + "WHERE "
        +     "KB.A_BILL_ID = ? "
        +     "AND "
        +     "KB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
        +     "AND "
        +     "SC.A_SITEN_CD = KB.A_SITEN_CD "
        +     "AND "
        +     "SC.A_EIGYO_CD = KB.A_EIGYO_CD "
        +     "AND "
        +     "SC.A_SC_CD = KB.A_SC_CD "
        +     "AND "
        +     "SC.A_GYKKNS_FLG = " + GykknsFlgConstants.FLAG_ON + " "
        +     "AND "
        +     "SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public GyoukakuScGykknsCountDAO(String userId) {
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
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        while (rs.next()) {
            list.add(rs.getBigDecimal("CNT"));
        }
        return list;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
        IBusinessObject bo) throws SQLException {

        EKikibillBO paramBo = (EKikibillBO) bo;
        int index = 0;
        ps.setString(++index, paramBo.getBillId());

        return ps;
    }
}

/*
 * $Log: GyoukakuScGykknsCountDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
