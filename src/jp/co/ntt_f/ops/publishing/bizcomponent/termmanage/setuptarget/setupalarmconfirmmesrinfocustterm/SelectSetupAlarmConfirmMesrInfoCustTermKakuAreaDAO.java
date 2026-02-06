package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 対象設定用確認区域設定Enより情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupAlarmConfirmMesrInfoCustTermKakuAreaDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupAlarmConfirmMesrInfoCustTermKakuAreaDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_ALARM_CONFIRM_MESR_INFO_CUST_TERM_KAKU_AREA";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupAlarmConfirmMesrInfoCustTermKakuAreaDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
     public SelectSetupAlarmConfirmMesrInfoCustTermKakuAreaDAO(String userId) {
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
        sb.append(DBUtil.createSelHint("", "SelectSetupAlarmConfirmMesrInfoCustTermKakuAreaDAO"));
        sb.append("DISTINCT KAKU.A_SITEN_CD A_SITEN_CD ");
        sb.append(",KAKU.A_EIGYO_CD A_EIGYO_CD ");
        sb.append(",KAKU.A_SC_CD A_SC_CD ");
        sb.append(",NVL(STEN.A_SITEN_NM, '？？？？？') A_SITEN_NM ");
        sb.append(",DECODE(KAKU.A_EIGYO_CD, " + SetteiCdAllValConstants.ALL_VAL + ", NULL ");
        sb.append(" , NVL(EGYO.A_EIGYO_NM, '？？？？？')) A_EIGYO_NM ");
        sb.append(",DECODE(KAKU.A_SC_CD, " + SetteiCdAllValConstants.ALL_VAL + ", NULL ");
        sb.append(" , NVL(SC.A_SC_NM, '？？？？？？？？？？')) A_SC_NM ");
        sb.append("FROM ");
        sb.append("E_TS_KAKU_AREA KAKU ");

        sb.append("INNER JOIN E_SC SC ");

        sb.append("  INNER JOIN E_SITEN STEN ");
        sb.append("  ON SC.A_SITEN_CD = STEN.A_SITEN_CD ");
        sb.append("  AND STEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("  INNER JOIN E_EIGYO EGYO ");
        sb.append("  ON SC.A_EIGYO_CD = EGYO.A_EIGYO_CD ");
        sb.append("  AND EGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("ON ");
        sb.append("KAKU.A_SITEN_CD = SC.A_SITEN_CD ");
        sb.append("AND KAKU.A_EIGYO_CD = ");
        // 設定状況ＣＤを判定し、県域支店ＣＤで絞り込む。
        sb.append("(CASE KAKU.A_SETTEI_CD ");
        sb.append("  WHEN " + SetteiCdConstants.BLOC + " THEN " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("  ELSE EGYO.A_EIGYO_CD ");
        sb.append("END) ");
        sb.append("AND KAKU.A_SC_CD = ");
        // 設定状況ＣＤを判定し、サービスセンタＣＤで絞り込む。
        sb.append("(CASE KAKU.A_SETTEI_CD ");
        sb.append("  WHEN " + SetteiCdConstants.BLOC + " THEN " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("  WHEN " + SetteiCdConstants.REGION + " THEN " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("  ELSE SC.A_SC_CD ");
        sb.append("END) ");
        sb.append("AND SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("WHERE ");
        sb.append("KAKU.A_TERM_ID = ? ");
        sb.append("AND KAKU.A_USERKBN_CD = ? ");
        sb.append("ORDER BY ");
        sb.append("  KAKU.A_SITEN_CD ");
        sb.append(", KAKU.A_EIGYO_CD ");
        sb.append(", KAKU.A_SC_CD ");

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
        SetupAlarmConfirmMesrInfoCustTermBO bo = (SetupAlarmConfirmMesrInfoCustTermBO)ibo;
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
            SetupAlarmConfirmMesrInfoCustTermBO row = new SetupAlarmConfirmMesrInfoCustTermBO();
            row.setSitenCd(rs.getInt("A_SITEN_CD"));       //ブロック支店CD
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));       //県域支店CD
            row.setScCd(rs.getInt("A_SC_CD"));             //サービスセンタCD
            row.setSitenNm(rs.getString("A_SITEN_NM"));    //ブロック支店名称
            row.setEigyoNm(rs.getString("A_EIGYO_NM"));    //県域支店名称
            row.setScNm(rs.getString("A_SC_NM"));          //サービスセンタ名称
            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectSetupAlarmConfirmMesrInfoCustTermKakuAreaDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
