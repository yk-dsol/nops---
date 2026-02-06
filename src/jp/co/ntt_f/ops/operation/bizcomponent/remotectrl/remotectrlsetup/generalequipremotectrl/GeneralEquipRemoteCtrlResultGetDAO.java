package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 一般設備遠隔制御結果取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/26 CWK2-0151 SP 対応。
 *            2006/08/08 CWK2-0087MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 * @author 2006/08/08 伊藤 正顕 CWK2-0087 MA 故障対応
 */
public final class GeneralEquipRemoteCtrlResultGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlResultGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御結果取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "GeneralEquipRemoteCtrlResultGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public GeneralEquipRemoteCtrlResultGetDAO(String userId) {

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

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" b.A_IPAN_REMCONTL_ID AS COLUMN1 ");
        sql.append(",b.A_TIME AS COLUMN2 ");
        sql.append(",b.A_ERROR_CD AS COLUMN3 ");
        sql.append(",b.A_SEIGYOFUKAINFO_CD AS COLUMN4 ");
        sql.append(",NVL(c.A_SEIGYOFUKAINFO_NM, '？？？？？？？？？？') AS COLUMN5 ");
        sql.append(",NVL(d.A_MESSAGE_NYU, '？？？？？？？？？？') AS COLUMN6 ");
        sql.append("FROM ");
        sql.append(" E_REQUEST a ");
        sql.append(",E_IPAN_REMCONTL_K b ");
        sql.append(",E_UNREMCONTL c ");
        sql.append(",E_ERROR d ");
        //CWK2-0087MA 追加開始
        sql.append(",E_REMCONTL e ");
        //CWK2-0087MA 追加終了
        sql.append("WHERE ");
        sql.append("     a.A_YOUKYUK_ID = ? ");
        sql.append(" AND a.A_YOUKYU_SBT = " + YoukyuSbtConstants.REMOTE_CONTROL);
        //CWK2-0087MA 修正開始
