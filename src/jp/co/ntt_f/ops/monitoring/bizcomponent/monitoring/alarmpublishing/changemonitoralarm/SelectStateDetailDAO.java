package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報変換にて使用される状態変化警報の項目を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @see AbstractSelectDAO
 */
public final class SelectStateDetailDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectStateDetailDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報変換状態変化警報検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectStateDetailDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SelectStateDetailDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        StatChgBO sbo = (StatChgBO)bo;

        String[] fields;
        // 通信異常警報判定
        if (sbo.getKeihoSibtCd() == KeihoSibtCdConstants.COMM_TROUBLE) {
            // センタ接続装置
            if (sbo.getKeihoSistCd() == KeihoSistCdConstants.BASE_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.MURE_COMM_ERROR) {
                fields = new String[]{"E_CENTER_DIV", "E_CENTER_DIV.A_CENTER_DIV_ID"};
            // 情報転送装置
            } else if (sbo.getKeihoSistCd() == KeihoSistCdConstants.RE_COMM_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT) {
                fields = new String[]{"E_XFER", "E_XFER.A_XFER_ID"};
            // 情報転送装置ユニット
            } else if (sbo.getKeihoSistCd() == KeihoSistCdConstants.SLU_COMM_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.MLU_COMM_ERROR
                    || sbo.getKeihoSistCd() == KeihoSistCdConstants.FU_COMM_ERROR) {
                fields = new String[]{"E_XFERUNIT", "E_XFERUNIT.A_XFERUNIT_ID"};
            // 簡易RE
            } else if (sbo.getKeihoSistCd() == KeihoSistCdConstants.BKUPRE_COMM_ERROR) {
                fields = new String[]{"E_KANNIRE", "E_KANNIRE.A_KANNIRE_ID"};
            // 監視装置
            } else {
                fields = new String[]{"E_SOTI", "E_SOTI.A_SOTI_ID"};
            }
        } else {
            fields = new String[]{"E_SOTI", "E_SOTI.A_SOTI_ID"};
        }

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("E_SISNKAI.A_GYK_FLG ");
        sb.append("FROM ");
        sb.append(fields[0] + " INNER JOIN E_SISNKAI ON " + fields[0] + ".A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD ");
        sb.append("WHERE ");
        sb.append(fields[0] + ".A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append(fields[1] + " = ? ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        StatChgBO bo = (StatChgBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getSotiId());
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
        StatChgBO row = new StatChgBO();

        while (rs.next()) {

            row.setGykFlg(rs.getInt("A_GYK_FLG"));

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectStateDetailDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */