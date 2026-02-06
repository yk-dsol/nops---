package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareacustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;

/**
 * <p>[概 要] ビルコンボボックス情報を取得するセンタが東西どちらかを判断する「東西ＯＰＣ識別ＣＤ」を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupMonitorAreaCustTermOpcBilCmbDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorAreaCustTermOpcBilCmbDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_MONITOR_AREA_CUST_TERM_OPC_BIL_CMB_DAO";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupMonitorAreaCustTermOpcBilCmbDAO(String userId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectSetupMonitorAreaCustTermOpcBilCmbDAO"));
        sb.append("       DISTINCT                             ");
        sb.append("       SITEN.A_OPSSBT_CD A_OPSSBT_CD        "); //東西ＯＰＣ識別ＣＤ
        sb.append("FROM   E_SITEN           SITEN              "); //ブロック支店
        sb.append("      ,E_SC              SC                 "); //サービスセンタ
        sb.append("WHERE  SITEN.A_SITEN_CD    = SC.A_SITEN_CD  ");
        sb.append("  AND  SC.A_SC_CD          = ?              ");
        sb.append("  AND  SC.A_GENYOU_FLG     = " + GenyouFlgConstants.FLAG_ON + " ");   //現用FLG = 1(現用データ)
        sb.append("  AND  SITEN.A_GENYOU_FLG  = " + GenyouFlgConstants.FLAG_ON + " ");   //現用FLG = 1(現用データ)
        sb.append("ORDER BY SITEN.A_OPSSBT_CD                   ");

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

        SetupMonitorAreaCustTermBO bo = (SetupMonitorAreaCustTermBO)ibo;
        ps.setInt(1, bo.getScCd());                  //サービスセンタCD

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

        while (rs.next()) {
            SetupMonitorAreaCustTermBO row = new SetupMonitorAreaCustTermBO();
            row.setOpcSbtCd(rs.getInt("A_OPSSBT_CD"));       //東西ＯＰＣ識別ＣＤ
            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectSetupMonitorAreaCustTermOpcBilCmbDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
