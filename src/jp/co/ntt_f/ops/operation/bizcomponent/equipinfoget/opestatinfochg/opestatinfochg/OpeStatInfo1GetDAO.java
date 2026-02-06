package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 運転状態情報１取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/01 CWK2-0151 FC 対応。</p>
 * <p>[履 歴] 2007/11/20 v3_1- 変更。</p>
 * <p>[履 歴] 2012/08/08 CWII-1509SI バグ修正。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/06/01 伊藤 正顕 CWK2-0151 FC 故障改修
 * @author 2007/11/20 野崎 啓史 v3_1-437 変更
 * @author 2012/08/08 水野 陽一 CWII-1509SI バグ改修
 */
public class OpeStatInfo1GetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: OpeStatInfo1GetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfo1GetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "運転状態情報１取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "OpeStatInfo1GetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
                    + HINT
                    + " OPE.A_UNTN_ID, OPE.A_OPE1, OPE.A_SOTI_ID,"
                    + " OPE.A_SOT_NM1, OPE.A_SOT_NM2, OPE.A_SHORI_NO, OPE.A_SOUCHI_NO,"
                    + " OPE.A_ERROR_CD,"
                    + " SOTI.A_SOTI_IF_CD, SOTI.A_UNIT_SU, SOTI.A_SOTIKBN_CD,"
                    + " SOTI.A_SINDANGRP_CD, SOTI.A_GOKI, SOTI.A_KSOUCHI_RID"
                    // v3_1-437 追加行
                    + ", SOTI.A_EIGYO_CD, OPE.A_TIME"
                    + " FROM E_OPE OPE, E_SOTI SOTI"
                    + " WHERE OPE.A_UNTNG_ID = ?"
                    + " AND SOTI.A_SOTI_ID = OPE.A_SOTI_ID"
                    + " AND SOTI.A_GENYOU_FLG = ?"
                    + " ORDER BY A_UNTN_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public OpeStatInfo1GetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 運転状態情報1を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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
        // 運転状態情報1取得ビジネスオブジェクトを取得
        OpeStatInfo1GetBO paramBo = (OpeStatInfo1GetBO) bo;
        int index = 0;
        // SQLのパラメータ
        ps.setLong(++index, paramBo.getUntngId());
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/08/08 CWII-1509SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();
        while (rs.next()) {
            OpeStatInfo1GetBO row = new OpeStatInfo1GetBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            // CWII-1509 SI 修正行
            // row.setUntnId(rs.getInt("A_UNTN_ID"));
            row.setUntnId(rs.getLong("A_UNTN_ID"));
            row.setOpe1(rs.getString("A_OPE1"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setShoriNo(rs.getString("A_SHORI_NO"));
            row.setSouchiNo(rs.getString("A_SOUCHI_NO"));
            row.setErrorCd(rs.getString("A_ERROR_CD"));
            row.setSotiIfCd(wrap.getIntNull("A_SOTI_IF_CD"));
            row.setUnitSu(wrap.getIntNull("A_UNIT_SU"));
            row.setSotikbnCd(wrap.getIntNull("A_SOTIKBN_CD"));
            row.setSindangrpCd(wrap.getIntNull("A_SINDANGRP_CD"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setSotNm1(rs.getString("A_SOT_NM1"));
            row.setSotNm2(rs.getString("A_SOT_NM2"));
            row.setKsouchiRid(rs.getLong("A_KSOUCHI_RID"));
            // v3_1-437 追加開始
            row.setEigyoCd(wrap.getIntNull("A_EIGYO_CD"));
            row.setTime(rs.getTimestamp("A_TIME"));
            // v3_1-437 追加終了
            list.add(row);
        }
        return list;
    }
}
/*
 * $Log: OpeStatInfo1GetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
