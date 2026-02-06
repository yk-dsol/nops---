package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//v2_2-20削除行
//import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 新設中設備監視設定画面のエリアコンボボックスの情報取得DAOクラスです。</p>
 * <p>[詳 細] 監視状況表示画面から遷移した場合のみです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/02/13 CWK2-0057SI3 対応。 </p>
 * <p>[履 歴] 2007/02/09 v2_2-20 変更 </p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/2/13 瀧宮 善正 CWK2-0057SI3 性能改善
 * @author 2007/02/09 小西仁志 v2_2-20変更
 */
public final class SelectSetupNewEquipMonitorAreaComboSttnDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupNewEquipMonitorAreaComboSttnDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_NEW_EQUIP_MONITOR_AREA_COMBO_STTN_DAO";

    /**
     * ヒント句です。
     */
    //v2_2-20変更開始
    //CWK2-0057SI3 修正開始
    //private static final String HINT = DBUtil.createSelHint("", "SelectSetupNewEquipMonitorAreaComboSttnDAO");
    //private static final String HINT =
    //    DBUtil.createSelHint("INDEX(SOTI E_SOTI_N12) USE_NL(SOTI E_SITEN) INDEX(SITEN E_SITEN_N1)",
    //        "SelectSetupNewEquipMonitorAreaComboSttnDAO");
    //CWK2-0057SI3 修正終了
    private static final String HINT =
        DBUtil.createSelHint("", "SelectSetupNewEquipMonitorAreaComboSttnDAO");
    //v2_2-20変更終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupNewEquipMonitorAreaComboSttnDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupNewEquipMonitorAreaComboSttnDAO(String userId) {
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
        sb.append(HINT);
        //v2_2-20変更開始
        //sb.append("  DISTINCT(E_SITEN.A_SITEN_CD) AS A_SITEN_CD ");
        //sb.append(" ,RTRIM(E_SITEN.A_SITEN_NM) AS A_SITEN_NM ");
        sb.append("  E_SITEN.A_SITEN_CD AS A_SITEN_CD ");
        sb.append(" ,E_SITEN.A_SITEN_NM AS A_SITEN_NM ");
        //v2_2-20変更終了
        sb.append("FROM ");
        sb.append("  E_SITEN ");

        //v2_2-20削除開始
        // 通常運用の場合は,監視装置Ｅを参照
        //if (!PublishingUtil.isSvreOpretion()) {
        //    sb.append("INNER JOIN E_SOTI SOTI ON ");
        // 激甚の場合は,監視装置ＶＩＥＷを参照
        //} else {
        //    sb.append("INNER JOIN V_SOTI SOTI ON ");
        //}
        //sb.append(" E_SITEN.A_SITEN_CD = SOTI.A_SITEN_CD ");
        //sb.append(" AND SOTI.A_SINSETU_FLG = " + SinsetuFlgConstants.FLAG_ON + " ");
        //sb.append(" AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //v2_2-20削除終了
        sb.append("WHERE ");
        sb.append(" E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        // 通常運用の場合は,自サイトの情報のみ取得
        if (!PublishingUtil.isSvreOpretion()) {
            sb.append(" AND E_SITEN.A_OPSSBT_CD = ? ");
        }
        sb.append("ORDER BY ");
        sb.append("  A_SITEN_CD ");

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

        List comboDetail   = new ArrayList();

        while (rs.next()) {
            SetupNewEquipMonitorBO row = new SetupNewEquipMonitorBO();
            row.setBlockCdCombo(rs.getInt("A_SITEN_CD"));
            row.setBlockNameCombo(rs.getString("A_SITEN_NM"));
            comboDetail.add(row);
        }

        return comboDetail;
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
        SetupNewEquipMonitorBO param = (SetupNewEquipMonitorBO)ibo;

        // 通常運用の場合は,自サイトの情報のみ取得
        if (!PublishingUtil.isSvreOpretion()) {
            ps.setInt(index++, param.getOpcSbtCd());
        }
        return ps;
    }
}

/*
 * $Log: SelectSetupNewEquipMonitorAreaComboSttnDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
