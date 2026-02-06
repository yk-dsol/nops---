package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupmonitorareamesrinfocustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupmonitorareamesrinfocustterm.SetupMonitorAreaMesrInfoCustTermBO;

/**
 * <p>[概 要] ビル資産選択時のエリア～ビル設定内のビル情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupMonitorAreaMesrInfoCustTermAreaBilDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorAreaMesrInfoCustTermAreaBilDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_MONITOR_AREA_MESR_INFO_CUST_TERM_AREA_BIL_DAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupMonitorAreaMesrInfoCustTermAreaBilDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
     public SelectSetupMonitorAreaMesrInfoCustTermAreaBilDAO(String userId) {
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
        sb.append(DBUtil.createSelHint("", "SelectSetupMonitorAreaMesrInfoCustTermAreaBilDAO"));
        sb.append("SIKAN.A_SISNKAI_CD A_SISNKAI_CD "); //資産管理会社CD
        sb.append(",NVL(RTRIM(SIKAN.A_SISNKAI_NM),'？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM ");
                                                       //資産管理会社名称

        sb.append(",TSKAN.A_SETTEI_CD A_SETTEI_CD ");  //設定状況CD
        sb.append(",SIKAN.A_GYK_FLG A_GYK_FLG ");      //業拡用組織フラグ
        sb.append("FROM  E_SISNKAI SIKAN ");           //資産管理会社

        sb.append("LEFT JOIN E_TS_KAN_SISN TSKAN ");   //対象設定用監視資産管理会社
        sb.append("ON  TSKAN.A_SISNKAI_CD = SIKAN.A_SISNKAI_CD ");
        sb.append("AND TSKAN.A_TERM_ID     = ? ");
        sb.append("AND TSKAN.A_USERKBN_CD  = ? ");

        sb.append("WHERE ");
        sb.append("SIKAN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "); //現用FLG = 1(現用データ)

        sb.append("ORDER BY   A_SISNKAI_CD ");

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
        int i = 1;
        SetupMonitorAreaMesrInfoCustTermBO bo = (SetupMonitorAreaMesrInfoCustTermBO)ibo;
        //自センタの条件
        ps.setString(i++, bo.getTermId());             //端末管理ID
        ps.setInt(i++, bo.getUserKbnCd());             //ユーザ区分CD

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
            SetupMonitorAreaMesrInfoCustTermBO row = new SetupMonitorAreaMesrInfoCustTermBO();
            row.setSisnkaiCd(rs.getInt("A_SISNKAI_CD"));     //資産管理会社CD
            row.setSisnkaiNm(rs.getString("A_SISNKAI_NM"));  //資産管理会社名称
            row.setSetteiCd(rs.getInt("A_SETTEI_CD"));       //設定状況CD
            row.setGykFlg(rs.getInt("A_GYK_FLG"));           //業拡用組織フラグ
            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectSetupMonitorAreaMesrInfoCustTermAreaBilDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
