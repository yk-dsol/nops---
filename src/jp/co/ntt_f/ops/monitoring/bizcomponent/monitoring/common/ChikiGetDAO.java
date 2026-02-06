package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電文のＲＥ配下の地気情報を取得する（地気En）。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5, Oracle JDBC Driver 11.2.0</p>
 * <p>[履 歴] 2012/04/02 II-V1-5-3 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/04/02 京谷 和浩 初版
 */
public final class ChikiGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChikiGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文のＲＥ配下の地気情報を取得する（地気En）";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("INDEX(E_CHIKI E_CHIKI_N1) ", "ChikiGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ChikiGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public ChikiGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer selectSQL = new StringBuffer();

        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append("     A_SOTI_ID,");
        selectSQL.append("     A_KEIHOU_CD,");
        selectSQL.append("     A_KEIHOUSBT_CD,");
        selectSQL.append("     A_TM1_FLG,");
        selectSQL.append("     A_TM1_KHSBT_CD,");
        selectSQL.append("     A_TM2_FLG,");
        selectSQL.append("     A_TM2_KHSBT_CD");
        selectSQL.append(" FROM E_CHIKI");
        selectSQL.append(" WHERE A_XFER_ID = ?");
        selectSQL.append(" ORDER BY A_SOTI_ID");

        return selectSQL.toString();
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        EditMsgAlarmInfoBO infobo = (EditMsgAlarmInfoBO)bo;
        AbstractEditAlarmInfoGroup infogrp = (AbstractEditAlarmInfoGroup)infobo.getEditAlarmInfoList().get(0);
        if (infogrp != null) {
            String xferIdVal = ((AbstractAlarmInfoGroup) infogrp.getAlarmInfoGroup()).getXferId().getValue();

            PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
            psWrap.setString(1, xferIdVal);
        }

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

        List list = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        // 装置ID毎の警報情報リストを格納するビジネスオブジェクトです。
        TermNoCheckBO termNoCheckBO = null;
        // 警報情報リストを格納するリストです。
        List keihoList = null;
        // 前回の監視装置IDです。
        String beforeSotiId = "";

        while (rsWrap.next()) {
            String currentSotiId = rsWrap.getString("A_SOTI_ID");

            // 違う監視装置ＩＤが見つかった場合、次の警報リストを生成します。
            if (!beforeSotiId.equals(currentSotiId)) {
                termNoCheckBO = new TermNoCheckBO();
                termNoCheckBO.setSotiId(currentSotiId);

                keihoList = new ArrayList();
                termNoCheckBO.setKeihoList(keihoList);

                list.add(termNoCheckBO);
                beforeSotiId = currentSotiId;
            }

            // 警報情報を設定します。
            ChikiGetBO chikiGetBO = new ChikiGetBO();
            chikiGetBO.setKeihouCd(rsWrap.getIntNull("A_KEIHOU_CD"));
            chikiGetBO.setKeihouSbtCd(rsWrap.getShortNull("A_KEIHOUSBT_CD"));
            chikiGetBO.setTm1Flg(rsWrap.getIntNull("A_TM1_FLG"));
            chikiGetBO.setTm1KeihouSbtCd(rsWrap.getShortNull("A_TM1_KHSBT_CD"));
            chikiGetBO.setTm2Flg(rsWrap.getIntNull("A_TM2_FLG"));
            chikiGetBO.setTm2KeihouSbtCd(rsWrap.getShortNull("A_TM2_KHSBT_CD"));
            keihoList.add(chikiGetBO);
        }

        return list;
    }
}

/*
 * $Log: ChikiGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
