package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorarea;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorarea.DispMonitorAreaBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視区域表示機能の監視区域情報取得DAOクラスです。</p>
 * <p>[詳 細] お客様端末で激甚時の場合の監視区域情報を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 */
public final class DispMonitorAreaInfoCustomerSvreDAO
extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaInfoCustomerSvreDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_AREA_INFO_CUSTOMER_SVRE_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "DispMonitorAreaInfoCustomerSvreDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaInfoCustomerSvreDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public DispMonitorAreaInfoCustomerSvreDAO(String userId) {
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
        sb.append(HINT); //ヒント句
        sb.append("  OK.A_SITEN_CD     AS A_SITEN_CD ");      // ブロック支店CD
        sb.append(" ,ST.A_SITEN_NM     AS A_SITEN_NM ");      // ブロック支店名称
        sb.append(" ,OK.A_EIGYO_CD     AS A_EIGYO_CD ");      // 県域支店CD
        sb.append(" ,EI.A_EIGYO_NM     AS A_EIGYO_NM ");      // 県域支店名称
        sb.append(" ,OK.A_SC_CD        AS A_SC_CD ");         // サービスセンタCD
        sb.append(" ,SC.A_SC_NM        AS A_SC_NM ");         // サービスセンタ名称
        sb.append(" ,OK.A_BILL_ID      AS A_BILL_ID ");       // ビルID
        sb.append(" ,BL.A_BILL_NM      AS A_BILL_NM ");       // ビル名称
        sb.append(" ,SK.A_SISNKAI_NM   AS A_SISNKAI_NM ");    // 資産管理会社名称
        sb.append(" ,BL.A_GYOUKAKU_FLG AS A_GYOUKAKU_FLG ");  // 業拡装置有無フラグ

        // お客様用個別区域
        sb.append("FROM ");
        sb.append(" (SELECT * FROM E_OK_KOAREA ");
        sb.append("  WHERE A_TERM_ID = ?) OK ");
        // ブロック支店En
        sb.append("LEFT JOIN E_SITEN    ST ");
        sb.append(" ON  ST.A_SITEN_CD = OK.A_SITEN_CD ");
        sb.append(" AND ST.A_GENYOU_FLG = ? ");
        // 県域支店En
        sb.append("LEFT JOIN E_EIGYO    EI ");
        sb.append(" ON  EI.A_EIGYO_CD = OK.A_EIGYO_CD ");
        sb.append(" AND EI.A_GENYOU_FLG = ? ");
        // サービスセンタEn
        sb.append("LEFT JOIN E_SC       SC ");
        sb.append(" ON  SC.A_SC_CD = OK.A_SC_CD ");
        sb.append(" AND SC.A_GENYOU_FLG = ? ");
        // ビルEn
        sb.append("LEFT JOIN V_KIKIBILL BL ");
        sb.append(" ON  BL.A_BILL_ID = OK.A_BILL_ID");
        sb.append(" AND BL.A_GENYOU_FLG = ? ");
        // 資産管理会社En
        sb.append("LEFT JOIN E_SISNKAI SK ");
        sb.append(" ON  SK.A_SISNKAI_CD = BL.A_SISNKAI_CD");
        sb.append(" AND SK.A_GENYOU_FLG = ? ");

        //ソート条件
        sb.append(" ORDER BY ");
        sb.append("   A_SITEN_CD ");
        sb.append("  ,A_EIGYO_CD ");
        sb.append("  ,A_SC_CD ");
        sb.append("  ,A_BILL_ID ");

        return sb.toString();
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

        List result = new ArrayList();

        while (rs.next()) {
            DispMonitorAreaBO row = new DispMonitorAreaBO();
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setBlockName(getDispFormat(rs.getString("A_SITEN_NM"), 5));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setPrefName(getDispFormat(rs.getString("A_EIGYO_NM"), 5));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScName(getDispFormat(rs.getString("A_SC_NM"), 10));
            row.setBillId(getDispFormat(rs.getString("A_BILL_ID"), 0));
            row.setBillName(getDispFormat(rs.getString("A_BILL_NM"), 12));
            row.setSisnkaiName(getDispFormat(rs.getString("A_SISNKAI_NM"), 20));
            row.setGykknsFlg(rs.getInt("A_GYOUKAKU_FLG"));
            result.add(row);
        }
        return result;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo)
    throws SQLException {

        int index = 1;
        DispMonitorAreaBO param = (DispMonitorAreaBO)ibo;

        ps.setString(index++, param.getSelectedTermId());
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);

        return ps;
    }

    /**
     * <p>[概 要] 文字列の取得結果を画面表示用に整形します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  str 整形対象文字列
     * @param  num "？"表示数
     * @return 整形後の文字列
     */
    private String getDispFormat(String str, int num) {
        if (str == null) {
            //null値の場合
            StringBuffer form = new StringBuffer("");
            for (int cntloop = 0; cntloop < num; cntloop++) {
                form.append("？");
            }
            str = form.toString();
        }
        // トリムして返却
        return str.trim();
    }
}

/*
 * $Log: DispMonitorAreaInfoCustomerSvreDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
