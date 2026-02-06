package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視装置取得永続化クラスです。</p>
 * <p>[詳 細] 監視装置取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ESotiGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESotiGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "ESotiGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " DISTINCT "
        + " SOT_NM1" // 監視装置名称（共有）
        + " ,SOT_NM2" // 監視装置名称（個別）
        + " ,GOKI" // 号器
        + " ,KIKI_CD" // 機器品名ＣＤ
        + " ,SISNKAI_CD" // 資産管理会社ＣＤ
        + " FROM ("
        + " SELECT"
        + "  E_SOTI.A_SOT_NM1 AS SOT_NM1" // 監視装置名称（共有）
        + " ,NVL(E_SOTI.A_SOT_NM2, '"
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "') AS SOT_NM2" // 監視装置名称（個別）
        + " ,E_SOTI.A_GOKI AS GOKI" // 号器
        + " ,E_SOTI.A_KIKI_CD AS KIKI_CD" // 機器品名ＣＤ
        + " ,E_SOTI.A_SISNKAI_CD AS SISNKAI_CD" // 資産管理会社ＣＤ
        + " FROM E_SOTI ,E_SITEN" // 監視装置En, ブロック支店En
        + " WHERE E_SOTI.A_SOTI_ID = ? " // 監視装置ＩＤ
        + " AND E_SOTI.A_SITEN_CD = E_SITEN.A_SITEN_CD" // ブロック支店ＣＤ
        + " AND E_SITEN.A_OPSSBT_CD = ?" // 東西ＯＰＣ識別ＣＤ
        + " AND E_SOTI.A_GENYOU_FLG = E_SITEN.A_GENYOU_FLG" // 現用フラグ
        + " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"; // 現用フラグ

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ESotiGetDAO(String userId) {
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
        return SELECT_SQL;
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

        ManyAlarmMaskIFBO paramBO = (ManyAlarmMaskIFBO) bo;
        int index = 0;

        // 監視装置ＩＤ
        ps.setString(++index, paramBO.getSotiId());
        // 東西ＯＰＣ識別ＣＤ
        ps.setString(++index, paramBO.getOpcSbtCd());

        return ps;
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

        ArrayList lst = new ArrayList();

        if (rs.next()) {
            ManyAlarmMaskListBO record = new ManyAlarmMaskListBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            // 監視装置名称（共有）
            record.setSotNm1(rs.getString("SOT_NM1"));
            // 監視装置名称（個別）
            record.setSotNm2(rs.getString("SOT_NM2"));
            // 号器
            record.setGoki(rs.getBigDecimal("GOKI").toString());
            // 機器品名ＣＤ
            record.setKikiCd(new Long(wrap.getLongNull("KIKI_CD")).toString());
            // 資産管理会社ＣＤ
            record.setSotiSisnkaiCd(rs.getBigDecimal("SISNKAI_CD").intValue());
            lst.add(record);
        }
        return lst;
    }

}

/*
 * $Log: ESotiGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
