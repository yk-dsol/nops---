package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0083SP 削除開始
// import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
// import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
// CWK2-0083SP 削除終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 制御依頼情報の次処理情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/19 CWK2-0083 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/5/19 野崎 啓史 CWK2-0083 SP 機能改善
 */
final class CtrlReqInfoNextInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlReqInfoNextInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CtrlReqInfoNextInfoGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "制御依頼情報の次処理情報取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    // CWK2-0083SP 修正開始
//                    + " A.A_SEIGYO_GID"
//                    + ", A.A_ENKSE_ID"
//                    + ", A.A_CONTL_KBN"
//                    + ", A.A_SEIGYO_MDT"
//                    + " FROM E_SEIGYO_REQ A"
//                    + "  , E_REQUEST B"
//                    + " WHERE A.A_SEIGYO_GID = ?"
//                    + " AND A.A_IRAI_STS_CD = ?"
//                    + " AND B.A_YOUKYUK_ID = A.A_YOUKYUK_ID"
//                    + " AND (B.A_ONDG_ID IS NOT NULL"
//                    + "  OR (A.A_CONTL_KBN = ?"
//                    + "      OR A.A_CONTL_KBN = ?"
//                    + "      OR (A.A_CONTL_KBN = ?"
//                    + "          AND A.A_WEB_SIKIBETU = ?)))"
                    + " A_SEIGYO_GID"
                    + ", A_ENKSE_ID"
                    + ", A_CONTL_KBN"
                    + ", A_SEIGYO_MDT"
                    + " FROM E_SEIGYO_REQ"
                    + " WHERE A_SEIGYO_GID = ?"
                    + " AND A_IRAI_STS_CD = ?"
                    // CWK2-0083SP 修正終了
                    + " ORDER BY A_SEIGYO_MDT";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CtrlReqInfoNextInfoGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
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

        CtrlReqInfoNextInfoGetBO paramBO = (CtrlReqInfoNextInfoGetBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getSeigyoGid());    // 制御依頼グループID
        ps.setInt(++index, paramBO.getIraiStsCd());     // 依頼状態CD
        // CWK2-0083SP 削除開始
//        ps.setInt(++index, ContlKbnCdConstants.RELAY);  // 制御区分（リレー一般）
//        ps.setInt(++index, ContlKbnCdConstants.SERIAL); // 制御区分（シリアル一般）
//        ps.setInt(++index, ContlKbnCdConstants.SERIAL_MACS); // 制御区分（シリアルＭＡＣＳ）
//        ps.setString(++index, Integer.toString(HWebFlgConstants.FLAG_ON));  // 保守支援web識別
        // CWK2-0083SP 削除終了
        return ps;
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
        if (rs != null) {
            while (rs.next()) {

                CtrlReqInfoNextInfoGetBO rec = new CtrlReqInfoNextInfoGetBO();

                rec.setSeigyoGid(rs.getLong("A_SEIGYO_GID")); // 制御依頼グループID
                rec.setEnkseId(rs.getLong("A_ENKSE_ID")); // 遠隔制御設定ID
                rec.setContlKbn(rs.getInt("A_CONTL_KBN")); // 制御区分
                rec.setSeigyoMdt(rs.getString("A_SEIGYO_MDT")); // 制御依頼日時

                list.add(rec);
            }
        }
        return list;
    }
}

/*
 * $Log: CtrlReqInfoNextInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */