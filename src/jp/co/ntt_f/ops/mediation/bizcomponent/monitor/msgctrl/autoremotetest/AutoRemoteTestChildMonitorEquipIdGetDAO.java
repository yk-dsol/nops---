package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 自動遠隔試験子監視装置ID取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/8 CWK2-0253 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/5/8 野崎 啓史 CWK2-0253 SI4 バグ修正
 */
public class AutoRemoteTestChildMonitorEquipIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestChildMonitorEquipIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験子監視装置ID取得";


    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "AutoRemoteTestChildMonitorEquipIdGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestChildMonitorEquipIdGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " TREE.A_KO_SOTI_ID"    // 装置階層情報管理･子監視装置ID
        + ", SOTI.A_KSOUCHI_RID"  // 監視装置･監視装置履歴ID
        + ", SOTI.A_FLOOR_CD"     // 監視装置･設置フロアCD
        + ", A.A_SISNKAI_RID BILL_SIS"     // 資産管理会社A･資産管理会社履歴ID（ビル）
        + ", B.A_SISNKAI_RID SOTI_SIS"     // 資産管理会社B･資産管理会社履歴ID（装置）
        + ", JG.A_SISNJGSH_RID"   // 資産管理事業所･資産管理事業所履歴ID
        + ", FOOR.A_FLOOR_NM"     // 設置フロア･設置フロア名称
        // CWK2-0253SI4 追加開始
        + ", SOTI.A_BILL_ID"
        + ", BILL.A_BILL_RID"
        // CWK2-0253SI4 追加終了

        + " FROM "
        + "  E_SOUCI_TREE TREE"                    // 装置階層情報管理
        + ", E_SOTI SOTI"                          // 監視装置
        + ", E_SISNKAI A"                          // 資産管理会社 A
        + ", E_SISNKAI B"                          // 資産管理会社 B
        + ", E_SISNJGSH JG"                        // 資産管理事業所
        + ", E_STFOOR FOOR"                        // 設置フロア
        + ", E_KIKIBILL BILL"                      // ビル

        + " WHERE"
        + " TREE.A_SOTI_ID = ?"
        + " AND"
        + " TREE.A_SOUCHI_NO = ?"
        + " AND"
        + " SOTI.A_SOTI_ID = TREE.A_KO_SOTI_ID"
        + " AND"
        + " SOTI.A_GENYOU_FLG = ?"
        + " AND"
        + " BILL.A_BILL_ID (+) = SOTI.A_BILL_ID"
        + " AND"
        + " BILL.A_GENYOU_FLG (+) = ?"
        + " AND"
        + " A.A_SISNKAI_CD (+) = BILL.A_SISNKAI_CD"
        + " AND"
        + " A.A_GENYOU_FLG (+) = ?"
        + " AND"
        + " B.A_SISNKAI_CD (+) = SOTI.A_SISNKAI_CD"
        + " AND"
        + " B.A_GENYOU_FLG (+) = ?"
        + " AND"
        + " JG.A_SISNJGSH_CD (+) = SOTI.A_SISNJGSH_CD"
        + " AND"
        + " JG.A_GENYOU_FLG (+) = ?"
        + " AND"
        + " FOOR.A_FLOOR_CD (+) = SOTI.A_FLOOR_CD";



    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AutoRemoteTestChildMonitorEquipIdGetDAO(String userId) {

        super(FUNCTION_NAME, userId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        AutoRemoteTestChildMonitorEquipIdGetBO paramBO = (AutoRemoteTestChildMonitorEquipIdGetBO) bo;
        int index = 0;
        ps.setString(++index, paramBO.getSotiId());           // 監視装置ID
        ps.setString(++index, paramBO.getSouchiNo());         // 装置番号
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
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

        ArrayList lst = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(rs);
        if (rs != null) {
            while (rs.next()) {
                AutoRemoteTestChildMonitorEquipIdGetBO record = new AutoRemoteTestChildMonitorEquipIdGetBO();

                record.setKoSotiId(rs.getString("A_KO_SOTI_ID"));  // 監視装置ID
                record.setKsouchiRid(wrap.getLongNull("A_KSOUCHI_RID")); // 監視装置履歴ID
                record.setFloorCd(wrap.getIntNull("A_FLOOR_CD"));        // 設置フロアCD
                record.setBillSisnkaiRid(wrap.getLongNull("BILL_SIS"));  // 資産管理会社履歴ID（ビル）
                record.setSotiSisnkaiRid(wrap.getLongNull("SOTI_SIS"));  // 資産管理会社履歴ID（装置）
                record.setSisnjgshRid(wrap.getLongNull("A_SISNJGSH_RID")); // 資産管理事業所履歴ID
                record.setFloorNm(rs.getString("A_FLOOR_NM"));     // 設置フロア名称
                // CWK2-0253SI4 追加開始
                record.setBillId(rs.getString("A_BILL_ID"));
                record.setBillRid(wrap.getLongNull("A_BILL_RID"));
                // CWK2-0253SI4 追加終了
                lst.add(record);
            }
        }
        return lst;
    }
}

/*
 * $Log: AutoRemoteTestChildMonitorEquipIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