//        sql.append(" AND b.A_ENKSE_ID = a.A_ENKSE_ID ");
        //sql.append(" AND b.A_ERROR_CD <> ?");
        sql.append(" AND e.A_SOTI_ID = a.A_SOTI_ID");
        sql.append(" AND e.A_ENKSE_ID <= a.A_ENKSE_ID");
        sql.append(" AND b.A_ENKSE_ID = e.A_ENKSE_ID ");
        sql.append(" AND b.A_ERROR_CD (+) = ?");
        //CWK2-0087MA 修正終了
        // CWK2-0151 SP 修正開始
        sql.append(" AND b.A_TIME > ?");
        // CWK2-0151 SP 修正終了
        sql.append(" AND c.A_SEIGYOFUKAINFO_CD (+) = b.A_SEIGYOFUKAINFO_CD ");
        sql.append(" AND d.A_ERROR_CD (+) = b.A_ERROR_CD ");

        //CWK2-0087MA 追加開始
        sql.append(" UNION ");

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" b.A_IPAN_REMCONTL_ID AS COLUMN1 ");
        sql.append(",b.A_TIME AS COLUMN2 ");
        sql.append(",b.A_ERROR_CD AS COLUMN3 ");
        sql.append(",b.A_SEIGYOFUKAINFO_CD AS COLUMN4 ");
        sql.append(",null AS COLUMN5 ");
        sql.append(",NVL(d.A_MESSAGE_NYU, '？？？？？？？？？？') AS COLUMN6 ");
        sql.append("FROM ");
        sql.append(" E_REQUEST a ");
        sql.append(",E_IPAN_REMCONTL_K b ");
        sql.append(",E_ERROR d ");
        sql.append("WHERE ");
        sql.append("     a.A_YOUKYUK_ID = ? ");
        sql.append(" AND a.A_YOUKYU_SBT = " + YoukyuSbtConstants.REMOTE_CONTROL);
        sql.append(" AND b.A_ENKSE_ID = a.A_ENKSE_ID ");
        sql.append(" AND b.A_ERROR_CD <> ? ");
        sql.append(" AND b.A_ERROR_CD <> ? ");
        sql.append(" AND b.A_TIME = (");
        sql.append("SELECT MAX(IRK.A_TIME) ");
        sql.append("FROM ");
        sql.append(" E_REQUEST REQ ");
        sql.append(",E_IPAN_REMCONTL_K IRK ");
        sql.append("WHERE ");
        sql.append("     REQ.A_YOUKYUK_ID = ? ");
        sql.append(" AND REQ.A_YOUKYU_SBT = " + YoukyuSbtConstants.REMOTE_CONTROL);
        sql.append(" AND IRK.A_ENKSE_ID = REQ.A_ENKSE_ID ");
        sql.append(" AND IRK.A_ERROR_CD <> ?");
        sql.append(" AND IRK.A_ERROR_CD <> ?");
        sql.append(" )");
        sql.append(" AND d.A_ERROR_CD (+) = b.A_ERROR_CD ");
        //CWK2-0087MA 追加終了

        sql.append("ORDER BY ");
        sql.append(" COLUMN1 DESC ");

        return sql.toString();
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

        GeneralEquipRemoteCtrlResultGetBO paramBO = (GeneralEquipRemoteCtrlResultGetBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getYoukyukId());

        //CWK2-0087MA 修正開始
        //ps.setString(++index, ErrorCdConstants.ERROR_CD_UNSET); // エラーCD（データ未取得）
        ps.setString(++index, ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE); // エラーCD（シリアル制御不可）
        //CWK2-0087MA 修正終了

        // CWK2-0151 SP 修正開始
        ps.setTimestamp(++index, paramBO.getBeforeGetTime()); // 前回取得日時
        // CWK2-0151 SP 修正終了

        //CWK2-0087MA 追加開始
        ps.setLong(++index, paramBO.getYoukyukId()); // 要求管理ID
        ps.setString(++index, ErrorCdConstants.ERROR_CD_UNSET); // エラーCD（データ未取得）
        ps.setString(++index, ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE); // エラーCD（シリアル制御不可）
        ps.setLong(++index, paramBO.getYoukyukId()); // 要求管理ID
        ps.setString(++index, ErrorCdConstants.ERROR_CD_UNSET); // エラーCD（データ未取得）
        ps.setString(++index, ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE); // エラーCD（シリアル制御不可）
        //CWK2-0087MA 修正終了

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        if (rs != null) {
            while (rs.next()) {
                // CWK2-0151 SP 修正開始
//              list.add(rs.getBigDecimal("COLUMN1"));
//              list.add(rs.getTimestamp("COLUMN2"));
//              list.add(rs.getString("COLUMN3"));
//              list.add(rs.getString("COLUMN4"));
//              list.add(rs.getString("COLUMN5"));
//              list.add(rs.getString("COLUMN6"));

                GeneralEquipRemoteCtrlResultGetBO resultBO = new GeneralEquipRemoteCtrlResultGetBO();

                // 一般設備遠隔制御結果ID
                resultBO.setIpanRemcontlId(rs.getLong("COLUMN1"));
                // 時計情報
                resultBO.setTime(rs.getTimestamp("COLUMN2"));
                // エラーCD
                resultBO.setErrorCd(rs.getString("COLUMN3"));
                // 制御不可情報CD
                resultBO.setSeigyofukainfoCd(rs.getString("COLUMN4"));
                // 制御不可情報名称
                resultBO.setSeigyofukainfoNm(rs.getString("COLUMN5"));
                // メッセージ内容
                resultBO.setMessageNyu(rs.getString("COLUMN6"));

                list.add(resultBO);
                // CWK2-0151 SP 修正終了
            }
        }
        return list;
    }

}

/*
 * $Log: GeneralEquipRemoteCtrlResultGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
