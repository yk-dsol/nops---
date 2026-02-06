package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.savemonitorpattern;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.savemonitorpattern.SaveMonitorPatternBO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;

/**
 * <p>[概 要] 監視パターンEnより監視パターン情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSaveMonitorPatternPtnInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSaveMonitorPatternPtnInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SAVE_MONITOR_PATTERN_PTNINFO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSaveMonitorPatternPtnInfoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
     public SelectSaveMonitorPatternPtnInfoDAO(String userId) {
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

        if (MHH.isDebug()) {
            MHH.debug("SELECT_SAVE_MONITOR_PATTERN_PTNINFO createSql START");
        }

        //監視パターンに登録されている'0'以外の監視パターンを取得
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", this.getClass().getName()) + " ");
        sb.append(" RTRIM(A_KANSIP_CD) A_KANSIP_CD ");                          //監視パターンCD
        sb.append(",RTRIM(A_KANSIP_NM) A_KANSIP_NM ");                          //監視パターン名称
        sb.append(",TO_CHAR(A_REC_TIMESTAMP,'YYYY/MM/DD') A_REC_TIMESTAMP ");   //レコード更新日時
        sb.append(",RTRIM(A_KANSIP_UNYO_FLG) A_KANSIP_UNYO_FLG ");              //パターン運用FLG
        sb.append("FROM E_KANSI_PTN ");                                         //監視パターン
        sb.append("WHERE A_KANSIP_CD <> ? ");                                   //監視パターンCDが'0'以外
        sb.append("ORDER BY TO_NUMBER(A_KANSIP_CD) ");

        if (MHH.isDebug()) {
            MHH.debug("SELECT_SAVE_MONITOR_PATTERN_PTNINFO createSql END");
        }
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメータを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメータが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {
        ps.setString(1, KansipCdConstants.USINGPATTERN);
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

        if (MHH.isDebug()) {
            MHH.debug("SELECT_SETUP_TERM_COMPOSE1 getResult START");
        }

        while (rs.next()) {
            SaveMonitorPatternBO row = new SaveMonitorPatternBO();
            //監視パターンCD
            row.setKansipCd(rs.getString("A_KANSIP_CD"));
            //監視パターン名称
            row.setKansipNm(rs.getString("A_KANSIP_NM"));
            //レコード更新日時
            row.setRecTimestamp(rs.getString("A_REC_TIMESTAMP"));
            //パターン運用FLG
            row.setKansipUnyoFlg(rs.getInt("A_KANSIP_UNYO_FLG"));
            list.add(row);
        }

        if (MHH.isDebug()) {
            MHH.debug("SELECT_SETUP_TERM_COMPOSE1 getResult END");
        }
        return list;
    }
}

/*
 * $Log: SelectSaveMonitorPatternPtnInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
