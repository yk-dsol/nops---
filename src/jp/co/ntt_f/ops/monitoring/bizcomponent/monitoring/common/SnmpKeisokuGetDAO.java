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
 * <p>[概 要] 電文の監視装置配下の地気情報を取得する（計測En）。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5, Oracle JDBC Driver 11.2.0</p>
 * <p>[履 歴] 2012/09/11 CWII-1584 SIバグ修正</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/09/11 水野 陽一 初版
 */
public final class SnmpKeisokuGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnmpKeisokuGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文の監視装置配下の地気情報を取得する（計測En）";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("INDEX(E_KEISOKU E_KEISOKU_N3) ", "SnmpKeisokuGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SnmpKeisokuGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public SnmpKeisokuGetDAO(String newFunctionName, String newUserId) {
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
        selectSQL.append("     A_KEISOKU_CD,");
        selectSQL.append("     A_KN_UP_FLG,");
        selectSQL.append("     A_KN_UP_KHSBT_CD,");
        selectSQL.append("     A_KN_DN_FLG,");
        selectSQL.append("     A_KN_DN_KHSBT_CD,");
        selectSQL.append("     A_HZ_UP_FLG,");
        selectSQL.append("     A_HZ_UP_KHSBT_CD,");
        selectSQL.append("     A_HZ_DN_FLG,");
        selectSQL.append("     A_HZ_DN_KHSBT_CD");
        selectSQL.append(" FROM E_KEISOKU");
        selectSQL.append(" WHERE A_SOTI_ID = ?");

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
            String sotiIdVal = ((AbstractAlarmInfoGroup) infogrp.getAlarmInfoGroup()).getSotiId().getValue();

            PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);
            psWrap.setString(1, sotiIdVal);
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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        // 警報情報リストを格納するリストです。
        List keihoList = new ArrayList();

        while (rsWrap.next()) {

            // 警報情報を設定します。
            KeisokuGetBO keisokuGetBO = new KeisokuGetBO();
            keisokuGetBO.setKeisokuCd(rsWrap.getIntNull("A_KEISOKU_CD"));
            keisokuGetBO.setKnUpFlg(rsWrap.getByteNull("A_KN_UP_FLG"));
            keisokuGetBO.setKnUpKeihouSbtCd(rsWrap.getShortNull("A_KN_UP_KHSBT_CD"));
            keisokuGetBO.setKnDnFlg(rsWrap.getByteNull("A_KN_DN_FLG"));
            keisokuGetBO.setKnDnKeihouSbtCd(rsWrap.getShortNull("A_KN_DN_KHSBT_CD"));
            keisokuGetBO.setHzUpFlg(rsWrap.getByteNull("A_HZ_UP_FLG"));
            keisokuGetBO.setHzUpFlgKeihouSbtCd(rsWrap.getShortNull("A_HZ_UP_KHSBT_CD"));
            keisokuGetBO.setHzDnFlg(rsWrap.getByteNull("A_HZ_DN_FLG"));
            keisokuGetBO.setHzDnFlgKeihouSbtCd(rsWrap.getShortNull("A_HZ_DN_KHSBT_CD"));
            keihoList.add(keisokuGetBO);
        }

        return keihoList;
    }
}

/*
 * $Log: SnmpKeisokuGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
