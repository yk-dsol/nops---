package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorequip;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
//v2_2-20削除行
//import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorequip.DispMonitorEquipBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視設備表示 初期表示情報取得DAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/02/15 v2_2-20 変更 </p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 * @author 2007/02/15 小西仁志 v2_2-20変更
 */
public final class SelectDispMonitorEquipDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectDispMonitorEquipDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_EQUIP_DAO";

    /**
     * ヒント句です。
     */
    //v2_2-20変更行
    //private static final String HINT = DBUtil.createSelHint("", "SelectDispMonitorEquipDAO");
    private static final String HINT = DBUtil.createSelHint(
            "INDEX(FOOR E_STFOOR_P) INDEX(SISN E_SISNKAI SISN_N2) USE_NL(FOOR SISN)",
            "SelectDispMonitorEquipDAO");

    //v2_2-20追加開始
    /**
     * ヒント句（INDEX:E_SOTI）です。
     */
    private static final String HINT_INDEX1 = "/*+ INDEX(SOTI E_SOTI_N2)  */";

    /**
     * ヒント句（INDEX:E_SOTI）です。
     */
    private static final String HINT_INDEX2 = "/*+ INDEX(SOTI E_SOTI_N2) USE_NL(KSINST) */";

    /**
     * ヒント句（INDEX:E_SINSETU_KANSIS22）です。
     */
    private static final String HINT_INDEX3 = "/*+ INDEX(KSINST E_SINSETU_KANSIS22_N1) */";

    /**
     * ヒント句（INDEX:E_CENTER_DIV）です。
     */
    private static final String HINT_INDEX4 = "/*+ INDEX(SOTI E_CENTER_DIV_N2) */";

    /**
     * ヒント句（INDEX:E_XFER）です。
     */
    private static final String HINT_INDEX5 = "/*+ INDEX(SOTI E_XFER_N3) */";

    /**
     * ヒント句（INDEX:E_XFERUNIT）です。
     */
    private static final String HINT_INDEX6 = "/*+ INDEX(SOTI E_XFERUNIT_N2) */";

    /**
     * ヒント句（INDEX:E_KANNIRE）です。
     */
    private static final String HINT_INDEX7 = "/*+ INDEX(SOTI E_KANNIRE_N2) */";
    //v2_2-20追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectDispMonitorEquipDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectDispMonitorEquipDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject newBo) {

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT);
        sb.append("  SOTI.A_FLOOR_CD                    A_FLOOR_CD ");
        sb.append(" ,SOTI.A_GOKI                        A_GOKI ");
        sb.append(" ,SOTI.A_SOT_NM1                     A_SOT_NM1 ");
        sb.append(" ,NVL(RTRIM(SOTI.A_SOT_NM2),'-')     A_SOT_NM2 ");
        sb.append(" ,FOOR.A_FLOOR_NM                    A_FLOOR_NM ");
        sb.append(" ,SOTI.A_SOTI_ID                     A_SOTI_ID ");
        sb.append(" ,SISN.A_SISNKAI_NM                  A_SISNKAI_NM ");
        sb.append(" ,SOTI.A_KIKI_CD                     A_KIKI_CD ");
        sb.append("FROM ");

        // 監視装置(稼動中)
        sb.append(" (SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX1);
        sb.append("    SOTI.A_FLOOR_CD   A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI       A_GOKI ");
        sb.append("   ,SOTI.A_SOT_NM1    A_SOT_NM1 ");
        sb.append("   ,SOTI.A_SOT_NM2    A_SOT_NM2 ");
        sb.append("   ,SOTI.A_SOTI_ID    A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD    A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD A_SISNKAI_CD ");
        sb.append("  FROM       V_SOTI SOTI ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_SINSETU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ? ");

        sb.append("  UNION ");

        // 監視装置(新設中)
        sb.append("  SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX2);
        sb.append("    SOTI.A_FLOOR_CD   A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI       A_GOKI ");
        sb.append("   ,SOTI.A_SOT_NM1    A_SOT_NM1 ");
        sb.append("   ,SOTI.A_SOT_NM2    A_SOT_NM2 ");
        sb.append("   ,SOTI.A_SOTI_ID    A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD    A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD A_SISNKAI_CD ");
        sb.append("  FROM       V_SOTI SOTI ");
        //v2_2-20削除開始
        //sb.append("  INNER JOIN E_SINSETU_KANSI KSINST ");
        //sb.append("  ON  KSINST.A_SETTEI_CD = ? ");
        //sb.append("  OR  KSINST.A_SETTEI_CD = ? ");
        //sb.append("  AND KSINST.A_SOTI_ID = SOTI.A_SOTI_ID ");
        //v2_2-20削除終了
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_SINSETU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ? ");
        //v2_2-20追加開始
        sb.append("  AND NOT EXISTS (");
        sb.append("  SELECT");
        sb.append(HINT_INDEX3);
        sb.append("  'X'");
        sb.append("  FROM E_SINSETU_KANSIS22 KSINST");
        sb.append("  WHERE KSINST.A_SOTI_ID = SOTI.A_SOTI_ID )");
        //v2_2-20追加終了

        sb.append("  UNION ");

        // センタ接続装置
        sb.append("  SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX4);
        sb.append("    SOTI.A_FLOOR_CD        A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI            A_GOKI ");
        sb.append("   ,SOTI.A_CENTER_DIV_C_NM A_SOT_NM1 ");
        sb.append("   ,SOTI.A_CENTER_DIV_K_NM A_SOT_NM2 ");
        sb.append("   ,SOTI.A_CENTER_DIV_ID   A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD         A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD      A_SISNKAI_CD ");
        sb.append("  FROM       V_CENTER_DIV SOTI ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ? ");

        sb.append("  UNION ");

        // 情報転送装置
        sb.append("  SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX5);
        sb.append("    SOTI.A_FLOOR_CD   A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI       A_GOKI ");
        sb.append("   ,SOTI.A_XFER_CNM   A_SOT_NM1 ");
        sb.append("   ,SOTI.A_XFER_KNM   A_SOT_NM2 ");
        sb.append("   ,SOTI.A_XFER_ID    A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD    A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD A_SISNKAI_CD ");
        sb.append("  FROM       V_XFER SOTI ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ? ");

        sb.append("  UNION ");

        // 情報転送装置ユニット
        sb.append("  SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX6);
        sb.append("    SOTI.A_FLOOR_CD     A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI         A_GOKI ");
        sb.append("   ,SOTI.A_XFERUNIT_CNM A_SOT_NM1 ");
        sb.append("   ,SOTI.A_XFERUNIT_KNM A_SOT_NM2 ");
        sb.append("   ,SOTI.A_XFERUNIT_ID  A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD      A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD   A_SISNKAI_CD ");
        sb.append("  FROM       V_XFERUNIT SOTI ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ? ");

        sb.append("  UNION ");

        // 簡易ＲＥ
        sb.append("  SELECT ");
        //v2_2-20追加行
        sb.append(HINT_INDEX7);
        sb.append("    SOTI.A_FLOOR_CD    A_FLOOR_CD ");
        sb.append("   ,SOTI.A_GOKI        A_GOKI ");
        sb.append("   ,SOTI.A_KANNIRE_CNM A_SOT_NM1 ");
        sb.append("   ,SOTI.A_KANNIRE_KNM A_SOT_NM2 ");
        sb.append("   ,SOTI.A_KANNIRE_ID  A_SOTI_ID ");
        sb.append("   ,SOTI.A_KIKI_CD     A_KIKI_CD ");
        sb.append("   ,SOTI.A_SISNKAI_CD  A_SISNKAI_CD ");
        sb.append("  FROM       V_KANNIRE SOTI ");
        sb.append("  WHERE SOTI.A_GENYOU_FLG = ? ");
        sb.append("  AND   SOTI.A_BILL_ID = ?) SOTI ");

        // 資産管理会社
        sb.append("LEFT JOIN E_SISNKAI SISN ");
        sb.append("ON  SISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("AND SISN.A_GENYOU_FLG = ? ");

        // 設置フロア
        sb.append("INNER JOIN E_STFOOR FOOR ");
        sb.append("ON FOOR.A_FLOOR_CD = SOTI.A_FLOOR_CD ");

        // 条件句
        sb.append("WHERE ");
        sb.append("  SISN.A_GYK_FLG = ? ");

        // ソート条件
        sb.append("ORDER BY ");
        sb.append("  A_FLOOR_CD ");
        sb.append(" ,A_KIKI_CD ");
        sb.append(" ,A_GOKI ");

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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        DispMonitorEquipBO bo = (DispMonitorEquipBO)ibo;
        int index = 1;

        // 監視設備（稼動中）
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt   (index++, SinsetuFlgConstants.FLAG_OFF);
        ps.setString(index++, bo.getBillId());

        // 監視設備（新設中）
        //v2_2-20削除開始
        //ps.setInt   (index++, SetteiCdConstants.ALL);
        //ps.setInt   (index++, SetteiCdConstants.INDIVIDUAL);
        //v2_2-20削除終了
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt   (index++, SinsetuFlgConstants.FLAG_ON);
        ps.setString(index++, bo.getBillId());

        // センタ接続装置
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, bo.getBillId());

        // 情報転送装置
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, bo.getBillId());

        // 情報転送装置ユニット
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, bo.getBillId());

        // 簡易ＲＥ
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);
        ps.setString(index++, bo.getBillId());

        // 資産管理会社
        ps.setInt   (index++, GenyouFlgConstants.FLAG_ON);

        // 条件句
        ps.setInt   (index++, GyoukakuFlgConstants.FLAG_OFF);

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

            DispMonitorEquipBO rowBo = new DispMonitorEquipBO();

            // 設置フロア名称の設定
            rowBo.setFloorName(getDispFormat(rs.getString("A_FLOOR_NM"), 5));
            // 監視設備名称（共有）の設定
            rowBo.setSotiNameOwnership(getDispFormat(rs.getString("A_SOT_NM1"), 0));
            // 監視設備名称（個別）の設定
            rowBo.setSotiNameIndividual(rs.getString("A_SOT_NM2"));
            // 号機の設定
            rowBo.setGokiNum(new Integer(rs.getInt("A_GOKI")));
            // 資産管理会社名称の設定
            rowBo.setSisnkaiName(getDispFormat(rs.getString("A_SISNKAI_NM"), 20));
            list.add(rowBo);
        }
        return list;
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
 * $Log: SelectDispMonitorEquipDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */